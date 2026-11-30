package defpackage;

import android.view.ViewTreeObserver;
public final class mx1 implements ViewTreeObserver.OnDrawListener {
    public final ppa a;
    public final tba b;

    public mx1(ppa ppaVar, tba tbaVar) {
        this.a = ppaVar;
        this.b = tbaVar;
    }

    @Override
    public final void onDraw() {
        ppa ppaVar = this.a;
        ppaVar.post(new qn1(this, ppaVar, this.b, (byte) 10));
    }
}
