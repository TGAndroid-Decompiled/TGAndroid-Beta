package defpackage;

import java.util.ArrayList;
public final class su6 implements Runnable {
    public final byte a;
    public final tu6 b;

    public su6(tu6 tu6Var, byte b) {
        this.a = b;
        this.b = tu6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tu6 tu6Var = this.b;
        switch (b) {
            case 0:
                tu6Var.d();
                bm.f3(new su6(tu6Var, (byte) 1));
                return;
            default:
                tu6Var.X = false;
                tu6Var.Y = false;
                tu6Var.Z = null;
                ArrayList arrayList = tu6Var.a0;
                tu6Var.a0 = null;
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
