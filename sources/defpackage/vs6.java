package defpackage;

import java.util.ArrayList;
public final class vs6 implements Runnable {
    public final byte a;
    public final ws6 b;

    public vs6(ws6 ws6Var, byte b) {
        this.a = b;
        this.b = ws6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ws6 ws6Var = this.b;
        switch (b) {
            case 0:
                ws6Var.d();
                pl.e3(new vs6(ws6Var, (byte) 1));
                return;
            default:
                ws6Var.X = false;
                ws6Var.Y = false;
                ws6Var.Z = null;
                ArrayList arrayList = ws6Var.a0;
                ws6Var.a0 = null;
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
