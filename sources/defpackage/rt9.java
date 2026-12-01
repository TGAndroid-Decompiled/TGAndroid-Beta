package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.r;
public final class rt9 implements Runnable {
    public final byte a = 1;
    public final cu9 b;
    public final yt9 c;
    public final long d;
    public final File e;
    public final boolean f;

    public rt9(cu9 cu9Var, yt9 yt9Var, long j, File file, boolean z) {
        this.b = cu9Var;
        this.c = yt9Var;
        this.d = j;
        this.e = file;
        this.f = z;
    }

    private final void a() {
        cu9 cu9Var = this.b;
        yt9 yt9Var = this.c;
        File file = this.e;
        long j = this.d;
        boolean z = this.f;
        synchronized (cu9Var.g) {
            if (!cu9Var.I && !yt9Var.d && !yt9Var.e) {
                yt9Var.e = true;
                ((kpb) cu9Var.e).b(yt9Var.a, file.length(), file);
                cu9Var.i.post(new rt9(cu9Var, yt9Var, j, file, z));
            }
        }
    }

    @Override
    public final void run() {
        jpb jpbVar;
        jpb jpbVar2;
        switch (this.a) {
            case 0:
                a();
                return;
            default:
                cu9 cu9Var = this.b;
                yt9 yt9Var = this.c;
                long j = this.d;
                File file = this.e;
                boolean z = this.f;
                int i = cu9Var.b0;
                if (i != 10 && i != 9) {
                    cu9Var.x(8);
                    cu9Var.m.b("output completed: generation=" + yt9Var.a + ", durationMs=" + j + ", size=" + file.length() + ", hasAudio=" + z);
                    cu9Var.m("completed");
                    uh4 uh4Var = cu9Var.d;
                    long j2 = yt9Var.a;
                    r rVar = (r) uh4Var.b;
                    xt5 xt5Var = rVar.W;
                    if (xt5Var != null) {
                        rVar.W = null;
                        rVar.m0 = true;
                        kpb kpbVar = rVar.U;
                        if (kpbVar == null) {
                            jpbVar2 = null;
                        } else {
                            synchronized (kpbVar) {
                                ipb ipbVar = (ipb) kpbVar.c.get(Long.valueOf(j2));
                                if (ipbVar != null && !ipbVar.e) {
                                    jpbVar = new jpb(Math.max(ipbVar.c, file.length()), ipbVar.f, ipbVar.g, ipbVar.h, ipbVar.i);
                                } else {
                                    jpbVar = new jpb(file.length(), null, null, null, null);
                                }
                            }
                            jpbVar2 = jpbVar;
                        }
                        sjc i2 = rVar.i(file, j, jpbVar2);
                        i2.t = !z;
                        sr6 sr6Var = new sr6(0, file.getAbsolutePath(), 0, true, 0, 0);
                        sr6Var.x = xt5Var.c;
                        sr6Var.y = xt5Var.d;
                        rVar.f.G(sr6Var, i2, xt5Var.a, xt5Var.b, false, xt5Var.e);
                        kpb kpbVar2 = rVar.U;
                        if (kpbVar2 != null) {
                            kpbVar2.d(false);
                        }
                        rVar.U = null;
                        MediaController.z().b0(false);
                        if (rVar.b0) {
                            rVar.b0 = false;
                            rVar.Q = null;
                        }
                    }
                    if (cu9Var.H) {
                        cu9Var.s();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public rt9(cu9 cu9Var, yt9 yt9Var, File file, long j, boolean z) {
        this.b = cu9Var;
        this.c = yt9Var;
        this.e = file;
        this.d = j;
        this.f = z;
    }
}
