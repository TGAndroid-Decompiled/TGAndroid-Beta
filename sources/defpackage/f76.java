package defpackage;

import java.util.AbstractCollection;
import java.util.Iterator;
public final class f76 extends xv4 {
    public final AbstractCollection a;
    public final n09 b;

    public f76(AbstractCollection abstractCollection, n09 n09Var) {
        this.a = abstractCollection;
        this.b = n09Var;
    }

    @Override
    public final Iterator iterator() {
        Iterator it = this.a.iterator();
        it.getClass();
        return new g76(it, this.b);
    }
}
