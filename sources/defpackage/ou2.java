package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class ou2 implements cda {
    public final AtomicReference a;

    public ou2(ida idaVar) {
        this.a = new AtomicReference(idaVar);
    }

    @Override
    public final Iterator iterator() {
        cda cdaVar = (cda) this.a.getAndSet(null);
        if (cdaVar != null) {
            return cdaVar.iterator();
        }
        qmb.g("This sequence can be consumed only once.");
        return null;
    }
}
