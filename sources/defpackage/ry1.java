package defpackage;

import android.view.ViewTreeObserver;
public final class ry1 implements ViewTreeObserver.OnDrawListener {
    public final nva a;
    public final aha b;

    public ry1(nva nvaVar, aha ahaVar) {
        this.a = nvaVar;
        this.b = ahaVar;
    }

    @Override
    public final void onDraw() {
        nva nvaVar = this.a;
        nvaVar.post(new ip1(this, nvaVar, this.b, (byte) 7));
    }
}
