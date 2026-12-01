package defpackage;

import java.util.ArrayList;
public final class dz7 implements Runnable {
    public final byte a;
    public final fz7 b;

    public dz7(fz7 fz7Var, byte b) {
        this.a = b;
        this.b = fz7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fz7 fz7Var = this.b;
        switch (b) {
            case 0:
                fz7Var.invalidate();
                fz7Var.b();
                return;
            default:
                ArrayList arrayList = fz7Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((o69) obj).x(true);
                }
                arrayList.clear();
                return;
        }
    }
}
