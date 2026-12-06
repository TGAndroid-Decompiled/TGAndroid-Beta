package defpackage;

import org.telegram.ui.PhotoViewer;
public final class pi8 extends zn4 {
    public final xu4 e;
    public final PhotoViewer f;

    public pi8(PhotoViewer photoViewer, xu4 xu4Var) {
        super(false);
        this.f = photoViewer;
        this.e = xu4Var;
    }

    @Override
    public final CharSequence d() {
        PhotoViewer photoViewer = this.f;
        int[] iArr = photoViewer.m3;
        String str = fg6.G(iArr[0], "Minutes", new Object[0]) + ' ' + fg6.G(iArr[1], "Seconds", new Object[0]);
        int[] iArr2 = photoViewer.n3;
        return fg6.a0("AccDescrPlayerDuration", null, 2131754801, str, fg6.G(iArr2[0], "Minutes", new Object[0]) + ' ' + fg6.G(iArr2[1], "Seconds", new Object[0]));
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
