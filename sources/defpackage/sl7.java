package defpackage;

import android.content.Intent;
import android.view.KeyEvent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;
public final class sl7 extends az6 {
    public final byte g;
    public final Object h;

    public sl7(Object obj, byte b) {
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
                s67 s67Var = MediaController.z().v0;
                if (s67Var != null) {
                    MediaController.z().k0(s67Var, ((float) (j / 1000)) / ((float) s67Var.L0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    return;
                }
                return;
            default:
                jof.v.b("onSeekTo %d", Long.valueOf(j));
                nc9 nc9Var = ((jof) obj).n;
                if (nc9Var != null) {
                    nc9Var.q(new py6(j));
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
                rha.D(i2);
                MusicPlayerService.g();
                s67 s67Var = MediaController.z().v0;
                if (s67Var != null) {
                    musicPlayerService.a(s67Var, false);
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
                    if (rha.J0) {
                        MediaController.z().n0(0);
                    }
                } else if (!rha.J0) {
                    MediaController.z().n0(2);
                }
                oz6 oz6Var = MusicPlayerService.w;
                if (oz6Var != null) {
                    oz6Var.s0(rha.J0 ? 1 : 0);
                }
                s67 s67Var = MediaController.z().v0;
                if (s67Var != null) {
                    musicPlayerService.a(s67Var, false);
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
                s67 s67Var = MediaController.z().v0;
                if (s67Var != null && s67Var.I3()) {
                    MediaController.z().X(false);
                    return;
                }
                return;
            default:
                jof.v.b("onSkipToNext", new Object[0]);
                nc9 nc9Var = ((jof) this.h).n;
                if (nc9Var != null) {
                    hze.e("Must be called from the main thread.");
                    if (!nc9Var.w()) {
                        nc9.t();
                        return;
                    } else {
                        nc9.x(new zdd(nc9Var, (byte) 2));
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
                s67 s67Var = MediaController.z().v0;
                if (s67Var != null && s67Var.I3()) {
                    MediaController.z().Y();
                    return;
                }
                return;
            default:
                jof.v.b("onSkipToPrevious", new Object[0]);
                nc9 nc9Var = ((jof) this.h).n;
                if (nc9Var != null) {
                    hze.e("Must be called from the main thread.");
                    if (!nc9Var.w()) {
                        nc9.t();
                        return;
                    } else {
                        nc9.x(new zdd(nc9Var, (byte) 1));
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
                    rha.D((rha.O0 + 1) % 3);
                    MusicPlayerService.g();
                    i30 i30Var = i30.S2;
                    if (i30Var != null) {
                        i30Var.Y0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (rha.J0) {
                        MediaController.z().n0(0);
                    } else {
                        MediaController.z().n0(2);
                    }
                    oz6 oz6Var = MusicPlayerService.w;
                    if (oz6Var != null) {
                        oz6Var.s0(rha.J0 ? 1 : 0);
                    }
                    i30 i30Var2 = i30.S2;
                    if (i30Var2 != null) {
                        i30Var2.Y0();
                    }
                }
                s67 s67Var = MediaController.z().v0;
                if (s67Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(s67Var, false);
                    return;
                }
                return;
            default:
                jof jofVar = (jof) obj;
                jof.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals("com.google.android.gms.cast.framework.action.REWIND")) {
                            long j = -jofVar.e.c;
                            nc9 nc9Var = jofVar.n;
                            if (nc9Var != null) {
                                long min = Math.min(nc9Var.g(), Math.max(0L, nc9Var.a() + j));
                                nc9 nc9Var2 = jofVar.n;
                                if (nc9Var2 != null) {
                                    nc9Var2.q(new py6(min));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                    case -668151673:
                        if (str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING")) {
                            uca ucaVar = jofVar.d;
                            if (ucaVar != null) {
                                ucaVar.b(true);
                                return;
                            }
                            return;
                        }
                        break;
                    case -124479363:
                        if (str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                            uca ucaVar2 = jofVar.d;
                            if (ucaVar2 != null) {
                                ucaVar2.b(false);
                                return;
                            }
                            return;
                        }
                        break;
                    case 1362116196:
                        if (str.equals("com.google.android.gms.cast.framework.action.FORWARD")) {
                            long j2 = jofVar.e.c;
                            nc9 nc9Var3 = jofVar.n;
                            if (nc9Var3 != null) {
                                long min2 = Math.min(nc9Var3.g(), Math.max(0L, nc9Var3.a() + j2));
                                nc9 nc9Var4 = jofVar.n;
                                if (nc9Var4 != null) {
                                    nc9Var4.q(new py6(min2));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(jofVar.g);
                jofVar.a.sendBroadcast(intent);
                return;
        }
    }

    @Override
    public final boolean i(Intent intent) {
        nc9 nc9Var;
        switch (this.g) {
            case 1:
                jof.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent != null) {
                    if ((keyEvent.getKeyCode() == 127 || keyEvent.getKeyCode() == 126) && (nc9Var = ((jof) this.h).n) != null) {
                        nc9Var.r();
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
                jof.v.b("onPause", new Object[0]);
                nc9 nc9Var = ((jof) this.h).n;
                if (nc9Var != null) {
                    nc9Var.r();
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
                jof.v.b("onPlay", new Object[0]);
                nc9 nc9Var = ((jof) this.h).n;
                if (nc9Var != null) {
                    nc9Var.r();
                    return;
                }
                return;
        }
    }
}
