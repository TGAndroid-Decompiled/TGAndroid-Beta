package defpackage;

import java.lang.ref.WeakReference;
public final class hfd extends cdf {
    public final WeakReference a;

    public hfd(ifd ifdVar) {
        this.a = new WeakReference(ifdVar);
    }

    @Override
    public final void a() {
        ifd ifdVar = (ifd) this.a.get();
        if (ifdVar == null) {
            return;
        }
        ifdVar.g();
    }
}
