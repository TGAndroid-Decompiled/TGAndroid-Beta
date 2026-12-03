package defpackage;

import java.util.Iterator;
public final class jy5 extends u8c {
    public final vu4 b;

    public jy5(Iterator it, vu4 vu4Var) {
        super(it);
        this.b = vu4Var;
    }

    @Override
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
