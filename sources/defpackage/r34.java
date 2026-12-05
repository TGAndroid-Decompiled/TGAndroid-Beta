package defpackage;

import java.util.LinkedHashSet;
public final class r34 implements Runnable {
    public final s34 a;

    public r34(s34 s34Var) {
        this.a = s34Var;
    }

    @Override
    public final void run() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str = this.a.w;
        d24 d24Var = new d24(this, str, (byte) 4);
        if (ux3.d(str)) {
            aab.G3.c(nic.t0, str, new ty1(linkedHashSet, d24Var, (byte) 17));
        } else {
            d24Var.run();
        }
    }
}
