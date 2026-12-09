package defpackage;

import java.util.ArrayList;
public final class rm3 implements Runnable {
    public final byte a;
    public final sm3 b;

    public rm3(sm3 sm3Var, byte b) {
        this.a = b;
        this.b = sm3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sm3 sm3Var = this.b;
        switch (b) {
            case 0:
                sm3Var.c = false;
                sm3Var.b.run();
                ArrayList arrayList = sm3Var.h;
                if (arrayList.isEmpty() || System.currentTimeMillis() - sm3Var.f > 3600000) {
                    arrayList.clear();
                    sm3Var.e = false;
                    sm3Var.g = null;
                    sm3Var.a();
                    return;
                }
                return;
            default:
                sm3Var.i = false;
                return;
        }
    }
}
