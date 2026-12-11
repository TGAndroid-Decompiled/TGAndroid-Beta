package defpackage;

import java.util.ArrayList;
public final class ut6 implements Runnable {
    public final byte a;
    public final vt6 b;

    public ut6(vt6 vt6Var, byte b) {
        this.a = b;
        this.b = vt6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vt6 vt6Var = this.b;
        switch (b) {
            case 0:
                vt6Var.d();
                am.f3(new ut6(vt6Var, (byte) 1));
                return;
            default:
                vt6Var.X = false;
                vt6Var.Y = false;
                vt6Var.Z = null;
                ArrayList arrayList = vt6Var.a0;
                vt6Var.a0 = null;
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
