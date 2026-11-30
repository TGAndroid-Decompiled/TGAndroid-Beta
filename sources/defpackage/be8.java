package defpackage;

import android.graphics.drawable.Drawable;
import android.view.ViewPropertyAnimator;
import org.telegram.ui.PhotoViewer;
public final class be8 implements ob8 {
    public final PhotoViewer a;

    public be8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        boolean z;
        int i;
        nbb nbbVar;
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.p7 == null) {
            return;
        }
        kjc kjcVar = photoViewer.l7;
        boolean z2 = false;
        if (kjcVar != null && (nbbVar = kjcVar.b) != null && nbbVar.f != null) {
            z = true;
        } else {
            z = false;
        }
        if (z && kjcVar.d) {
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
        a8Var.setSubtext(xd6.M0(i, null));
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
            animate.alpha(f).setInterpolator(v43.f).setDuration(150L).withEndAction(new x68((byte) 1, photoViewer, z2));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        jjc jjcVar = photoViewer.G2;
        if (jjcVar == null) {
            return;
        }
        jjcVar.o0(((float) jjcVar.U()) * photoViewer.C8);
        photoViewer.G2.f0();
        photoViewer.Y7.setProgress(photoViewer.C8);
        photoViewer.m();
        a68 a68Var = new a68(this, (byte) 16);
        photoViewer.I2 = a68Var;
        hl.e3(a68Var, 860L);
    }
}
