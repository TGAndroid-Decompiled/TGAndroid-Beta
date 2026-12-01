package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class ou2 implements zca {
    public final AtomicReference a;

    public ou2(fda fdaVar) {
        this.a = new AtomicReference(fdaVar);
    }

    @Override
    public final Iterator iterator() {
        zca zcaVar = (zca) this.a.getAndSet(null);
        if (zcaVar != null) {
            return zcaVar.iterator();
        }
        nmb.g("This sequence can be consumed only once.");
        return null;
    }
}
