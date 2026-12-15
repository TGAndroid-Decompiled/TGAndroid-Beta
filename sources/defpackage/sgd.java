package defpackage;

import java.lang.ref.WeakReference;
public final class sgd extends qef {
    public final WeakReference a;

    public sgd(tgd tgdVar) {
        this.a = new WeakReference(tgdVar);
    }

    @Override
    public final void a() {
        tgd tgdVar = (tgd) this.a.get();
        if (tgdVar == null) {
            return;
        }
        tgdVar.j();
    }
}
