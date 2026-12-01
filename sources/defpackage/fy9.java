package defpackage;

import java.util.ArrayList;
public final class fy9 implements Runnable {
    public final byte a;
    public final hy9 b;

    public fy9(hy9 hy9Var, byte b) {
        this.a = b;
        this.b = hy9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hy9 hy9Var = this.b;
        switch (b) {
            case 0:
                hy9Var.o = false;
                hy9Var.l = false;
                return;
            case 1:
                hy9Var.o = false;
                return;
            case 2:
                hy9Var.k();
                return;
            case 3:
                hy9Var.g(false);
                return;
            default:
                if (!hy9Var.o) {
                    hy9Var.o = true;
                    ArrayList arrayList = new ArrayList(hy9Var.j);
                    vi7 a0 = vi7.a0(hy9Var.a);
                    a0.a.c(new sr9(hy9Var, a0, arrayList, (byte) 7));
                    return;
                }
                return;
        }
    }
}
