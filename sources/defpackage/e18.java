package defpackage;

import java.util.ArrayList;
public final class e18 implements Runnable {
    public final byte a;
    public final g18 b;

    public e18(g18 g18Var, byte b) {
        this.a = b;
        this.b = g18Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g18 g18Var = this.b;
        switch (b) {
            case 0:
                g18Var.invalidate();
                g18Var.b();
                return;
            default:
                ArrayList arrayList = g18Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((u89) obj).y(true);
                }
                arrayList.clear();
                return;
        }
    }
}
