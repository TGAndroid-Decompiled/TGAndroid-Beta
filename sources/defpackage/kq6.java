package defpackage;

import java.util.ArrayList;
public final class kq6 implements Runnable {
    public final byte a;
    public final lq6 b;

    public kq6(lq6 lq6Var, byte b) {
        this.a = b;
        this.b = lq6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lq6 lq6Var = this.b;
        switch (b) {
            case 0:
                lq6Var.d();
                hm.c3(new kq6(lq6Var, (byte) 1));
                return;
            default:
                lq6Var.X = false;
                lq6Var.Y = false;
                lq6Var.Z = null;
                ArrayList arrayList = lq6Var.a0;
                lq6Var.a0 = null;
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
