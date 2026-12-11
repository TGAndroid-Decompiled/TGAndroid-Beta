package defpackage;

import java.util.ArrayList;
public final class f28 implements Runnable {
    public final byte a;
    public final h28 b;

    public f28(h28 h28Var, byte b) {
        this.a = b;
        this.b = h28Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h28 h28Var = this.b;
        switch (b) {
            case 0:
                h28Var.invalidate();
                h28Var.b();
                return;
            default:
                ArrayList arrayList = h28Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((z99) obj).y(true);
                }
                arrayList.clear();
                return;
        }
    }
}
