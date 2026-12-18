package defpackage;

import java.util.Iterator;
public final class h66 extends rlc {
    public final h05 b;

    public h66(Iterator it, h05 h05Var) {
        super(it);
        this.b = h05Var;
    }

    @Override
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
