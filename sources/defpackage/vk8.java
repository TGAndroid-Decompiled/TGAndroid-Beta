package defpackage;

import android.graphics.drawable.Drawable;
import android.view.ViewPropertyAnimator;
import org.telegram.ui.PhotoViewer;
public final class vk8 implements ki8 {
    public final PhotoViewer a;

    public vk8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vk8.a():void");
    }

    public final void b(boolean z) {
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
            animate.alpha(f).setInterpolator(i63.f).setDuration(150L).withEndAction(new f18(photoViewer, z2, (byte) 3));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        yff yffVar = photoViewer.J2;
        if (yffVar == null) {
            return;
        }
        yffVar.o0(((float) yffVar.U()) * photoViewer.K8);
        photoViewer.J2.f0();
        photoViewer.g8.setProgress(photoViewer.K8);
        photoViewer.n();
        zh8 zh8Var = new zh8(this, (byte) 10);
        photoViewer.L2 = zh8Var;
        nm.i3(zh8Var, 860L);
    }
}
