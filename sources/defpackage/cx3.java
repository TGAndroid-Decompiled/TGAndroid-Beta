package defpackage;

import java.util.ArrayList;
public final class cx3 implements Runnable {
    public final byte a;
    public final ex3 b;

    public cx3(ex3 ex3Var, byte b) {
        this.a = b;
        this.b = ex3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        ex3 ex3Var = this.b;
        switch (b) {
            case 0:
                ex3Var.post(new cx3(ex3Var, (byte) 1));
                return;
            case 1:
                ex3Var.h();
                ex3Var.d();
                return;
            case 2:
                ex3Var.y = false;
                ex3Var.d = false;
                ex3Var.h();
                ArrayList arrayList = ex3Var.a;
                if (!arrayList.isEmpty()) {
                    ((d1b) arrayList.get(0)).q = new cx3(ex3Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(ex3Var.getHeight(), 2.0d) + Math.pow(ex3Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((d1b) obj).j(ex3Var.w, ex3Var.x, sqrt, true);
                    }
                    return;
                }
                return;
            case 3:
                ex3Var.post(new cx3(ex3Var, (byte) 4));
                return;
            default:
                ex3Var.j(false, true);
                return;
        }
    }
}
