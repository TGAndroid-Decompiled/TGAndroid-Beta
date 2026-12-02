package defpackage;

import android.view.ViewTreeObserver;
public final class ly1 implements ViewTreeObserver.OnDrawListener {
    public final mra a;
    public final mda b;

    public ly1(mra mraVar, mda mdaVar) {
        this.a = mraVar;
        this.b = mdaVar;
    }

    @Override
    public final void onDraw() {
        mra mraVar = this.a;
        mraVar.post(new po1(this, mraVar, this.b, (byte) 10));
    }
}
