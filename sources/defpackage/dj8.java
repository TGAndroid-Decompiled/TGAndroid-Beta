package defpackage;

import android.graphics.drawable.Drawable;
import android.view.ViewPropertyAnimator;
import org.telegram.ui.PhotoViewer;
public final class dj8 implements rg8 {
    public final PhotoViewer a;

    public dj8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        boolean z;
        int i;
        zfb zfbVar;
        Drawable[] drawableArr = PhotoViewer.i9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.s7 == null) {
            return;
        }
        ecf ecfVar = photoViewer.o7;
        boolean z2 = false;
        if (ecfVar != null && (zfbVar = ecfVar.b) != null && zfbVar.f != null) {
            z = true;
        } else {
            z = false;
        }
        if (z && ecfVar.d) {
            z2 = true;
        }
        photoViewer.s0.Q(126, z);
        photoViewer.t7.a(z2, true);
        a8 a8Var = photoViewer.s7;
        if (z2) {
            i = 2131743035;
        } else {
            i = 2131743036;
        }
        a8Var.setSubtext(ki6.M0(i, null));
    }

    public final void b(boolean z) {
        float f;
        boolean z2 = !z;
        Drawable[] drawableArr = PhotoViewer.i9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.Z0.isClickable() != z2) {
            photoViewer.Z0.setClickable(z2);
            photoViewer.Z0.setVisibility(0);
            photoViewer.Z0.clearAnimation();
            ViewPropertyAnimator animate = photoViewer.Z0.animate();
            if (!z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animate.alpha(f).setInterpolator(h63.f).setDuration(150L).withEndAction(new dc8(photoViewer, z2, (byte) 1));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        ccf ccfVar = photoViewer.J2;
        if (ccfVar == null) {
            return;
        }
        ccfVar.o0(((float) ccfVar.U()) * photoViewer.G8);
        photoViewer.J2.f0();
        photoViewer.c8.setProgress(photoViewer.G8);
        photoViewer.n();
        hh8 hh8Var = new hh8(this, (byte) 8);
        photoViewer.L2 = hh8Var;
        nm.i3(hh8Var, 860L);
    }
}
