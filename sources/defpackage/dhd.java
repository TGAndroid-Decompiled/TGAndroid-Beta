package defpackage;

import java.lang.ref.WeakReference;
public final class dhd extends cff {
    public final WeakReference a;

    public dhd(ehd ehdVar) {
        this.a = new WeakReference(ehdVar);
    }

    @Override
    public final void a() {
        ehd ehdVar = (ehd) this.a.get();
        if (ehdVar == null) {
            return;
        }
        ehdVar.j();
    }
}
