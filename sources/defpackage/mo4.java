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
        o38 o38Var;
        i5b i5bVar;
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
                kf5 kf5Var = (kf5) obj;
                kf5Var.h = f;
                kf5Var.a.invalidate();
                jf5 jf5Var = (jf5) runnable;
                if (jf5Var != null) {
                    jf5Var.run();
                    return;
                }
                return;
            case 2:
                q38 q38Var = (q38) obj;
                q38Var.n = f;
                q38Var.invalidate();
                if (animator == q38Var.r && (o38Var = (o38) runnable) != null) {
                    o38Var.run();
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
                    dh8 dh8Var = photoViewer.D1;
                    o63 o63Var = dh8Var.c;
                    if (o63Var != null) {
                        o63Var.b(0.0f);
                        o63Var.setRotated(false);
                    }
                    boolean m = dh8Var.b.m(f);
                    ImageView imageView = photoViewer.c1;
                    if (m) {
                        izb.s(imageView, gyb.ig, photoViewer.w2, PorterDuff.Mode.MULTIPLY);
                    } else {
                        imageView.setColorFilter((ColorFilter) null);
                    }
                }
                nu6 nu6Var = photoViewer.W4.c;
                if (nu6Var != null) {
                    nu6Var.b = 0.0f;
                    nu6Var.a = 0.0f;
                    nu6Var.f = 1.0f;
                    nu6Var.e = 1.0f;
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 4:
                j5b j5bVar = (j5b) obj;
                j5bVar.E = f;
                j5bVar.invalidate();
                if (animator == j5bVar.F && (i5bVar = (i5b) runnable) != null) {
                    i5bVar.run();
                    return;
                }
                return;
            default:
                zlb zlbVar = (zlb) obj;
                zlbVar.M = null;
                zlbVar.J = f;
                zlbVar.i();
                zlbVar.r.invalidate();
                zlbVar.n.invalidate();
                runnable.run();
                zlbVar.Q.e();
                uv7.e().k(102, 512);
                uv7.e().o();
                zlbVar.m();
                Runnable runnable2 = zlbVar.R;
                if (runnable2 != null) {
                    runnable2.run();
                    zlbVar.R = null;
                }
                zlbVar.r.invalidate();
                zlbVar.i0.invalidate();
                return;
        }
    }
}
