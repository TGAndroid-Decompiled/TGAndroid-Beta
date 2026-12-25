package defpackage;

import java.util.ArrayList;
public final class uq3 implements Runnable {
    public final byte a;
    public final vq3 b;

    public uq3(vq3 vq3Var, byte b) {
        this.a = b;
        this.b = vq3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vq3 vq3Var = this.b;
        switch (b) {
            case 0:
                vq3Var.c = false;
                vq3Var.b.run();
                ArrayList arrayList = vq3Var.h;
                if (arrayList.isEmpty() || System.currentTimeMillis() - vq3Var.f > 3600000) {
                    arrayList.clear();
                    vq3Var.e = false;
                    vq3Var.g = null;
                    vq3Var.a();
                    return;
                }
                return;
            default:
                vq3Var.i = false;
                return;
        }
    }
}
