package defpackage;

import android.graphics.drawable.Drawable;
import android.view.ViewPropertyAnimator;
import org.telegram.ui.PhotoViewer;
public final class uf8 implements id8 {
    public final PhotoViewer a;

    public uf8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        boolean z;
        int i;
        kdb kdbVar;
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.p7 == null) {
            return;
        }
        mlc mlcVar = photoViewer.l7;
        boolean z2 = false;
        if (mlcVar != null && (kdbVar = mlcVar.b) != null && kdbVar.f != null) {
            z = true;
        } else {
            z = false;
        }
        if (z && mlcVar.d) {
            z2 = true;
        }
        photoViewer.p0.Q(126, z);
        photoViewer.q7.a(z2, true);
        a8 a8Var = photoViewer.p7;
        if (z2) {
            i = 2131743227;
        } else {
            i = 2131743228;
        }
        a8Var.setSubtext(of6.M0(i, null));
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
            animate.alpha(f).setInterpolator(j63.f).setDuration(150L).withEndAction(new q88((byte) 1, photoViewer, z2));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        llc llcVar = photoViewer.G2;
        if (llcVar == null) {
            return;
        }
        llcVar.o0(((float) llcVar.U()) * photoViewer.C8);
        photoViewer.G2.f0();
        photoViewer.Y7.setProgress(photoViewer.C8);
        photoViewer.m();
        u58 u58Var = new u58(this, (byte) 19);
        photoViewer.I2 = u58Var;
        ol.e3(u58Var, 860L);
    }
}
