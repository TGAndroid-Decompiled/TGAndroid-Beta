package defpackage;

import android.content.Intent;
import android.view.KeyEvent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;
public final class mx7 extends na7 {
    public final byte g;
    public final Object h;

    public mx7(Object obj, byte b) {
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
                fi7 fi7Var = MediaController.x().y0;
                if (fi7Var != null) {
                    MediaController.x().f0(fi7Var, ((float) (j / 1000)) / ((float) fi7Var.P0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    return;
                }
                return;
            default:
                w8g.v.b("onSeekTo %d", Long.valueOf(j));
                lr9 lr9Var = ((w8g) obj).n;
                if (lr9Var != null) {
                    lr9Var.q(new ca7(j));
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
                yxa.F(i2);
                MusicPlayerService.g();
                fi7 fi7Var = MediaController.x().y0;
                if (fi7Var != null) {
                    musicPlayerService.a(fi7Var, false);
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
                    if (yxa.J0) {
                        MediaController.x().j0(0);
                    }
                } else if (!yxa.J0) {
                    MediaController.x().j0(2);
                }
                bb7 bb7Var = MusicPlayerService.w;
                if (bb7Var != null) {
                    bb7Var.A0(yxa.J0 ? 1 : 0);
                }
                fi7 fi7Var = MediaController.x().y0;
                if (fi7Var != null) {
                    musicPlayerService.a(fi7Var, false);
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
                fi7 fi7Var = MediaController.x().y0;
                if (fi7Var != null && fi7Var.U3()) {
                    MediaController.x().S(false);
                    return;
                }
                return;
            default:
                w8g.v.b("onSkipToNext", new Object[0]);
                lr9 lr9Var = ((w8g) this.h).n;
                if (lr9Var != null) {
                    zkf.e("Must be called from the main thread.");
                    if (!lr9Var.w()) {
                        lr9.t();
                        return;
                    } else {
                        lr9.x(new vyd(lr9Var, (byte) 2));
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
                fi7 fi7Var = MediaController.x().y0;
                if (fi7Var != null && fi7Var.U3()) {
                    MediaController.x().T();
                    return;
                }
                return;
            default:
                w8g.v.b("onSkipToPrevious", new Object[0]);
                lr9 lr9Var = ((w8g) this.h).n;
                if (lr9Var != null) {
                    zkf.e("Must be called from the main thread.");
                    if (!lr9Var.w()) {
                        lr9.t();
                        return;
                    } else {
                        lr9.x(new vyd(lr9Var, (byte) 1));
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
                    yxa.F((yxa.O0 + 1) % 3);
                    MusicPlayerService.g();
                    a50 a50Var = a50.R2;
                    if (a50Var != null) {
                        a50Var.T0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (yxa.J0) {
                        MediaController.x().j0(0);
                    } else {
                        MediaController.x().j0(2);
                    }
                    bb7 bb7Var = MusicPlayerService.w;
                    if (bb7Var != null) {
                        bb7Var.A0(yxa.J0 ? 1 : 0);
                    }
                    a50 a50Var2 = a50.R2;
                    if (a50Var2 != null) {
                        a50Var2.T0();
                    }
                }
                fi7 fi7Var = MediaController.x().y0;
                if (fi7Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(fi7Var, false);
                    return;
                }
                return;
            default:
                w8g w8gVar = (w8g) obj;
                w8g.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals("com.google.android.gms.cast.framework.action.REWIND")) {
                            long j = -w8gVar.e.c;
                            lr9 lr9Var = w8gVar.n;
                            if (lr9Var != null) {
                                long min = Math.min(lr9Var.g(), Math.max(0L, lr9Var.a() + j));
                                lr9 lr9Var2 = w8gVar.n;
                                if (lr9Var2 != null) {
                                    lr9Var2.q(new ca7(min));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                    case -668151673:
                        if (str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING")) {
                            xsa xsaVar = w8gVar.d;
                            if (xsaVar != null) {
                                xsaVar.b(true);
                                return;
                            }
                            return;
                        }
                        break;
                    case -124479363:
                        if (str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                            xsa xsaVar2 = w8gVar.d;
                            if (xsaVar2 != null) {
                                xsaVar2.b(false);
                                return;
                            }
                            return;
                        }
                        break;
                    case 1362116196:
                        if (str.equals("com.google.android.gms.cast.framework.action.FORWARD")) {
                            long j2 = w8gVar.e.c;
                            lr9 lr9Var3 = w8gVar.n;
                            if (lr9Var3 != null) {
                                long min2 = Math.min(lr9Var3.g(), Math.max(0L, lr9Var3.a() + j2));
                                lr9 lr9Var4 = w8gVar.n;
                                if (lr9Var4 != null) {
                                    lr9Var4.q(new ca7(min2));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(w8gVar.g);
                w8gVar.a.sendBroadcast(intent);
                return;
        }
    }

    @Override
    public final boolean i(Intent intent) {
        lr9 lr9Var;
        switch (this.g) {
            case 1:
                w8g.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent != null) {
                    if ((keyEvent.getKeyCode() == 127 || keyEvent.getKeyCode() == 126) && (lr9Var = ((w8g) this.h).n) != null) {
                        lr9Var.r();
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
                w8g.v.b("onPause", new Object[0]);
                lr9 lr9Var = ((w8g) this.h).n;
                if (lr9Var != null) {
                    lr9Var.r();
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
                w8g.v.b("onPlay", new Object[0]);
                lr9 lr9Var = ((w8g) this.h).n;
                if (lr9Var != null) {
                    lr9Var.r();
                    return;
                }
                return;
        }
    }
}
