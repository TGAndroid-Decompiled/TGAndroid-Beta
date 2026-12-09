package defpackage;

import j$.util.Objects;
import org.telegram.messenger.a;
public final class ey9 implements Runnable {
    public final byte a;
    public final jy9 b;

    public ey9(jy9 jy9Var, byte b) {
        this.a = b;
        this.b = jy9Var;
    }

    @Override
    public final void run() {
        iy9 iy9Var;
        byte b = this.a;
        jy9 jy9Var = this.b;
        switch (b) {
            case 0:
                jy9Var.Q = null;
                jy9Var.J();
                return;
            default:
                boolean z = jy9Var.w;
                if (!z) {
                    pz9 pz9Var = jy9Var.O;
                    if (pz9Var != null) {
                        if (jy9Var.P) {
                            jy9Var.P = false;
                            g11 g11Var = pz9Var.e;
                            Objects.requireNonNull(g11Var);
                            pz9Var.b.post(new p01(g11Var, (byte) 7));
                            return;
                        }
                        return;
                    }
                    jy9Var.P = false;
                    if (!z && pz9Var == null) {
                        if (!jy9Var.G) {
                            jy9Var.G = true;
                            bm.f3(new qf6(jy9Var, (byte) 3));
                        }
                        pz9 pz9Var2 = new pz9(jy9Var.e, jy9Var.f, jy9Var.k(), new hy9(jy9Var));
                        jy9Var.O = pz9Var2;
                        oz9 oz9Var = jy9Var.U;
                        if (oz9Var != null) {
                            iy9Var = new iy9(jy9Var, oz9Var);
                        } else {
                            iy9Var = null;
                        }
                        jy9Var.V = iy9Var;
                        pz9Var2.l(iy9Var, null);
                        pz9 pz9Var3 = jy9Var.O;
                        float f = jy9Var.H;
                        pz9Var3.getClass();
                        pz9Var3.b.post(new fu(pz9Var3, f, (byte) 5));
                        jy9Var.O.k(a.o());
                        pz9 pz9Var4 = jy9Var.O;
                        pz9Var4.getClass();
                        pz9Var4.b.post(new gy9(pz9Var4, (byte) 3));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
