package defpackage;

import android.view.ViewTreeObserver;
public final class ry1 implements ViewTreeObserver.OnDrawListener {
    public final bua a;
    public final rfa b;

    public ry1(bua buaVar, rfa rfaVar) {
        this.a = buaVar;
        this.b = rfaVar;
    }

    @Override
    public final void onDraw() {
        bua buaVar = this.a;
        buaVar.post(new wo1(this, buaVar, this.b, (byte) 9));
    }
}
