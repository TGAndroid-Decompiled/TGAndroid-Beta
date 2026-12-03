package defpackage;

import j$.util.Objects;
import org.telegram.messenger.a;
public final class ov9 implements Runnable {
    public final byte a;
    public final tv9 b;

    public ov9(tv9 tv9Var, byte b) {
        this.a = b;
        this.b = tv9Var;
    }

    @Override
    public final void run() {
        sv9 sv9Var;
        byte b = this.a;
        tv9 tv9Var = this.b;
        switch (b) {
            case 0:
                tv9Var.Q = null;
                tv9Var.J();
                return;
            default:
                boolean z = tv9Var.w;
                if (!z) {
                    ax9 ax9Var = tv9Var.O;
                    if (ax9Var != null) {
                        if (tv9Var.P) {
                            tv9Var.P = false;
                            v01 v01Var = ax9Var.e;
                            Objects.requireNonNull(v01Var);
                            ax9Var.b.post(new e01(v01Var, (byte) 7));
                            return;
                        }
                        return;
                    }
                    tv9Var.P = false;
                    if (!z && ax9Var == null) {
                        if (!tv9Var.G) {
                            tv9Var.G = true;
                            ol.d3(new ud6(tv9Var, (byte) 3));
                        }
                        ax9 ax9Var2 = new ax9(tv9Var.e, tv9Var.f, tv9Var.k(), new rv9(tv9Var));
                        tv9Var.O = ax9Var2;
                        zw9 zw9Var = tv9Var.U;
                        if (zw9Var != null) {
                            sv9Var = new sv9(tv9Var, zw9Var);
                        } else {
                            sv9Var = null;
                        }
                        tv9Var.V = sv9Var;
                        ax9Var2.l(sv9Var, null);
                        ax9 ax9Var3 = tv9Var.O;
                        float f = tv9Var.H;
                        ax9Var3.getClass();
                        ax9Var3.b.post(new ut(ax9Var3, f, (byte) 5));
                        tv9Var.O.k(a.o());
                        ax9 ax9Var4 = tv9Var.O;
                        ax9Var4.getClass();
                        ax9Var4.b.post(new qv9(ax9Var4, (byte) 3));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
