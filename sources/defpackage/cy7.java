package defpackage;

import java.util.ArrayList;
public final class cy7 implements Runnable {
    public final byte a;
    public final ey7 b;

    public cy7(ey7 ey7Var, byte b) {
        this.a = b;
        this.b = ey7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ey7 ey7Var = this.b;
        switch (b) {
            case 0:
                ey7Var.invalidate();
                ey7Var.b();
                return;
            default:
                ArrayList arrayList = ey7Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((p59) obj).x(true);
                }
                arrayList.clear();
                return;
        }
    }
}
