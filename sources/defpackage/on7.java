package defpackage;

import android.content.Intent;
import android.view.KeyEvent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;
public final class on7 extends z07 {
    public final byte g;
    public final Object h;

    public on7(Object obj, byte b) {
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
                s87 s87Var = MediaController.y().v0;
                if (s87Var != null) {
                    MediaController.y().j0(s87Var, ((float) (j / 1000)) / ((float) s87Var.L0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    return;
                }
                return;
            default:
                rrf.v.b("onSeekTo %d", Long.valueOf(j));
                ef9 ef9Var = ((rrf) obj).n;
                if (ef9Var != null) {
                    ef9Var.q(new o07(j));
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
                lka.D(i2);
                MusicPlayerService.g();
                s87 s87Var = MediaController.y().v0;
                if (s87Var != null) {
                    musicPlayerService.a(s87Var, false);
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
                    if (lka.I0) {
                        MediaController.y().m0(0);
                    }
                } else if (!lka.I0) {
                    MediaController.y().m0(2);
                }
                n17 n17Var = MusicPlayerService.w;
                if (n17Var != null) {
                    n17Var.x0(lka.I0 ? 1 : 0);
                }
                s87 s87Var = MediaController.y().v0;
                if (s87Var != null) {
                    musicPlayerService.a(s87Var, false);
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
                s87 s87Var = MediaController.y().v0;
                if (s87Var != null && s87Var.I3()) {
                    MediaController.y().W(false);
                    return;
                }
                return;
            default:
                rrf.v.b("onSkipToNext", new Object[0]);
                ef9 ef9Var = ((rrf) this.h).n;
                if (ef9Var != null) {
                    u2f.e("Must be called from the main thread.");
                    if (!ef9Var.w()) {
                        ef9.t();
                        return;
                    } else {
                        ef9.x(new hhd(ef9Var, (byte) 2));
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
                s87 s87Var = MediaController.y().v0;
                if (s87Var != null && s87Var.I3()) {
                    MediaController.y().X();
                    return;
                }
                return;
            default:
                rrf.v.b("onSkipToPrevious", new Object[0]);
                ef9 ef9Var = ((rrf) this.h).n;
                if (ef9Var != null) {
                    u2f.e("Must be called from the main thread.");
                    if (!ef9Var.w()) {
                        ef9.t();
                        return;
                    } else {
                        ef9.x(new hhd(ef9Var, (byte) 1));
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
                    lka.D((lka.N0 + 1) % 3);
                    MusicPlayerService.g();
                    f30 f30Var = f30.O2;
                    if (f30Var != null) {
                        f30Var.S0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (lka.I0) {
                        MediaController.y().m0(0);
                    } else {
                        MediaController.y().m0(2);
                    }
                    n17 n17Var = MusicPlayerService.w;
                    if (n17Var != null) {
                        n17Var.x0(lka.I0 ? 1 : 0);
                    }
                    f30 f30Var2 = f30.O2;
                    if (f30Var2 != null) {
                        f30Var2.S0();
                    }
                }
                s87 s87Var = MediaController.y().v0;
                if (s87Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(s87Var, false);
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
                            ef9 ef9Var = rrfVar.n;
                            if (ef9Var != null) {
                                long min = Math.min(ef9Var.g(), Math.max(0L, ef9Var.a() + j));
                                ef9 ef9Var2 = rrfVar.n;
                                if (ef9Var2 != null) {
                                    ef9Var2.q(new o07(min));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                    case -668151673:
                        if (str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING")) {
                            nfa nfaVar = rrfVar.d;
                            if (nfaVar != null) {
                                nfaVar.b(true);
                                return;
                            }
                            return;
                        }
                        break;
                    case -124479363:
                        if (str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                            nfa nfaVar2 = rrfVar.d;
                            if (nfaVar2 != null) {
                                nfaVar2.b(false);
                                return;
                            }
                            return;
                        }
                        break;
                    case 1362116196:
                        if (str.equals("com.google.android.gms.cast.framework.action.FORWARD")) {
                            long j2 = rrfVar.e.c;
                            ef9 ef9Var3 = rrfVar.n;
                            if (ef9Var3 != null) {
                                long min2 = Math.min(ef9Var3.g(), Math.max(0L, ef9Var3.a() + j2));
                                ef9 ef9Var4 = rrfVar.n;
                                if (ef9Var4 != null) {
                                    ef9Var4.q(new o07(min2));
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
        ef9 ef9Var;
        switch (this.g) {
            case 1:
                rrf.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent != null) {
                    if ((keyEvent.getKeyCode() == 127 || keyEvent.getKeyCode() == 126) && (ef9Var = ((rrf) this.h).n) != null) {
                        ef9Var.r();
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
                rrf.v.b("onPause", new Object[0]);
                ef9 ef9Var = ((rrf) this.h).n;
                if (ef9Var != null) {
                    ef9Var.r();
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
                rrf.v.b("onPlay", new Object[0]);
                ef9 ef9Var = ((rrf) this.h).n;
                if (ef9Var != null) {
                    ef9Var.r();
                    return;
                }
                return;
        }
    }
}
