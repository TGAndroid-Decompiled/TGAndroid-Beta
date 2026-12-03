package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class iv2 implements sda {
    public final AtomicReference a;

    public iv2(yda ydaVar) {
        this.a = new AtomicReference(ydaVar);
    }

    @Override
    public final Iterator iterator() {
        sda sdaVar = (sda) this.a.getAndSet(null);
        if (sdaVar != null) {
            return sdaVar.iterator();
        }
        knb.g("This sequence can be consumed only once.");
        return null;
    }
}
