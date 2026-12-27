package defpackage;

import android.view.ViewTreeObserver;
public final class g02 implements ViewTreeObserver.OnDrawListener {
    public final y4b a;
    public final fqa b;

    public g02(y4b y4bVar, fqa fqaVar) {
        this.a = y4bVar;
        this.b = fqaVar;
    }

    @Override
    public final void onDraw() {
        y4b y4bVar = this.a;
        y4bVar.post(new dr1(this, y4bVar, this.b, (byte) 7));
    }
}
