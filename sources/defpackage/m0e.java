package defpackage;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;
public final class m0e extends PhantomReference {
    public final Set a;
    public final kw b;

    public m0e(jk2 jk2Var, ReferenceQueue referenceQueue, Set set, kw kwVar) {
        super(jk2Var, referenceQueue);
        this.a = set;
        this.b = kwVar;
    }
}
