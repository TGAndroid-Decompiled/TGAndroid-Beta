package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
public final class gn4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final Runnable c;
    public final Object d;

    public gn4(Object obj, float f, Runnable runnable, byte b) {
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
                jn4 jn4Var = (jn4) obj;
                jn4Var.h = f;
                jn4Var.i();
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 1:
                qc5 qc5Var = (qc5) obj;
                qc5Var.h = f;
                qc5Var.a.invalidate();
                pc5 pc5Var = (pc5) runnable;
                if (pc5Var != null) {
                    pc5Var.run();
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
                    s53 s53Var = kd8Var.c;
                    if (s53Var != null) {
                        s53Var.b(0.0f);
                        s53Var.setRotated(false);
                    }
                    boolean m = kd8Var.b.m(f);
                    ImageView imageView = photoViewer.c1;
                    if (m) {
                        vub.s(imageView, xtb.qg, photoViewer.w2, PorterDuff.Mode.MULTIPLY);
                    } else {
                        imageView.setColorFilter((ColorFilter) null);
                    }
                }
                ds6 ds6Var = photoViewer.W4.c;
                if (ds6Var != null) {
                    ds6Var.b = 0.0f;
                    ds6Var.a = 0.0f;
                    ds6Var.f = 1.0f;
                    ds6Var.e = 1.0f;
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
