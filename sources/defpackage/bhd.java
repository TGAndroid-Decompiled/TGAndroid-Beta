package defpackage;

import java.lang.ref.WeakReference;
public final class bhd extends aff {
    public final WeakReference a;

    public bhd(chd chdVar) {
        this.a = new WeakReference(chdVar);
    }

    @Override
    public final void a() {
        chd chdVar = (chd) this.a.get();
        if (chdVar == null) {
            return;
        }
        chdVar.j();
    }
}
