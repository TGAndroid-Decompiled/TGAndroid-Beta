package defpackage;

import java.lang.ref.WeakReference;
public final class p7g extends t6i {
    public final WeakReference a;

    public p7g(q7g q7gVar) {
        this.a = new WeakReference(q7gVar);
    }

    @Override
    public final void a() {
        q7g q7gVar = (q7g) this.a.get();
        if (q7gVar == null) {
            return;
        }
        q7gVar.g();
    }
}
