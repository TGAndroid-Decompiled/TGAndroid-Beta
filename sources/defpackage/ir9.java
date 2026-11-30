package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.r;
public final class ir9 implements Runnable {
    public final byte a = 1;
    public final tr9 b;
    public final pr9 c;
    public final long d;
    public final File e;
    public final boolean f;

    public ir9(tr9 tr9Var, pr9 pr9Var, long j, File file, boolean z) {
        this.b = tr9Var;
        this.c = pr9Var;
        this.d = j;
        this.e = file;
        this.f = z;
    }

    private final void a() {
        tr9 tr9Var = this.b;
        pr9 pr9Var = this.c;
        File file = this.e;
        long j = this.d;
        boolean z = this.f;
        synchronized (tr9Var.g) {
            if (!tr9Var.I && !pr9Var.d && !pr9Var.e) {
                pr9Var.e = true;
                ((wmb) tr9Var.e).b(pr9Var.a, file.length(), file);
                tr9Var.i.post(new ir9(tr9Var, pr9Var, j, file, z));
            }
        }
    }

    @Override
    public final void run() {
        vmb vmbVar;
        vmb vmbVar2;
        switch (this.a) {
            case 0:
                a();
                return;
            default:
                tr9 tr9Var = this.b;
                pr9 pr9Var = this.c;
                long j = this.d;
                File file = this.e;
                boolean z = this.f;
                int i = tr9Var.b0;
                if (i != 10 && i != 9) {
                    tr9Var.x(8);
                    tr9Var.m.b("output completed: generation=" + pr9Var.a + ", durationMs=" + j + ", size=" + file.length() + ", hasAudio=" + z);
                    tr9Var.m("completed");
                    hk4 hk4Var = tr9Var.d;
                    long j2 = pr9Var.a;
                    r rVar = (r) hk4Var.b;
                    wr5 wr5Var = rVar.W;
                    if (wr5Var != null) {
                        rVar.W = null;
                        rVar.m0 = true;
                        wmb wmbVar = rVar.U;
                        if (wmbVar == null) {
                            vmbVar2 = null;
                        } else {
                            synchronized (wmbVar) {
                                umb umbVar = (umb) wmbVar.c.get(Long.valueOf(j2));
                                if (umbVar != null && !umbVar.e) {
                                    vmbVar = new vmb(Math.max(umbVar.c, file.length()), umbVar.f, umbVar.g, umbVar.h, umbVar.i);
                                } else {
                                    vmbVar = new vmb(file.length(), null, null, null, null);
                                }
                            }
                            vmbVar2 = vmbVar;
                        }
                        fhc i2 = rVar.i(file, j, vmbVar2);
                        i2.t = !z;
                        rp6 rp6Var = new rp6(0, file.getAbsolutePath(), 0, true, 0, 0);
                        rp6Var.x = wr5Var.c;
                        rp6Var.y = wr5Var.d;
                        rVar.f.F(rp6Var, i2, wr5Var.a, wr5Var.b, false, wr5Var.e);
                        wmb wmbVar2 = rVar.U;
                        if (wmbVar2 != null) {
                            wmbVar2.d(false);
                        }
                        rVar.U = null;
                        MediaController.z().c0(false);
                        if (rVar.b0) {
                            rVar.b0 = false;
                            rVar.Q = null;
                        }
                    }
                    if (tr9Var.H) {
                        tr9Var.s();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public ir9(tr9 tr9Var, pr9 pr9Var, File file, long j, boolean z) {
        this.b = tr9Var;
        this.c = pr9Var;
        this.e = file;
        this.d = j;
        this.f = z;
    }
}
