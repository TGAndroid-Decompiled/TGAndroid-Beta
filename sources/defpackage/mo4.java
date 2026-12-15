package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
public final class mo4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final Runnable c;
    public final Object d;

    public mo4(Object obj, float f, Runnable runnable, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = runnable;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        m38 m38Var;
        g5b g5bVar;
        byte b = this.a;
        Runnable runnable = this.c;
        float f = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                po4 po4Var = (po4) obj;
                po4Var.h = f;
                po4Var.i();
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 1:
                if5 if5Var = (if5) obj;
                if5Var.h = f;
                if5Var.a.invalidate();
                hf5 hf5Var = (hf5) runnable;
                if (hf5Var != null) {
                    hf5Var.run();
                    return;
                }
                return;
            case 2:
                o38 o38Var = (o38) obj;
                o38Var.n = f;
                o38Var.invalidate();
                if (animator == o38Var.r && (m38Var = (m38) runnable) != null) {
                    m38Var.run();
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
                    bh8 bh8Var = photoViewer.D1;
                    o63 o63Var = bh8Var.c;
                    if (o63Var != null) {
                        o63Var.b(0.0f);
                        o63Var.setRotated(false);
                    }
                    boolean m = bh8Var.b.m(f);
                    ImageView imageView = photoViewer.c1;
                    if (m) {
                        gzb.s(imageView, eyb.ig, photoViewer.w2, PorterDuff.Mode.MULTIPLY);
                    } else {
                        imageView.setColorFilter((ColorFilter) null);
                    }
                }
                lu6 lu6Var = photoViewer.W4.c;
                if (lu6Var != null) {
                    lu6Var.b = 0.0f;
                    lu6Var.a = 0.0f;
                    lu6Var.f = 1.0f;
                    lu6Var.e = 1.0f;
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 4:
                h5b h5bVar = (h5b) obj;
                h5bVar.E = f;
                h5bVar.invalidate();
                if (animator == h5bVar.F && (g5bVar = (g5b) runnable) != null) {
                    g5bVar.run();
                    return;
                }
                return;
            default:
                xlb xlbVar = (xlb) obj;
                xlbVar.M = null;
                xlbVar.J = f;
                xlbVar.i();
                xlbVar.r.invalidate();
                xlbVar.n.invalidate();
                runnable.run();
                xlbVar.Q.e();
                sv7.e().k(102, 512);
                sv7.e().o();
                xlbVar.m();
                Runnable runnable2 = xlbVar.R;
                if (runnable2 != null) {
                    runnable2.run();
                    xlbVar.R = null;
                }
                xlbVar.r.invalidate();
                xlbVar.i0.invalidate();
                return;
        }
    }
}
