package defpackage;

import android.view.ViewTreeObserver;
public final class pz1 implements ViewTreeObserver.OnDrawListener {
    public final k3b a;
    public final woa b;

    public pz1(k3b k3bVar, woa woaVar) {
        this.a = k3bVar;
        this.b = woaVar;
    }

    @Override
    public final void onDraw() {
        k3b k3bVar = this.a;
        k3bVar.post(new hq1(this, k3bVar, this.b, (byte) 7));
    }
}
