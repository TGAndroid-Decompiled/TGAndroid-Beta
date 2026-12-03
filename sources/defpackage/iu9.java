package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.r;
public final class iu9 implements Runnable {
    public final byte a = 1;
    public final tu9 b;
    public final pu9 c;
    public final long d;
    public final File e;
    public final boolean f;

    public iu9(tu9 tu9Var, pu9 pu9Var, long j, File file, boolean z) {
        this.b = tu9Var;
        this.c = pu9Var;
        this.d = j;
        this.e = file;
        this.f = z;
    }

    private final void a() {
        tu9 tu9Var = this.b;
        pu9 pu9Var = this.c;
        File file = this.e;
        long j = this.d;
        boolean z = this.f;
        synchronized (tu9Var.g) {
            if (!tu9Var.I && !pu9Var.d && !pu9Var.e) {
                pu9Var.e = true;
                ((fqb) tu9Var.e).b(pu9Var.a, file.length(), file);
                tu9Var.i.post(new iu9(tu9Var, pu9Var, j, file, z));
            }
        }
    }

    @Override
    public final void run() {
        eqb eqbVar;
        eqb eqbVar2;
        switch (this.a) {
            case 0:
                a();
                return;
            default:
                tu9 tu9Var = this.b;
                pu9 pu9Var = this.c;
                long j = this.d;
                File file = this.e;
                boolean z = this.f;
                int i = tu9Var.b0;
                if (i != 10 && i != 9) {
                    tu9Var.x(8);
                    tu9Var.m.b("output completed: generation=" + pu9Var.a + ", durationMs=" + j + ", size=" + file.length() + ", hasAudio=" + z);
                    tu9Var.m("completed");
                    do4 do4Var = tu9Var.d;
                    long j2 = pu9Var.a;
                    r rVar = (r) do4Var.b;
                    su5 su5Var = rVar.W;
                    if (su5Var != null) {
                        rVar.W = null;
                        rVar.m0 = true;
                        fqb fqbVar = rVar.U;
                        if (fqbVar == null) {
                            eqbVar2 = null;
                        } else {
                            synchronized (fqbVar) {
                                dqb dqbVar = (dqb) fqbVar.c.get(Long.valueOf(j2));
                                if (dqbVar != null && !dqbVar.e) {
                                    eqbVar = new eqb(Math.max(dqbVar.c, file.length()), dqbVar.f, dqbVar.g, dqbVar.h, dqbVar.i);
                                } else {
                                    eqbVar = new eqb(file.length(), null, null, null, null);
                                }
                            }
                            eqbVar2 = eqbVar;
                        }
                        pkc i2 = rVar.i(file, j, eqbVar2);
                        i2.t = !z;
                        ms6 ms6Var = new ms6(0, file.getAbsolutePath(), 0, true, 0, 0);
                        ms6Var.x = su5Var.c;
                        ms6Var.y = su5Var.d;
                        rVar.f.I(ms6Var, i2, su5Var.a, su5Var.b, false, su5Var.e);
                        fqb fqbVar2 = rVar.U;
                        if (fqbVar2 != null) {
                            fqbVar2.d(false);
                        }
                        rVar.U = null;
                        MediaController.z().b0(false);
                        if (rVar.b0) {
                            rVar.b0 = false;
                            rVar.Q = null;
                        }
                    }
                    if (tu9Var.H) {
                        tu9Var.s();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public iu9(tu9 tu9Var, pu9 pu9Var, File file, long j, boolean z) {
        this.b = tu9Var;
        this.c = pu9Var;
        this.e = file;
        this.d = j;
        this.f = z;
    }
}
