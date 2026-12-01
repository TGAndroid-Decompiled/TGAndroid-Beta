package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
public final class nm4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final Runnable c;
    public final Object d;

    public nm4(Object obj, float f, Runnable runnable, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = runnable;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        gz7 gz7Var;
        j0b j0bVar;
        byte b = this.a;
        Runnable runnable = this.c;
        float f = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                qm4 qm4Var = (qm4) obj;
                qm4Var.h = f;
                qm4Var.i();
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
                iz7 iz7Var = (iz7) obj;
                iz7Var.n = f;
                iz7Var.invalidate();
                if (animator == iz7Var.r && (gz7Var = (gz7) runnable) != null) {
                    gz7Var.run();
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
                    tc8 tc8Var = photoViewer.D1;
                    z43 z43Var = tc8Var.c;
                    if (z43Var != null) {
                        z43Var.b(0.0f);
                        z43Var.setRotated(false);
                    }
                    boolean m = tc8Var.b.m(f);
                    ImageView imageView = photoViewer.c1;
                    if (m) {
                        aub.s(imageView, ctb.qg, photoViewer.w2, PorterDuff.Mode.MULTIPLY);
                    } else {
                        imageView.setColorFilter((ColorFilter) null);
                    }
                }
                kr6 kr6Var = photoViewer.W4.c;
                if (kr6Var != null) {
                    kr6Var.b = 0.0f;
                    kr6Var.a = 0.0f;
                    kr6Var.f = 1.0f;
                    kr6Var.e = 1.0f;
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 4:
                k0b k0bVar = (k0b) obj;
                k0bVar.E = f;
                k0bVar.invalidate();
                if (animator == k0bVar.F && (j0bVar = (j0b) runnable) != null) {
                    j0bVar.run();
                    return;
                }
                return;
            default:
                ugb ugbVar = (ugb) obj;
                ugbVar.M = null;
                ugbVar.J = f;
                ugbVar.i();
                ugbVar.r.invalidate();
                ugbVar.n.invalidate();
                runnable.run();
                ugbVar.Q.e();
                nr7.e().k(100, 512);
                nr7.e().o();
                ugbVar.m();
                Runnable runnable2 = ugbVar.R;
                if (runnable2 != null) {
                    runnable2.run();
                    ugbVar.R = null;
                }
                ugbVar.r.invalidate();
                ugbVar.i0.invalidate();
                return;
        }
    }
}
