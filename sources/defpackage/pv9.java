package defpackage;

import j$.util.Objects;
import org.telegram.messenger.a;
public final class pv9 implements Runnable {
    public final byte a;
    public final uv9 b;

    public pv9(uv9 uv9Var, byte b) {
        this.a = b;
        this.b = uv9Var;
    }

    @Override
    public final void run() {
        tv9 tv9Var;
        byte b = this.a;
        uv9 uv9Var = this.b;
        switch (b) {
            case 0:
                uv9Var.Q = null;
                uv9Var.J();
                return;
            default:
                boolean z = uv9Var.w;
                if (!z) {
                    bx9 bx9Var = uv9Var.O;
                    if (bx9Var != null) {
                        if (uv9Var.P) {
                            uv9Var.P = false;
                            w01 w01Var = bx9Var.e;
                            Objects.requireNonNull(w01Var);
                            bx9Var.b.post(new f01(w01Var, (byte) 7));
                            return;
                        }
                        return;
                    }
                    uv9Var.P = false;
                    if (!z && bx9Var == null) {
                        if (!uv9Var.G) {
                            uv9Var.G = true;
                            pl.e3(new wd6(uv9Var, (byte) 3));
                        }
                        bx9 bx9Var2 = new bx9(uv9Var.e, uv9Var.f, uv9Var.k(), new sv9(uv9Var));
                        uv9Var.O = bx9Var2;
                        ax9 ax9Var = uv9Var.U;
                        if (ax9Var != null) {
                            tv9Var = new tv9(uv9Var, ax9Var);
                        } else {
                            tv9Var = null;
                        }
                        uv9Var.V = tv9Var;
                        bx9Var2.l(tv9Var, null);
                        bx9 bx9Var3 = uv9Var.O;
                        float f = uv9Var.H;
                        bx9Var3.getClass();
                        bx9Var3.b.post(new vt(bx9Var3, f, (byte) 5));
                        uv9Var.O.k(a.o());
                        bx9 bx9Var4 = uv9Var.O;
                        bx9Var4.getClass();
                        bx9Var4.b.post(new rv9(bx9Var4, (byte) 3));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
