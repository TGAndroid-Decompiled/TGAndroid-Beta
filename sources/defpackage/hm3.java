package defpackage;

import java.util.ArrayList;
public final class hm3 implements Runnable {
    public final byte a;
    public final im3 b;

    public hm3(im3 im3Var, byte b) {
        this.a = b;
        this.b = im3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        im3 im3Var = this.b;
        switch (b) {
            case 0:
                im3Var.c = false;
                im3Var.b.run();
                ArrayList arrayList = im3Var.h;
                if (arrayList.isEmpty() || System.currentTimeMillis() - im3Var.f > 3600000) {
                    arrayList.clear();
                    im3Var.e = false;
                    im3Var.g = null;
                    im3Var.a();
                    return;
                }
                return;
            default:
                im3Var.i = false;
                return;
        }
    }
}
