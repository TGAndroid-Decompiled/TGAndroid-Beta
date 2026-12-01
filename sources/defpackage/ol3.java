package defpackage;

import java.util.ArrayList;
public final class ol3 implements Runnable {
    public final byte a;
    public final pl3 b;

    public ol3(pl3 pl3Var, byte b) {
        this.a = b;
        this.b = pl3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pl3 pl3Var = this.b;
        switch (b) {
            case 0:
                pl3Var.c = false;
                pl3Var.b.run();
                ArrayList arrayList = pl3Var.h;
                if (arrayList.isEmpty() || System.currentTimeMillis() - pl3Var.f > 3600000) {
                    arrayList.clear();
                    pl3Var.e = false;
                    pl3Var.g = null;
                    pl3Var.a();
                    return;
                }
                return;
            default:
                pl3Var.i = false;
                return;
        }
    }
}
