package defpackage;

import android.view.ViewTreeObserver;
public final class lx1 implements ViewTreeObserver.OnDrawListener {
    public final apa a;
    public final oba b;

    public lx1(apa apaVar, oba obaVar) {
        this.a = apaVar;
        this.b = obaVar;
    }

    @Override
    public final void onDraw() {
        apa apaVar = this.a;
        apaVar.post(new qo1(this, apaVar, this.b, (byte) 8));
    }
}
