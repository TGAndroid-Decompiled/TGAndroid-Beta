package defpackage;

import java.util.AbstractCollection;
import java.util.Iterator;
public final class o16 extends as4 {
    public final AbstractCollection a;
    public final ut8 b;

    public o16(AbstractCollection abstractCollection, ut8 ut8Var) {
        this.a = abstractCollection;
        this.b = ut8Var;
    }

    @Override
    public final Iterator iterator() {
        Iterator it = this.a.iterator();
        it.getClass();
        return new p16(it, this.b);
    }
}
