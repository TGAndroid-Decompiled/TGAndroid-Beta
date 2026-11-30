package defpackage;

import java.util.ArrayList;
public final class cx9 implements Runnable {
    public final byte a;
    public final ex9 b;

    public cx9(ex9 ex9Var, byte b) {
        this.a = b;
        this.b = ex9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ex9 ex9Var = this.b;
        switch (b) {
            case 0:
                ex9Var.o = false;
                ex9Var.l = false;
                return;
            case 1:
                ex9Var.o = false;
                return;
            case 2:
                ex9Var.k();
                return;
            case 3:
                ex9Var.g(false);
                return;
            default:
                if (!ex9Var.o) {
                    ex9Var.o = true;
                    ArrayList arrayList = new ArrayList(ex9Var.j);
                    uh7 a0 = uh7.a0(ex9Var.a);
                    a0.a.c(new oq9(ex9Var, a0, arrayList, (byte) 7));
                    return;
                }
                return;
        }
    }
}
