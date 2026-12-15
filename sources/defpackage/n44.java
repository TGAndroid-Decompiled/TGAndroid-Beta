package defpackage;

import java.util.LinkedHashSet;
public final class n44 implements Runnable {
    public final o44 a;

    public n44(o44 o44Var) {
        this.a = o44Var;
    }

    @Override
    public final void run() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str = this.a.w;
        z24 z24Var = new z24(this, str, (byte) 3);
        if (qy3.d(str)) {
            qcb.H3.c(dlc.t0, str, new ux1(linkedHashSet, z24Var, (byte) 18));
        } else {
            z24Var.run();
        }
    }
}
