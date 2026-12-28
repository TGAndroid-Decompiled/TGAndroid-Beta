package defpackage;

import java.util.LinkedHashSet;
public final class t44 implements Runnable {
    public final u44 a;

    public t44(u44 u44Var) {
        this.a = u44Var;
    }

    @Override
    public final void run() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str = this.a.w;
        b04 b04Var = new b04(this, str, (byte) 6);
        if (nz3.d(str)) {
            tab.J3.c(b6f.w0, str, new av1(linkedHashSet, b04Var, (byte) 20));
        } else {
            b04Var.run();
        }
    }
}
