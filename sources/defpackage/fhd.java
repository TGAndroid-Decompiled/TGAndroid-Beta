package defpackage;

import java.lang.ref.WeakReference;
public final class fhd extends eff {
    public final WeakReference a;

    public fhd(ghd ghdVar) {
        this.a = new WeakReference(ghdVar);
    }

    @Override
    public final void a() {
        ghd ghdVar = (ghd) this.a.get();
        if (ghdVar == null) {
            return;
        }
        ghdVar.j();
    }
}
