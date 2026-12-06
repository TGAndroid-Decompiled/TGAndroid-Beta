package defpackage;

import java.util.ArrayList;
public final class nm3 implements Runnable {
    public final byte a;
    public final om3 b;

    public nm3(om3 om3Var, byte b) {
        this.a = b;
        this.b = om3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        om3 om3Var = this.b;
        switch (b) {
            case 0:
                om3Var.c = false;
                om3Var.b.run();
                ArrayList arrayList = om3Var.h;
                if (arrayList.isEmpty() || System.currentTimeMillis() - om3Var.f > 3600000) {
                    arrayList.clear();
                    om3Var.e = false;
                    om3Var.g = null;
                    om3Var.a();
                    return;
                }
                return;
            default:
                om3Var.i = false;
                return;
        }
    }
}
