package defpackage;

import java.util.ArrayList;
public final class u04 implements Runnable {
    public final byte a;
    public final v04 b;

    public u04(v04 v04Var, byte b) {
        this.a = b;
        this.b = v04Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        v04 v04Var = this.b;
        switch (b) {
            case 0:
                v04Var.post(new u04(v04Var, (byte) 1));
                return;
            case 1:
                v04Var.h();
                v04Var.d();
                return;
            case 2:
                v04Var.y = false;
                v04Var.d = false;
                v04Var.h();
                ArrayList arrayList = v04Var.a;
                if (!arrayList.isEmpty()) {
                    ((z7b) arrayList.get(0)).q = new u04(v04Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(v04Var.getHeight(), 2.0d) + Math.pow(v04Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((z7b) obj).j(v04Var.w, v04Var.x, sqrt, true);
                    }
                    return;
                }
                return;
            case 3:
                v04Var.post(new u04(v04Var, (byte) 4));
                return;
            default:
                v04Var.j(false, true);
                return;
        }
    }
}
