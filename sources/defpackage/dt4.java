package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
public final class dt4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final Runnable c;
    public final Object d;

    public dt4(Object obj, float f, Runnable runnable, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = runnable;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        mb8 mb8Var;
        teb tebVar;
        byte b = this.a;
        Runnable runnable = this.c;
        float f = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                gt4 gt4Var = (gt4) obj;
                gt4Var.h = f;
                gt4Var.i();
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 1:
                cl5 cl5Var = (cl5) obj;
                cl5Var.h = f;
                cl5Var.a.invalidate();
                bl5 bl5Var = (bl5) runnable;
                if (bl5Var != null) {
                    bl5Var.run();
                    return;
                }
                return;
            case 2:
                ob8 ob8Var = (ob8) obj;
                ob8Var.n = f;
                ob8Var.invalidate();
                if (animator == ob8Var.r && (mb8Var = (mb8) runnable) != null) {
                    mb8Var.run();
                    return;
                }
                return;
            case 3:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                photoViewer.r6 = null;
                photoViewer.h6 = 0.0f;
                photoViewer.d6 = 0.0f;
                photoViewer.i6 = 0.0f;
                float A1 = photoViewer.A1(false);
                photoViewer.g6 = A1;
                photoViewer.c6 = A1;
                photoViewer.i0.invalidate();
                CropAreaView cropAreaView = photoViewer.G1.b.a;
                float A12 = photoViewer.A1(false);
                cropAreaView.r0 = 0.0f;
                cropAreaView.s0 = A12;
                cropAreaView.t0 = 0.0f;
                cropAreaView.u0 = 0.0f;
                cropAreaView.invalidate();
                photoViewer.G1.c.setRotated(false);
                if (Math.abs(f) > 0.0f) {
                    bp8 bp8Var = photoViewer.G1;
                    m83 m83Var = bp8Var.c;
                    if (m83Var != null) {
                        m83Var.b(0.0f);
                        m83Var.setRotated(false);
                    }
                    boolean m = bp8Var.b.m(f);
                    ImageView imageView = photoViewer.f1;
                    if (m) {
                        qsd.s(imageView, ord.ig, photoViewer.z2, PorterDuff.Mode.MULTIPLY);
                    } else {
                        imageView.setColorFilter((ColorFilter) null);
                    }
                }
                l17 l17Var = photoViewer.Z4.c;
                if (l17Var != null) {
                    l17Var.b = 0.0f;
                    l17Var.a = 0.0f;
                    l17Var.f = 1.0f;
                    l17Var.e = 1.0f;
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 4:
                ueb uebVar = (ueb) obj;
                uebVar.H = f;
                uebVar.invalidate();
                if (animator == uebVar.I && (tebVar = (teb) runnable) != null) {
                    tebVar.run();
                    return;
                }
                return;
            default:
                lvb lvbVar = (lvb) obj;
                lvbVar.P = null;
                lvbVar.M = f;
                lvbVar.i();
                lvbVar.r.invalidate();
                lvbVar.n.invalidate();
                runnable.run();
                lvbVar.T.e();
                e38.e().k(102, 512);
                e38.e().o();
                lvbVar.m();
                Runnable runnable2 = lvbVar.U;
                if (runnable2 != null) {
                    runnable2.run();
                    lvbVar.U = null;
                }
                lvbVar.r.invalidate();
                lvbVar.l0.invalidate();
                return;
        }
    }
}
