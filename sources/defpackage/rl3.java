package defpackage;

import java.util.ArrayList;
public final class rl3 implements Runnable {
    public final byte a;
    public final sl3 b;

    public rl3(sl3 sl3Var, byte b) {
        this.a = b;
        this.b = sl3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sl3 sl3Var = this.b;
        switch (b) {
            case 0:
                sl3Var.c = false;
                sl3Var.b.run();
                ArrayList arrayList = sl3Var.h;
                if (arrayList.isEmpty() || System.currentTimeMillis() - sl3Var.f > 3600000) {
                    arrayList.clear();
                    sl3Var.e = false;
                    sl3Var.g = null;
                    sl3Var.a();
                    return;
                }
                return;
            default:
                sl3Var.i = false;
                return;
        }
    }
}
