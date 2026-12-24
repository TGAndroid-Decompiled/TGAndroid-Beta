package defpackage;

import org.telegram.ui.PhotoViewer;
public final class im8 extends so4 {
    public final hm8 e;
    public final PhotoViewer f;

    public im8(PhotoViewer photoViewer, hm8 hm8Var) {
        super(false);
        this.f = photoViewer;
        this.e = hm8Var;
    }

    @Override
    public final CharSequence d() {
        PhotoViewer photoViewer = this.f;
        int[] iArr = photoViewer.m3;
        String str = wi6.G(iArr[0], "Minutes", new Object[0]) + ' ' + wi6.G(iArr[1], "Seconds", new Object[0]);
        int[] iArr2 = photoViewer.n3;
        return wi6.a0("AccDescrPlayerDuration", null, 2131754801, str, wi6.G(iArr2[0], "Minutes", new Object[0]) + ' ' + wi6.G(iArr2[1], "Seconds", new Object[0]));
    }

    @Override
    public final float k() {
        return this.f.q3.c();
    }

    @Override
    public final void l(float f) {
        this.e.c(f);
        PhotoViewer photoViewer = this.f;
        photoViewer.q3.h(false, f);
        photoViewer.r3.invalidate();
    }
}
