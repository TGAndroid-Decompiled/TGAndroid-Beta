package defpackage;

import android.graphics.drawable.Drawable;
import android.view.ViewPropertyAnimator;
import org.telegram.ui.PhotoViewer;
public final class ff8 implements sc8 {
    public final PhotoViewer a;

    public ff8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        boolean z;
        int i;
        rcb rcbVar;
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.p7 == null) {
            return;
        }
        pkc pkcVar = photoViewer.l7;
        boolean z2 = false;
        if (pkcVar != null && (rcbVar = pkcVar.b) != null && rcbVar.f != null) {
            z = true;
        } else {
            z = false;
        }
        if (z && pkcVar.d) {
            z2 = true;
        }
        photoViewer.p0.Q(126, z);
        photoViewer.q7.a(z2, true);
        a8 a8Var = photoViewer.p7;
        if (z2) {
            i = 2131743233;
        } else {
            i = 2131743234;
        }
        a8Var.setSubtext(ve6.M0(i, null));
    }

    public final void b(boolean z) {
        float f;
        boolean z2 = !z;
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.W0.isClickable() != z2) {
            photoViewer.W0.setClickable(z2);
            photoViewer.W0.setVisibility(0);
            photoViewer.W0.clearAnimation();
            ViewPropertyAnimator animate = photoViewer.W0.animate();
            if (!z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animate.alpha(f).setInterpolator(q53.f).setDuration(150L).withEndAction(new a88((byte) 1, photoViewer, z2));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        okc okcVar = photoViewer.G2;
        if (okcVar == null) {
            return;
        }
        okcVar.o0(((float) okcVar.U()) * photoViewer.C8);
        photoViewer.G2.f0();
        photoViewer.Y7.setProgress(photoViewer.C8);
        photoViewer.m();
        a78 a78Var = new a78(this, (byte) 17);
        photoViewer.I2 = a78Var;
        gl.e3(a78Var, 860L);
    }
}
