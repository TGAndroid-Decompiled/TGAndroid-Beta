package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
public final class gp4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final Runnable c;
    public final Object d;

    public gp4(Object obj, float f, Runnable runnable, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = runnable;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        m58 m58Var;
        i5b i5bVar;
        byte b = this.a;
        Runnable runnable = this.c;
        float f = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                jp4 jp4Var = (jp4) obj;
                jp4Var.h = f;
                jp4Var.i();
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 1:
                bg5 bg5Var = (bg5) obj;
                bg5Var.h = f;
                bg5Var.a.invalidate();
                ag5 ag5Var = (ag5) runnable;
                if (ag5Var != null) {
                    ag5Var.run();
                    return;
                }
                return;
            case 2:
                o58 o58Var = (o58) obj;
                o58Var.n = f;
                o58Var.invalidate();
                if (animator == o58Var.r && (m58Var = (m58) runnable) != null) {
                    m58Var.run();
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
                    li8 li8Var = photoViewer.G1;
                    r53 r53Var = li8Var.c;
                    if (r53Var != null) {
                        r53Var.b(0.0f);
                        r53Var.setRotated(false);
                    }
                    boolean m = li8Var.b.m(f);
                    ImageView imageView = photoViewer.f1;
                    if (m) {
                        ane.s(imageView, yle.ig, photoViewer.z2, PorterDuff.Mode.MULTIPLY);
                    } else {
                        imageView.setColorFilter((ColorFilter) null);
                    }
                }
                tv6 tv6Var = (tv6) photoViewer.Z4.d;
                if (tv6Var != null) {
                    tv6Var.b = 0.0f;
                    tv6Var.a = 0.0f;
                    tv6Var.f = 1.0f;
                    tv6Var.e = 1.0f;
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 4:
                j5b j5bVar = (j5b) obj;
                j5bVar.H = f;
                j5bVar.invalidate();
                if (animator == j5bVar.I && (i5bVar = (i5b) runnable) != null) {
                    i5bVar.run();
                    return;
                }
                return;
            default:
                rlb rlbVar = (rlb) obj;
                rlbVar.P = null;
                rlbVar.M = f;
                rlbVar.i();
                rlbVar.r.invalidate();
                rlbVar.n.invalidate();
                runnable.run();
                rlbVar.T.e();
                ex7.e().k(102, 512);
                ex7.e().o();
                rlbVar.m();
                Runnable runnable2 = rlbVar.U;
                if (runnable2 != null) {
                    runnable2.run();
                    rlbVar.U = null;
                }
                rlbVar.r.invalidate();
                rlbVar.l0.invalidate();
                return;
        }
    }
}
