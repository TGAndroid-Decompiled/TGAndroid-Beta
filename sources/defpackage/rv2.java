package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class rv2 implements fga {
    public final AtomicReference a;

    public rv2(lga lgaVar) {
        this.a = new AtomicReference(lgaVar);
    }

    @Override
    public final Iterator iterator() {
        fga fgaVar = (fga) this.a.getAndSet(null);
        if (fgaVar != null) {
            return fgaVar.iterator();
        }
        bqb.d("This sequence can be consumed only once.");
        return null;
    }
}
