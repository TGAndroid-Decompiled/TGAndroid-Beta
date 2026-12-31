package defpackage;

import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedHashSet;
public final class ns5 implements pn7 {
    public final ll7 a;
    public final LinkedHashSet b = new LinkedHashSet();

    public ns5(ll7 ll7Var) {
        this.a = ll7Var;
    }

    @Override
    public final void close() {
        Iterator it = this.b.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            ll7 ll7Var = this.a;
            if (hasNext) {
                ll7Var.g((gj7) it.next());
            } else {
                ll7Var.close();
                return;
            }
        }
    }

    @Override
    public final void g(gj7 gj7Var) {
        if (w4i.a(gj7Var)) {
            this.b.add(gj7Var);
        }
    }

    @Override
    public final void h(int i, ByteBuffer byteBuffer, e21 e21Var) {
        this.a.h(i, byteBuffer, e21Var);
    }

    @Override
    public final int k(qq4 qq4Var) {
        ll7 ll7Var = this.a;
        int k = ll7Var.k(qq4Var);
        if (rj7.m(qq4Var.t)) {
            ll7Var.g(new ml7(qq4Var.G));
        }
        return k;
    }
}
