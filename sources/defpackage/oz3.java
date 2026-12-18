package defpackage;

import java.util.ArrayList;
public final class oz3 implements Runnable {
    public final byte a;
    public final pz3 b;

    public oz3(pz3 pz3Var, byte b) {
        this.a = b;
        this.b = pz3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        pz3 pz3Var = this.b;
        switch (b) {
            case 0:
                pz3Var.post(new oz3(pz3Var, (byte) 1));
                return;
            case 1:
                pz3Var.h();
                pz3Var.d();
                return;
            case 2:
                pz3Var.y = false;
                pz3Var.d = false;
                pz3Var.h();
                ArrayList arrayList = pz3Var.a;
                if (!arrayList.isEmpty()) {
                    ((b7b) arrayList.get(0)).q = new oz3(pz3Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(pz3Var.getHeight(), 2.0d) + Math.pow(pz3Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((b7b) obj).j(pz3Var.w, pz3Var.x, sqrt, true);
                    }
                    return;
                }
                return;
            case 3:
                pz3Var.post(new oz3(pz3Var, (byte) 4));
                return;
            default:
                pz3Var.j(false, true);
                return;
        }
    }
}
