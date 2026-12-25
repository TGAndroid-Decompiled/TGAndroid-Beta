package defpackage;

import android.graphics.drawable.Drawable;
import android.view.ViewPropertyAnimator;
import org.telegram.ui.PhotoViewer;
public final class rq8 implements eo8 {
    public final PhotoViewer a;

    public rq8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        boolean z;
        int i;
        rqb rqbVar;
        Drawable[] drawableArr = PhotoViewer.i9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.s7 == null) {
            return;
        }
        c1d c1dVar = photoViewer.o7;
        boolean z2 = false;
        if (c1dVar != null && (rqbVar = c1dVar.b) != null && rqbVar.f != null) {
            z = true;
        } else {
            z = false;
        }
        if (z && c1dVar.d) {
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
        c8Var.setSubtext(uo6.M0(i, null));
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
            animate.alpha(f).setInterpolator(k93.f).setDuration(150L).withEndAction(new mj8((byte) 1, photoViewer, z2));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        a1d a1dVar = photoViewer.J2;
        if (a1dVar == null) {
            return;
        }
        a1dVar.o0(((float) a1dVar.U()) * photoViewer.G8);
        photoViewer.J2.f0();
        photoViewer.c8.setProgress(photoViewer.G8);
        photoViewer.o();
        uo8 uo8Var = new uo8(this, (byte) 8);
        photoViewer.L2 = uo8Var;
        cn.h3(uo8Var, 860L);
    }
}
