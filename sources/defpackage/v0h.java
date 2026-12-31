package defpackage;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;
public final class v0h extends PhantomReference {
    public final Set a;
    public final yw b;

    public v0h(yi2 yi2Var, ReferenceQueue referenceQueue, Set set, yw ywVar) {
        super(yi2Var, referenceQueue);
        this.a = set;
        this.b = ywVar;
    }
}
