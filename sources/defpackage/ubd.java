package defpackage;

import java.lang.ref.WeakReference;
public final class ubd extends k9f {
    public final WeakReference a;

    public ubd(vbd vbdVar) {
        this.a = new WeakReference(vbdVar);
    }

    @Override
    public final void a() {
        vbd vbdVar = (vbd) this.a.get();
        if (vbdVar == null) {
            return;
        }
        vbdVar.g();
    }
}
