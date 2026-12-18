package defpackage;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;
public final class jde extends PhantomReference {
    public final Set a;
    public final rw b;

    public jde(cm2 cm2Var, ReferenceQueue referenceQueue, Set set, rw rwVar) {
        super(cm2Var, referenceQueue);
        this.a = set;
        this.b = rwVar;
    }
}
