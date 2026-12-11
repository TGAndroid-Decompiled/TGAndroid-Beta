package defpackage;

import java.lang.ref.WeakReference;
public final class afd extends ucf {
    public final WeakReference a;

    public afd(bfd bfdVar) {
        this.a = new WeakReference(bfdVar);
    }

    @Override
    public final void a() {
        bfd bfdVar = (bfd) this.a.get();
        if (bfdVar == null) {
            return;
        }
        bfdVar.g();
    }
}
