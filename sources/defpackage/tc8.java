package defpackage;

import android.graphics.drawable.Drawable;
import android.view.ViewPropertyAnimator;
import org.telegram.ui.PhotoViewer;
public final class tc8 implements ha8 {
    public final PhotoViewer a;

    public tc8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        boolean z;
        int i;
        gab gabVar;
        Drawable[] drawableArr = PhotoViewer.d9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.o7 == null) {
            return;
        }
        cic cicVar = photoViewer.k7;
        boolean z2 = false;
        if (cicVar != null && (gabVar = cicVar.b) != null && gabVar.f != null) {
            z = true;
        } else {
            z = false;
        }
        if (z && cicVar.d) {
            z2 = true;
        }
        photoViewer.p0.Q(126, z);
        photoViewer.p7.a(z2, true);
        a8 a8Var = photoViewer.o7;
        if (z2) {
            i = 2131743233;
        } else {
            i = 2131743234;
        }
        a8Var.setSubtext(sc6.M0(i, null));
    }

    public final void b(boolean z) {
        float f;
        boolean z2 = !z;
        Drawable[] drawableArr = PhotoViewer.d9;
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
            animate.alpha(f).setInterpolator(t43.f).setDuration(150L).withEndAction(new q58((byte) 1, photoViewer, z2));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        bic bicVar = photoViewer.G2;
        if (bicVar == null) {
            return;
        }
        bicVar.o0(((float) bicVar.U()) * photoViewer.B8);
        photoViewer.G2.f0();
        photoViewer.X7.setProgress(photoViewer.B8);
        photoViewer.m();
        h58 h58Var = new h58(this, (byte) 15);
        photoViewer.I2 = h58Var;
        gl.e3(h58Var, 860L);
    }
}
