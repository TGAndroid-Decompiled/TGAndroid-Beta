package defpackage;

import android.graphics.drawable.Drawable;
import android.view.ViewPropertyAnimator;
import org.telegram.ui.PhotoViewer;
public final class dq8 implements sn8 {
    public final PhotoViewer a;

    public dq8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        boolean z;
        int i;
        ppb ppbVar;
        Drawable[] drawableArr = PhotoViewer.i9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.s7 == null) {
            return;
        }
        d0d d0dVar = photoViewer.o7;
        boolean z2 = false;
        if (d0dVar != null && (ppbVar = d0dVar.b) != null && ppbVar.f != null) {
            z = true;
        } else {
            z = false;
        }
        if (z && d0dVar.d) {
            z2 = true;
        }
        photoViewer.s0.Q(126, z);
        photoViewer.t7.a(z2, true);
        c8 c8Var = photoViewer.s7;
        if (z2) {
            i = 2131743108;
        } else {
            i = 2131743109;
        }
        c8Var.setSubtext(on6.M0(i, null));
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
            animate.alpha(f).setInterpolator(i83.f).setDuration(150L).withEndAction(new lb8((byte) 2, photoViewer, z2));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        b0d b0dVar = photoViewer.J2;
        if (b0dVar == null) {
            return;
        }
        b0dVar.o0(((float) b0dVar.U()) * photoViewer.G8);
        photoViewer.J2.f0();
        photoViewer.c8.setProgress(photoViewer.G8);
        photoViewer.m();
        pr8 pr8Var = new pr8(this, (byte) 0);
        photoViewer.L2 = pr8Var;
        cm.g3(pr8Var, 860L);
    }
}
