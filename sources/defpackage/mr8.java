package defpackage;

import android.graphics.drawable.Drawable;
import android.view.ViewPropertyAnimator;
import org.telegram.ui.PhotoViewer;
public final class mr8 implements ap8 {
    public final PhotoViewer a;

    public mr8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        boolean z;
        int i;
        jrb jrbVar;
        Drawable[] drawableArr = PhotoViewer.i9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.s7 == null) {
            return;
        }
        tle tleVar = photoViewer.o7;
        boolean z2 = false;
        if (tleVar != null && (jrbVar = tleVar.b) != null && jrbVar.f != null) {
            z = true;
        } else {
            z = false;
        }
        if (z && tleVar.d) {
            z2 = true;
        }
        photoViewer.s0.Q(126, z);
        photoViewer.t7.a(z2, true);
        c8 c8Var = photoViewer.s7;
        if (z2) {
            i = 2131743035;
        } else {
            i = 2131743036;
        }
        c8Var.setSubtext(qo6.M0(i, null));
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
            animate.alpha(f).setInterpolator(d93.f).setDuration(150L).withEndAction(new vc8((byte) 2, photoViewer, z2));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        rle rleVar = photoViewer.J2;
        if (rleVar == null) {
            return;
        }
        rleVar.o0(((float) rleVar.U()) * photoViewer.G8);
        photoViewer.J2.f0();
        photoViewer.c8.setProgress(photoViewer.G8);
        photoViewer.n();
        vp8 vp8Var = new vp8(this, (byte) 6);
        photoViewer.L2 = vp8Var;
        an.i3(vp8Var, 860L);
    }
}
