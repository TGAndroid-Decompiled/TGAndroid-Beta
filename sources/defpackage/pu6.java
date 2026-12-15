package defpackage;

import java.util.ArrayList;
public final class pu6 implements Runnable {
    public final byte a;
    public final qu6 b;

    public pu6(qu6 qu6Var, byte b) {
        this.a = b;
        this.b = qu6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qu6 qu6Var = this.b;
        switch (b) {
            case 0:
                qu6Var.d();
                bm.f3(new pu6(qu6Var, (byte) 1));
                return;
            default:
                qu6Var.X = false;
                qu6Var.Y = false;
                qu6Var.Z = null;
                ArrayList arrayList = qu6Var.a0;
                qu6Var.a0 = null;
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
