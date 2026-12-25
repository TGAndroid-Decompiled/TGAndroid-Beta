package defpackage;

import java.util.ArrayList;
public final class k17 implements Runnable {
    public final byte a;
    public final l17 b;

    public k17(l17 l17Var, byte b) {
        this.a = b;
        this.b = l17Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l17 l17Var = this.b;
        switch (b) {
            case 0:
                l17Var.d();
                cn.g3(new k17(l17Var, (byte) 1));
                return;
            default:
                l17Var.X = false;
                l17Var.Y = false;
                l17Var.Z = null;
                ArrayList arrayList = l17Var.a0;
                l17Var.a0 = null;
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
