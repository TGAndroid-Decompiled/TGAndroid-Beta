package defpackage;

import java.util.ArrayList;
public final class bx3 implements Runnable {
    public final byte a;
    public final cx3 b;

    public bx3(cx3 cx3Var, byte b) {
        this.a = b;
        this.b = cx3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        cx3 cx3Var = this.b;
        switch (b) {
            case 0:
                cx3Var.post(new bx3(cx3Var, (byte) 1));
                return;
            case 1:
                cx3Var.h();
                cx3Var.d();
                return;
            case 2:
                cx3Var.y = false;
                cx3Var.d = false;
                cx3Var.h();
                ArrayList arrayList = cx3Var.a;
                if (!arrayList.isEmpty()) {
                    ((fza) arrayList.get(0)).q = new bx3(cx3Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(cx3Var.getHeight(), 2.0d) + Math.pow(cx3Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((fza) obj).j(cx3Var.w, cx3Var.x, sqrt, true);
                    }
                    return;
                }
                return;
            case 3:
                cx3Var.post(new bx3(cx3Var, (byte) 4));
                return;
            default:
                cx3Var.j(false, true);
                return;
        }
    }
}
