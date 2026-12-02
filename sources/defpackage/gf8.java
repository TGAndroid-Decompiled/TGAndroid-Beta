package defpackage;

import android.graphics.drawable.Drawable;
import android.view.ViewPropertyAnimator;
import org.telegram.ui.PhotoViewer;
public final class gf8 implements tc8 {
    public final PhotoViewer a;

    public gf8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        boolean z;
        int i;
        scb scbVar;
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.p7 == null) {
            return;
        }
        skc skcVar = photoViewer.l7;
        boolean z2 = false;
        if (skcVar != null && (scbVar = skcVar.b) != null && scbVar.f != null) {
            z = true;
        } else {
            z = false;
        }
        if (z && skcVar.d) {
            z2 = true;
        }
        photoViewer.p0.Q(126, z);
        photoViewer.q7.a(z2, true);
        a8 a8Var = photoViewer.p7;
        if (z2) {
            i = 2131743228;
        } else {
            i = 2131743229;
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
            animate.alpha(f).setInterpolator(q53.f).setDuration(150L).withEndAction(new b88((byte) 1, photoViewer, z2));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        rkc rkcVar = photoViewer.G2;
        if (rkcVar == null) {
            return;
        }
        rkcVar.o0(((float) rkcVar.U()) * photoViewer.C8);
        photoViewer.G2.f0();
        photoViewer.Y7.setProgress(photoViewer.C8);
        photoViewer.m();
        f58 f58Var = new f58(this, (byte) 20);
        photoViewer.I2 = f58Var;
        gl.e3(f58Var, 860L);
    }
}
