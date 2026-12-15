package defpackage;

import j$.util.Objects;
import org.telegram.messenger.a;
public final class dz9 implements Runnable {
    public final byte a;
    public final iz9 b;

    public dz9(iz9 iz9Var, byte b) {
        this.a = b;
        this.b = iz9Var;
    }

    @Override
    public final void run() {
        hz9 hz9Var;
        byte b = this.a;
        iz9 iz9Var = this.b;
        switch (b) {
            case 0:
                iz9Var.Q = null;
                iz9Var.J();
                return;
            default:
                boolean z = iz9Var.w;
                if (!z) {
                    o0a o0aVar = iz9Var.O;
                    if (o0aVar != null) {
                        if (iz9Var.P) {
                            iz9Var.P = false;
                            g11 g11Var = o0aVar.e;
                            Objects.requireNonNull(g11Var);
                            o0aVar.b.post(new p01(g11Var, (byte) 7));
                            return;
                        }
                        return;
                    }
                    iz9Var.P = false;
                    if (!z && o0aVar == null) {
                        if (!iz9Var.G) {
                            iz9Var.G = true;
                            bm.f3(new ng6(iz9Var, (byte) 3));
                        }
                        o0a o0aVar2 = new o0a(iz9Var.e, iz9Var.f, iz9Var.k(), new gz9(iz9Var));
                        iz9Var.O = o0aVar2;
                        n0a n0aVar = iz9Var.U;
                        if (n0aVar != null) {
                            hz9Var = new hz9(iz9Var, n0aVar);
                        } else {
                            hz9Var = null;
                        }
                        iz9Var.V = hz9Var;
                        o0aVar2.l(hz9Var, null);
                        o0a o0aVar3 = iz9Var.O;
                        float f = iz9Var.H;
                        o0aVar3.getClass();
                        o0aVar3.b.post(new gu(o0aVar3, f, (byte) 5));
                        iz9Var.O.k(a.o());
                        o0a o0aVar4 = iz9Var.O;
                        o0aVar4.getClass();
                        o0aVar4.b.post(new fz9(o0aVar4, (byte) 3));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
