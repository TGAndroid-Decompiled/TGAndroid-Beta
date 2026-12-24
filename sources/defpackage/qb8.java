package defpackage;

import java.util.ArrayList;
public final class qb8 implements Runnable {
    public final byte a;
    public final sb8 b;

    public qb8(sb8 sb8Var, byte b) {
        this.a = b;
        this.b = sb8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sb8 sb8Var = this.b;
        switch (b) {
            case 0:
                sb8Var.invalidate();
                sb8Var.b();
                return;
            default:
                ArrayList arrayList = sb8Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((vj9) obj).y(true);
                }
                arrayList.clear();
                return;
        }
    }
}
