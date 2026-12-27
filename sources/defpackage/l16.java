package defpackage;

import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedHashSet;
public final class l16 implements tx7 {
    public final pv7 a;
    public final LinkedHashSet b = new LinkedHashSet();

    public l16(pv7 pv7Var) {
        this.a = pv7Var;
    }

    @Override
    public final void close() {
        Iterator it = this.b.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            pv7 pv7Var = this.a;
            if (hasNext) {
                pv7Var.g((kt7) it.next());
            } else {
                pv7Var.close();
                return;
            }
        }
    }

    @Override
    public final void g(kt7 kt7Var) {
        if (f2h.a(kt7Var)) {
            this.b.add(kt7Var);
        }
    }

    @Override
    public final void h(int i, ByteBuffer byteBuffer, r31 r31Var) {
        this.a.h(i, byteBuffer, r31Var);
    }

    @Override
    public final int k(cx4 cx4Var) {
        pv7 pv7Var = this.a;
        int k = pv7Var.k(cx4Var);
        if (vt7.m(cx4Var.t)) {
            pv7Var.g(new qv7(cx4Var.G));
        }
        return k;
    }
}
