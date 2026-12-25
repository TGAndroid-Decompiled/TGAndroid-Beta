package defpackage;

import org.telegram.ui.PhotoViewer;
public final class vr8 extends qt4 {
    public final ap8 e;
    public final PhotoViewer f;

    public vr8(PhotoViewer photoViewer, ap8 ap8Var) {
        super(false);
        this.f = photoViewer;
        this.e = ap8Var;
    }

    @Override
    public final CharSequence d() {
        PhotoViewer photoViewer = this.f;
        int[] iArr = photoViewer.p3;
        String str = uo6.G(iArr[0], "Minutes", new Object[0]) + ' ' + uo6.G(iArr[1], "Seconds", new Object[0]);
        int[] iArr2 = photoViewer.q3;
        return uo6.a0("AccDescrPlayerDuration", null, 2131754801, str, uo6.G(iArr2[0], "Minutes", new Object[0]) + ' ' + uo6.G(iArr2[1], "Seconds", new Object[0]));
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
