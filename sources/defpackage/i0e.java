package defpackage;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;
public final class i0e extends PhantomReference {
    public final Set a;
    public final fw b;

    public i0e(ek2 ek2Var, ReferenceQueue referenceQueue, Set set, fw fwVar) {
        super(ek2Var, referenceQueue);
        this.a = set;
        this.b = fwVar;
    }
}
