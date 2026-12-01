package defpackage;

import org.telegram.ui.PhotoViewer;
public final class gg8 extends um4 {
    public final th4 e;
    public final PhotoViewer f;

    public gg8(PhotoViewer photoViewer, th4 th4Var) {
        super(false);
        this.f = photoViewer;
        this.e = th4Var;
    }

    @Override
    public final CharSequence d() {
        PhotoViewer photoViewer = this.f;
        int[] iArr = photoViewer.m3;
        String str = ue6.G(iArr[0], "Minutes", new Object[0]) + ' ' + ue6.G(iArr[1], "Seconds", new Object[0]);
        int[] iArr2 = photoViewer.n3;
        return ue6.a0("AccDescrPlayerDuration", null, 2131754801, str, ue6.G(iArr2[0], "Minutes", new Object[0]) + ' ' + ue6.G(iArr2[1], "Seconds", new Object[0]));
    }

    @Override
    public final float k() {
        return this.f.q3.c();
    }

    @Override
    public final void l(float f) {
        this.e.g(f);
        PhotoViewer photoViewer = this.f;
        photoViewer.q3.h(false, f);
        photoViewer.r3.invalidate();
    }
}
