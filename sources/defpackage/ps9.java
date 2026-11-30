package defpackage;

import j$.util.Objects;
import org.telegram.messenger.a;
public final class ps9 implements Runnable {
    public final byte a;
    public final us9 b;

    public ps9(us9 us9Var, byte b) {
        this.a = b;
        this.b = us9Var;
    }

    @Override
    public final void run() {
        ts9 ts9Var;
        byte b = this.a;
        us9 us9Var = this.b;
        switch (b) {
            case 0:
                us9Var.Q = null;
                us9Var.J();
                return;
            default:
                boolean z = us9Var.w;
                if (!z) {
                    au9 au9Var = us9Var.O;
                    if (au9Var != null) {
                        if (us9Var.P) {
                            us9Var.P = false;
                            yz0 yz0Var = au9Var.e;
                            Objects.requireNonNull(yz0Var);
                            au9Var.b.post(new hz0(yz0Var, (byte) 7));
                            return;
                        }
                        return;
                    }
                    us9Var.P = false;
                    if (!z && au9Var == null) {
                        if (!us9Var.G) {
                            us9Var.G = true;
                            gl.d3(new ya6(us9Var, (byte) 3));
                        }
                        au9 au9Var2 = new au9(us9Var.e, us9Var.f, us9Var.k(), new ss9(us9Var));
                        us9Var.O = au9Var2;
                        zt9 zt9Var = us9Var.U;
                        if (zt9Var != null) {
                            ts9Var = new ts9(us9Var, zt9Var);
                        } else {
                            ts9Var = null;
                        }
                        us9Var.V = ts9Var;
                        au9Var2.l(ts9Var, null);
                        au9 au9Var3 = us9Var.O;
                        float f = us9Var.H;
                        au9Var3.getClass();
                        au9Var3.b.post(new ht(au9Var3, f, (byte) 5));
                        us9Var.O.k(a.o());
                        au9 au9Var4 = us9Var.O;
                        au9Var4.getClass();
                        au9Var4.b.post(new rs9(au9Var4, (byte) 3));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
