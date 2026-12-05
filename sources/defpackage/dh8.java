package defpackage;

import android.graphics.drawable.Drawable;
import android.view.ViewPropertyAnimator;
import org.telegram.ui.PhotoViewer;
public final class dh8 implements re8 {
    public final PhotoViewer a;

    public dh8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        boolean z;
        int i;
        afb afbVar;
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.p7 == null) {
            return;
        }
        cnc cncVar = photoViewer.l7;
        boolean z2 = false;
        if (cncVar != null && (afbVar = cncVar.b) != null && afbVar.f != null) {
            z = true;
        } else {
            z = false;
        }
        if (z && cncVar.d) {
            z2 = true;
        }
        photoViewer.p0.Q(126, z);
        photoViewer.q7.a(z2, true);
        b8 b8Var = photoViewer.p7;
        if (z2) {
            i = 2131743182;
        } else {
            i = 2131743183;
        }
        b8Var.setSubtext(ag6.M0(i, null));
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
            animate.alpha(f).setInterpolator(j63.f).setDuration(150L).withEndAction(new z98((byte) 1, photoViewer, z2));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        bnc bncVar = photoViewer.G2;
        if (bncVar == null) {
            return;
        }
        bncVar.o0(((float) bncVar.U()) * photoViewer.C8);
        photoViewer.G2.f0();
        photoViewer.Y7.setProgress(photoViewer.C8);
        photoViewer.n();
        s58 s58Var = new s58(this, (byte) 23);
        photoViewer.I2 = s58Var;
        pl.f3(s58Var, 860L);
    }
}
