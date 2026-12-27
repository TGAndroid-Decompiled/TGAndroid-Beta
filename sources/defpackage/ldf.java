package defpackage;

import java.lang.ref.WeakReference;
public final class ldf extends hch {
    public final WeakReference a;

    public ldf(mdf mdfVar) {
        this.a = new WeakReference(mdfVar);
    }

    @Override
    public final void a() {
        mdf mdfVar = (mdf) this.a.get();
        if (mdfVar == null) {
            return;
        }
        mdfVar.h();
    }
}
