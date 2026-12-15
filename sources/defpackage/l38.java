package defpackage;

import java.util.ArrayList;
public final class l38 implements Runnable {
    public final byte a;
    public final n38 b;

    public l38(n38 n38Var, byte b) {
        this.a = b;
        this.b = n38Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n38 n38Var = this.b;
        switch (b) {
            case 0:
                n38Var.invalidate();
                n38Var.b();
                return;
            default:
                ArrayList arrayList = n38Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((db9) obj).y(true);
                }
                arrayList.clear();
                return;
        }
    }
}
