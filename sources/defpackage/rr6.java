package defpackage;

import java.util.ArrayList;
public final class rr6 implements Runnable {
    public final byte a;
    public final sr6 b;

    public rr6(sr6 sr6Var, byte b) {
        this.a = b;
        this.b = sr6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sr6 sr6Var = this.b;
        switch (b) {
            case 0:
                sr6Var.d();
                gl.d3(new rr6(sr6Var, (byte) 1));
                return;
            default:
                sr6Var.X = false;
                sr6Var.Y = false;
                sr6Var.Z = null;
                ArrayList arrayList = sr6Var.a0;
                sr6Var.a0 = null;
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
