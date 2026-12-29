package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class lv2 implements cia {
    public final AtomicReference a;

    public lv2(lia liaVar) {
        this.a = new AtomicReference(liaVar);
    }

    @Override
    public final Iterator iterator() {
        cia ciaVar = (cia) this.a.getAndSet(null);
        if (ciaVar != null) {
            return ciaVar.iterator();
        }
        rfe.b("This sequence can be consumed only once.");
        return null;
    }
}
