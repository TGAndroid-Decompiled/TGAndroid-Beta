package defpackage;

import java.lang.ref.WeakReference;
public final class fud extends vsf {
    public final WeakReference a;

    public fud(gud gudVar) {
        this.a = new WeakReference(gudVar);
    }

    @Override
    public final void a() {
        gud gudVar = (gud) this.a.get();
        if (gudVar == null) {
            return;
        }
        gudVar.h();
    }
}
