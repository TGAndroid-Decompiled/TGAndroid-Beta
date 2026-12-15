package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.r;
public final class ux9 implements Runnable {
    public final byte a = 1;
    public final fy9 b;
    public final by9 c;
    public final long d;
    public final File e;
    public final boolean f;

    public ux9(fy9 fy9Var, by9 by9Var, long j, File file, boolean z) {
        this.b = fy9Var;
        this.c = by9Var;
        this.d = j;
        this.e = file;
        this.f = z;
    }

    private final void a() {
        fy9 fy9Var = this.b;
        by9 by9Var = this.c;
        File file = this.e;
        long j = this.d;
        boolean z = this.f;
        synchronized (fy9Var.g) {
            if (!fy9Var.I && !by9Var.d && !by9Var.e) {
                by9Var.e = true;
                ((lub) fy9Var.e).b(by9Var.a, file.length(), file);
                fy9Var.i.post(new ux9(fy9Var, by9Var, j, file, z));
            }
        }
    }

    @Override
    public final void run() {
        kub kubVar;
        kub kubVar2;
        switch (this.a) {
            case 0:
                a();
                return;
            default:
                fy9 fy9Var = this.b;
                by9 by9Var = this.c;
                long j = this.d;
                File file = this.e;
                boolean z = this.f;
                int i = fy9Var.b0;
                if (i != 10 && i != 9) {
                    fy9Var.x(8);
                    fy9Var.m.b("output completed: generation=" + by9Var.a + ", durationMs=" + j + ", size=" + file.length() + ", hasAudio=" + z);
                    fy9Var.m("completed");
                    wl4 wl4Var = fy9Var.d;
                    long j2 = by9Var.a;
                    r rVar = (r) wl4Var.b;
                    fx5 fx5Var = rVar.W;
                    if (fx5Var != null) {
                        rVar.W = null;
                        rVar.m0 = true;
                        lub lubVar = rVar.U;
                        if (lubVar == null) {
                            kubVar2 = null;
                        } else {
                            synchronized (lubVar) {
                                jub jubVar = (jub) lubVar.c.get(Long.valueOf(j2));
                                if (jubVar != null && !jubVar.e) {
                                    kubVar = new kub(Math.max(jubVar.c, file.length()), jubVar.f, jubVar.g, jubVar.h, jubVar.i);
                                } else {
                                    kubVar = new kub(file.length(), null, null, null, null);
                                }
                            }
                            kubVar2 = kubVar;
                        }
                        xoc i2 = rVar.i(file, j, kubVar2);
                        i2.t = !z;
                        tu6 tu6Var = new tu6(0, file.getAbsolutePath(), 0, true, 0, 0);
                        tu6Var.x = fx5Var.c;
                        tu6Var.y = fx5Var.d;
                        rVar.f.I(tu6Var, i2, fx5Var.a, fx5Var.b, false, fx5Var.e);
                        lub lubVar2 = rVar.U;
                        if (lubVar2 != null) {
                            lubVar2.d(false);
                        }
                        rVar.U = null;
                        MediaController.y().W(false);
                        if (rVar.b0) {
                            rVar.b0 = false;
                            rVar.Q = null;
                        }
                    }
                    if (fy9Var.H) {
                        fy9Var.s();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public ux9(fy9 fy9Var, by9 by9Var, File file, long j, boolean z) {
        this.b = fy9Var;
        this.c = by9Var;
        this.e = file;
        this.d = j;
        this.f = z;
    }
}
