package defpackage;

import java.util.ArrayList;
public final class ew3 implements Runnable {
    public final byte a;
    public final fw3 b;

    public ew3(fw3 fw3Var, byte b) {
        this.a = b;
        this.b = fw3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        fw3 fw3Var = this.b;
        switch (b) {
            case 0:
                fw3Var.post(new ew3(fw3Var, (byte) 1));
                return;
            case 1:
                fw3Var.h();
                fw3Var.d();
                return;
            case 2:
                fw3Var.y = false;
                fw3Var.d = false;
                fw3Var.h();
                ArrayList arrayList = fw3Var.a;
                if (!arrayList.isEmpty()) {
                    ((swa) arrayList.get(0)).q = new ew3(fw3Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(fw3Var.getHeight(), 2.0d) + Math.pow(fw3Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((swa) obj).k(fw3Var.w, fw3Var.x, sqrt, true);
                    }
                    return;
                }
                return;
            case 3:
                fw3Var.post(new ew3(fw3Var, (byte) 4));
                return;
            default:
                fw3Var.j(false, true);
                return;
        }
    }
}
