package defpackage;

import java.lang.ref.WeakReference;
public final class l9d extends z6f {
    public final WeakReference a;

    public l9d(m9d m9dVar) {
        this.a = new WeakReference(m9dVar);
    }

    @Override
    public final void a() {
        m9d m9dVar = (m9d) this.a.get();
        if (m9dVar == null) {
            return;
        }
        m9dVar.g();
    }
}
