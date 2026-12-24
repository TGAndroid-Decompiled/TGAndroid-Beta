package defpackage;

import android.view.ViewTreeObserver;
public final class ky1 implements ViewTreeObserver.OnDrawListener {
    public final oxa a;
    public final yia b;

    public ky1(oxa oxaVar, yia yiaVar) {
        this.a = oxaVar;
        this.b = yiaVar;
    }

    @Override
    public final void onDraw() {
        oxa oxaVar = this.a;
        oxaVar.post(new op1(this, oxaVar, this.b, (byte) 7));
    }
}
