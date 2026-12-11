package defpackage;

import android.content.Intent;
import android.view.KeyEvent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;
public final class ap7 extends j27 {
    public final byte g;
    public final Object h;

    public ap7(Object obj, byte b) {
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
                ca7 ca7Var = MediaController.y().v0;
                if (ca7Var != null) {
                    MediaController.y().g0(ca7Var, ((float) (j / 1000)) / ((float) ca7Var.M0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    return;
                }
                return;
            default:
                xtf.v.b("onSeekTo %d", Long.valueOf(j));
                ph9 ph9Var = ((xtf) obj).n;
                if (ph9Var != null) {
                    ph9Var.q(new y17(j));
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
                uma.D(i2);
                MusicPlayerService.g();
                ca7 ca7Var = MediaController.y().v0;
                if (ca7Var != null) {
                    musicPlayerService.a(ca7Var, false);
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
                    if (uma.I0) {
                        MediaController.y().k0(0);
                    }
                } else if (!uma.I0) {
                    MediaController.y().k0(2);
                }
                x27 x27Var = MusicPlayerService.w;
                if (x27Var != null) {
                    x27Var.u0(uma.I0 ? 1 : 0);
                }
                ca7 ca7Var = MediaController.y().v0;
                if (ca7Var != null) {
                    musicPlayerService.a(ca7Var, false);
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
                ca7 ca7Var = MediaController.y().v0;
                if (ca7Var != null && ca7Var.J3()) {
                    MediaController.y().T(false);
                    return;
                }
                return;
            default:
                xtf.v.b("onSkipToNext", new Object[0]);
                ph9 ph9Var = ((xtf) this.h).n;
                if (ph9Var != null) {
                    f5f.e("Must be called from the main thread.");
                    if (!ph9Var.w()) {
                        ph9.t();
                        return;
                    } else {
                        ph9.x(new njd(ph9Var, (byte) 2));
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
                ca7 ca7Var = MediaController.y().v0;
                if (ca7Var != null && ca7Var.J3()) {
                    MediaController.y().U();
                    return;
                }
                return;
            default:
                xtf.v.b("onSkipToPrevious", new Object[0]);
                ph9 ph9Var = ((xtf) this.h).n;
                if (ph9Var != null) {
                    f5f.e("Must be called from the main thread.");
                    if (!ph9Var.w()) {
                        ph9.t();
                        return;
                    } else {
                        ph9.x(new njd(ph9Var, (byte) 1));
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
                    uma.D((uma.N0 + 1) % 3);
                    MusicPlayerService.g();
                    p30 p30Var = p30.O2;
                    if (p30Var != null) {
                        p30Var.S0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (uma.I0) {
                        MediaController.y().k0(0);
                    } else {
                        MediaController.y().k0(2);
                    }
                    x27 x27Var = MusicPlayerService.w;
                    if (x27Var != null) {
                        x27Var.u0(uma.I0 ? 1 : 0);
                    }
                    p30 p30Var2 = p30.O2;
                    if (p30Var2 != null) {
                        p30Var2.S0();
                    }
                }
                ca7 ca7Var = MediaController.y().v0;
                if (ca7Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(ca7Var, false);
                    return;
                }
                return;
            default:
                xtf xtfVar = (xtf) obj;
                xtf.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals("com.google.android.gms.cast.framework.action.REWIND")) {
                            long j = -xtfVar.e.c;
                            ph9 ph9Var = xtfVar.n;
                            if (ph9Var != null) {
                                long min = Math.min(ph9Var.g(), Math.max(0L, ph9Var.a() + j));
                                ph9 ph9Var2 = xtfVar.n;
                                if (ph9Var2 != null) {
                                    ph9Var2.q(new y17(min));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                    case -668151673:
                        if (str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING")) {
                            tha thaVar = xtfVar.d;
                            if (thaVar != null) {
                                thaVar.b(true);
                                return;
                            }
                            return;
                        }
                        break;
                    case -124479363:
                        if (str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                            tha thaVar2 = xtfVar.d;
                            if (thaVar2 != null) {
                                thaVar2.b(false);
                                return;
                            }
                            return;
                        }
                        break;
                    case 1362116196:
                        if (str.equals("com.google.android.gms.cast.framework.action.FORWARD")) {
                            long j2 = xtfVar.e.c;
                            ph9 ph9Var3 = xtfVar.n;
                            if (ph9Var3 != null) {
                                long min2 = Math.min(ph9Var3.g(), Math.max(0L, ph9Var3.a() + j2));
                                ph9 ph9Var4 = xtfVar.n;
                                if (ph9Var4 != null) {
                                    ph9Var4.q(new y17(min2));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(xtfVar.g);
                xtfVar.a.sendBroadcast(intent);
                return;
        }
    }

    @Override
    public final boolean i(Intent intent) {
        ph9 ph9Var;
        switch (this.g) {
            case 1:
                xtf.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent != null) {
                    if ((keyEvent.getKeyCode() == 127 || keyEvent.getKeyCode() == 126) && (ph9Var = ((xtf) this.h).n) != null) {
                        ph9Var.r();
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
                MediaController.y().Q(MediaController.y().v0, true);
                return;
            default:
                xtf.v.b("onPause", new Object[0]);
                ph9 ph9Var = ((xtf) this.h).n;
                if (ph9Var != null) {
                    ph9Var.r();
                    return;
                }
                return;
        }
    }

    @Override
    public final void n() {
        switch (this.g) {
            case 0:
                MediaController.y().R(MediaController.y().v0);
                return;
            default:
                xtf.v.b("onPlay", new Object[0]);
                ph9 ph9Var = ((xtf) this.h).n;
                if (ph9Var != null) {
                    ph9Var.r();
                    return;
                }
                return;
        }
    }
}
