package defpackage;

import java.util.LinkedHashSet;
public final class o84 implements Runnable {
    public final p84 a;

    public o84(p84 p84Var) {
        this.a = p84Var;
    }

    @Override
    public final void run() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str = this.a.w;
        j34 j34Var = new j34(this, str, (byte) 6);
        if (u24.d(str)) {
            imb.J3.c(hwc.w0, str, new ww1(linkedHashSet, j34Var, (byte) 20));
        } else {
            j34Var.run();
        }
    }
}
