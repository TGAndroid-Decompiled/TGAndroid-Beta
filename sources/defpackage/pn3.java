package defpackage;

import java.util.ArrayList;
public final class pn3 implements Runnable {
    public final byte a;
    public final qn3 b;

    public pn3(qn3 qn3Var, byte b) {
        this.a = b;
        this.b = qn3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qn3 qn3Var = this.b;
        switch (b) {
            case 0:
                qn3Var.c = false;
                qn3Var.b.run();
                ArrayList arrayList = qn3Var.h;
                if (arrayList.isEmpty() || System.currentTimeMillis() - qn3Var.f > 3600000) {
                    arrayList.clear();
                    qn3Var.e = false;
                    qn3Var.g = null;
                    qn3Var.a();
                    return;
                }
                return;
            default:
                qn3Var.i = false;
                return;
        }
    }
}
