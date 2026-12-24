package defpackage;

import android.graphics.drawable.Drawable;
import android.view.ViewPropertyAnimator;
import org.telegram.ui.PhotoViewer;
public final class rr8 implements ep8 {
    public final PhotoViewer a;

    public rr8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        boolean z;
        int i;
        qrb qrbVar;
        Drawable[] drawableArr = PhotoViewer.i9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.s7 == null) {
            return;
        }
        o2d o2dVar = photoViewer.o7;
        boolean z2 = false;
        if (o2dVar != null && (qrbVar = o2dVar.b) != null && qrbVar.f != null) {
            z = true;
        } else {
            z = false;
        }
        if (z && o2dVar.d) {
            z2 = true;
        }
        photoViewer.s0.Q(126, z);
        photoViewer.t7.a(z2, true);
        c8 c8Var = photoViewer.s7;
        if (z2) {
            i = 2131743032;
        } else {
            i = 2131743033;
        }
        c8Var.setSubtext(xo6.M0(i, null));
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
            animate.alpha(f).setInterpolator(m93.f).setDuration(150L).withEndAction(new ad8((byte) 2, photoViewer, z2));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        m2d m2dVar = photoViewer.J2;
        if (m2dVar == null) {
            return;
        }
        m2dVar.o0(((float) m2dVar.U()) * photoViewer.G8);
        photoViewer.J2.f0();
        photoViewer.c8.setProgress(photoViewer.G8);
        photoViewer.o();
        aq8 aq8Var = new aq8(this, (byte) 6);
        photoViewer.L2 = aq8Var;
        cn.h3(aq8Var, 860L);
    }
}
