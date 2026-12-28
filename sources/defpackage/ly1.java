package defpackage;

import android.view.ViewTreeObserver;
public final class ly1 implements ViewTreeObserver.OnDrawListener {
    public final xta a;
    public final cga b;

    public ly1(xta xtaVar, cga cgaVar) {
        this.a = xtaVar;
        this.b = cgaVar;
    }

    @Override
    public final void onDraw() {
        xta xtaVar = this.a;
        xtaVar.post(new up1(this, xtaVar, this.b, (byte) 7));
    }
}
