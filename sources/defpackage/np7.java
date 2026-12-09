package defpackage;

import android.content.Intent;
import android.view.KeyEvent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;
public final class np7 extends v27 {
    public final byte g;
    public final Object h;

    public np7(Object obj, byte b) {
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
                pa7 pa7Var = MediaController.z().v0;
                if (pa7Var != null) {
                    MediaController.z().k0(pa7Var, ((float) (j / 1000)) / ((float) pa7Var.M0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    return;
                }
                return;
            default:
                fuf.v.b("onSeekTo %d", Long.valueOf(j));
                yh9 yh9Var = ((fuf) obj).n;
                if (yh9Var != null) {
                    yh9Var.q(new k27(j));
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
                bna.D(i2);
                MusicPlayerService.g();
                pa7 pa7Var = MediaController.z().v0;
                if (pa7Var != null) {
                    musicPlayerService.a(pa7Var, false);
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
                    if (bna.I0) {
                        MediaController.z().n0(0);
                    }
                } else if (!bna.I0) {
                    MediaController.z().n0(2);
                }
                j37 j37Var = MusicPlayerService.w;
                if (j37Var != null) {
                    j37Var.w0(bna.I0 ? 1 : 0);
                }
                pa7 pa7Var = MediaController.z().v0;
                if (pa7Var != null) {
                    musicPlayerService.a(pa7Var, false);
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
                pa7 pa7Var = MediaController.z().v0;
                if (pa7Var != null && pa7Var.J3()) {
                    MediaController.z().X(false);
                    return;
                }
                return;
            default:
                fuf.v.b("onSkipToNext", new Object[0]);
                yh9 yh9Var = ((fuf) this.h).n;
                if (yh9Var != null) {
                    o5f.e("Must be called from the main thread.");
                    if (!yh9Var.w()) {
                        yh9.t();
                        return;
                    } else {
                        yh9.x(new vjd(yh9Var, (byte) 2));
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
                pa7 pa7Var = MediaController.z().v0;
                if (pa7Var != null && pa7Var.J3()) {
                    MediaController.z().Y();
                    return;
                }
                return;
            default:
                fuf.v.b("onSkipToPrevious", new Object[0]);
                yh9 yh9Var = ((fuf) this.h).n;
                if (yh9Var != null) {
                    o5f.e("Must be called from the main thread.");
                    if (!yh9Var.w()) {
                        yh9.t();
                        return;
                    } else {
                        yh9.x(new vjd(yh9Var, (byte) 1));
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
                    bna.D((bna.N0 + 1) % 3);
                    MusicPlayerService.g();
                    q30 q30Var = q30.O2;
                    if (q30Var != null) {
                        q30Var.S0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (bna.I0) {
                        MediaController.z().n0(0);
                    } else {
                        MediaController.z().n0(2);
                    }
                    j37 j37Var = MusicPlayerService.w;
                    if (j37Var != null) {
                        j37Var.w0(bna.I0 ? 1 : 0);
                    }
                    q30 q30Var2 = q30.O2;
                    if (q30Var2 != null) {
                        q30Var2.S0();
                    }
                }
                pa7 pa7Var = MediaController.z().v0;
                if (pa7Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(pa7Var, false);
                    return;
                }
                return;
            default:
                fuf fufVar = (fuf) obj;
                fuf.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals("com.google.android.gms.cast.framework.action.REWIND")) {
                            long j = -fufVar.e.c;
                            yh9 yh9Var = fufVar.n;
                            if (yh9Var != null) {
                                long min = Math.min(yh9Var.g(), Math.max(0L, yh9Var.a() + j));
                                yh9 yh9Var2 = fufVar.n;
                                if (yh9Var2 != null) {
                                    yh9Var2.q(new k27(min));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                    case -668151673:
                        if (str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING")) {
                            bia biaVar = fufVar.d;
                            if (biaVar != null) {
                                biaVar.b(true);
                                return;
                            }
                            return;
                        }
                        break;
                    case -124479363:
                        if (str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                            bia biaVar2 = fufVar.d;
                            if (biaVar2 != null) {
                                biaVar2.b(false);
                                return;
                            }
                            return;
                        }
                        break;
                    case 1362116196:
                        if (str.equals("com.google.android.gms.cast.framework.action.FORWARD")) {
                            long j2 = fufVar.e.c;
                            yh9 yh9Var3 = fufVar.n;
                            if (yh9Var3 != null) {
                                long min2 = Math.min(yh9Var3.g(), Math.max(0L, yh9Var3.a() + j2));
                                yh9 yh9Var4 = fufVar.n;
                                if (yh9Var4 != null) {
                                    yh9Var4.q(new k27(min2));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(fufVar.g);
                fufVar.a.sendBroadcast(intent);
                return;
        }
    }

    @Override
    public final boolean i(Intent intent) {
        yh9 yh9Var;
        switch (this.g) {
            case 1:
                fuf.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent != null) {
                    if ((keyEvent.getKeyCode() == 127 || keyEvent.getKeyCode() == 126) && (yh9Var = ((fuf) this.h).n) != null) {
                        yh9Var.r();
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
                fuf.v.b("onPause", new Object[0]);
                yh9 yh9Var = ((fuf) this.h).n;
                if (yh9Var != null) {
                    yh9Var.r();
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
                fuf.v.b("onPlay", new Object[0]);
                yh9 yh9Var = ((fuf) this.h).n;
                if (yh9Var != null) {
                    yh9Var.r();
                    return;
                }
                return;
        }
    }
}
