package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
public final class jo4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final Runnable c;
    public final Object d;

    public jo4(Object obj, float f, Runnable runnable, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = runnable;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        h38 h38Var;
        c5b c5bVar;
        byte b = this.a;
        Runnable runnable = this.c;
        float f = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                mo4 mo4Var = (mo4) obj;
                mo4Var.h = f;
                mo4Var.i();
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 1:
                ff5 ff5Var = (ff5) obj;
                ff5Var.h = f;
                ff5Var.a.invalidate();
                ef5 ef5Var = (ef5) runnable;
                if (ef5Var != null) {
                    ef5Var.run();
                    return;
                }
                return;
            case 2:
                j38 j38Var = (j38) obj;
                j38Var.n = f;
                j38Var.invalidate();
                if (animator == j38Var.r && (h38Var = (h38) runnable) != null) {
                    h38Var.run();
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
                    xg8 xg8Var = photoViewer.D1;
                    o63 o63Var = xg8Var.c;
                    if (o63Var != null) {
                        o63Var.b(0.0f);
                        o63Var.setRotated(false);
                    }
                    boolean m = xg8Var.b.m(f);
                    ImageView imageView = photoViewer.c1;
                    if (m) {
                        xyb.s(imageView, vxb.ig, photoViewer.w2, PorterDuff.Mode.MULTIPLY);
                    } else {
                        imageView.setColorFilter((ColorFilter) null);
                    }
                }
                iu6 iu6Var = photoViewer.W4.c;
                if (iu6Var != null) {
                    iu6Var.b = 0.0f;
                    iu6Var.a = 0.0f;
                    iu6Var.f = 1.0f;
                    iu6Var.e = 1.0f;
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 4:
                d5b d5bVar = (d5b) obj;
                d5bVar.E = f;
                d5bVar.invalidate();
                if (animator == d5bVar.F && (c5bVar = (c5b) runnable) != null) {
                    c5bVar.run();
                    return;
                }
                return;
            default:
                nlb nlbVar = (nlb) obj;
                nlbVar.M = null;
                nlbVar.J = f;
                nlbVar.i();
                nlbVar.r.invalidate();
                nlbVar.n.invalidate();
                runnable.run();
                nlbVar.Q.e();
                ov7.e().k(102, 512);
                ov7.e().o();
                nlbVar.m();
                Runnable runnable2 = nlbVar.R;
                if (runnable2 != null) {
                    runnable2.run();
                    nlbVar.R = null;
                }
                nlbVar.r.invalidate();
                nlbVar.i0.invalidate();
                return;
        }
    }
}
