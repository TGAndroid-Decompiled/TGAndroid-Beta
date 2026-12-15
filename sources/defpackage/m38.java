package defpackage;

import java.util.ArrayList;
public final class m38 implements Runnable {
    public final byte a;
    public final o38 b;

    public m38(o38 o38Var, byte b) {
        this.a = b;
        this.b = o38Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o38 o38Var = this.b;
        switch (b) {
            case 0:
                o38Var.invalidate();
                o38Var.b();
                return;
            default:
                ArrayList arrayList = o38Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((eb9) obj).y(true);
                }
                arrayList.clear();
                return;
        }
    }
}
