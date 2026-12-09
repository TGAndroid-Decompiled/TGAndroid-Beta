package defpackage;

import android.graphics.drawable.Drawable;
import android.view.ViewPropertyAnimator;
import org.telegram.ui.PhotoViewer;
public final class pi8 implements dg8 {
    public final PhotoViewer a;

    public pi8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        boolean z;
        int i;
        egb egbVar;
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.p7 == null) {
            return;
        }
        eoc eocVar = photoViewer.l7;
        boolean z2 = false;
        if (eocVar != null && (egbVar = eocVar.b) != null && egbVar.f != null) {
            z = true;
        } else {
            z = false;
        }
        if (z && eocVar.d) {
            z2 = true;
        }
        photoViewer.p0.Q(126, z);
        photoViewer.q7.a(z2, true);
        c8 c8Var = photoViewer.p7;
        if (z2) {
            i = 2131743174;
        } else {
            i = 2131743175;
        }
        c8Var.setSubtext(kh6.M0(i, null));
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
            animate.alpha(f).setInterpolator(t63.f).setDuration(150L).withEndAction(new lb8((byte) 1, photoViewer, z2));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        doc docVar = photoViewer.G2;
        if (docVar == null) {
            return;
        }
        docVar.o0(((float) docVar.U()) * photoViewer.D8);
        photoViewer.G2.f0();
        photoViewer.Z7.setProgress(photoViewer.D8);
        photoViewer.n();
        o28 o28Var = new o28(this, (byte) 28);
        photoViewer.I2 = o28Var;
        bm.g3(o28Var, 860L);
    }
}
