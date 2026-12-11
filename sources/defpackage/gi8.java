package defpackage;

import android.graphics.drawable.Drawable;
import android.view.ViewPropertyAnimator;
import org.telegram.ui.PhotoViewer;
public final class gi8 implements vf8 {
    public final PhotoViewer a;

    public gi8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        boolean z;
        int i;
        zfb zfbVar;
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.p7 == null) {
            return;
        }
        unc uncVar = photoViewer.l7;
        boolean z2 = false;
        if (uncVar != null && (zfbVar = uncVar.b) != null && zfbVar.f != null) {
            z = true;
        } else {
            z = false;
        }
        if (z && uncVar.d) {
            z2 = true;
        }
        photoViewer.p0.Q(126, z);
        photoViewer.q7.a(z2, true);
        c8 c8Var = photoViewer.p7;
        if (z2) {
            i = 2131743160;
        } else {
            i = 2131743161;
        }
        c8Var.setSubtext(jh6.M0(i, null));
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
            animate.alpha(f).setInterpolator(r63.f).setDuration(150L).withEndAction(new cb8((byte) 1, photoViewer, z2));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        tnc tncVar = photoViewer.G2;
        if (tncVar == null) {
            return;
        }
        tncVar.o0(((float) tncVar.U()) * photoViewer.D8);
        photoViewer.G2.f0();
        photoViewer.Z7.setProgress(photoViewer.D8);
        photoViewer.m();
        w48 w48Var = new w48(this, (byte) 26);
        photoViewer.I2 = w48Var;
        am.g3(w48Var, 860L);
    }
}
