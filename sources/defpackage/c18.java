package defpackage;

import java.util.ArrayList;
public final class c18 implements Runnable {
    public final byte a;
    public final e18 b;

    public c18(e18 e18Var, byte b) {
        this.a = b;
        this.b = e18Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e18 e18Var = this.b;
        switch (b) {
            case 0:
                e18Var.invalidate();
                e18Var.b();
                return;
            default:
                ArrayList arrayList = e18Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((a79) obj).y(true);
                }
                arrayList.clear();
                return;
        }
    }
}
