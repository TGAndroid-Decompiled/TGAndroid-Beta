package defpackage;

import android.view.ViewTreeObserver;
public final class my1 implements ViewTreeObserver.OnDrawListener {
    public final mra a;
    public final mda b;

    public my1(mra mraVar, mda mdaVar) {
        this.a = mraVar;
        this.b = mdaVar;
    }

    @Override
    public final void onDraw() {
        mra mraVar = this.a;
        mraVar.post(new ko1(this, mraVar, this.b, (byte) 10));
    }
}
