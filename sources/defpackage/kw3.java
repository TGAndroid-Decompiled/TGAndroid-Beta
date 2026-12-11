package defpackage;

import java.util.ArrayList;
public final class kw3 implements Runnable {
    public final byte a;
    public final mw3 b;

    public kw3(mw3 mw3Var, byte b) {
        this.a = b;
        this.b = mw3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        mw3 mw3Var = this.b;
        switch (b) {
            case 0:
                mw3Var.post(new kw3(mw3Var, (byte) 1));
                return;
            case 1:
                mw3Var.h();
                mw3Var.d();
                return;
            case 2:
                mw3Var.y = false;
                mw3Var.d = false;
                mw3Var.h();
                ArrayList arrayList = mw3Var.a;
                if (!arrayList.isEmpty()) {
                    ((qxa) arrayList.get(0)).q = new kw3(mw3Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(mw3Var.getHeight(), 2.0d) + Math.pow(mw3Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((qxa) obj).j(mw3Var.w, mw3Var.x, sqrt, true);
                    }
                    return;
                }
                return;
            case 3:
                mw3Var.post(new kw3(mw3Var, (byte) 4));
                return;
            default:
                mw3Var.j(false, true);
                return;
        }
    }
}
