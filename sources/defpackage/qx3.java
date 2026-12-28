package defpackage;

import java.util.ArrayList;
public final class qx3 implements Runnable {
    public final byte a;
    public final rx3 b;

    public qx3(rx3 rx3Var, byte b) {
        this.a = b;
        this.b = rx3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        rx3 rx3Var = this.b;
        switch (b) {
            case 0:
                rx3Var.post(new qx3(rx3Var, (byte) 1));
                return;
            case 1:
                rx3Var.h();
                rx3Var.d();
                return;
            case 2:
                rx3Var.y = false;
                rx3Var.d = false;
                rx3Var.h();
                ArrayList arrayList = rx3Var.a;
                if (!arrayList.isEmpty()) {
                    ((pxa) arrayList.get(0)).q = new qx3(rx3Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(rx3Var.getHeight(), 2.0d) + Math.pow(rx3Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((pxa) obj).j(rx3Var.w, rx3Var.x, sqrt, true);
                    }
                    return;
                }
                return;
            case 3:
                rx3Var.post(new qx3(rx3Var, (byte) 4));
                return;
            default:
                rx3Var.j(false, true);
                return;
        }
    }
}
