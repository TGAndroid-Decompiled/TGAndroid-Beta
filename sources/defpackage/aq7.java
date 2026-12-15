package defpackage;

import android.content.Intent;
import android.view.KeyEvent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;
public final class aq7 extends i37 {
    public final byte g;
    public final Object h;

    public aq7(Object obj, byte b) {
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
                bb7 bb7Var = MediaController.y().v0;
                if (bb7Var != null) {
                    MediaController.y().f0(bb7Var, ((float) (j / 1000)) / ((float) bb7Var.M0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    return;
                }
                return;
            default:
                cwf.v.b("onSeekTo %d", Long.valueOf(j));
                vi9 vi9Var = ((cwf) obj).n;
                if (vi9Var != null) {
                    vi9Var.q(new w27(j));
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
                hoa.D(i2);
                MusicPlayerService.g();
                bb7 bb7Var = MediaController.y().v0;
                if (bb7Var != null) {
                    musicPlayerService.a(bb7Var, false);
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
                    if (hoa.J0) {
                        MediaController.y().j0(0);
                    }
                } else if (!hoa.J0) {
                    MediaController.y().j0(2);
                }
                w37 w37Var = MusicPlayerService.w;
                if (w37Var != null) {
                    w37Var.r0(hoa.J0 ? 1 : 0);
                }
                bb7 bb7Var = MediaController.y().v0;
                if (bb7Var != null) {
                    musicPlayerService.a(bb7Var, false);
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
                bb7 bb7Var = MediaController.y().v0;
                if (bb7Var != null && bb7Var.K3()) {
                    MediaController.y().S(false);
                    return;
                }
                return;
            default:
                cwf.v.b("onSkipToNext", new Object[0]);
                vi9 vi9Var = ((cwf) this.h).n;
                if (vi9Var != null) {
                    l7f.e("Must be called from the main thread.");
                    if (!vi9Var.w()) {
                        vi9.t();
                        return;
                    } else {
                        vi9.x(new sld(vi9Var, (byte) 2));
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
                bb7 bb7Var = MediaController.y().v0;
                if (bb7Var != null && bb7Var.K3()) {
                    MediaController.y().T();
                    return;
                }
                return;
            default:
                cwf.v.b("onSkipToPrevious", new Object[0]);
                vi9 vi9Var = ((cwf) this.h).n;
                if (vi9Var != null) {
                    l7f.e("Must be called from the main thread.");
                    if (!vi9Var.w()) {
                        vi9.t();
                        return;
                    } else {
                        vi9.x(new sld(vi9Var, (byte) 1));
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
                    hoa.D((hoa.O0 + 1) % 3);
                    MusicPlayerService.g();
                    p30 p30Var = p30.O2;
                    if (p30Var != null) {
                        p30Var.S0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (hoa.J0) {
                        MediaController.y().j0(0);
                    } else {
                        MediaController.y().j0(2);
                    }
                    w37 w37Var = MusicPlayerService.w;
                    if (w37Var != null) {
                        w37Var.r0(hoa.J0 ? 1 : 0);
                    }
                    p30 p30Var2 = p30.O2;
                    if (p30Var2 != null) {
                        p30Var2.S0();
                    }
                }
                bb7 bb7Var = MediaController.y().v0;
                if (bb7Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(bb7Var, false);
                    return;
                }
                return;
            default:
                cwf cwfVar = (cwf) obj;
                cwf.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals("com.google.android.gms.cast.framework.action.REWIND")) {
                            long j = -cwfVar.e.c;
                            vi9 vi9Var = cwfVar.n;
                            if (vi9Var != null) {
                                long min = Math.min(vi9Var.g(), Math.max(0L, vi9Var.a() + j));
                                vi9 vi9Var2 = cwfVar.n;
                                if (vi9Var2 != null) {
                                    vi9Var2.q(new w27(min));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                    case -668151673:
                        if (str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING")) {
                            hja hjaVar = cwfVar.d;
                            if (hjaVar != null) {
                                hjaVar.b(true);
                                return;
                            }
                            return;
                        }
                        break;
                    case -124479363:
                        if (str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                            hja hjaVar2 = cwfVar.d;
                            if (hjaVar2 != null) {
                                hjaVar2.b(false);
                                return;
                            }
                            return;
                        }
                        break;
                    case 1362116196:
                        if (str.equals("com.google.android.gms.cast.framework.action.FORWARD")) {
                            long j2 = cwfVar.e.c;
                            vi9 vi9Var3 = cwfVar.n;
                            if (vi9Var3 != null) {
                                long min2 = Math.min(vi9Var3.g(), Math.max(0L, vi9Var3.a() + j2));
                                vi9 vi9Var4 = cwfVar.n;
                                if (vi9Var4 != null) {
                                    vi9Var4.q(new w27(min2));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(cwfVar.g);
                cwfVar.a.sendBroadcast(intent);
                return;
        }
    }

    @Override
    public final boolean i(Intent intent) {
        vi9 vi9Var;
        switch (this.g) {
            case 1:
                cwf.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent != null) {
                    if ((keyEvent.getKeyCode() == 127 || keyEvent.getKeyCode() == 126) && (vi9Var = ((cwf) this.h).n) != null) {
                        vi9Var.r();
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
                MediaController.y().P(MediaController.y().v0, true);
                return;
            default:
                cwf.v.b("onPause", new Object[0]);
                vi9 vi9Var = ((cwf) this.h).n;
                if (vi9Var != null) {
                    vi9Var.r();
                    return;
                }
                return;
        }
    }

    @Override
    public final void n() {
        switch (this.g) {
            case 0:
                MediaController.y().Q(MediaController.y().v0);
                return;
            default:
                cwf.v.b("onPlay", new Object[0]);
                vi9 vi9Var = ((cwf) this.h).n;
                if (vi9Var != null) {
                    vi9Var.r();
                    return;
                }
                return;
        }
    }
}
