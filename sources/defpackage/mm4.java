package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
public final class mm4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final Runnable c;
    public final Object d;

    public mm4(Object obj, float f, Runnable runnable, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = runnable;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        dz7 dz7Var;
        g0b g0bVar;
        byte b = this.a;
        Runnable runnable = this.c;
        float f = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                pm4 pm4Var = (pm4) obj;
                pm4Var.h = f;
                pm4Var.i();
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 1:
                wb5 wb5Var = (wb5) obj;
                wb5Var.h = f;
                wb5Var.a.invalidate();
                vb5 vb5Var = (vb5) runnable;
                if (vb5Var != null) {
                    vb5Var.run();
                    return;
                }
                return;
            case 2:
                fz7 fz7Var = (fz7) obj;
                fz7Var.n = f;
                fz7Var.invalidate();
                if (animator == fz7Var.r && (dz7Var = (dz7) runnable) != null) {
                    dz7Var.run();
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
                    qc8 qc8Var = photoViewer.D1;
                    z43 z43Var = qc8Var.c;
                    if (z43Var != null) {
                        z43Var.b(0.0f);
                        z43Var.setRotated(false);
                    }
                    boolean m = qc8Var.b.m(f);
                    ImageView imageView = photoViewer.c1;
                    if (m) {
                        xtb.s(imageView, zsb.qg, photoViewer.w2, PorterDuff.Mode.MULTIPLY);
                    } else {
                        imageView.setColorFilter((ColorFilter) null);
                    }
                }
                jr6 jr6Var = photoViewer.W4.c;
                if (jr6Var != null) {
                    jr6Var.b = 0.0f;
                    jr6Var.a = 0.0f;
                    jr6Var.f = 1.0f;
                    jr6Var.e = 1.0f;
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 4:
                h0b h0bVar = (h0b) obj;
                h0bVar.E = f;
                h0bVar.invalidate();
                if (animator == h0bVar.F && (g0bVar = (g0b) runnable) != null) {
                    g0bVar.run();
                    return;
                }
                return;
            default:
                rgb rgbVar = (rgb) obj;
                rgbVar.M = null;
                rgbVar.J = f;
                rgbVar.i();
                rgbVar.r.invalidate();
                rgbVar.n.invalidate();
                runnable.run();
                rgbVar.Q.e();
                kr7.e().k(100, 512);
                kr7.e().o();
                rgbVar.m();
                Runnable runnable2 = rgbVar.R;
                if (runnable2 != null) {
                    runnable2.run();
                    rgbVar.R = null;
                }
                rgbVar.r.invalidate();
                rgbVar.i0.invalidate();
                return;
        }
    }
}
