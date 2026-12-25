package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
public final class it4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final Runnable c;
    public final Object d;

    public it4(Object obj, float f, Runnable runnable, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = runnable;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ra8 ra8Var;
        aeb aebVar;
        byte b = this.a;
        Runnable runnable = this.c;
        float f = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                lt4 lt4Var = (lt4) obj;
                lt4Var.h = f;
                lt4Var.i();
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 1:
                hl5 hl5Var = (hl5) obj;
                hl5Var.h = f;
                hl5Var.a.invalidate();
                gl5 gl5Var = (gl5) runnable;
                if (gl5Var != null) {
                    gl5Var.run();
                    return;
                }
                return;
            case 2:
                ta8 ta8Var = (ta8) obj;
                ta8Var.n = f;
                ta8Var.invalidate();
                if (animator == ta8Var.r && (ra8Var = (ra8) runnable) != null) {
                    ra8Var.run();
                    return;
                }
                return;
            case 3:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                photoViewer.r6 = null;
                photoViewer.h6 = 0.0f;
                photoViewer.d6 = 0.0f;
                photoViewer.i6 = 0.0f;
                float A1 = photoViewer.A1(false);
                photoViewer.g6 = A1;
                photoViewer.c6 = A1;
                photoViewer.i0.invalidate();
                CropAreaView cropAreaView = photoViewer.G1.b.a;
                float A12 = photoViewer.A1(false);
                cropAreaView.r0 = 0.0f;
                cropAreaView.s0 = A12;
                cropAreaView.t0 = 0.0f;
                cropAreaView.u0 = 0.0f;
                cropAreaView.invalidate();
                photoViewer.G1.c.setRotated(false);
                if (Math.abs(f) > 0.0f) {
                    fo8 fo8Var = photoViewer.G1;
                    t83 t83Var = fo8Var.c;
                    if (t83Var != null) {
                        t83Var.b(0.0f);
                        t83Var.setRotated(false);
                    }
                    boolean m = fo8Var.b.m(f);
                    ImageView imageView = photoViewer.f1;
                    if (m) {
                        f8c.s(imageView, d7c.ig, photoViewer.z2, PorterDuff.Mode.MULTIPLY);
                    } else {
                        imageView.setColorFilter((ColorFilter) null);
                    }
                }
                d17 d17Var = photoViewer.Z4.c;
                if (d17Var != null) {
                    d17Var.b = 0.0f;
                    d17Var.a = 0.0f;
                    d17Var.f = 1.0f;
                    d17Var.e = 1.0f;
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 4:
                beb bebVar = (beb) obj;
                bebVar.H = f;
                bebVar.invalidate();
                if (animator == bebVar.I && (aebVar = (aeb) runnable) != null) {
                    aebVar.run();
                    return;
                }
                return;
            default:
                uub uubVar = (uub) obj;
                uubVar.P = null;
                uubVar.M = f;
                uubVar.i();
                uubVar.r.invalidate();
                uubVar.n.invalidate();
                runnable.run();
                uubVar.T.e();
                v28.e().k(102, 512);
                v28.e().o();
                uubVar.m();
                Runnable runnable2 = uubVar.U;
                if (runnable2 != null) {
                    runnable2.run();
                    uubVar.U = null;
                }
                uubVar.r.invalidate();
                uubVar.l0.invalidate();
                return;
        }
    }
}
