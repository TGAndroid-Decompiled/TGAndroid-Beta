package defpackage;

import android.view.ViewTreeObserver;
public final class l02 implements ViewTreeObserver.OnDrawListener {
    public final g4b a;
    public final npa b;

    public l02(g4b g4bVar, npa npaVar) {
        this.a = g4bVar;
        this.b = npaVar;
    }

    @Override
    public final void onDraw() {
        g4b g4bVar = this.a;
        g4bVar.post(new hr1(this, g4bVar, this.b, (byte) 7));
    }
}
