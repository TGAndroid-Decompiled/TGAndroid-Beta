package defpackage;

import java.util.AbstractCollection;
import java.util.Iterator;
public final class f66 extends zu4 {
    public final AbstractCollection a;
    public final dz8 b;

    public f66(AbstractCollection abstractCollection, dz8 dz8Var) {
        this.a = abstractCollection;
        this.b = dz8Var;
    }

    @Override
    public final Iterator iterator() {
        Iterator it = this.a.iterator();
        it.getClass();
        return new g66(it, this.b);
    }
}
