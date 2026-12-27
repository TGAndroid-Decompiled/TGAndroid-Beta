package defpackage;

import org.telegram.ui.PhotoViewer;
public final class rs8 extends lt4 {
    public final qs8 e;
    public final PhotoViewer f;

    public rs8(PhotoViewer photoViewer, qs8 qs8Var) {
        super(false);
        this.f = photoViewer;
        this.e = qs8Var;
    }

    @Override
    public final CharSequence d() {
        PhotoViewer photoViewer = this.f;
        int[] iArr = photoViewer.p3;
        String str = qo6.G(iArr[0], "Minutes", new Object[0]) + ' ' + qo6.G(iArr[1], "Seconds", new Object[0]);
        int[] iArr2 = photoViewer.q3;
        return qo6.a0("AccDescrPlayerDuration", null, 2131754801, str, qo6.G(iArr2[0], "Minutes", new Object[0]) + ' ' + qo6.G(iArr2[1], "Seconds", new Object[0]));
    }

    @Override
    public final float k() {
        return this.f.t3.c();
    }

    @Override
    public final void l(float f) {
        this.e.n1(f);
        PhotoViewer photoViewer = this.f;
        photoViewer.t3.h(false, f);
        photoViewer.u3.invalidate();
    }
}
