package defpackage;

import java.util.ArrayList;
public final class js6 implements Runnable {
    public final byte a;
    public final ks6 b;

    public js6(ks6 ks6Var, byte b) {
        this.a = b;
        this.b = ks6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ks6 ks6Var = this.b;
        switch (b) {
            case 0:
                ks6Var.d();
                ol.d3(new js6(ks6Var, (byte) 1));
                return;
            default:
                ks6Var.X = false;
                ks6Var.Y = false;
                ks6Var.Z = null;
                ArrayList arrayList = ks6Var.a0;
                ks6Var.a0 = null;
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
