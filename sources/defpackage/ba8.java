package defpackage;

import java.util.ArrayList;
public final class ba8 implements Runnable {
    public final byte a;
    public final da8 b;

    public ba8(da8 da8Var, byte b) {
        this.a = b;
        this.b = da8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        da8 da8Var = this.b;
        switch (b) {
            case 0:
                da8Var.invalidate();
                da8Var.b();
                return;
            default:
                ArrayList arrayList = da8Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((bi9) obj).y(true);
                }
                arrayList.clear();
                return;
        }
    }
}
