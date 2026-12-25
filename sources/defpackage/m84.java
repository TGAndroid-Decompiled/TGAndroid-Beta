package defpackage;

import java.util.LinkedHashSet;
public final class m84 implements Runnable {
    public final n84 a;

    public m84(n84 n84Var) {
        this.a = n84Var;
    }

    @Override
    public final void run() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str = this.a.w;
        h34 h34Var = new h34(this, str, (byte) 6);
        if (s24.d(str)) {
            jlb.J3.c(yuc.w0, str, new uw1(linkedHashSet, h34Var, (byte) 20));
        } else {
            h34Var.run();
        }
    }
}
