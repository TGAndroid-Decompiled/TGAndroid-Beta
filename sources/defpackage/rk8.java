package defpackage;

import org.telegram.ui.PhotoViewer;
public final class rk8 extends uo4 {
    public final yl4 e;
    public final PhotoViewer f;

    public rk8(PhotoViewer photoViewer, yl4 yl4Var) {
        super(false);
        this.f = photoViewer;
        this.e = yl4Var;
    }

    @Override
    public final CharSequence d() {
        PhotoViewer photoViewer = this.f;
        int[] iArr = photoViewer.m3;
        String str = ki6.G(iArr[0], "Minutes", new Object[0]) + ' ' + ki6.G(iArr[1], "Seconds", new Object[0]);
        int[] iArr2 = photoViewer.n3;
        return ki6.a0("AccDescrPlayerDuration", null, 2131754801, str, ki6.G(iArr2[0], "Minutes", new Object[0]) + ' ' + ki6.G(iArr2[1], "Seconds", new Object[0]));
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
