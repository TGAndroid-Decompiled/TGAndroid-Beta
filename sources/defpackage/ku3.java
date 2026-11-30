package defpackage;

import java.util.ArrayList;
public final class ku3 implements Runnable {
    public final byte a;
    public final lu3 b;

    public ku3(lu3 lu3Var, byte b) {
        this.a = b;
        this.b = lu3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        lu3 lu3Var = this.b;
        switch (b) {
            case 0:
                lu3Var.post(new ku3(lu3Var, (byte) 1));
                return;
            case 1:
                lu3Var.h();
                lu3Var.d();
                return;
            case 2:
                lu3Var.y = false;
                lu3Var.d = false;
                lu3Var.h();
                ArrayList arrayList = lu3Var.a;
                if (!arrayList.isEmpty()) {
                    ((zra) arrayList.get(0)).q = new ku3(lu3Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(lu3Var.getHeight(), 2.0d) + Math.pow(lu3Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((zra) obj).k(lu3Var.w, lu3Var.x, sqrt, true);
                    }
                    return;
                }
                return;
            case 3:
                lu3Var.post(new ku3(lu3Var, (byte) 4));
                return;
            default:
                lu3Var.j(false, true);
                return;
        }
    }
}
