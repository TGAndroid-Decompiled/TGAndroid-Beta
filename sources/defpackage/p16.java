package defpackage;

import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedHashSet;
public final class p16 implements jx7 {
    public final fv7 a;
    public final LinkedHashSet b = new LinkedHashSet();

    public p16(fv7 fv7Var) {
        this.a = fv7Var;
    }

    @Override
    public final void close() {
        Iterator it = this.b.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            fv7 fv7Var = this.a;
            if (hasNext) {
                fv7Var.g((at7) it.next());
            } else {
                fv7Var.close();
                return;
            }
        }
    }

    @Override
    public final void g(at7 at7Var) {
        if (qhf.a(at7Var)) {
            this.b.add(at7Var);
        }
    }

    @Override
    public final void h(int i, ByteBuffer byteBuffer, v31 v31Var) {
        this.a.h(i, byteBuffer, v31Var);
    }

    @Override
    public final int k(gx4 gx4Var) {
        fv7 fv7Var = this.a;
        int k = fv7Var.k(gx4Var);
        if (lt7.m(gx4Var.t)) {
            fv7Var.g(new gv7(gx4Var.G));
        }
        return k;
    }
}
