package defpackage;

import android.view.ViewTreeObserver;
public final class my1 implements ViewTreeObserver.OnDrawListener {
    public final rva a;
    public final vha b;

    public my1(rva rvaVar, vha vhaVar) {
        this.a = rvaVar;
        this.b = vhaVar;
    }

    @Override
    public final void onDraw() {
        rva rvaVar = this.a;
        rvaVar.post(new ip1(this, rvaVar, this.b, (byte) 8));
    }
}
