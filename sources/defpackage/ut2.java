package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class ut2 implements saa {
    public final AtomicReference a;

    public ut2(yaa yaaVar) {
        this.a = new AtomicReference(yaaVar);
    }

    @Override
    public final Iterator iterator() {
        saa saaVar = (saa) this.a.getAndSet(null);
        if (saaVar != null) {
            return saaVar.iterator();
        }
        wtb.i("This sequence can be consumed only once.");
        return null;
    }
}
