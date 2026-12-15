package defpackage;

import java.util.ArrayList;
public final class tu6 implements Runnable {
    public final byte a;
    public final uu6 b;

    public tu6(uu6 uu6Var, byte b) {
        this.a = b;
        this.b = uu6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uu6 uu6Var = this.b;
        switch (b) {
            case 0:
                uu6Var.d();
                bm.f3(new tu6(uu6Var, (byte) 1));
                return;
            default:
                uu6Var.X = false;
                uu6Var.Y = false;
                uu6Var.Z = null;
                ArrayList arrayList = uu6Var.a0;
                uu6Var.a0 = null;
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
