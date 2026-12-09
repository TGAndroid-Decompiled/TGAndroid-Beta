package defpackage;

import java.util.ArrayList;
public final class r28 implements Runnable {
    public final byte a;
    public final t28 b;

    public r28(t28 t28Var, byte b) {
        this.a = b;
        this.b = t28Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t28 t28Var = this.b;
        switch (b) {
            case 0:
                t28Var.invalidate();
                t28Var.b();
                return;
            default:
                ArrayList arrayList = t28Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((ia9) obj).y(true);
                }
                arrayList.clear();
                return;
        }
    }
}
