package defpackage;

import android.graphics.drawable.Drawable;
import android.view.ViewPropertyAnimator;
import org.telegram.ui.PhotoViewer;
public final class ng8 implements q7, od8 {
    public final PhotoViewer a;

    public ng8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void V() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.o3 && photoViewer.S3) {
            pm.r(photoViewer.B2);
        }
    }

    public final void a(boolean z) {
        float f;
        boolean z2 = !z;
        Drawable[] drawableArr = PhotoViewer.m9;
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
            animate.alpha(f).setInterpolator(t43.f).setDuration(150L).withEndAction(new xw7(photoViewer, z2, (byte) 3));
        }
    }

    public final void b() {
        PhotoViewer photoViewer = this.a;
        bof bofVar = photoViewer.J2;
        if (bofVar == null) {
            return;
        }
        bofVar.o0(((float) bofVar.U()) * photoViewer.K8);
        photoViewer.J2.f0();
        photoViewer.g8.setProgress(photoViewer.K8);
        photoViewer.n();
        ke8 ke8Var = new ke8(this, (byte) 7);
        photoViewer.L2 = ke8Var;
        pm.i3(ke8Var, 860L);
    }

    @Override
    public final void x() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.o3 && photoViewer.S3) {
            photoViewer.B1();
        }
    }
}
