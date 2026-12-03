package defpackage;

import java.util.ArrayList;
public final class dw3 implements Runnable {
    public final byte a;
    public final ew3 b;

    public dw3(ew3 ew3Var, byte b) {
        this.a = b;
        this.b = ew3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        ew3 ew3Var = this.b;
        switch (b) {
            case 0:
                ew3Var.post(new dw3(ew3Var, (byte) 1));
                return;
            case 1:
                ew3Var.h();
                ew3Var.d();
                return;
            case 2:
                ew3Var.y = false;
                ew3Var.d = false;
                ew3Var.h();
                ArrayList arrayList = ew3Var.a;
                if (!arrayList.isEmpty()) {
                    ((fva) arrayList.get(0)).q = new dw3(ew3Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(ew3Var.getHeight(), 2.0d) + Math.pow(ew3Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((fva) obj).k(ew3Var.w, ew3Var.x, sqrt, true);
                    }
                    return;
                }
                return;
            case 3:
                ew3Var.post(new dw3(ew3Var, (byte) 4));
                return;
            default:
                ew3Var.j(false, true);
                return;
        }
    }
}
