package defpackage;

import java.util.ArrayList;
public final class iw3 implements Runnable {
    public final byte a;
    public final jw3 b;

    public iw3(jw3 jw3Var, byte b) {
        this.a = b;
        this.b = jw3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        jw3 jw3Var = this.b;
        switch (b) {
            case 0:
                jw3Var.post(new iw3(jw3Var, (byte) 1));
                return;
            case 1:
                jw3Var.h();
                jw3Var.d();
                return;
            case 2:
                jw3Var.y = false;
                jw3Var.d = false;
                jw3Var.h();
                ArrayList arrayList = jw3Var.a;
                if (!arrayList.isEmpty()) {
                    ((axa) arrayList.get(0)).q = new iw3(jw3Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(jw3Var.getHeight(), 2.0d) + Math.pow(jw3Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((axa) obj).j(jw3Var.w, jw3Var.x, sqrt, true);
                    }
                    return;
                }
                return;
            case 3:
                jw3Var.post(new iw3(jw3Var, (byte) 4));
                return;
            default:
                jw3Var.j(false, true);
                return;
        }
    }
}
