package defpackage;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;
public final class htg extends PhantomReference {
    public final Set a;
    public final bx b;

    public htg(kk2 kk2Var, ReferenceQueue referenceQueue, Set set, bx bxVar) {
        super(kk2Var, referenceQueue);
        this.a = set;
        this.b = bxVar;
    }
}
