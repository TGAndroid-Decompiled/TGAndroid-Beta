package defpackage;

import java.util.ArrayList;
public final class cs6 implements Runnable {
    public final byte a;
    public final ds6 b;

    public cs6(ds6 ds6Var, byte b) {
        this.a = b;
        this.b = ds6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ds6 ds6Var = this.b;
        switch (b) {
            case 0:
                ds6Var.d();
                pm.h3(new cs6(ds6Var, (byte) 1));
                return;
            default:
                ds6Var.X = false;
                ds6Var.Y = false;
                ds6Var.Z = null;
                ArrayList arrayList = ds6Var.a0;
                ds6Var.a0 = null;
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
