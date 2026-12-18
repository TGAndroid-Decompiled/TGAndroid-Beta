package defpackage;

import java.lang.ref.WeakReference;
public final class srd extends iqf {
    public final WeakReference a;

    public srd(trd trdVar) {
        this.a = new WeakReference(trdVar);
    }

    @Override
    public final void a() {
        trd trdVar = (trd) this.a.get();
        if (trdVar == null) {
            return;
        }
        trdVar.i();
    }
}
