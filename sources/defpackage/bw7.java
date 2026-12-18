package defpackage;

import android.content.Intent;
import android.view.KeyEvent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;
public final class bw7 extends b97 {
    public final byte g;
    public final Object h;

    public bw7(Object obj, byte b) {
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
                ug7 ug7Var = MediaController.x().y0;
                if (ug7Var != null) {
                    MediaController.x().f0(ug7Var, ((float) (j / 1000)) / ((float) ug7Var.M0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    return;
                }
                return;
            default:
                k6g.v.b("onSeekTo %d", Long.valueOf(j));
                tp9 tp9Var = ((k6g) obj).n;
                if (tp9Var != null) {
                    tp9Var.q(new q87(j));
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
                hwa.D(i2);
                MusicPlayerService.g();
                ug7 ug7Var = MediaController.x().y0;
                if (ug7Var != null) {
                    musicPlayerService.a(ug7Var, false);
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
                    if (hwa.J0) {
                        MediaController.x().j0(0);
                    }
                } else if (!hwa.J0) {
                    MediaController.x().j0(2);
                }
                p97 p97Var = MusicPlayerService.w;
                if (p97Var != null) {
                    p97Var.z0(hwa.J0 ? 1 : 0);
                }
                ug7 ug7Var = MediaController.x().y0;
                if (ug7Var != null) {
                    musicPlayerService.a(ug7Var, false);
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
                ug7 ug7Var = MediaController.x().y0;
                if (ug7Var != null && ug7Var.N3()) {
                    MediaController.x().S(false);
                    return;
                }
                return;
            default:
                k6g.v.b("onSkipToNext", new Object[0]);
                tp9 tp9Var = ((k6g) this.h).n;
                if (tp9Var != null) {
                    mif.e("Must be called from the main thread.");
                    if (!tp9Var.w()) {
                        tp9.t();
                        return;
                    } else {
                        tp9.x(new hwd(tp9Var, (byte) 2));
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
                ug7 ug7Var = MediaController.x().y0;
                if (ug7Var != null && ug7Var.N3()) {
                    MediaController.x().T();
                    return;
                }
                return;
            default:
                k6g.v.b("onSkipToPrevious", new Object[0]);
                tp9 tp9Var = ((k6g) this.h).n;
                if (tp9Var != null) {
                    mif.e("Must be called from the main thread.");
                    if (!tp9Var.w()) {
                        tp9.t();
                        return;
                    } else {
                        tp9.x(new hwd(tp9Var, (byte) 1));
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
                    hwa.D((hwa.O0 + 1) % 3);
                    MusicPlayerService.g();
                    z30 z30Var = z30.R2;
                    if (z30Var != null) {
                        z30Var.S0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (hwa.J0) {
                        MediaController.x().j0(0);
                    } else {
                        MediaController.x().j0(2);
                    }
                    p97 p97Var = MusicPlayerService.w;
                    if (p97Var != null) {
                        p97Var.z0(hwa.J0 ? 1 : 0);
                    }
                    z30 z30Var2 = z30.R2;
                    if (z30Var2 != null) {
                        z30Var2.S0();
                    }
                }
                ug7 ug7Var = MediaController.x().y0;
                if (ug7Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(ug7Var, false);
                    return;
                }
                return;
            default:
                k6g k6gVar = (k6g) obj;
                k6g.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals("com.google.android.gms.cast.framework.action.REWIND")) {
                            long j = -k6gVar.e.c;
                            tp9 tp9Var = k6gVar.n;
                            if (tp9Var != null) {
                                long min = Math.min(tp9Var.g(), Math.max(0L, tp9Var.a() + j));
                                tp9 tp9Var2 = k6gVar.n;
                                if (tp9Var2 != null) {
                                    tp9Var2.q(new q87(min));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                    case -668151673:
                        if (str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING")) {
                            gra graVar = k6gVar.d;
                            if (graVar != null) {
                                graVar.b(true);
                                return;
                            }
                            return;
                        }
                        break;
                    case -124479363:
                        if (str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                            gra graVar2 = k6gVar.d;
                            if (graVar2 != null) {
                                graVar2.b(false);
                                return;
                            }
                            return;
                        }
                        break;
                    case 1362116196:
                        if (str.equals("com.google.android.gms.cast.framework.action.FORWARD")) {
                            long j2 = k6gVar.e.c;
                            tp9 tp9Var3 = k6gVar.n;
                            if (tp9Var3 != null) {
                                long min2 = Math.min(tp9Var3.g(), Math.max(0L, tp9Var3.a() + j2));
                                tp9 tp9Var4 = k6gVar.n;
                                if (tp9Var4 != null) {
                                    tp9Var4.q(new q87(min2));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(k6gVar.g);
                k6gVar.a.sendBroadcast(intent);
                return;
        }
    }

    @Override
    public final boolean i(Intent intent) {
        tp9 tp9Var;
        switch (this.g) {
            case 1:
                k6g.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent != null) {
                    if ((keyEvent.getKeyCode() == 127 || keyEvent.getKeyCode() == 126) && (tp9Var = ((k6g) this.h).n) != null) {
                        tp9Var.r();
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
                k6g.v.b("onPause", new Object[0]);
                tp9 tp9Var = ((k6g) this.h).n;
                if (tp9Var != null) {
                    tp9Var.r();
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
                k6g.v.b("onPlay", new Object[0]);
                tp9 tp9Var = ((k6g) this.h).n;
                if (tp9Var != null) {
                    tp9Var.r();
                    return;
                }
                return;
        }
    }
}
