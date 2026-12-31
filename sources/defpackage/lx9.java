package defpackage;

import java.util.ArrayList;
public final class lx9 implements Runnable {
    public final byte a;
    public final px9 b;

    public lx9(px9 px9Var, byte b) {
        this.a = b;
        this.b = px9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        px9 px9Var = this.b;
        switch (b) {
            case 0:
                px9Var.o = false;
                px9Var.l = false;
                return;
            case 1:
                px9Var.o = false;
                return;
            case 2:
                px9Var.k();
                return;
            case 3:
                px9Var.g(false);
                return;
            default:
                if (!px9Var.o) {
                    px9Var.o = true;
                    ArrayList arrayList = new ArrayList(px9Var.j);
                    wi7 c0 = wi7.c0(px9Var.a);
                    c0.a.b(new yy8(px9Var, c0, arrayList, (byte) 20));
                    return;
                }
                return;
        }
    }
}
