package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class bw2 implements fha {
    public final AtomicReference a;

    public bw2(lha lhaVar) {
        this.a = new AtomicReference(lhaVar);
    }

    @Override
    public final Iterator iterator() {
        fha fhaVar = (fha) this.a.getAndSet(null);
        if (fhaVar != null) {
            return fhaVar.iterator();
        }
        prb.b("This sequence can be consumed only once.");
        return null;
    }
}
