package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class hx2 implements cpa {
    public final AtomicReference a;

    public hx2(lpa lpaVar) {
        this.a = new AtomicReference(lpaVar);
    }

    @Override
    public final Iterator iterator() {
        cpa cpaVar = (cpa) this.a.getAndSet(null);
        if (cpaVar != null) {
            return cpaVar.iterator();
        }
        wzb.b("This sequence can be consumed only once.");
        return null;
    }
}
