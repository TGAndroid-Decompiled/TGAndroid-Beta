package defpackage;

import org.telegram.ui.PhotoViewer;
public final class eh8 extends cn4 {
    public final ag8 e;
    public final PhotoViewer f;

    public eh8(PhotoViewer photoViewer, ag8 ag8Var) {
        super(false);
        this.f = photoViewer;
        this.e = ag8Var;
    }

    @Override
    public final CharSequence d() {
        PhotoViewer photoViewer = this.f;
        int[] iArr = photoViewer.p3;
        String str = rf6.G(iArr[0], "Minutes", new Object[0]) + ' ' + rf6.G(iArr[1], "Seconds", new Object[0]);
        int[] iArr2 = photoViewer.q3;
        return rf6.a0("AccDescrPlayerDuration", null, 2131754801, str, rf6.G(iArr2[0], "Minutes", new Object[0]) + ' ' + rf6.G(iArr2[1], "Seconds", new Object[0]));
    }

    @Override
    public final float k() {
        return this.f.t3.c();
    }

    @Override
    public final void l(float f) {
        this.e.g(f);
        PhotoViewer photoViewer = this.f;
        photoViewer.t3.h(false, f);
        photoViewer.u3.invalidate();
    }
}
