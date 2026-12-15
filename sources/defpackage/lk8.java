package defpackage;

import org.telegram.ui.PhotoViewer;
public final class lk8 extends ro4 {
    public final vl4 e;
    public final PhotoViewer f;

    public lk8(PhotoViewer photoViewer, vl4 vl4Var) {
        super(false);
        this.f = photoViewer;
        this.e = vl4Var;
    }

    @Override
    public final CharSequence d() {
        PhotoViewer photoViewer = this.f;
        int[] iArr = photoViewer.m3;
        String str = fi6.G(iArr[0], "Minutes", new Object[0]) + ' ' + fi6.G(iArr[1], "Seconds", new Object[0]);
        int[] iArr2 = photoViewer.n3;
        return fi6.a0("AccDescrPlayerDuration", null, 2131754801, str, fi6.G(iArr2[0], "Minutes", new Object[0]) + ' ' + fi6.G(iArr2[1], "Seconds", new Object[0]));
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
