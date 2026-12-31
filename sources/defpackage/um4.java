package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
public final class um4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final Runnable c;
    public final Object d;

    public um4(Object obj, float f, Runnable runnable, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = runnable;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        c18 c18Var;
        mya myaVar;
        byte b = this.a;
        Runnable runnable = this.c;
        float f = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                xm4 xm4Var = (xm4) obj;
                xm4Var.h = f;
                xm4Var.i();
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 1:
                ed5 ed5Var = (ed5) obj;
                ed5Var.h = f;
                ed5Var.a.invalidate();
                dd5 dd5Var = (dd5) runnable;
                if (dd5Var != null) {
                    dd5Var.run();
                    return;
                }
                return;
            case 2:
                e18 e18Var = (e18) obj;
                e18Var.n = f;
                e18Var.invalidate();
                if (animator == e18Var.r && (c18Var = (c18) runnable) != null) {
                    c18Var.run();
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
                    pd8 pd8Var = photoViewer.G1;
                    c43 c43Var = pd8Var.c;
                    if (c43Var != null) {
                        c43Var.b(0.0f);
                        c43Var.setRotated(false);
                    }
                    boolean m = pd8Var.b.m(f);
                    ImageView imageView = photoViewer.f1;
                    if (m) {
                        bwe.s(imageView, ave.ig, photoViewer.z2, PorterDuff.Mode.MULTIPLY);
                    } else {
                        imageView.setColorFilter((ColorFilter) null);
                    }
                }
                wr6 wr6Var = (wr6) photoViewer.Z4.d;
                if (wr6Var != null) {
                    wr6Var.b = 0.0f;
                    wr6Var.a = 0.0f;
                    wr6Var.f = 1.0f;
                    wr6Var.e = 1.0f;
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 4:
                nya nyaVar = (nya) obj;
                nyaVar.H = f;
                nyaVar.invalidate();
                if (animator == nyaVar.I && (myaVar = (mya) runnable) != null) {
                    myaVar.run();
                    return;
                }
                return;
            default:
                neb nebVar = (neb) obj;
                nebVar.P = null;
                nebVar.M = f;
                nebVar.i();
                nebVar.r.invalidate();
                nebVar.n.invalidate();
                runnable.run();
                nebVar.T.e();
                ws7.e().k(102, 512);
                ws7.e().o();
                nebVar.m();
                Runnable runnable2 = nebVar.U;
                if (runnable2 != null) {
                    runnable2.run();
                    nebVar.U = null;
                }
                nebVar.r.invalidate();
                nebVar.l0.invalidate();
                return;
        }
    }
}
