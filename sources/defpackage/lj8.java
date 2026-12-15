package defpackage;

import android.graphics.drawable.Drawable;
import android.view.ViewPropertyAnimator;
import org.telegram.ui.PhotoViewer;
public final class lj8 implements ah8 {
    public final PhotoViewer a;

    public lj8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        boolean z;
        int i;
        vhb vhbVar;
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.p7 == null) {
            return;
        }
        xpc xpcVar = photoViewer.l7;
        boolean z2 = false;
        if (xpcVar != null && (vhbVar = xpcVar.b) != null && vhbVar.f != null) {
            z = true;
        } else {
            z = false;
        }
        if (z && xpcVar.d) {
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
        c8Var.setSubtext(ii6.M0(i, null));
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
            animate.alpha(f).setInterpolator(f73.f).setDuration(150L).withEndAction(new ic8((byte) 1, photoViewer, z2));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        vpc vpcVar = photoViewer.G2;
        if (vpcVar == null) {
            return;
        }
        vpcVar.o0(((float) vpcVar.U()) * photoViewer.D8);
        photoViewer.G2.f0();
        photoViewer.Z7.setProgress(photoViewer.D8);
        photoViewer.m();
        j38 j38Var = new j38(this, (byte) 28);
        photoViewer.I2 = j38Var;
        bm.g3(j38Var, 860L);
    }
}
