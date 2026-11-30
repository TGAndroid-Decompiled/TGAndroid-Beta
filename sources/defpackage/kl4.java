package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
public final class kl4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final Runnable c;
    public final Object d;

    public kl4(Object obj, float f, Runnable runnable, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = runnable;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        vw7 vw7Var;
        yxa yxaVar;
        byte b = this.a;
        Runnable runnable = this.c;
        float f = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                nl4 nl4Var = (nl4) obj;
                nl4Var.h = f;
                nl4Var.i();
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 1:
                u95 u95Var = (u95) obj;
                u95Var.h = f;
                u95Var.a.invalidate();
                t95 t95Var = (t95) runnable;
                if (t95Var != null) {
                    t95Var.run();
                    return;
                }
                return;
            case 2:
                xw7 xw7Var = (xw7) obj;
                xw7Var.n = f;
                xw7Var.invalidate();
                if (animator == xw7Var.r && (vw7Var = (vw7) runnable) != null) {
                    vw7Var.run();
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
                    ia8 ia8Var = photoViewer.D1;
                    c43 c43Var = ia8Var.c;
                    if (c43Var != null) {
                        c43Var.b(0.0f);
                        c43Var.setRotated(false);
                    }
                    boolean m = ia8Var.b.m(f);
                    ImageView imageView = photoViewer.c1;
                    if (m) {
                        nrb.s(imageView, pqb.qg, photoViewer.w2, PorterDuff.Mode.MULTIPLY);
                    } else {
                        imageView.setColorFilter((ColorFilter) null);
                    }
                }
                jp6 jp6Var = photoViewer.W4.c;
                if (jp6Var != null) {
                    jp6Var.b = 0.0f;
                    jp6Var.a = 0.0f;
                    jp6Var.f = 1.0f;
                    jp6Var.e = 1.0f;
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 4:
                zxa zxaVar = (zxa) obj;
                zxaVar.E = f;
                zxaVar.invalidate();
                if (animator == zxaVar.F && (yxaVar = (yxa) runnable) != null) {
                    yxaVar.run();
                    return;
                }
                return;
            default:
                jeb jebVar = (jeb) obj;
                jebVar.M = null;
                jebVar.J = f;
                jebVar.i();
                jebVar.r.invalidate();
                jebVar.n.invalidate();
                runnable.run();
                jebVar.Q.e();
                ep7.e().k(100, 512);
                ep7.e().o();
                jebVar.m();
                Runnable runnable2 = jebVar.R;
                if (runnable2 != null) {
                    runnable2.run();
                    jebVar.R = null;
                }
                jebVar.r.invalidate();
                jebVar.i0.invalidate();
                return;
        }
    }
}
