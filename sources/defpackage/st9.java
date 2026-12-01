package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.r;
public final class st9 implements Runnable {
    public final byte a = 1;
    public final du9 b;
    public final zt9 c;
    public final long d;
    public final File e;
    public final boolean f;

    public st9(du9 du9Var, zt9 zt9Var, long j, File file, boolean z) {
        this.b = du9Var;
        this.c = zt9Var;
        this.d = j;
        this.e = file;
        this.f = z;
    }

    private final void a() {
        du9 du9Var = this.b;
        zt9 zt9Var = this.c;
        File file = this.e;
        long j = this.d;
        boolean z = this.f;
        synchronized (du9Var.g) {
            if (!du9Var.I && !zt9Var.d && !zt9Var.e) {
                zt9Var.e = true;
                ((mpb) du9Var.e).b(zt9Var.a, file.length(), file);
                du9Var.i.post(new st9(du9Var, zt9Var, j, file, z));
            }
        }
    }

    @Override
    public final void run() {
        lpb lpbVar;
        lpb lpbVar2;
        switch (this.a) {
            case 0:
                a();
                return;
            default:
                du9 du9Var = this.b;
                zt9 zt9Var = this.c;
                long j = this.d;
                File file = this.e;
                boolean z = this.f;
                int i = du9Var.b0;
                if (i != 10 && i != 9) {
                    du9Var.x(8);
                    du9Var.m.b("output completed: generation=" + zt9Var.a + ", durationMs=" + j + ", size=" + file.length() + ", hasAudio=" + z);
                    du9Var.m("completed");
                    th4 th4Var = du9Var.d;
                    long j2 = zt9Var.a;
                    r rVar = (r) th4Var.b;
                    wt5 wt5Var = rVar.W;
                    if (wt5Var != null) {
                        rVar.W = null;
                        rVar.m0 = true;
                        mpb mpbVar = rVar.U;
                        if (mpbVar == null) {
                            lpbVar2 = null;
                        } else {
                            synchronized (mpbVar) {
                                kpb kpbVar = (kpb) mpbVar.c.get(Long.valueOf(j2));
                                if (kpbVar != null && !kpbVar.e) {
                                    lpbVar = new lpb(Math.max(kpbVar.c, file.length()), kpbVar.f, kpbVar.g, kpbVar.h, kpbVar.i);
                                } else {
                                    lpbVar = new lpb(file.length(), null, null, null, null);
                                }
                            }
                            lpbVar2 = lpbVar;
                        }
                        vjc i2 = rVar.i(file, j, lpbVar2);
                        i2.t = !z;
                        rr6 rr6Var = new rr6(0, file.getAbsolutePath(), 0, true, 0, 0);
                        rr6Var.x = wt5Var.c;
                        rr6Var.y = wt5Var.d;
                        rVar.f.H(rr6Var, i2, wt5Var.a, wt5Var.b, false, wt5Var.e);
                        mpb mpbVar2 = rVar.U;
                        if (mpbVar2 != null) {
                            mpbVar2.d(false);
                        }
                        rVar.U = null;
                        MediaController.z().b0(false);
                        if (rVar.b0) {
                            rVar.b0 = false;
                            rVar.Q = null;
                        }
                    }
                    if (du9Var.H) {
                        du9Var.s();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public st9(du9 du9Var, zt9 zt9Var, File file, long j, boolean z) {
        this.b = du9Var;
        this.c = zt9Var;
        this.e = file;
        this.d = j;
        this.f = z;
    }
}
