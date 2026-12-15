package defpackage;

import android.content.Intent;
import android.view.KeyEvent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;
public final class cq7 extends k37 {
    public final byte g;
    public final Object h;

    public cq7(Object obj, byte b) {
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
                db7 db7Var = MediaController.y().v0;
                if (db7Var != null) {
                    MediaController.y().f0(db7Var, ((float) (j / 1000)) / ((float) db7Var.M0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    return;
                }
                return;
            default:
                ewf.v.b("onSeekTo %d", Long.valueOf(j));
                xi9 xi9Var = ((ewf) obj).n;
                if (xi9Var != null) {
                    xi9Var.q(new y27(j));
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
                joa.D(i2);
                MusicPlayerService.g();
                db7 db7Var = MediaController.y().v0;
                if (db7Var != null) {
                    musicPlayerService.a(db7Var, false);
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
                    if (joa.J0) {
                        MediaController.y().j0(0);
                    }
                } else if (!joa.J0) {
                    MediaController.y().j0(2);
                }
                y37 y37Var = MusicPlayerService.w;
                if (y37Var != null) {
                    y37Var.r0(joa.J0 ? 1 : 0);
                }
                db7 db7Var = MediaController.y().v0;
                if (db7Var != null) {
                    musicPlayerService.a(db7Var, false);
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
                db7 db7Var = MediaController.y().v0;
                if (db7Var != null && db7Var.K3()) {
                    MediaController.y().S(false);
                    return;
                }
                return;
            default:
                ewf.v.b("onSkipToNext", new Object[0]);
                xi9 xi9Var = ((ewf) this.h).n;
                if (xi9Var != null) {
                    n7f.e("Must be called from the main thread.");
                    if (!xi9Var.w()) {
                        xi9.t();
                        return;
                    } else {
                        xi9.x(new uld(xi9Var, (byte) 2));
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
                db7 db7Var = MediaController.y().v0;
                if (db7Var != null && db7Var.K3()) {
                    MediaController.y().T();
                    return;
                }
                return;
            default:
                ewf.v.b("onSkipToPrevious", new Object[0]);
                xi9 xi9Var = ((ewf) this.h).n;
                if (xi9Var != null) {
                    n7f.e("Must be called from the main thread.");
                    if (!xi9Var.w()) {
                        xi9.t();
                        return;
                    } else {
                        xi9.x(new uld(xi9Var, (byte) 1));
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
                    joa.D((joa.O0 + 1) % 3);
                    MusicPlayerService.g();
                    p30 p30Var = p30.O2;
                    if (p30Var != null) {
                        p30Var.S0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (joa.J0) {
                        MediaController.y().j0(0);
                    } else {
                        MediaController.y().j0(2);
                    }
                    y37 y37Var = MusicPlayerService.w;
                    if (y37Var != null) {
                        y37Var.r0(joa.J0 ? 1 : 0);
                    }
                    p30 p30Var2 = p30.O2;
                    if (p30Var2 != null) {
                        p30Var2.S0();
                    }
                }
                db7 db7Var = MediaController.y().v0;
                if (db7Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(db7Var, false);
                    return;
                }
                return;
            default:
                ewf ewfVar = (ewf) obj;
                ewf.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals("com.google.android.gms.cast.framework.action.REWIND")) {
                            long j = -ewfVar.e.c;
                            xi9 xi9Var = ewfVar.n;
                            if (xi9Var != null) {
                                long min = Math.min(xi9Var.g(), Math.max(0L, xi9Var.a() + j));
                                xi9 xi9Var2 = ewfVar.n;
                                if (xi9Var2 != null) {
                                    xi9Var2.q(new y27(min));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                    case -668151673:
                        if (str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING")) {
                            jja jjaVar = ewfVar.d;
                            if (jjaVar != null) {
                                jjaVar.b(true);
                                return;
                            }
                            return;
                        }
                        break;
                    case -124479363:
                        if (str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                            jja jjaVar2 = ewfVar.d;
                            if (jjaVar2 != null) {
                                jjaVar2.b(false);
                                return;
                            }
                            return;
                        }
                        break;
                    case 1362116196:
                        if (str.equals("com.google.android.gms.cast.framework.action.FORWARD")) {
                            long j2 = ewfVar.e.c;
                            xi9 xi9Var3 = ewfVar.n;
                            if (xi9Var3 != null) {
                                long min2 = Math.min(xi9Var3.g(), Math.max(0L, xi9Var3.a() + j2));
                                xi9 xi9Var4 = ewfVar.n;
                                if (xi9Var4 != null) {
                                    xi9Var4.q(new y27(min2));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(ewfVar.g);
                ewfVar.a.sendBroadcast(intent);
                return;
        }
    }

    @Override
    public final boolean i(Intent intent) {
        xi9 xi9Var;
        switch (this.g) {
            case 1:
                ewf.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent != null) {
                    if ((keyEvent.getKeyCode() == 127 || keyEvent.getKeyCode() == 126) && (xi9Var = ((ewf) this.h).n) != null) {
                        xi9Var.r();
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
                ewf.v.b("onPause", new Object[0]);
                xi9 xi9Var = ((ewf) this.h).n;
                if (xi9Var != null) {
                    xi9Var.r();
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
                ewf.v.b("onPlay", new Object[0]);
                xi9 xi9Var = ((ewf) this.h).n;
                if (xi9Var != null) {
                    xi9Var.r();
                    return;
                }
                return;
        }
    }
}
