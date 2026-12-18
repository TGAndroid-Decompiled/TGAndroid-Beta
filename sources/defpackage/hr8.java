package defpackage;

import org.telegram.ui.PhotoViewer;
public final class hr8 extends ms4 {
    public final kf8 e;
    public final PhotoViewer f;

    public hr8(PhotoViewer photoViewer, kf8 kf8Var) {
        super(false);
        this.f = photoViewer;
        this.e = kf8Var;
    }

    @Override
    public final CharSequence d() {
        PhotoViewer photoViewer = this.f;
        int[] iArr = photoViewer.p3;
        String str = on6.G(iArr[0], "Minutes", new Object[0]) + ' ' + on6.G(iArr[1], "Seconds", new Object[0]);
        int[] iArr2 = photoViewer.q3;
        return on6.a0("AccDescrPlayerDuration", null, 2131754801, str, on6.G(iArr2[0], "Minutes", new Object[0]) + ' ' + on6.G(iArr2[1], "Seconds", new Object[0]));
    }

    @Override
    public final float k() {
        return this.f.t3.c();
    }

    @Override
    public final void l(float f) {
        this.e.e(f);
        PhotoViewer photoViewer = this.f;
        photoViewer.t3.h(false, f);
        photoViewer.u3.invalidate();
    }
}
