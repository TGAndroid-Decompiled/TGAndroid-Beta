package defpackage;

import android.graphics.drawable.Drawable;
import android.view.ViewPropertyAnimator;
import org.telegram.ui.PhotoViewer;
public final class nj8 implements ch8 {
    public final PhotoViewer a;

    public nj8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        boolean z;
        int i;
        xhb xhbVar;
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.p7 == null) {
            return;
        }
        zpc zpcVar = photoViewer.l7;
        boolean z2 = false;
        if (zpcVar != null && (xhbVar = zpcVar.b) != null && xhbVar.f != null) {
            z = true;
        } else {
            z = false;
        }
        if (z && zpcVar.d) {
            z2 = true;
        }
        photoViewer.p0.Q(126, z);
        photoViewer.q7.a(z2, true);
        c8 c8Var = photoViewer.p7;
        if (z2) {
            i = 2131743144;
        } else {
            i = 2131743145;
        }
        c8Var.setSubtext(ki6.M0(i, null));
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
            animate.alpha(f).setInterpolator(f73.f).setDuration(150L).withEndAction(new kc8((byte) 1, photoViewer, z2));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        xpc xpcVar = photoViewer.G2;
        if (xpcVar == null) {
            return;
        }
        xpcVar.o0(((float) xpcVar.U()) * photoViewer.D8);
        photoViewer.G2.f0();
        photoViewer.Z7.setProgress(photoViewer.D8);
        photoViewer.m();
        j28 j28Var = new j28(this, (byte) 29);
        photoViewer.I2 = j28Var;
        bm.g3(j28Var, 860L);
    }
}
