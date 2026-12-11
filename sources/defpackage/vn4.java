package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
public final class vn4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final Runnable c;
    public final Object d;

    public vn4(Object obj, float f, Runnable runnable, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = runnable;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        f28 f28Var;
        q3b q3bVar;
        byte b = this.a;
        Runnable runnable = this.c;
        float f = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                yn4 yn4Var = (yn4) obj;
                yn4Var.h = f;
                yn4Var.i();
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 1:
                ke5 ke5Var = (ke5) obj;
                ke5Var.h = f;
                ke5Var.a.invalidate();
                je5 je5Var = (je5) runnable;
                if (je5Var != null) {
                    je5Var.run();
                    return;
                }
                return;
            case 2:
                h28 h28Var = (h28) obj;
                h28Var.n = f;
                h28Var.invalidate();
                if (animator == h28Var.r && (f28Var = (f28) runnable) != null) {
                    f28Var.run();
                    return;
                }
                return;
            case 3:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                photoViewer.o6 = null;
                photoViewer.e6 = 0.0f;
                photoViewer.a6 = 0.0f;
                photoViewer.f6 = 0.0f;
                float z1 = photoViewer.z1(false);
                photoViewer.d6 = z1;
                photoViewer.Z5 = z1;
                photoViewer.f0.invalidate();
                CropAreaView cropAreaView = photoViewer.D1.b.a;
                float z12 = photoViewer.z1(false);
                cropAreaView.o0 = 0.0f;
                cropAreaView.p0 = z12;
                cropAreaView.q0 = 0.0f;
                cropAreaView.r0 = 0.0f;
                cropAreaView.invalidate();
                photoViewer.D1.c.setRotated(false);
                if (Math.abs(f) > 0.0f) {
                    wf8 wf8Var = photoViewer.D1;
                    a63 a63Var = wf8Var.c;
                    if (a63Var != null) {
                        a63Var.b(0.0f);
                        a63Var.setRotated(false);
                    }
                    boolean m = wf8Var.b.m(f);
                    ImageView imageView = photoViewer.c1;
                    if (m) {
                        hxb.s(imageView, jwb.og, photoViewer.w2, PorterDuff.Mode.MULTIPLY);
                    } else {
                        imageView.setColorFilter((ColorFilter) null);
                    }
                }
                nt6 nt6Var = photoViewer.W4.c;
                if (nt6Var != null) {
                    nt6Var.b = 0.0f;
                    nt6Var.a = 0.0f;
                    nt6Var.f = 1.0f;
                    nt6Var.e = 1.0f;
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 4:
                r3b r3bVar = (r3b) obj;
                r3bVar.E = f;
                r3bVar.invalidate();
                if (animator == r3bVar.F && (q3bVar = (q3b) runnable) != null) {
                    q3bVar.run();
                    return;
                }
                return;
            default:
                bkb bkbVar = (bkb) obj;
                bkbVar.M = null;
                bkbVar.J = f;
                bkbVar.i();
                bkbVar.r.invalidate();
                bkbVar.n.invalidate();
                runnable.run();
                bkbVar.Q.e();
                ru7.e().k(102, 512);
                ru7.e().o();
                bkbVar.m();
                Runnable runnable2 = bkbVar.R;
                if (runnable2 != null) {
                    runnable2.run();
                    bkbVar.R = null;
                }
                bkbVar.r.invalidate();
                bkbVar.i0.invalidate();
                return;
        }
    }
}
