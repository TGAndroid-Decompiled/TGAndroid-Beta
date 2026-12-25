package defpackage;

import java.util.ArrayList;
public final class ra8 implements Runnable {
    public final byte a;
    public final ta8 b;

    public ra8(ta8 ta8Var, byte b) {
        this.a = b;
        this.b = ta8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ta8 ta8Var = this.b;
        switch (b) {
            case 0:
                ta8Var.invalidate();
                ta8Var.b();
                return;
            default:
                ArrayList arrayList = ta8Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((vi9) obj).y(true);
                }
                arrayList.clear();
                return;
        }
    }
}
