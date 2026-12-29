package defpackage;

import java.util.ArrayList;
public final class m58 implements Runnable {
    public final byte a;
    public final o58 b;

    public m58(o58 o58Var, byte b) {
        this.a = b;
        this.b = o58Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o58 o58Var = this.b;
        switch (b) {
            case 0:
                o58Var.invalidate();
                o58Var.b();
                return;
            default:
                ArrayList arrayList = o58Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((ic9) obj).y(true);
                }
                arrayList.clear();
                return;
        }
    }
}
