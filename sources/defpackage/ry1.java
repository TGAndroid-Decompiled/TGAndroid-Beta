package defpackage;

import android.view.ViewTreeObserver;
public final class ry1 implements ViewTreeObserver.OnDrawListener {
    public final pva a;
    public final cha b;

    public ry1(pva pvaVar, cha chaVar) {
        this.a = pvaVar;
        this.b = chaVar;
    }

    @Override
    public final void onDraw() {
        pva pvaVar = this.a;
        pvaVar.post(new ip1(this, pvaVar, this.b, (byte) 7));
    }
}
