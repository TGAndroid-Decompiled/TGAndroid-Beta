package defpackage;

import java.util.ArrayList;
public final class rx3 implements Runnable {
    public final byte a;
    public final sx3 b;

    public rx3(sx3 sx3Var, byte b) {
        this.a = b;
        this.b = sx3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        sx3 sx3Var = this.b;
        switch (b) {
            case 0:
                sx3Var.post(new rx3(sx3Var, (byte) 1));
                return;
            case 1:
                sx3Var.h();
                sx3Var.d();
                return;
            case 2:
                sx3Var.y = false;
                sx3Var.d = false;
                sx3Var.h();
                ArrayList arrayList = sx3Var.a;
                if (!arrayList.isEmpty()) {
                    ((kza) arrayList.get(0)).q = new rx3(sx3Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(sx3Var.getHeight(), 2.0d) + Math.pow(sx3Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((kza) obj).j(sx3Var.w, sx3Var.x, sqrt, true);
                    }
                    return;
                }
                return;
            case 3:
                sx3Var.post(new rx3(sx3Var, (byte) 4));
                return;
            default:
                sx3Var.j(false, true);
                return;
        }
    }
}
