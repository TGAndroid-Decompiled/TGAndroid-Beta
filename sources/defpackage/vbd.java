package defpackage;

import java.lang.ref.WeakReference;
public final class vbd extends l9f {
    public final WeakReference a;

    public vbd(wbd wbdVar) {
        this.a = new WeakReference(wbdVar);
    }

    @Override
    public final void a() {
        wbd wbdVar = (wbd) this.a.get();
        if (wbdVar == null) {
            return;
        }
        wbdVar.g();
    }
}
