package defpackage;

import java.util.ArrayList;
public final class cw3 implements Runnable {
    public final byte a;
    public final dw3 b;

    public cw3(dw3 dw3Var, byte b) {
        this.a = b;
        this.b = dw3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        dw3 dw3Var = this.b;
        switch (b) {
            case 0:
                dw3Var.post(new cw3(dw3Var, (byte) 1));
                return;
            case 1:
                dw3Var.h();
                dw3Var.d();
                return;
            case 2:
                dw3Var.y = false;
                dw3Var.d = false;
                dw3Var.h();
                ArrayList arrayList = dw3Var.a;
                if (!arrayList.isEmpty()) {
                    ((eva) arrayList.get(0)).q = new cw3(dw3Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(dw3Var.getHeight(), 2.0d) + Math.pow(dw3Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((eva) obj).k(dw3Var.w, dw3Var.x, sqrt, true);
                    }
                    return;
                }
                return;
            case 3:
                dw3Var.post(new cw3(dw3Var, (byte) 4));
                return;
            default:
                dw3Var.j(false, true);
                return;
        }
    }
}
