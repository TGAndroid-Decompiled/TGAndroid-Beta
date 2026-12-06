package defpackage;

import java.util.ArrayList;
public final class l18 implements Runnable {
    public final byte a;
    public final n18 b;

    public l18(n18 n18Var, byte b) {
        this.a = b;
        this.b = n18Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n18 n18Var = this.b;
        switch (b) {
            case 0:
                n18Var.invalidate();
                n18Var.b();
                return;
            default:
                ArrayList arrayList = n18Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((d99) obj).y(true);
                }
                arrayList.clear();
                return;
        }
    }
}
