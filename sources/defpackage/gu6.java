package defpackage;

import java.util.ArrayList;
public final class gu6 implements Runnable {
    public final byte a;
    public final hu6 b;

    public gu6(hu6 hu6Var, byte b) {
        this.a = b;
        this.b = hu6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hu6 hu6Var = this.b;
        switch (b) {
            case 0:
                hu6Var.d();
                bm.f3(new gu6(hu6Var, (byte) 1));
                return;
            default:
                hu6Var.X = false;
                hu6Var.Y = false;
                hu6Var.Z = null;
                ArrayList arrayList = hu6Var.a0;
                hu6Var.a0 = null;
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
