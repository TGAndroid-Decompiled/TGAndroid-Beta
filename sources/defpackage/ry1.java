package defpackage;

import android.view.ViewTreeObserver;
public final class ry1 implements ViewTreeObserver.OnDrawListener {
    public final mva a;
    public final zga b;

    public ry1(mva mvaVar, zga zgaVar) {
        this.a = mvaVar;
        this.b = zgaVar;
    }

    @Override
    public final void onDraw() {
        mva mvaVar = this.a;
        mvaVar.post(new ip1(this, mvaVar, this.b, (byte) 7));
    }
}
