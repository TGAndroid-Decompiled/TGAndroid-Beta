package defpackage;

import org.telegram.ui.PhotoViewer;
public final class lj8 extends do4 {
    public final fj4 e;
    public final PhotoViewer f;

    public lj8(PhotoViewer photoViewer, fj4 fj4Var) {
        super(false);
        this.f = photoViewer;
        this.e = fj4Var;
    }

    @Override
    public final CharSequence d() {
        PhotoViewer photoViewer = this.f;
        int[] iArr = photoViewer.m3;
        String str = jh6.G(iArr[0], "Minutes", new Object[0]) + ' ' + jh6.G(iArr[1], "Seconds", new Object[0]);
        int[] iArr2 = photoViewer.n3;
        return jh6.a0("AccDescrPlayerDuration", null, 2131754801, str, jh6.G(iArr2[0], "Minutes", new Object[0]) + ' ' + jh6.G(iArr2[1], "Seconds", new Object[0]));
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
