package defpackage;

import java.util.ArrayList;
public final class jv3 implements Runnable {
    public final byte a;
    public final kv3 b;

    public jv3(kv3 kv3Var, byte b) {
        this.a = b;
        this.b = kv3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        kv3 kv3Var = this.b;
        switch (b) {
            case 0:
                kv3Var.post(new jv3(kv3Var, (byte) 1));
                return;
            case 1:
                kv3Var.h();
                kv3Var.d();
                return;
            case 2:
                kv3Var.y = false;
                kv3Var.d = false;
                kv3Var.h();
                ArrayList arrayList = kv3Var.a;
                if (!arrayList.isEmpty()) {
                    ((lua) arrayList.get(0)).q = new jv3(kv3Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(kv3Var.getHeight(), 2.0d) + Math.pow(kv3Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((lua) obj).k(kv3Var.w, kv3Var.x, sqrt, true);
                    }
                    return;
                }
                return;
            case 3:
                kv3Var.post(new jv3(kv3Var, (byte) 4));
                return;
            default:
                kv3Var.j(false, true);
                return;
        }
    }
}
