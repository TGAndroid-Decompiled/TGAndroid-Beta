package defpackage;

import java.lang.ref.WeakReference;
public final class rad extends h8f {
    public final WeakReference a;

    public rad(sad sadVar) {
        this.a = new WeakReference(sadVar);
    }

    @Override
    public final void a() {
        sad sadVar = (sad) this.a.get();
        if (sadVar == null) {
            return;
        }
        sadVar.g();
    }
}
