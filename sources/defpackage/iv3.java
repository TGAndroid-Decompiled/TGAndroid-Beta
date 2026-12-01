package defpackage;

import java.util.ArrayList;
public final class iv3 implements Runnable {
    public final byte a;
    public final jv3 b;

    public iv3(jv3 jv3Var, byte b) {
        this.a = b;
        this.b = jv3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        jv3 jv3Var = this.b;
        switch (b) {
            case 0:
                jv3Var.post(new iv3(jv3Var, (byte) 1));
                return;
            case 1:
                jv3Var.h();
                jv3Var.d();
                return;
            case 2:
                jv3Var.y = false;
                jv3Var.d = false;
                jv3Var.h();
                ArrayList arrayList = jv3Var.a;
                if (!arrayList.isEmpty()) {
                    ((iua) arrayList.get(0)).q = new iv3(jv3Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(jv3Var.getHeight(), 2.0d) + Math.pow(jv3Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((iua) obj).k(jv3Var.w, jv3Var.x, sqrt, true);
                    }
                    return;
                }
                return;
            case 3:
                jv3Var.post(new iv3(jv3Var, (byte) 4));
                return;
            default:
                jv3Var.j(false, true);
                return;
        }
    }
}
