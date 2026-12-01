package defpackage;

import java.util.ArrayList;
public final class qr6 implements Runnable {
    public final byte a;
    public final rr6 b;

    public qr6(rr6 rr6Var, byte b) {
        this.a = b;
        this.b = rr6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rr6 rr6Var = this.b;
        switch (b) {
            case 0:
                rr6Var.d();
                gl.d3(new qr6(rr6Var, (byte) 1));
                return;
            default:
                rr6Var.X = false;
                rr6Var.Y = false;
                rr6Var.Z = null;
                ArrayList arrayList = rr6Var.a0;
                rr6Var.a0 = null;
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
