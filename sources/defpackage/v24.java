package defpackage;

import java.util.LinkedHashSet;
public final class v24 implements Runnable {
    public final w24 a;

    public v24(w24 w24Var) {
        this.a = w24Var;
    }

    @Override
    public final void run() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str = this.a.w;
        h14 h14Var = new h14(this, str, (byte) 4);
        if (yw3.d(str)) {
            u7b.G3.c(dgc.t0, str, new gy1(linkedHashSet, h14Var, (byte) 17));
        } else {
            h14Var.run();
        }
    }
}
