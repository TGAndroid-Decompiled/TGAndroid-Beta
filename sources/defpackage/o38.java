package defpackage;

import java.util.ArrayList;
public final class o38 implements Runnable {
    public final byte a;
    public final q38 b;

    public o38(q38 q38Var, byte b) {
        this.a = b;
        this.b = q38Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q38 q38Var = this.b;
        switch (b) {
            case 0:
                q38Var.invalidate();
                q38Var.b();
                return;
            default:
                ArrayList arrayList = q38Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((gb9) obj).y(true);
                }
                arrayList.clear();
                return;
        }
    }
}
