package defpackage;

import java.util.ArrayList;
public final class ax3 implements Runnable {
    public final byte a;
    public final bx3 b;

    public ax3(bx3 bx3Var, byte b) {
        this.a = b;
        this.b = bx3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        bx3 bx3Var = this.b;
        switch (b) {
            case 0:
                bx3Var.post(new ax3(bx3Var, (byte) 1));
                return;
            case 1:
                bx3Var.h();
                bx3Var.d();
                return;
            case 2:
                bx3Var.y = false;
                bx3Var.d = false;
                bx3Var.h();
                ArrayList arrayList = bx3Var.a;
                if (!arrayList.isEmpty()) {
                    ((cza) arrayList.get(0)).q = new ax3(bx3Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(bx3Var.getHeight(), 2.0d) + Math.pow(bx3Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((cza) obj).j(bx3Var.w, bx3Var.x, sqrt, true);
                    }
                    return;
                }
                return;
            case 3:
                bx3Var.post(new ax3(bx3Var, (byte) 4));
                return;
            default:
                bx3Var.j(false, true);
                return;
        }
    }
}
