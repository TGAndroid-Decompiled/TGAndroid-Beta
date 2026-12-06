package defpackage;

import java.util.ArrayList;
public final class bt6 implements Runnable {
    public final byte a;
    public final ct6 b;

    public bt6(ct6 ct6Var, byte b) {
        this.a = b;
        this.b = ct6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ct6 ct6Var = this.b;
        switch (b) {
            case 0:
                ct6Var.d();
                ul.e3(new bt6(ct6Var, (byte) 1));
                return;
            default:
                ct6Var.X = false;
                ct6Var.Y = false;
                ct6Var.Z = null;
                ArrayList arrayList = ct6Var.a0;
                ct6Var.a0 = null;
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
