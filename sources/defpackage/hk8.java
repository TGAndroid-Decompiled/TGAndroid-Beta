package defpackage;

import org.telegram.ui.PhotoViewer;
public final class hk8 extends np4 {
    public final mk4 e;
    public final PhotoViewer f;

    public hk8(PhotoViewer photoViewer, mk4 mk4Var) {
        super(false);
        this.f = photoViewer;
        this.e = mk4Var;
    }

    @Override
    public final CharSequence d() {
        PhotoViewer photoViewer = this.f;
        int[] iArr = photoViewer.p3;
        String str = ki6.G(iArr[0], "Minutes", new Object[0]) + ' ' + ki6.G(iArr[1], "Seconds", new Object[0]);
        int[] iArr2 = photoViewer.q3;
        return ki6.a0("AccDescrPlayerDuration", null, 2131754801, str, ki6.G(iArr2[0], "Minutes", new Object[0]) + ' ' + ki6.G(iArr2[1], "Seconds", new Object[0]));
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
