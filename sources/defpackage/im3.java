package defpackage;

import java.util.ArrayList;
public final class im3 implements Runnable {
    public final byte a;
    public final jm3 b;

    public im3(jm3 jm3Var, byte b) {
        this.a = b;
        this.b = jm3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jm3 jm3Var = this.b;
        switch (b) {
            case 0:
                jm3Var.c = false;
                jm3Var.b.run();
                ArrayList arrayList = jm3Var.h;
                if (arrayList.isEmpty() || System.currentTimeMillis() - jm3Var.f > 3600000) {
                    arrayList.clear();
                    jm3Var.e = false;
                    jm3Var.g = null;
                    jm3Var.a();
                    return;
                }
                return;
            default:
                jm3Var.i = false;
                return;
        }
    }
}
