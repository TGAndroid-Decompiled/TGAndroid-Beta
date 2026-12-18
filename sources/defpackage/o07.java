package defpackage;

import java.util.ArrayList;
public final class o07 implements Runnable {
    public final byte a;
    public final p07 b;

    public o07(p07 p07Var, byte b) {
        this.a = b;
        this.b = p07Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p07 p07Var = this.b;
        switch (b) {
            case 0:
                p07Var.d();
                cm.f3(new o07(p07Var, (byte) 1));
                return;
            default:
                p07Var.X = false;
                p07Var.Y = false;
                p07Var.Z = null;
                ArrayList arrayList = p07Var.a0;
                p07Var.a0 = null;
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
