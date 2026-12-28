package defpackage;

import java.util.AbstractCollection;
import java.util.Iterator;
public final class n16 extends zr4 {
    public final AbstractCollection a;
    public final cs8 b;

    public n16(AbstractCollection abstractCollection, cs8 cs8Var) {
        this.a = abstractCollection;
        this.b = cs8Var;
    }

    @Override
    public final Iterator iterator() {
        Iterator it = this.a.iterator();
        it.getClass();
        return new o16(it, this.b);
    }
}
