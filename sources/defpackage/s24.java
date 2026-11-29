package defpackage;

import java.util.LinkedHashSet;
public final class s24 implements Runnable {
    public final t24 a;

    public s24(t24 t24Var) {
        this.a = t24Var;
    }

    @Override
    public final void run() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str = this.a.w;
        lx3 lx3Var = new lx3(this, str, (byte) 6);
        if (uw3.d(str)) {
            p5b.G3.c(aec.t0, str, new ox1(linkedHashSet, lx3Var, (byte) 18));
        } else {
            lx3Var.run();
        }
    }
}
