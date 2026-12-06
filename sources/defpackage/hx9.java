package defpackage;

import j$.util.Objects;
import org.telegram.messenger.a;
public final class hx9 implements Runnable {
    public final byte a;
    public final nx9 b;

    public hx9(nx9 nx9Var, byte b) {
        this.a = b;
        this.b = nx9Var;
    }

    @Override
    public final void run() {
        mx9 mx9Var;
        byte b = this.a;
        nx9 nx9Var = this.b;
        switch (b) {
            case 0:
                nx9Var.Q = null;
                nx9Var.J();
                return;
            default:
                boolean z = nx9Var.w;
                if (!z) {
                    uy9 uy9Var = nx9Var.O;
                    if (uy9Var != null) {
                        if (nx9Var.P) {
                            nx9Var.P = false;
                            b11 b11Var = uy9Var.e;
                            Objects.requireNonNull(b11Var);
                            uy9Var.b.post(new k01(b11Var, (byte) 7));
                            return;
                        }
                        return;
                    }
                    nx9Var.P = false;
                    if (!z && uy9Var == null) {
                        if (!nx9Var.G) {
                            nx9Var.G = true;
                            ul.e3(new le6(nx9Var, (byte) 3));
                        }
                        uy9 uy9Var2 = new uy9(nx9Var.e, nx9Var.f, nx9Var.k(), new kx9(nx9Var));
                        nx9Var.O = uy9Var2;
                        ty9 ty9Var = nx9Var.U;
                        if (ty9Var != null) {
                            mx9Var = new mx9(nx9Var, ty9Var);
                        } else {
                            mx9Var = null;
                        }
                        nx9Var.V = mx9Var;
                        uy9Var2.l(mx9Var, null);
                        uy9 uy9Var3 = nx9Var.O;
                        float f = nx9Var.H;
                        uy9Var3.getClass();
                        uy9Var3.b.post(new au(uy9Var3, f, (byte) 5));
                        nx9Var.O.k(a.o());
                        uy9 uy9Var4 = nx9Var.O;
                        uy9Var4.getClass();
                        uy9Var4.b.post(new jx9(uy9Var4, (byte) 3));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
