package defpackage;

import org.telegram.ui.PhotoViewer;
public final class uj8 extends eo4 {
    public final so4 e;
    public final PhotoViewer f;

    public uj8(PhotoViewer photoViewer, so4 so4Var) {
        super(false);
        this.f = photoViewer;
        this.e = so4Var;
    }

    @Override
    public final CharSequence d() {
        PhotoViewer photoViewer = this.f;
        int[] iArr = photoViewer.m3;
        String str = kh6.G(iArr[0], "Minutes", new Object[0]) + ' ' + kh6.G(iArr[1], "Seconds", new Object[0]);
        int[] iArr2 = photoViewer.n3;
        return kh6.a0("AccDescrPlayerDuration", null, 2131754801, str, kh6.G(iArr2[0], "Minutes", new Object[0]) + ' ' + kh6.G(iArr2[1], "Seconds", new Object[0]));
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
