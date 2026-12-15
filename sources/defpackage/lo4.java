package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
public final class lo4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final Runnable c;
    public final Object d;

    public lo4(Object obj, float f, Runnable runnable, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = runnable;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        l38 l38Var;
        f5b f5bVar;
        byte b = this.a;
        Runnable runnable = this.c;
        float f = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                oo4 oo4Var = (oo4) obj;
                oo4Var.h = f;
                oo4Var.i();
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 1:
                hf5 hf5Var = (hf5) obj;
                hf5Var.h = f;
                hf5Var.a.invalidate();
                gf5 gf5Var = (gf5) runnable;
                if (gf5Var != null) {
                    gf5Var.run();
                    return;
                }
                return;
            case 2:
                n38 n38Var = (n38) obj;
                n38Var.n = f;
                n38Var.invalidate();
                if (animator == n38Var.r && (l38Var = (l38) runnable) != null) {
                    l38Var.run();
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
                    ah8 ah8Var = photoViewer.D1;
                    o63 o63Var = ah8Var.c;
                    if (o63Var != null) {
                        o63Var.b(0.0f);
                        o63Var.setRotated(false);
                    }
                    boolean m = ah8Var.b.m(f);
                    ImageView imageView = photoViewer.c1;
                    if (m) {
                        ezb.s(imageView, cyb.ig, photoViewer.w2, PorterDuff.Mode.MULTIPLY);
                    } else {
                        imageView.setColorFilter((ColorFilter) null);
                    }
                }
                ku6 ku6Var = photoViewer.W4.c;
                if (ku6Var != null) {
                    ku6Var.b = 0.0f;
                    ku6Var.a = 0.0f;
                    ku6Var.f = 1.0f;
                    ku6Var.e = 1.0f;
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 4:
                g5b g5bVar = (g5b) obj;
                g5bVar.E = f;
                g5bVar.invalidate();
                if (animator == g5bVar.F && (f5bVar = (f5b) runnable) != null) {
                    f5bVar.run();
                    return;
                }
                return;
            default:
                ulb ulbVar = (ulb) obj;
                ulbVar.M = null;
                ulbVar.J = f;
                ulbVar.i();
                ulbVar.r.invalidate();
                ulbVar.n.invalidate();
                runnable.run();
                ulbVar.Q.e();
                rv7.e().k(102, 512);
                rv7.e().o();
                ulbVar.m();
                Runnable runnable2 = ulbVar.R;
                if (runnable2 != null) {
                    runnable2.run();
                    ulbVar.R = null;
                }
                ulbVar.r.invalidate();
                ulbVar.i0.invalidate();
                return;
        }
    }
}
