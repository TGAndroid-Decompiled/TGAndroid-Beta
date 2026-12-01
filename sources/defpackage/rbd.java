package defpackage;

import java.lang.ref.WeakReference;
public final class rbd extends h9f {
    public final WeakReference a;

    public rbd(sbd sbdVar) {
        this.a = new WeakReference(sbdVar);
    }

    @Override
    public final void a() {
        sbd sbdVar = (sbd) this.a.get();
        if (sbdVar == null) {
            return;
        }
        sbdVar.g();
    }
}
