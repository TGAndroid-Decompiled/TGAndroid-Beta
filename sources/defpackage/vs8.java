package defpackage;

import org.telegram.ui.PhotoViewer;
public final class vs8 extends st4 {
    public final zp8 e;
    public final PhotoViewer f;

    public vs8(PhotoViewer photoViewer, zp8 zp8Var) {
        super(false);
        this.f = photoViewer;
        this.e = zp8Var;
    }

    @Override
    public final CharSequence d() {
        PhotoViewer photoViewer = this.f;
        int[] iArr = photoViewer.p3;
        String str = xo6.G(iArr[0], "Minutes", new Object[0]) + ' ' + xo6.G(iArr[1], "Seconds", new Object[0]);
        int[] iArr2 = photoViewer.q3;
        return xo6.a0("AccDescrPlayerDuration", null, 2131754801, str, xo6.G(iArr2[0], "Minutes", new Object[0]) + ' ' + xo6.G(iArr2[1], "Seconds", new Object[0]));
    }

    @Override
    public final float k() {
        return this.f.t3.c();
    }

    @Override
    public final void l(float f) {
        this.e.Q(f);
        PhotoViewer photoViewer = this.f;
        photoViewer.t3.h(false, f);
        photoViewer.u3.invalidate();
    }
}
