package defpackage;

import java.util.ArrayList;
public final class qm3 implements Runnable {
    public final byte a;
    public final rm3 b;

    public qm3(rm3 rm3Var, byte b) {
        this.a = b;
        this.b = rm3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rm3 rm3Var = this.b;
        switch (b) {
            case 0:
                rm3Var.c = false;
                rm3Var.b.run();
                ArrayList arrayList = rm3Var.h;
                if (arrayList.isEmpty() || System.currentTimeMillis() - rm3Var.f > 3600000) {
                    arrayList.clear();
                    rm3Var.e = false;
                    rm3Var.g = null;
                    rm3Var.a();
                    return;
                }
                return;
            default:
                rm3Var.i = false;
                return;
        }
    }
}
