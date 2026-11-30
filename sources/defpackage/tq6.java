package defpackage;

import java.util.ArrayList;
public final class tq6 implements Runnable {
    public final byte a;
    public final uq6 b;

    public tq6(uq6 uq6Var, byte b) {
        this.a = b;
        this.b = uq6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uq6 uq6Var = this.b;
        switch (b) {
            case 0:
                uq6Var.d();
                hl.d3(new tq6(uq6Var, (byte) 1));
                return;
            default:
                uq6Var.X = false;
                uq6Var.Y = false;
                uq6Var.Z = null;
                ArrayList arrayList = uq6Var.a0;
                uq6Var.a0 = null;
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
