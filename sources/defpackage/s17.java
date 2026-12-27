package defpackage;

import java.util.ArrayList;
public final class s17 implements Runnable {
    public final byte a;
    public final t17 b;

    public s17(t17 t17Var, byte b) {
        this.a = b;
        this.b = t17Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t17 t17Var = this.b;
        switch (b) {
            case 0:
                t17Var.d();
                an.h3(new s17(t17Var, (byte) 1));
                return;
            default:
                t17Var.X = false;
                t17Var.Y = false;
                t17Var.Z = null;
                ArrayList arrayList = t17Var.a0;
                t17Var.a0 = null;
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
