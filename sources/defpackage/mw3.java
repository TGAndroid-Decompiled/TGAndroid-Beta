package defpackage;

import java.util.ArrayList;
public final class mw3 implements Runnable {
    public final byte a;
    public final ow3 b;

    public mw3(ow3 ow3Var, byte b) {
        this.a = b;
        this.b = ow3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        ow3 ow3Var = this.b;
        switch (b) {
            case 0:
                ow3Var.post(new mw3(ow3Var, (byte) 1));
                return;
            case 1:
                ow3Var.h();
                ow3Var.d();
                return;
            case 2:
                ow3Var.y = false;
                ow3Var.d = false;
                ow3Var.h();
                ArrayList arrayList = ow3Var.a;
                if (!arrayList.isEmpty()) {
                    ((wxa) arrayList.get(0)).q = new mw3(ow3Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(ow3Var.getHeight(), 2.0d) + Math.pow(ow3Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((wxa) obj).j(ow3Var.w, ow3Var.x, sqrt, true);
                    }
                    return;
                }
                return;
            case 3:
                ow3Var.post(new mw3(ow3Var, (byte) 4));
                return;
            default:
                ow3Var.j(false, true);
                return;
        }
    }
}
