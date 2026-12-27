package defpackage;

import java.util.ArrayList;
public final class pq3 implements Runnable {
    public final byte a;
    public final qq3 b;

    public pq3(qq3 qq3Var, byte b) {
        this.a = b;
        this.b = qq3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qq3 qq3Var = this.b;
        switch (b) {
            case 0:
                qq3Var.c = false;
                qq3Var.b.run();
                ArrayList arrayList = qq3Var.h;
                if (arrayList.isEmpty() || System.currentTimeMillis() - qq3Var.f > 3600000) {
                    arrayList.clear();
                    qq3Var.e = false;
                    qq3Var.g = null;
                    qq3Var.a();
                    return;
                }
                return;
            default:
                qq3Var.i = false;
                return;
        }
    }
}
