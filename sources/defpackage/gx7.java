package defpackage;

import java.util.ArrayList;
public final class gx7 implements Runnable {
    public final byte a;
    public final ix7 b;

    public gx7(ix7 ix7Var, byte b) {
        this.a = b;
        this.b = ix7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ix7 ix7Var = this.b;
        switch (b) {
            case 0:
                ix7Var.invalidate();
                ix7Var.b();
                return;
            default:
                ArrayList arrayList = ix7Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((q49) obj).x(true);
                }
                arrayList.clear();
                return;
        }
    }
}
