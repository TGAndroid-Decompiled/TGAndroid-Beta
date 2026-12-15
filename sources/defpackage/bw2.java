package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class bw2 implements gha {
    public final AtomicReference a;

    public bw2(mha mhaVar) {
        this.a = new AtomicReference(mhaVar);
    }

    @Override
    public final Iterator iterator() {
        gha ghaVar = (gha) this.a.getAndSet(null);
        if (ghaVar != null) {
            return ghaVar.iterator();
        }
        trb.b("This sequence can be consumed only once.");
        return null;
    }
}
