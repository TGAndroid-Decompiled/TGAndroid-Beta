package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
public final class ko4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final Runnable c;
    public final Object d;

    public ko4(Object obj, float f, Runnable runnable, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = runnable;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        d58 d58Var;
        b7b b7bVar;
        byte b = this.a;
        Runnable runnable = this.c;
        float f = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                no4 no4Var = (no4) obj;
                no4Var.h = f;
                no4Var.i();
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 1:
                wf5 wf5Var = (wf5) obj;
                wf5Var.h = f;
                wf5Var.a.invalidate();
                vf5 vf5Var = (vf5) runnable;
                if (vf5Var != null) {
                    vf5Var.run();
                    return;
                }
                return;
            case 2:
                f58 f58Var = (f58) obj;
                f58Var.n = f;
                f58Var.invalidate();
                if (animator == f58Var.r && (d58Var = (d58) runnable) != null) {
                    d58Var.run();
                    return;
                }
                return;
            case 3:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                photoViewer.o6 = null;
                photoViewer.e6 = 0.0f;
                photoViewer.a6 = 0.0f;
                photoViewer.f6 = 0.0f;
                float A1 = photoViewer.A1(false);
                photoViewer.d6 = A1;
                photoViewer.Z5 = A1;
                photoViewer.f0.invalidate();
                CropAreaView cropAreaView = photoViewer.D1.b.a;
                float A12 = photoViewer.A1(false);
                cropAreaView.o0 = 0.0f;
                cropAreaView.p0 = A12;
                cropAreaView.q0 = 0.0f;
                cropAreaView.r0 = 0.0f;
                cropAreaView.invalidate();
                photoViewer.D1.c.setRotated(false);
                if (Math.abs(f) > 0.0f) {
                    si8 si8Var = photoViewer.D1;
                    j63 j63Var = si8Var.c;
                    if (j63Var != null) {
                        j63Var.b(0.0f);
                        j63Var.setRotated(false);
                    }
                    boolean m = si8Var.b.m(f);
                    ImageView imageView = photoViewer.c1;
                    if (m) {
                        r1c.s(imageView, p0c.ig, photoViewer.w2, PorterDuff.Mode.MULTIPLY);
                    } else {
                        imageView.setColorFilter((ColorFilter) null);
                    }
                }
                ov6 ov6Var = photoViewer.W4.c;
                if (ov6Var != null) {
                    ov6Var.b = 0.0f;
                    ov6Var.a = 0.0f;
                    ov6Var.f = 1.0f;
                    ov6Var.e = 1.0f;
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 4:
                d7b d7bVar = (d7b) obj;
                d7bVar.E = f;
                d7bVar.invalidate();
                if (animator == d7bVar.F && (b7bVar = (b7b) runnable) != null) {
                    b7bVar.run();
                    return;
                }
                return;
            default:
                xnb xnbVar = (xnb) obj;
                xnbVar.M = null;
                xnbVar.J = f;
                xnbVar.i();
                xnbVar.r.invalidate();
                xnbVar.n.invalidate();
                runnable.run();
                xnbVar.Q.e();
                xw7.e().k(102, 512);
                xw7.e().o();
                xnbVar.m();
                Runnable runnable2 = xnbVar.R;
                if (runnable2 != null) {
                    runnable2.run();
                    xnbVar.R = null;
                }
                xnbVar.r.invalidate();
                xnbVar.i0.invalidate();
                return;
        }
    }
}
