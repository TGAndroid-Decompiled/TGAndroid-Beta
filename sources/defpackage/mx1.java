package defpackage;

import android.view.ViewTreeObserver;
public final class mx1 implements ViewTreeObserver.OnDrawListener {
    public final ioa a;
    public final naa b;

    public mx1(ioa ioaVar, naa naaVar) {
        this.a = ioaVar;
        this.b = naaVar;
    }

    @Override
    public final void onDraw() {
        ioa ioaVar = this.a;
        ioaVar.post(new qn1(this, ioaVar, this.b, (byte) 10));
    }
}
