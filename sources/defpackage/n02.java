package defpackage;

import android.view.ViewTreeObserver;
public final class n02 implements ViewTreeObserver.OnDrawListener {
    public final g5b a;
    public final nqa b;

    public n02(g5b g5bVar, nqa nqaVar) {
        this.a = g5bVar;
        this.b = nqaVar;
    }

    @Override
    public final void onDraw() {
        g5b g5bVar = this.a;
        g5bVar.post(new jr1(this, g5bVar, this.b, (byte) 7));
    }
}
