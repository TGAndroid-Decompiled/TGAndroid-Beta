package defpackage;

import android.view.ViewTreeObserver;
public final class ly1 implements ViewTreeObserver.OnDrawListener {
    public final ysa a;
    public final tea b;

    public ly1(ysa ysaVar, tea teaVar) {
        this.a = ysaVar;
        this.b = teaVar;
    }

    @Override
    public final void onDraw() {
        ysa ysaVar = this.a;
        ysaVar.post(new no1(this, ysaVar, this.b, (byte) 10));
    }
}
