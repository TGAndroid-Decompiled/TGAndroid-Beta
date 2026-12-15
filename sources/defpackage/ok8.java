package defpackage;

import org.telegram.ui.PhotoViewer;
public final class ok8 extends to4 {
    public final xl4 e;
    public final PhotoViewer f;

    public ok8(PhotoViewer photoViewer, xl4 xl4Var) {
        super(false);
        this.f = photoViewer;
        this.e = xl4Var;
    }

    @Override
    public final CharSequence d() {
        PhotoViewer photoViewer = this.f;
        int[] iArr = photoViewer.m3;
        String str = hi6.G(iArr[0], "Minutes", new Object[0]) + ' ' + hi6.G(iArr[1], "Seconds", new Object[0]);
        int[] iArr2 = photoViewer.n3;
        return hi6.a0("AccDescrPlayerDuration", null, 2131754801, str, hi6.G(iArr2[0], "Minutes", new Object[0]) + ' ' + hi6.G(iArr2[1], "Seconds", new Object[0]));
    }

    @Override
    public final float k() {
        return this.f.q3.c();
    }

    @Override
    public final void l(float f) {
        this.e.f(f);
        PhotoViewer photoViewer = this.f;
        photoViewer.q3.h(false, f);
        photoViewer.r3.invalidate();
    }
}
