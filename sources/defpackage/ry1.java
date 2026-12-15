package defpackage;

import android.view.ViewTreeObserver;
public final class ry1 implements ViewTreeObserver.OnDrawListener {
    public final jva a;
    public final wga b;

    public ry1(jva jvaVar, wga wgaVar) {
        this.a = jvaVar;
        this.b = wgaVar;
    }

    @Override
    public final void onDraw() {
        jva jvaVar = this.a;
        jvaVar.post(new ip1(this, jvaVar, this.b, (byte) 7));
    }
}
