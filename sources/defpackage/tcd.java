package defpackage;

import java.lang.ref.WeakReference;
public final class tcd extends kaf {
    public final WeakReference a;

    public tcd(ucd ucdVar) {
        this.a = new WeakReference(ucdVar);
    }

    @Override
    public final void a() {
        ucd ucdVar = (ucd) this.a.get();
        if (ucdVar == null) {
            return;
        }
        ucdVar.h();
    }
}
