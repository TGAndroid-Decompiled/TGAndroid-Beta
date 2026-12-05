package defpackage;

import android.content.Intent;
import android.view.KeyEvent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;
public final class ao7 extends l17 {
    public final byte g;
    public final Object h;

    public ao7(Object obj, byte b) {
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
                e97 e97Var = MediaController.z().v0;
                if (e97Var != null) {
                    MediaController.z().k0(e97Var, ((float) (j / 1000)) / ((float) e97Var.M0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    return;
                }
                return;
            default:
                gtf.v.b("onSeekTo %d", Long.valueOf(j));
                kg9 kg9Var = ((gtf) obj).n;
                if (kg9Var != null) {
                    kg9Var.q(new a17(j));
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
                tla.D(i2);
                MusicPlayerService.g();
                e97 e97Var = MediaController.z().v0;
                if (e97Var != null) {
                    musicPlayerService.a(e97Var, false);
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
                    if (tla.I0) {
                        MediaController.z().n0(0);
                    }
                } else if (!tla.I0) {
                    MediaController.z().n0(2);
                }
                z17 z17Var = MusicPlayerService.w;
                if (z17Var != null) {
                    z17Var.x0(tla.I0 ? 1 : 0);
                }
                e97 e97Var = MediaController.z().v0;
                if (e97Var != null) {
                    musicPlayerService.a(e97Var, false);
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
                e97 e97Var = MediaController.z().v0;
                if (e97Var != null && e97Var.J3()) {
                    MediaController.z().X(false);
                    return;
                }
                return;
            default:
                gtf.v.b("onSkipToNext", new Object[0]);
                kg9 kg9Var = ((gtf) this.h).n;
                if (kg9Var != null) {
                    n4f.e("Must be called from the main thread.");
                    if (!kg9Var.w()) {
                        kg9.t();
                        return;
                    } else {
                        kg9.x(new wid(kg9Var, (byte) 2));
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
                e97 e97Var = MediaController.z().v0;
                if (e97Var != null && e97Var.J3()) {
                    MediaController.z().Y();
                    return;
                }
                return;
            default:
                gtf.v.b("onSkipToPrevious", new Object[0]);
                kg9 kg9Var = ((gtf) this.h).n;
                if (kg9Var != null) {
                    n4f.e("Must be called from the main thread.");
                    if (!kg9Var.w()) {
                        kg9.t();
                        return;
                    } else {
                        kg9.x(new wid(kg9Var, (byte) 1));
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
                    tla.D((tla.N0 + 1) % 3);
                    MusicPlayerService.g();
                    g30 g30Var = g30.O2;
                    if (g30Var != null) {
                        g30Var.S0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (tla.I0) {
                        MediaController.z().n0(0);
                    } else {
                        MediaController.z().n0(2);
                    }
                    z17 z17Var = MusicPlayerService.w;
                    if (z17Var != null) {
                        z17Var.x0(tla.I0 ? 1 : 0);
                    }
                    g30 g30Var2 = g30.O2;
                    if (g30Var2 != null) {
                        g30Var2.S0();
                    }
                }
                e97 e97Var = MediaController.z().v0;
                if (e97Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(e97Var, false);
                    return;
                }
                return;
            default:
                gtf gtfVar = (gtf) obj;
                gtf.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals("com.google.android.gms.cast.framework.action.REWIND")) {
                            long j = -gtfVar.e.c;
                            kg9 kg9Var = gtfVar.n;
                            if (kg9Var != null) {
                                long min = Math.min(kg9Var.g(), Math.max(0L, kg9Var.a() + j));
                                kg9 kg9Var2 = gtfVar.n;
                                if (kg9Var2 != null) {
                                    kg9Var2.q(new a17(min));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                    case -668151673:
                        if (str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING")) {
                            vga vgaVar = gtfVar.d;
                            if (vgaVar != null) {
                                vgaVar.b(true);
                                return;
                            }
                            return;
                        }
                        break;
                    case -124479363:
                        if (str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                            vga vgaVar2 = gtfVar.d;
                            if (vgaVar2 != null) {
                                vgaVar2.b(false);
                                return;
                            }
                            return;
                        }
                        break;
                    case 1362116196:
                        if (str.equals("com.google.android.gms.cast.framework.action.FORWARD")) {
                            long j2 = gtfVar.e.c;
                            kg9 kg9Var3 = gtfVar.n;
                            if (kg9Var3 != null) {
                                long min2 = Math.min(kg9Var3.g(), Math.max(0L, kg9Var3.a() + j2));
                                kg9 kg9Var4 = gtfVar.n;
                                if (kg9Var4 != null) {
                                    kg9Var4.q(new a17(min2));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(gtfVar.g);
                gtfVar.a.sendBroadcast(intent);
                return;
        }
    }

    @Override
    public final boolean i(Intent intent) {
        kg9 kg9Var;
        switch (this.g) {
            case 1:
                gtf.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent != null) {
                    if ((keyEvent.getKeyCode() == 127 || keyEvent.getKeyCode() == 126) && (kg9Var = ((gtf) this.h).n) != null) {
                        kg9Var.r();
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
                gtf.v.b("onPause", new Object[0]);
                kg9 kg9Var = ((gtf) this.h).n;
                if (kg9Var != null) {
                    kg9Var.r();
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
                gtf.v.b("onPlay", new Object[0]);
                kg9 kg9Var = ((gtf) this.h).n;
                if (kg9Var != null) {
                    kg9Var.r();
                    return;
                }
                return;
        }
    }
}
