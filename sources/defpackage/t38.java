package defpackage;

import java.util.ArrayList;
public final class t38 implements Runnable {
    public final byte a;
    public final v38 b;

    public t38(v38 v38Var, byte b) {
        this.a = b;
        this.b = v38Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v38 v38Var = this.b;
        switch (b) {
            case 0:
                v38Var.invalidate();
                v38Var.b();
                return;
            default:
                ArrayList arrayList = v38Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((pa9) obj).y(true);
                }
                arrayList.clear();
                return;
        }
    }
}
