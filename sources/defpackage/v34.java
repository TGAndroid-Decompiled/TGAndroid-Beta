package defpackage;

import java.util.LinkedHashSet;
public final class v34 implements Runnable {
    public final w34 a;

    public v34(w34 w34Var) {
        this.a = w34Var;
    }

    @Override
    public final void run() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str = this.a.w;
        h24 h24Var = new h24(this, str, (byte) 4);
        if (yx3.d(str)) {
            jab.H3.c(uic.t0, str, new yy1(linkedHashSet, h24Var, (byte) 17));
        } else {
            h24Var.run();
        }
    }
}
