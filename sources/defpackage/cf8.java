package defpackage;

import android.graphics.drawable.Drawable;
import android.view.ViewPropertyAnimator;
import org.telegram.ui.PhotoViewer;
public final class cf8 implements pc8 {
    public final PhotoViewer a;

    public final void a() {
        boolean z;
        int i;
        ocb ocbVar;
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.p7 == null) {
            return;
        }
        mkc mkcVar = photoViewer.l7;
        boolean z2 = false;
        if (mkcVar != null && (ocbVar = mkcVar.b) != null && ocbVar.f != null) {
            z = true;
        } else {
            z = false;
        }
        if (z && mkcVar.d) {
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
        a8Var.setSubtext(ue6.M0(i, null));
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
            animate.alpha(f).setInterpolator(q53.f).setDuration(150L).withEndAction(new x78((byte) 1, photoViewer, z2));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        lkc lkcVar = photoViewer.G2;
        if (lkcVar == null) {
            return;
        }
        lkcVar.o0(((float) lkcVar.U()) * photoViewer.C8);
        photoViewer.G2.f0();
        photoViewer.Y7.setProgress(photoViewer.C8);
        photoViewer.m();
        b58 b58Var = new b58(this, (byte) 19);
        photoViewer.I2 = b58Var;
        gl.e3(b58Var, 860L);
    }
}
