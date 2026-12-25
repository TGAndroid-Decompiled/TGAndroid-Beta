package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class iy2 implements tpa {
    public final AtomicReference a;

    public iy2(cqa cqaVar) {
        this.a = new AtomicReference(cqaVar);
    }

    @Override
    public final Iterator iterator() {
        tpa tpaVar = (tpa) this.a.getAndSet(null);
        if (tpaVar != null) {
            return tpaVar.iterator();
        }
        qac.g("This sequence can be consumed only once.");
        return null;
    }
}
