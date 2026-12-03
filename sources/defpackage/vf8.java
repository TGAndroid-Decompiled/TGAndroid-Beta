package defpackage;

import android.graphics.drawable.Drawable;
import android.view.ViewPropertyAnimator;
import org.telegram.ui.PhotoViewer;
public final class vf8 implements jd8 {
    public final PhotoViewer a;

    public vf8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        boolean z;
        int i;
        ldb ldbVar;
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.p7 == null) {
            return;
        }
        nlc nlcVar = photoViewer.l7;
        boolean z2 = false;
        if (nlcVar != null && (ldbVar = nlcVar.b) != null && ldbVar.f != null) {
            z = true;
        } else {
            z = false;
        }
        if (z && nlcVar.d) {
            z2 = true;
        }
        photoViewer.p0.Q(126, z);
        photoViewer.q7.a(z2, true);
        a8 a8Var = photoViewer.p7;
        if (z2) {
            i = 2131743225;
        } else {
            i = 2131743226;
        }
        a8Var.setSubtext(qf6.M0(i, null));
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
            animate.alpha(f).setInterpolator(k63.f).setDuration(150L).withEndAction(new r88((byte) 1, photoViewer, z2));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        mlc mlcVar = photoViewer.G2;
        if (mlcVar == null) {
            return;
        }
        mlcVar.o0(((float) mlcVar.U()) * photoViewer.C8);
        photoViewer.G2.f0();
        photoViewer.Y7.setProgress(photoViewer.C8);
        photoViewer.m();
        v58 v58Var = new v58(this, (byte) 19);
        photoViewer.I2 = v58Var;
        pl.f3(v58Var, 860L);
    }
}
