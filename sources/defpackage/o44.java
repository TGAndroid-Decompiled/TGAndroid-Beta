package defpackage;

import java.util.LinkedHashSet;
public final class o44 implements Runnable {
    public final p44 a;

    public o44(p44 p44Var) {
        this.a = p44Var;
    }

    @Override
    public final void run() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str = this.a.w;
        a34 a34Var = new a34(this, str, (byte) 3);
        if (ry3.d(str)) {
            tcb.H3.c(ilc.t0, str, new ux1(linkedHashSet, a34Var, (byte) 18));
        } else {
            a34Var.run();
        }
    }
}
