package defpackage;

import java.util.ArrayList;
public final class qn3 implements Runnable {
    public final byte a;
    public final rn3 b;

    public qn3(rn3 rn3Var, byte b) {
        this.a = b;
        this.b = rn3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rn3 rn3Var = this.b;
        switch (b) {
            case 0:
                rn3Var.c = false;
                rn3Var.b.run();
                ArrayList arrayList = rn3Var.h;
                if (arrayList.isEmpty() || System.currentTimeMillis() - rn3Var.f > 3600000) {
                    arrayList.clear();
                    rn3Var.e = false;
                    rn3Var.g = null;
                    rn3Var.a();
                    return;
                }
                return;
            default:
                rn3Var.i = false;
                return;
        }
    }
}
