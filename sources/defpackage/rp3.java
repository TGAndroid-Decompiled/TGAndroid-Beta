package defpackage;

import java.util.ArrayList;
public final class rp3 implements Runnable {
    public final byte a;
    public final sp3 b;

    public rp3(sp3 sp3Var, byte b) {
        this.a = b;
        this.b = sp3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sp3 sp3Var = this.b;
        switch (b) {
            case 0:
                sp3Var.c = false;
                sp3Var.b.run();
                ArrayList arrayList = sp3Var.h;
                if (arrayList.isEmpty() || System.currentTimeMillis() - sp3Var.f > 3600000) {
                    arrayList.clear();
                    sp3Var.e = false;
                    sp3Var.g = null;
                    sp3Var.a();
                    return;
                }
                return;
            default:
                sp3Var.i = false;
                return;
        }
    }
}
