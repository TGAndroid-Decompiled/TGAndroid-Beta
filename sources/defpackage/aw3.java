package defpackage;

import java.util.ArrayList;
public final class aw3 implements Runnable {
    public final byte a;
    public final bw3 b;

    public aw3(bw3 bw3Var, byte b) {
        this.a = b;
        this.b = bw3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        bw3 bw3Var = this.b;
        switch (b) {
            case 0:
                bw3Var.post(new aw3(bw3Var, (byte) 1));
                return;
            case 1:
                bw3Var.h();
                bw3Var.d();
                return;
            case 2:
                bw3Var.y = false;
                bw3Var.d = false;
                bw3Var.h();
                ArrayList arrayList = bw3Var.a;
                if (!arrayList.isEmpty()) {
                    ((ssa) arrayList.get(0)).q = new aw3(bw3Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(bw3Var.getHeight(), 2.0d) + Math.pow(bw3Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((ssa) obj).j(bw3Var.w, bw3Var.x, sqrt, true);
                    }
                    return;
                }
                return;
            case 3:
                bw3Var.post(new aw3(bw3Var, (byte) 4));
                return;
            default:
                bw3Var.j(false, true);
                return;
        }
    }
}
