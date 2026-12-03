package defpackage;

import java.util.ArrayList;
public final class ls6 implements Runnable {
    public final byte a;
    public final ms6 b;

    public ls6(ms6 ms6Var, byte b) {
        this.a = b;
        this.b = ms6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ms6 ms6Var = this.b;
        switch (b) {
            case 0:
                ms6Var.d();
                pl.e3(new ls6(ms6Var, (byte) 1));
                return;
            default:
                ms6Var.X = false;
                ms6Var.Y = false;
                ms6Var.Z = null;
                ArrayList arrayList = ms6Var.a0;
                ms6Var.a0 = null;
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
