package defpackage;

import java.util.ArrayList;
public final class aw6 implements Runnable {
    public final byte a;
    public final bw6 b;

    public aw6(bw6 bw6Var, byte b) {
        this.a = b;
        this.b = bw6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bw6 bw6Var = this.b;
        switch (b) {
            case 0:
                bw6Var.d();
                nm.h3(new aw6(bw6Var, (byte) 1));
                return;
            default:
                bw6Var.X = false;
                bw6Var.Y = false;
                bw6Var.Z = null;
                ArrayList arrayList = bw6Var.a0;
                bw6Var.a0 = null;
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
