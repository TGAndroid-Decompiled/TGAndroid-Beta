package defpackage;

import java.util.Iterator;
public final class p76 extends vnc {
    public final m15 b;

    public p76(Iterator it, m15 m15Var) {
        super(it);
        this.b = m15Var;
    }

    @Override
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
