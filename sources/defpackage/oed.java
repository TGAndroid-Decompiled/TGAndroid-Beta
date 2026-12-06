package defpackage;

import java.lang.ref.WeakReference;
public final class oed extends icf {
    public final WeakReference a;

    public oed(ped pedVar) {
        this.a = new WeakReference(pedVar);
    }

    @Override
    public final void a() {
        ped pedVar = (ped) this.a.get();
        if (pedVar == null) {
            return;
        }
        pedVar.g();
    }
}
