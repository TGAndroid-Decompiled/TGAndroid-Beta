package defpackage;

import java.util.LinkedHashSet;
public final class l44 implements Runnable {
    public final m44 a;

    public l44(m44 m44Var) {
        this.a = m44Var;
    }

    @Override
    public final void run() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str = this.a.w;
        x24 x24Var = new x24(this, str, (byte) 3);
        if (oy3.d(str)) {
            ncb.H3.c(wkc.t0, str, new tx1(linkedHashSet, x24Var, (byte) 18));
        } else {
            x24Var.run();
        }
    }
}
