package defpackage;

import java.lang.ref.WeakReference;
public final class pkd extends iif {
    public final WeakReference a;

    public pkd(qkd qkdVar) {
        this.a = new WeakReference(qkdVar);
    }

    @Override
    public final void a() {
        qkd qkdVar = (qkd) this.a.get();
        if (qkdVar == null) {
            return;
        }
        qkdVar.h();
    }
}
