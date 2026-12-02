package defpackage;

import java.util.ArrayList;
public final class ks6 implements Runnable {
    public final byte a;
    public final ls6 b;

    public ks6(ls6 ls6Var, byte b) {
        this.a = b;
        this.b = ls6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ls6 ls6Var = this.b;
        switch (b) {
            case 0:
                ls6Var.d();
                ol.d3(new ks6(ls6Var, (byte) 1));
                return;
            default:
                ls6Var.X = false;
                ls6Var.Y = false;
                ls6Var.Z = null;
                ArrayList arrayList = ls6Var.a0;
                ls6Var.a0 = null;
                if (arrayList != null) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((Runnable) arrayList.get(i)).run();
                    }
                    return;
                }
                return;
        }
    }
}
