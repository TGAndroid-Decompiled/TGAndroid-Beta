package defpackage;

import java.util.ArrayList;
public final class uy9 implements Runnable {
    public final byte a;
    public final wy9 b;

    public uy9(wy9 wy9Var, byte b) {
        this.a = b;
        this.b = wy9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wy9 wy9Var = this.b;
        switch (b) {
            case 0:
                wy9Var.o = false;
                wy9Var.l = false;
                return;
            case 1:
                wy9Var.o = false;
                return;
            case 2:
                wy9Var.k();
                return;
            case 3:
                wy9Var.g(false);
                return;
            default:
                if (!wy9Var.o) {
                    wy9Var.o = true;
                    ArrayList arrayList = new ArrayList(wy9Var.j);
                    oj7 a0 = oj7.a0(wy9Var.a);
                    a0.a.c(new hs9(wy9Var, a0, arrayList, (byte) 7));
                    return;
                }
                return;
        }
    }
}
