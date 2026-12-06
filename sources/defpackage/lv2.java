package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class lv2 implements kfa {
    public final AtomicReference a;

    public lv2(qfa qfaVar) {
        this.a = new AtomicReference(qfaVar);
    }

    @Override
    public final Iterator iterator() {
        kfa kfaVar = (kfa) this.a.getAndSet(null);
        if (kfaVar != null) {
            return kfaVar.iterator();
        }
        fpb.c("This sequence can be consumed only once.");
        return null;
    }
}
