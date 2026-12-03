package defpackage;

import android.view.ViewTreeObserver;
public final class ly1 implements ViewTreeObserver.OnDrawListener {
    public final lra a;
    public final lda b;

    public ly1(lra lraVar, lda ldaVar) {
        this.a = lraVar;
        this.b = ldaVar;
    }

    @Override
    public final void onDraw() {
        lra lraVar = this.a;
        lraVar.post(new po1(this, lraVar, this.b, (byte) 10));
    }
}
