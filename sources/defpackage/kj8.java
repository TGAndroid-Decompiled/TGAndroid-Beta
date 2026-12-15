package defpackage;

import android.graphics.drawable.Drawable;
import android.view.ViewPropertyAnimator;
import org.telegram.ui.PhotoViewer;
public final class kj8 implements zg8 {
    public final PhotoViewer a;

    public kj8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        boolean z;
        int i;
        shb shbVar;
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.p7 == null) {
            return;
        }
        vpc vpcVar = photoViewer.l7;
        boolean z2 = false;
        if (vpcVar != null && (shbVar = vpcVar.b) != null && shbVar.f != null) {
            z = true;
        } else {
            z = false;
        }
        if (z && vpcVar.d) {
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
        c8Var.setSubtext(hi6.M0(i, null));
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
            animate.alpha(f).setInterpolator(f73.f).setDuration(150L).withEndAction(new hc8((byte) 1, photoViewer, z2));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        tpc tpcVar = photoViewer.G2;
        if (tpcVar == null) {
            return;
        }
        tpcVar.o0(((float) tpcVar.U()) * photoViewer.D8);
        photoViewer.G2.f0();
        photoViewer.Z7.setProgress(photoViewer.D8);
        photoViewer.m();
        i38 i38Var = new i38(this, (byte) 28);
        photoViewer.I2 = i38Var;
        bm.g3(i38Var, 860L);
    }
}
