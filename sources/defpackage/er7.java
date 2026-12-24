package defpackage;

import android.content.Intent;
import android.view.KeyEvent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;
public final class er7 extends n47 {
    public final byte g;
    public final Object h;

    public er7(Object obj, byte b) {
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
                fc7 fc7Var = MediaController.y().v0;
                if (fc7Var != null) {
                    MediaController.y().f0(fc7Var, ((float) (j / 1000)) / ((float) fc7Var.P0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    return;
                }
                return;
            default:
                mzf.v.b("onSeekTo %d", Long.valueOf(j));
                sk9 sk9Var = ((mzf) obj).n;
                if (sk9Var != null) {
                    sk9Var.q(new b47(j));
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
                hqa.F(i2);
                MusicPlayerService.g();
                fc7 fc7Var = MediaController.y().v0;
                if (fc7Var != null) {
                    musicPlayerService.a(fc7Var, false);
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
                    if (hqa.K0) {
                        MediaController.y().j0(0);
                    }
                } else if (!hqa.K0) {
                    MediaController.y().j0(2);
                }
                b57 b57Var = MusicPlayerService.w;
                if (b57Var != null) {
                    b57Var.w0(hqa.K0 ? 1 : 0);
                }
                fc7 fc7Var = MediaController.y().v0;
                if (fc7Var != null) {
                    musicPlayerService.a(fc7Var, false);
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
                fc7 fc7Var = MediaController.y().v0;
                if (fc7Var != null && fc7Var.S3()) {
                    MediaController.y().S(false);
                    return;
                }
                return;
            default:
                mzf.v.b("onSkipToNext", new Object[0]);
                sk9 sk9Var = ((mzf) this.h).n;
                if (sk9Var != null) {
                    saf.e("Must be called from the main thread.");
                    if (!sk9Var.w()) {
                        sk9.t();
                        return;
                    } else {
                        sk9.x(new cpd(sk9Var, (byte) 2));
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
                fc7 fc7Var = MediaController.y().v0;
                if (fc7Var != null && fc7Var.S3()) {
                    MediaController.y().T();
                    return;
                }
                return;
            default:
                mzf.v.b("onSkipToPrevious", new Object[0]);
                sk9 sk9Var = ((mzf) this.h).n;
                if (sk9Var != null) {
                    saf.e("Must be called from the main thread.");
                    if (!sk9Var.w()) {
                        sk9.t();
                        return;
                    } else {
                        sk9.x(new cpd(sk9Var, (byte) 1));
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
                    hqa.F((hqa.P0 + 1) % 3);
                    MusicPlayerService.g();
                    p30 p30Var = p30.O2;
                    if (p30Var != null) {
                        p30Var.T0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (hqa.K0) {
                        MediaController.y().j0(0);
                    } else {
                        MediaController.y().j0(2);
                    }
                    b57 b57Var = MusicPlayerService.w;
                    if (b57Var != null) {
                        b57Var.w0(hqa.K0 ? 1 : 0);
                    }
                    p30 p30Var2 = p30.O2;
                    if (p30Var2 != null) {
                        p30Var2.T0();
                    }
                }
                fc7 fc7Var = MediaController.y().v0;
                if (fc7Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(fc7Var, false);
                    return;
                }
                return;
            default:
                mzf mzfVar = (mzf) obj;
                mzf.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals("com.google.android.gms.cast.framework.action.REWIND")) {
                            long j = -mzfVar.e.c;
                            sk9 sk9Var = mzfVar.n;
                            if (sk9Var != null) {
                                long min = Math.min(sk9Var.g(), Math.max(0L, sk9Var.a() + j));
                                sk9 sk9Var2 = mzfVar.n;
                                if (sk9Var2 != null) {
                                    sk9Var2.q(new b47(min));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                    case -668151673:
                        if (str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING")) {
                            fla flaVar = mzfVar.d;
                            if (flaVar != null) {
                                flaVar.b(true);
                                return;
                            }
                            return;
                        }
                        break;
                    case -124479363:
                        if (str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                            fla flaVar2 = mzfVar.d;
                            if (flaVar2 != null) {
                                flaVar2.b(false);
                                return;
                            }
                            return;
                        }
                        break;
                    case 1362116196:
                        if (str.equals("com.google.android.gms.cast.framework.action.FORWARD")) {
                            long j2 = mzfVar.e.c;
                            sk9 sk9Var3 = mzfVar.n;
                            if (sk9Var3 != null) {
                                long min2 = Math.min(sk9Var3.g(), Math.max(0L, sk9Var3.a() + j2));
                                sk9 sk9Var4 = mzfVar.n;
                                if (sk9Var4 != null) {
                                    sk9Var4.q(new b47(min2));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(mzfVar.g);
                mzfVar.a.sendBroadcast(intent);
                return;
        }
    }

    @Override
    public final boolean i(Intent intent) {
        sk9 sk9Var;
        switch (this.g) {
            case 1:
                mzf.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent != null) {
                    if ((keyEvent.getKeyCode() == 127 || keyEvent.getKeyCode() == 126) && (sk9Var = ((mzf) this.h).n) != null) {
                        sk9Var.r();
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
                mzf.v.b("onPause", new Object[0]);
                sk9 sk9Var = ((mzf) this.h).n;
                if (sk9Var != null) {
                    sk9Var.r();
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
                mzf.v.b("onPlay", new Object[0]);
                sk9 sk9Var = ((mzf) this.h).n;
                if (sk9Var != null) {
                    sk9Var.r();
                    return;
                }
                return;
        }
    }
}
