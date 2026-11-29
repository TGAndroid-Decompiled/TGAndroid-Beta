package defpackage;

import android.view.ViewTreeObserver;
public final class ky1 implements ViewTreeObserver.OnDrawListener {
    public final qoa a;
    public final taa b;

    public ky1(qoa qoaVar, taa taaVar) {
        this.a = qoaVar;
        this.b = taaVar;
    }

    @Override
    public final void onDraw() {
        qoa qoaVar = this.a;
        qoaVar.post(new oo1(this, qoaVar, this.b, (byte) 10));
    }
}
