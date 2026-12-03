package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.r;
public final class hu9 implements Runnable {
    public final byte a = 1;
    public final su9 b;
    public final ou9 c;
    public final long d;
    public final File e;
    public final boolean f;

    public hu9(su9 su9Var, ou9 ou9Var, long j, File file, boolean z) {
        this.b = su9Var;
        this.c = ou9Var;
        this.d = j;
        this.e = file;
        this.f = z;
    }

    private final void a() {
        su9 su9Var = this.b;
        ou9 ou9Var = this.c;
        File file = this.e;
        long j = this.d;
        boolean z = this.f;
        synchronized (su9Var.g) {
            if (!su9Var.I && !ou9Var.d && !ou9Var.e) {
                ou9Var.e = true;
                ((eqb) su9Var.e).b(ou9Var.a, file.length(), file);
                su9Var.i.post(new hu9(su9Var, ou9Var, j, file, z));
            }
        }
    }

    @Override
    public final void run() {
        dqb dqbVar;
        dqb dqbVar2;
        switch (this.a) {
            case 0:
                a();
                return;
            default:
                su9 su9Var = this.b;
                ou9 ou9Var = this.c;
                long j = this.d;
                File file = this.e;
                boolean z = this.f;
                int i = su9Var.b0;
                if (i != 10 && i != 9) {
                    su9Var.x(8);
                    su9Var.m.b("output completed: generation=" + ou9Var.a + ", durationMs=" + j + ", size=" + file.length() + ", hasAudio=" + z);
                    su9Var.m("completed");
                    bo4 bo4Var = su9Var.d;
                    long j2 = ou9Var.a;
                    r rVar = (r) bo4Var.b;
                    qu5 qu5Var = rVar.W;
                    if (qu5Var != null) {
                        rVar.W = null;
                        rVar.m0 = true;
                        eqb eqbVar = rVar.U;
                        if (eqbVar == null) {
                            dqbVar2 = null;
                        } else {
                            synchronized (eqbVar) {
                                cqb cqbVar = (cqb) eqbVar.c.get(Long.valueOf(j2));
                                if (cqbVar != null && !cqbVar.e) {
                                    dqbVar = new dqb(Math.max(cqbVar.c, file.length()), cqbVar.f, cqbVar.g, cqbVar.h, cqbVar.i);
                                } else {
                                    dqbVar = new dqb(file.length(), null, null, null, null);
                                }
                            }
                            dqbVar2 = dqbVar;
                        }
                        okc i2 = rVar.i(file, j, dqbVar2);
                        i2.t = !z;
                        ks6 ks6Var = new ks6(0, file.getAbsolutePath(), 0, true, 0, 0);
                        ks6Var.x = qu5Var.c;
                        ks6Var.y = qu5Var.d;
                        rVar.f.I(ks6Var, i2, qu5Var.a, qu5Var.b, false, qu5Var.e);
                        eqb eqbVar2 = rVar.U;
                        if (eqbVar2 != null) {
                            eqbVar2.d(false);
                        }
                        rVar.U = null;
                        MediaController.y().a0(false);
                        if (rVar.b0) {
                            rVar.b0 = false;
                            rVar.Q = null;
                        }
                    }
                    if (su9Var.H) {
                        su9Var.s();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public hu9(su9 su9Var, ou9 ou9Var, File file, long j, boolean z) {
        this.b = su9Var;
        this.c = ou9Var;
        this.e = file;
        this.d = j;
        this.f = z;
    }
}
