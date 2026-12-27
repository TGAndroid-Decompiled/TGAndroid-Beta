package defpackage;

import java.util.LinkedHashSet;
public final class i84 implements Runnable {
    public final j84 a;

    public i84(j84 j84Var) {
        this.a = j84Var;
    }

    @Override
    public final void run() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str = this.a.w;
        e34 e34Var = new e34(this, str, (byte) 6);
        if (p24.d(str)) {
            bmb.J3.c(mfe.w0, str, new pw1(linkedHashSet, e34Var, (byte) 20));
        } else {
            e34Var.run();
        }
    }
}
