package defpackage;

import java.util.ArrayList;
public final class ou3 implements Runnable {
    public final byte a;
    public final pu3 b;

    public ou3(pu3 pu3Var, byte b) {
        this.a = b;
        this.b = pu3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        pu3 pu3Var = this.b;
        switch (b) {
            case 0:
                pu3Var.post(new ou3(pu3Var, (byte) 1));
                return;
            case 1:
                pu3Var.h();
                pu3Var.d();
                return;
            case 2:
                pu3Var.y = false;
                pu3Var.d = false;
                pu3Var.h();
                ArrayList arrayList = pu3Var.a;
                if (!arrayList.isEmpty()) {
                    ((hta) arrayList.get(0)).q = new ou3(pu3Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(pu3Var.getHeight(), 2.0d) + Math.pow(pu3Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((hta) obj).k(pu3Var.w, pu3Var.x, sqrt, true);
                    }
                    return;
                }
                return;
            case 3:
                pu3Var.post(new ou3(pu3Var, (byte) 4));
                return;
            default:
                pu3Var.j(false, true);
                return;
        }
    }
}
