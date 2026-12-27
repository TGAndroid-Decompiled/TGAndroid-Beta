package defpackage;

import java.util.ArrayList;
public final class r04 implements Runnable {
    public final byte a;
    public final s04 b;

    public r04(s04 s04Var, byte b) {
        this.a = b;
        this.b = s04Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        s04 s04Var = this.b;
        switch (b) {
            case 0:
                s04Var.post(new r04(s04Var, (byte) 1));
                return;
            case 1:
                s04Var.h();
                s04Var.d();
                return;
            case 2:
                s04Var.y = false;
                s04Var.d = false;
                s04Var.h();
                ArrayList arrayList = s04Var.a;
                if (!arrayList.isEmpty()) {
                    ((r8b) arrayList.get(0)).q = new r04(s04Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(s04Var.getHeight(), 2.0d) + Math.pow(s04Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((r8b) obj).j(s04Var.w, s04Var.x, sqrt, true);
                    }
                    return;
                }
                return;
            case 3:
                s04Var.post(new r04(s04Var, (byte) 4));
                return;
            default:
                s04Var.j(false, true);
                return;
        }
    }
}
