package defpackage;

import java.util.ArrayList;
public final class qp6 implements Runnable {
    public final byte a;
    public final rp6 b;

    public qp6(rp6 rp6Var, byte b) {
        this.a = b;
        this.b = rp6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rp6 rp6Var = this.b;
        switch (b) {
            case 0:
                rp6Var.d();
                gl.d3(new qp6(rp6Var, (byte) 1));
                return;
            default:
                rp6Var.X = false;
                rp6Var.Y = false;
                rp6Var.Z = null;
                ArrayList arrayList = rp6Var.a0;
                rp6Var.a0 = null;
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
