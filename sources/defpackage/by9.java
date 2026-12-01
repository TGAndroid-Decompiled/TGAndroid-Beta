package defpackage;

import java.util.ArrayList;
public final class by9 implements Runnable {
    public final byte a;
    public final dy9 b;

    public by9(dy9 dy9Var, byte b) {
        this.a = b;
        this.b = dy9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dy9 dy9Var = this.b;
        switch (b) {
            case 0:
                dy9Var.o = false;
                dy9Var.l = false;
                return;
            case 1:
                dy9Var.o = false;
                return;
            case 2:
                dy9Var.k();
                return;
            case 3:
                dy9Var.g(false);
                return;
            default:
                if (!dy9Var.o) {
                    dy9Var.o = true;
                    ArrayList arrayList = new ArrayList(dy9Var.j);
                    ui7 a0 = ui7.a0(dy9Var.a);
                    a0.a.c(new ls9(dy9Var, a0, arrayList, (byte) 6));
                    return;
                }
                return;
        }
    }
}
