package defpackage;

import java.util.ArrayList;
public final class ey9 implements Runnable {
    public final byte a;
    public final gy9 b;

    public ey9(gy9 gy9Var, byte b) {
        this.a = b;
        this.b = gy9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gy9 gy9Var = this.b;
        switch (b) {
            case 0:
                gy9Var.o = false;
                gy9Var.l = false;
                return;
            case 1:
                gy9Var.o = false;
                return;
            case 2:
                gy9Var.k();
                return;
            case 3:
                gy9Var.g(false);
                return;
            default:
                if (!gy9Var.o) {
                    gy9Var.o = true;
                    ArrayList arrayList = new ArrayList(gy9Var.j);
                    vi7 a0 = vi7.a0(gy9Var.a);
                    a0.a.c(new os9(gy9Var, a0, arrayList, (byte) 6));
                    return;
                }
                return;
        }
    }
}
