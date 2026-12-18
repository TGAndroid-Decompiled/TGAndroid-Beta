package defpackage;

import java.util.LinkedHashSet;
public final class h74 implements Runnable {
    public final i74 a;

    public h74(i74 i74Var) {
        this.a = i74Var;
    }

    public final boolean a() {
        return this.a.J.c0.J;
    }

    @Override
    public final void run() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str = this.a.w;
        s34 s34Var = new s34(this, str, (byte) 5);
        if (m14.d(str)) {
            lkb.K3.c(ztc.w0, str, new py1(linkedHashSet, s34Var, (byte) 18));
        } else {
            s34Var.run();
        }
    }
}
