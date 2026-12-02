package defpackage;

import java.util.LinkedHashSet;
public final class q34 implements Runnable {
    public final r34 a;

    public q34(r34 r34Var) {
        this.a = r34Var;
    }

    @Override
    public final void run() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str = this.a.w;
        c24 c24Var = new c24(this, str, (byte) 4);
        if (sx3.d(str)) {
            n8b.G3.c(ygc.t0, str, new ty1(linkedHashSet, c24Var, (byte) 17));
        } else {
            c24Var.run();
        }
    }
}
