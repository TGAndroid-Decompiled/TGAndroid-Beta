package defpackage;

import android.graphics.drawable.Drawable;
import android.view.ViewPropertyAnimator;
import org.telegram.ui.PhotoViewer;
public final class kh8 implements ye8 {
    public final PhotoViewer a;

    public kh8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        boolean z;
        int i;
        jfb jfbVar;
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.p7 == null) {
            return;
        }
        jnc jncVar = photoViewer.l7;
        boolean z2 = false;
        if (jncVar != null && (jfbVar = jncVar.b) != null && jfbVar.f != null) {
            z = true;
        } else {
            z = false;
        }
        if (z && jncVar.d) {
            z2 = true;
        }
        photoViewer.p0.Q(126, z);
        photoViewer.q7.a(z2, true);
        c8 c8Var = photoViewer.p7;
        if (z2) {
            i = 2131743183;
        } else {
            i = 2131743184;
        }
        c8Var.setSubtext(fg6.M0(i, null));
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
            animate.alpha(f).setInterpolator(n63.f).setDuration(150L).withEndAction(new ga8((byte) 1, photoViewer, z2));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        inc incVar = photoViewer.G2;
        if (incVar == null) {
            return;
        }
        incVar.o0(((float) incVar.U()) * photoViewer.C8);
        photoViewer.G2.f0();
        photoViewer.Y7.setProgress(photoViewer.C8);
        photoViewer.m();
        k58 k58Var = new k58(this, (byte) 24);
        photoViewer.I2 = k58Var;
        ul.f3(k58Var, 860L);
    }
}
