package defpackage;

import android.view.ViewTreeObserver;
public final class qy1 implements ViewTreeObserver.OnDrawListener {
    public final lta a;
    public final efa b;

    public qy1(lta ltaVar, efa efaVar) {
        this.a = ltaVar;
        this.b = efaVar;
    }

    @Override
    public final void onDraw() {
        lta ltaVar = this.a;
        ltaVar.post(new to1(this, ltaVar, this.b, (byte) 10));
    }
}
