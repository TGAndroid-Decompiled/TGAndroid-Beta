package defpackage;

import android.content.Intent;
import android.view.KeyEvent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;
public final class pn7 extends b17 {
    public final byte g;
    public final Object h;

    public pn7(Object obj, byte b) {
        super((byte) 1);
        this.g = b;
        this.h = obj;
    }

    @Override
    public final void G(long j) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                u87 u87Var = MediaController.z().v0;
                if (u87Var != null) {
                    MediaController.z().k0(u87Var, ((float) (j / 1000)) / ((float) u87Var.M0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    return;
                }
                return;
            default:
                rrf.v.b("onSeekTo %d", Long.valueOf(j));
                ff9 ff9Var = ((rrf) obj).n;
                if (ff9Var != null) {
                    ff9Var.q(new p07(j));
                    return;
                }
                return;
        }
    }

    @Override
    public final void M(int i) {
        switch (this.g) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.h;
                int i2 = 2;
                if (i != 1) {
                    if (i != 2 && i != 3) {
                        i2 = 0;
                    } else {
                        i2 = 1;
                    }
                }
                mka.D(i2);
                MusicPlayerService.g();
                u87 u87Var = MediaController.z().v0;
                if (u87Var != null) {
                    musicPlayerService.a(u87Var, false);
                    return;
                }
                return;
            default:
                super.M(i);
                return;
        }
    }

    @Override
    public final void P(int i) {
        switch (this.g) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.h;
                if (i != 1 && i != 2) {
                    if (mka.I0) {
                        MediaController.z().n0(0);
                    }
                } else if (!mka.I0) {
                    MediaController.z().n0(2);
                }
                p17 p17Var = MusicPlayerService.w;
                if (p17Var != null) {
                    p17Var.x0(mka.I0 ? 1 : 0);
                }
                u87 u87Var = MediaController.z().v0;
                if (u87Var != null) {
                    musicPlayerService.a(u87Var, false);
                    return;
                }
                return;
            default:
                super.P(i);
                return;
        }
    }

    @Override
    public final void S() {
        switch (this.g) {
            case 0:
                u87 u87Var = MediaController.z().v0;
                if (u87Var != null && u87Var.J3()) {
                    MediaController.z().X(false);
                    return;
                }
                return;
            default:
                rrf.v.b("onSkipToNext", new Object[0]);
                ff9 ff9Var = ((rrf) this.h).n;
                if (ff9Var != null) {
                    u2f.e("Must be called from the main thread.");
                    if (!ff9Var.w()) {
                        ff9.t();
                        return;
                    } else {
                        ff9.x(new hhd(ff9Var, (byte) 2));
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void V() {
        switch (this.g) {
            case 0:
                u87 u87Var = MediaController.z().v0;
                if (u87Var != null && u87Var.J3()) {
                    MediaController.z().Y();
                    return;
                }
                return;
            default:
                rrf.v.b("onSkipToPrevious", new Object[0]);
                ff9 ff9Var = ((rrf) this.h).n;
                if (ff9Var != null) {
                    u2f.e("Must be called from the main thread.");
                    if (!ff9Var.w()) {
                        ff9.t();
                        return;
                    } else {
                        ff9.x(new hhd(ff9Var, (byte) 1));
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void f(String str) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) obj;
                if ("org.telegram.android.musicplayer.repeat".equals(str)) {
                    mka.D((mka.N0 + 1) % 3);
                    MusicPlayerService.g();
                    g30 g30Var = g30.O2;
                    if (g30Var != null) {
                        g30Var.S0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (mka.I0) {
                        MediaController.z().n0(0);
                    } else {
                        MediaController.z().n0(2);
                    }
                    p17 p17Var = MusicPlayerService.w;
                    if (p17Var != null) {
                        p17Var.x0(mka.I0 ? 1 : 0);
                    }
                    g30 g30Var2 = g30.O2;
                    if (g30Var2 != null) {
                        g30Var2.S0();
                    }
                }
                u87 u87Var = MediaController.z().v0;
                if (u87Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(u87Var, false);
                    return;
                }
                return;
            default:
                rrf rrfVar = (rrf) obj;
                rrf.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals("com.google.android.gms.cast.framework.action.REWIND")) {
                            long j = -rrfVar.e.c;
                            ff9 ff9Var = rrfVar.n;
                            if (ff9Var != null) {
                                long min = Math.min(ff9Var.g(), Math.max(0L, ff9Var.a() + j));
                                ff9 ff9Var2 = rrfVar.n;
                                if (ff9Var2 != null) {
                                    ff9Var2.q(new p07(min));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                    case -668151673:
                        if (str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING")) {
                            ofa ofaVar = rrfVar.d;
                            if (ofaVar != null) {
                                ofaVar.b(true);
                                return;
                            }
                            return;
                        }
                        break;
                    case -124479363:
                        if (str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                            ofa ofaVar2 = rrfVar.d;
                            if (ofaVar2 != null) {
                                ofaVar2.b(false);
                                return;
                            }
                            return;
                        }
                        break;
                    case 1362116196:
                        if (str.equals("com.google.android.gms.cast.framework.action.FORWARD")) {
                            long j2 = rrfVar.e.c;
                            ff9 ff9Var3 = rrfVar.n;
                            if (ff9Var3 != null) {
                                long min2 = Math.min(ff9Var3.g(), Math.max(0L, ff9Var3.a() + j2));
                                ff9 ff9Var4 = rrfVar.n;
                                if (ff9Var4 != null) {
                                    ff9Var4.q(new p07(min2));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(rrfVar.g);
                rrfVar.a.sendBroadcast(intent);
                return;
        }
    }

    @Override
    public final boolean i(Intent intent) {
        ff9 ff9Var;
        switch (this.g) {
            case 1:
                rrf.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent != null) {
                    if ((keyEvent.getKeyCode() == 127 || keyEvent.getKeyCode() == 126) && (ff9Var = ((rrf) this.h).n) != null) {
                        ff9Var.r();
                        return true;
                    }
                    return true;
                }
                return true;
            default:
                return super.i(intent);
        }
    }

    @Override
    public final void k() {
        switch (this.g) {
            case 0:
                MediaController.z().U(MediaController.z().v0, true);
                return;
            default:
                rrf.v.b("onPause", new Object[0]);
                ff9 ff9Var = ((rrf) this.h).n;
                if (ff9Var != null) {
                    ff9Var.r();
                    return;
                }
                return;
        }
    }

    @Override
    public final void n() {
        switch (this.g) {
            case 0:
                MediaController.z().V(MediaController.z().v0);
                return;
            default:
                rrf.v.b("onPlay", new Object[0]);
                ff9 ff9Var = ((rrf) this.h).n;
                if (ff9Var != null) {
                    ff9Var.r();
                    return;
                }
                return;
        }
    }
}
