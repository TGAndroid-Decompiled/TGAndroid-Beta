package defpackage;

import java.lang.ref.WeakReference;
public final class v3g extends c3i {
    public final WeakReference a;

    public v3g(w3g w3gVar) {
        this.a = new WeakReference(w3gVar);
    }

    @Override
    public final void a() {
        w3g w3gVar = (w3g) this.a.get();
        if (w3gVar == null) {
            return;
        }
        w3gVar.g();
    }
}
