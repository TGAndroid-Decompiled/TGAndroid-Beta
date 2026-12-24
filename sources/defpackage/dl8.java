package defpackage;

import android.graphics.drawable.Drawable;
import android.view.ViewPropertyAnimator;
import org.telegram.ui.PhotoViewer;
public final class dl8 implements ri8 {
    public final PhotoViewer a;

    public dl8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        boolean z;
        int i;
        wjb wjbVar;
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.p7 == null) {
            return;
        }
        ftc ftcVar = photoViewer.l7;
        boolean z2 = false;
        if (ftcVar != null && (wjbVar = ftcVar.b) != null && wjbVar.f != null) {
            z = true;
        } else {
            z = false;
        }
        if (z && ftcVar.d) {
            z2 = true;
        }
        photoViewer.p0.Q(126, z);
        photoViewer.q7.a(z2, true);
        c8 c8Var = photoViewer.p7;
        if (z2) {
            i = 2131743063;
        } else {
            i = 2131743064;
        }
        c8Var.setSubtext(wi6.M0(i, null));
    }

    public final void b(boolean z) {
        float f;
        boolean z2 = !z;
        Drawable[] drawableArr = PhotoViewer.f9;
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
            animate.alpha(f).setInterpolator(a73.f).setDuration(150L).withEndAction(new n68((byte) 2, photoViewer, z2));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        ctc ctcVar = photoViewer.G2;
        if (ctcVar == null) {
            return;
        }
        ctcVar.o0(((float) ctcVar.U()) * photoViewer.D8);
        photoViewer.G2.f0();
        photoViewer.Z7.setProgress(photoViewer.D8);
        photoViewer.n();
        a58 a58Var = new a58(this, (byte) 28);
        photoViewer.I2 = a58Var;
        bm.h3(a58Var, 860L);
    }
}
