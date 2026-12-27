package defpackage;

import android.content.Intent;
import android.view.KeyEvent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;
public final class ix7 extends fa7 {
    public final byte g;
    public final Object h;

    public ix7(Object obj, byte b) {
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
                vh7 vh7Var = MediaController.x().y0;
                if (vh7Var != null) {
                    MediaController.x().f0(vh7Var, ((float) (j / 1000)) / ((float) vh7Var.P0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    return;
                }
                return;
            default:
                dsh.v.b("onSeekTo %d", Long.valueOf(j));
                fr9 fr9Var = ((dsh) obj).n;
                if (fr9Var != null) {
                    fr9Var.q(new u97(j));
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
                pxa.F(i2);
                MusicPlayerService.g();
                vh7 vh7Var = MediaController.x().y0;
                if (vh7Var != null) {
                    musicPlayerService.a(vh7Var, false);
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
                    if (pxa.J0) {
                        MediaController.x().j0(0);
                    }
                } else if (!pxa.J0) {
                    MediaController.x().j0(2);
                }
                ta7 ta7Var = MusicPlayerService.w;
                if (ta7Var != null) {
                    ta7Var.y0(pxa.J0 ? 1 : 0);
                }
                vh7 vh7Var = MediaController.x().y0;
                if (vh7Var != null) {
                    musicPlayerService.a(vh7Var, false);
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
                vh7 vh7Var = MediaController.x().y0;
                if (vh7Var != null && vh7Var.U3()) {
                    MediaController.x().S(false);
                    return;
                }
                return;
            default:
                dsh.v.b("onSkipToNext", new Object[0]);
                fr9 fr9Var = ((dsh) this.h).n;
                if (fr9Var != null) {
                    g4h.e("Must be called from the main thread.");
                    if (!fr9Var.w()) {
                        fr9.t();
                        return;
                    } else {
                        fr9.x(new cif(fr9Var, (byte) 2));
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
                vh7 vh7Var = MediaController.x().y0;
                if (vh7Var != null && vh7Var.U3()) {
                    MediaController.x().T();
                    return;
                }
                return;
            default:
                dsh.v.b("onSkipToPrevious", new Object[0]);
                fr9 fr9Var = ((dsh) this.h).n;
                if (fr9Var != null) {
                    g4h.e("Must be called from the main thread.");
                    if (!fr9Var.w()) {
                        fr9.t();
                        return;
                    } else {
                        fr9.x(new cif(fr9Var, (byte) 1));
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
                    pxa.F((pxa.O0 + 1) % 3);
                    MusicPlayerService.g();
                    y40 y40Var = y40.R2;
                    if (y40Var != null) {
                        y40Var.T0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (pxa.J0) {
                        MediaController.x().j0(0);
                    } else {
                        MediaController.x().j0(2);
                    }
                    ta7 ta7Var = MusicPlayerService.w;
                    if (ta7Var != null) {
                        ta7Var.y0(pxa.J0 ? 1 : 0);
                    }
                    y40 y40Var2 = y40.R2;
                    if (y40Var2 != null) {
                        y40Var2.T0();
                    }
                }
                vh7 vh7Var = MediaController.x().y0;
                if (vh7Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(vh7Var, false);
                    return;
                }
                return;
            default:
                dsh dshVar = (dsh) obj;
                dsh.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals("com.google.android.gms.cast.framework.action.REWIND")) {
                            long j = -dshVar.e.c;
                            fr9 fr9Var = dshVar.n;
                            if (fr9Var != null) {
                                long min = Math.min(fr9Var.g(), Math.max(0L, fr9Var.a() + j));
                                fr9 fr9Var2 = dshVar.n;
                                if (fr9Var2 != null) {
                                    fr9Var2.q(new u97(min));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                    case -668151673:
                        if (str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING")) {
                            psa psaVar = dshVar.d;
                            if (psaVar != null) {
                                psaVar.b(true);
                                return;
                            }
                            return;
                        }
                        break;
                    case -124479363:
                        if (str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                            psa psaVar2 = dshVar.d;
                            if (psaVar2 != null) {
                                psaVar2.b(false);
                                return;
                            }
                            return;
                        }
                        break;
                    case 1362116196:
                        if (str.equals("com.google.android.gms.cast.framework.action.FORWARD")) {
                            long j2 = dshVar.e.c;
                            fr9 fr9Var3 = dshVar.n;
                            if (fr9Var3 != null) {
                                long min2 = Math.min(fr9Var3.g(), Math.max(0L, fr9Var3.a() + j2));
                                fr9 fr9Var4 = dshVar.n;
                                if (fr9Var4 != null) {
                                    fr9Var4.q(new u97(min2));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(dshVar.g);
                dshVar.a.sendBroadcast(intent);
                return;
        }
    }

    @Override
    public final boolean i(Intent intent) {
        fr9 fr9Var;
        switch (this.g) {
            case 1:
                dsh.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent != null) {
                    if ((keyEvent.getKeyCode() == 127 || keyEvent.getKeyCode() == 126) && (fr9Var = ((dsh) this.h).n) != null) {
                        fr9Var.r();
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
                MediaController.x().P(MediaController.x().y0, true);
                return;
            default:
                dsh.v.b("onPause", new Object[0]);
                fr9 fr9Var = ((dsh) this.h).n;
                if (fr9Var != null) {
                    fr9Var.r();
                    return;
                }
                return;
        }
    }

    @Override
    public final void n() {
        switch (this.g) {
            case 0:
                MediaController.x().Q(MediaController.x().y0);
                return;
            default:
                dsh.v.b("onPlay", new Object[0]);
                fr9 fr9Var = ((dsh) this.h).n;
                if (fr9Var != null) {
                    fr9Var.r();
                    return;
                }
                return;
        }
    }
}
