package defpackage;

import android.graphics.drawable.Drawable;
import android.view.ViewPropertyAnimator;
import org.telegram.ui.PhotoViewer;
public final class dd8 implements sa8 {
    public final PhotoViewer a;

    public dd8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        boolean z;
        int i;
        oab oabVar;
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.p7 == null) {
            return;
        }
        nic nicVar = photoViewer.l7;
        boolean z2 = false;
        if (nicVar != null && (oabVar = nicVar.b) != null && oabVar.f != null) {
            z = true;
        } else {
            z = false;
        }
        if (z && nicVar.d) {
            z2 = true;
        }
        photoViewer.p0.Q(126, z);
        photoViewer.q7.a(z2, true);
        a8 a8Var = photoViewer.p7;
        if (z2) {
            i = 2131743209;
        } else {
            i = 2131743210;
        }
        a8Var.setSubtext(nd6.M0(i, null));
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
            animate.alpha(f).setInterpolator(r53.f).setDuration(150L).withEndAction(new z58((byte) 1, photoViewer, z2));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        mic micVar = photoViewer.G2;
        if (micVar == null) {
            return;
        }
        micVar.o0(((float) micVar.U()) * photoViewer.C8);
        photoViewer.G2.f0();
        photoViewer.Y7.setProgress(photoViewer.C8);
        photoViewer.m();
        z48 z48Var = new z48(this, (byte) 17);
        photoViewer.I2 = z48Var;
        hm.d3(z48Var, 860L);
    }
}
