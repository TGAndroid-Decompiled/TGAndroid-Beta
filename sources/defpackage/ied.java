package defpackage;

import java.lang.ref.WeakReference;
public final class ied extends ccf {
    public final WeakReference a;

    public ied(jed jedVar) {
        this.a = new WeakReference(jedVar);
    }

    @Override
    public final void a() {
        jed jedVar = (jed) this.a.get();
        if (jedVar == null) {
            return;
        }
        jedVar.g();
    }
}
