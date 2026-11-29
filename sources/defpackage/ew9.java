package defpackage;

import java.util.ArrayList;
public final class ew9 implements Runnable {
    public final byte a;
    public final gw9 b;

    public ew9(gw9 gw9Var, byte b) {
        this.a = b;
        this.b = gw9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gw9 gw9Var = this.b;
        switch (b) {
            case 0:
                gw9Var.o = false;
                gw9Var.l = false;
                return;
            case 1:
                gw9Var.o = false;
                return;
            case 2:
                gw9Var.k();
                return;
            case 3:
                gw9Var.g(false);
                return;
            default:
                if (!gw9Var.o) {
                    gw9Var.o = true;
                    ArrayList arrayList = new ArrayList(gw9Var.j);
                    nh7 a0 = nh7.a0(gw9Var.a);
                    a0.a.c(new cu9(gw9Var, a0, arrayList, (byte) 1));
                    return;
                }
                return;
        }
    }
}
