package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
public final class hn4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final Runnable c;
    public final Object d;

    public hn4(Object obj, float f, Runnable runnable, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = runnable;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        xz7 xz7Var;
        d1b d1bVar;
        byte b = this.a;
        Runnable runnable = this.c;
        float f = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                kn4 kn4Var = (kn4) obj;
                kn4Var.h = f;
                kn4Var.i();
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 1:
                rc5 rc5Var = (rc5) obj;
                rc5Var.h = f;
                rc5Var.a.invalidate();
                qc5 qc5Var = (qc5) runnable;
                if (qc5Var != null) {
                    qc5Var.run();
                    return;
                }
                return;
            case 2:
                zz7 zz7Var = (zz7) obj;
                zz7Var.n = f;
                zz7Var.invalidate();
                if (animator == zz7Var.r && (xz7Var = (xz7) runnable) != null) {
                    xz7Var.run();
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
                    kd8 kd8Var = photoViewer.D1;
                    t53 t53Var = kd8Var.c;
                    if (t53Var != null) {
                        t53Var.b(0.0f);
                        t53Var.setRotated(false);
                    }
                    boolean m = kd8Var.b.m(f);
                    ImageView imageView = photoViewer.c1;
                    if (m) {
                        uub.s(imageView, wtb.qg, photoViewer.w2, PorterDuff.Mode.MULTIPLY);
                    } else {
                        imageView.setColorFilter((ColorFilter) null);
                    }
                }
                es6 es6Var = photoViewer.W4.c;
                if (es6Var != null) {
                    es6Var.b = 0.0f;
                    es6Var.a = 0.0f;
                    es6Var.f = 1.0f;
                    es6Var.e = 1.0f;
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 4:
                e1b e1bVar = (e1b) obj;
                e1bVar.E = f;
                e1bVar.invalidate();
                if (animator == e1bVar.F && (d1bVar = (d1b) runnable) != null) {
                    d1bVar.run();
                    return;
                }
                return;
            default:
                ohb ohbVar = (ohb) obj;
                ohbVar.M = null;
                ohbVar.J = f;
                ohbVar.i();
                ohbVar.r.invalidate();
                ohbVar.n.invalidate();
                runnable.run();
                ohbVar.Q.e();
                es7.e().k(100, 512);
                es7.e().o();
                ohbVar.m();
                Runnable runnable2 = ohbVar.R;
                if (runnable2 != null) {
                    runnable2.run();
                    ohbVar.R = null;
                }
                ohbVar.r.invalidate();
                ohbVar.i0.invalidate();
                return;
        }
    }
}
