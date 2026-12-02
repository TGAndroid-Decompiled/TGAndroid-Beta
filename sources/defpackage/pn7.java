package defpackage;

import android.content.Intent;
import android.view.KeyEvent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;
public final class pn7 extends a17 {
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
                t87 t87Var = MediaController.y().v0;
                if (t87Var != null) {
                    MediaController.y().j0(t87Var, ((float) (j / 1000)) / ((float) t87Var.L0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    return;
                }
                return;
            default:
                srf.v.b("onSeekTo %d", Long.valueOf(j));
                ff9 ff9Var = ((srf) obj).n;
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
                t87 t87Var = MediaController.y().v0;
                if (t87Var != null) {
                    musicPlayerService.a(t87Var, false);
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
                        MediaController.y().m0(0);
                    }
                } else if (!mka.I0) {
                    MediaController.y().m0(2);
                }
                o17 o17Var = MusicPlayerService.w;
                if (o17Var != null) {
                    o17Var.x0(mka.I0 ? 1 : 0);
                }
                t87 t87Var = MediaController.y().v0;
                if (t87Var != null) {
                    musicPlayerService.a(t87Var, false);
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
                t87 t87Var = MediaController.y().v0;
                if (t87Var != null && t87Var.I3()) {
                    MediaController.y().W(false);
                    return;
                }
                return;
            default:
                srf.v.b("onSkipToNext", new Object[0]);
                ff9 ff9Var = ((srf) this.h).n;
                if (ff9Var != null) {
                    v2f.e("Must be called from the main thread.");
                    if (!ff9Var.w()) {
                        ff9.t();
                        return;
                    } else {
                        ff9.x(new ihd(ff9Var, (byte) 2));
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
                t87 t87Var = MediaController.y().v0;
                if (t87Var != null && t87Var.I3()) {
                    MediaController.y().X();
                    return;
                }
                return;
            default:
                srf.v.b("onSkipToPrevious", new Object[0]);
                ff9 ff9Var = ((srf) this.h).n;
                if (ff9Var != null) {
                    v2f.e("Must be called from the main thread.");
                    if (!ff9Var.w()) {
                        ff9.t();
                        return;
                    } else {
                        ff9.x(new ihd(ff9Var, (byte) 1));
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
                    f30 f30Var = f30.O2;
                    if (f30Var != null) {
                        f30Var.S0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (mka.I0) {
                        MediaController.y().m0(0);
                    } else {
                        MediaController.y().m0(2);
                    }
                    o17 o17Var = MusicPlayerService.w;
                    if (o17Var != null) {
                        o17Var.x0(mka.I0 ? 1 : 0);
                    }
                    f30 f30Var2 = f30.O2;
                    if (f30Var2 != null) {
                        f30Var2.S0();
                    }
                }
                t87 t87Var = MediaController.y().v0;
                if (t87Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(t87Var, false);
                    return;
                }
                return;
            default:
                srf srfVar = (srf) obj;
                srf.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals("com.google.android.gms.cast.framework.action.REWIND")) {
                            long j = -srfVar.e.c;
                            ff9 ff9Var = srfVar.n;
                            if (ff9Var != null) {
                                long min = Math.min(ff9Var.g(), Math.max(0L, ff9Var.a() + j));
                                ff9 ff9Var2 = srfVar.n;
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
                            ofa ofaVar = srfVar.d;
                            if (ofaVar != null) {
                                ofaVar.b(true);
                                return;
                            }
                            return;
                        }
                        break;
                    case -124479363:
                        if (str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                            ofa ofaVar2 = srfVar.d;
                            if (ofaVar2 != null) {
                                ofaVar2.b(false);
                                return;
                            }
                            return;
                        }
                        break;
                    case 1362116196:
                        if (str.equals("com.google.android.gms.cast.framework.action.FORWARD")) {
                            long j2 = srfVar.e.c;
                            ff9 ff9Var3 = srfVar.n;
                            if (ff9Var3 != null) {
                                long min2 = Math.min(ff9Var3.g(), Math.max(0L, ff9Var3.a() + j2));
                                ff9 ff9Var4 = srfVar.n;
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
                intent.setComponent(srfVar.g);
                srfVar.a.sendBroadcast(intent);
                return;
        }
    }

    @Override
    public final boolean i(Intent intent) {
        ff9 ff9Var;
        switch (this.g) {
            case 1:
                srf.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent != null) {
                    if ((keyEvent.getKeyCode() == 127 || keyEvent.getKeyCode() == 126) && (ff9Var = ((srf) this.h).n) != null) {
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
                MediaController.y().T(MediaController.y().v0, true);
                return;
            default:
                srf.v.b("onPause", new Object[0]);
                ff9 ff9Var = ((srf) this.h).n;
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
                MediaController.y().U(MediaController.y().v0);
                return;
            default:
                srf.v.b("onPlay", new Object[0]);
                ff9 ff9Var = ((srf) this.h).n;
                if (ff9Var != null) {
                    ff9Var.r();
                    return;
                }
                return;
        }
    }
}
