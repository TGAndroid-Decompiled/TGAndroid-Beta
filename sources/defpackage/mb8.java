package defpackage;

import java.util.ArrayList;
public final class mb8 implements Runnable {
    public final byte a;
    public final ob8 b;

    public mb8(ob8 ob8Var, byte b) {
        this.a = b;
        this.b = ob8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ob8 ob8Var = this.b;
        switch (b) {
            case 0:
                ob8Var.invalidate();
                ob8Var.b();
                return;
            default:
                ArrayList arrayList = ob8Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((qj9) obj).y(true);
                }
                arrayList.clear();
                return;
        }
    }
}
