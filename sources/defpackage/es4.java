package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
public final class es4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final Runnable c;
    public final Object d;

    public es4(Object obj, float f, Runnable runnable, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = runnable;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ba8 ba8Var;
        cdb cdbVar;
        byte b = this.a;
        Runnable runnable = this.c;
        float f = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                hs4 hs4Var = (hs4) obj;
                hs4Var.h = f;
                hs4Var.i();
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 1:
                ek5 ek5Var = (ek5) obj;
                ek5Var.h = f;
                ek5Var.a.invalidate();
                dk5 dk5Var = (dk5) runnable;
                if (dk5Var != null) {
                    dk5Var.run();
                    return;
                }
                return;
            case 2:
                da8 da8Var = (da8) obj;
                da8Var.n = f;
                da8Var.invalidate();
                if (animator == da8Var.r && (ba8Var = (ba8) runnable) != null) {
                    ba8Var.run();
                    return;
                }
                return;
            case 3:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                photoViewer.r6 = null;
                photoViewer.h6 = 0.0f;
                photoViewer.d6 = 0.0f;
                photoViewer.i6 = 0.0f;
                float z1 = photoViewer.z1(false);
                photoViewer.g6 = z1;
                photoViewer.c6 = z1;
                photoViewer.i0.invalidate();
                CropAreaView cropAreaView = photoViewer.G1.b.a;
                float z12 = photoViewer.z1(false);
                cropAreaView.r0 = 0.0f;
                cropAreaView.s0 = z12;
                cropAreaView.t0 = 0.0f;
                cropAreaView.u0 = 0.0f;
                cropAreaView.invalidate();
                photoViewer.G1.c.setRotated(false);
                if (Math.abs(f) > 0.0f) {
                    tn8 tn8Var = photoViewer.G1;
                    r73 r73Var = tn8Var.c;
                    if (r73Var != null) {
                        r73Var.b(0.0f);
                        r73Var.setRotated(false);
                    }
                    boolean m = tn8Var.b.m(f);
                    ImageView imageView = photoViewer.f1;
                    if (m) {
                        m7c.s(imageView, j6c.ig, photoViewer.z2, PorterDuff.Mode.MULTIPLY);
                    } else {
                        imageView.setColorFilter((ColorFilter) null);
                    }
                }
                h07 h07Var = photoViewer.Z4.c;
                if (h07Var != null) {
                    h07Var.b = 0.0f;
                    h07Var.a = 0.0f;
                    h07Var.f = 1.0f;
                    h07Var.e = 1.0f;
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 4:
                ddb ddbVar = (ddb) obj;
                ddbVar.H = f;
                ddbVar.invalidate();
                if (animator == ddbVar.I && (cdbVar = (cdb) runnable) != null) {
                    cdbVar.run();
                    return;
                }
                return;
            default:
                qtb qtbVar = (qtb) obj;
                qtbVar.P = null;
                qtbVar.M = f;
                qtbVar.i();
                qtbVar.r.invalidate();
                qtbVar.n.invalidate();
                runnable.run();
                qtbVar.T.e();
                v18.e().k(102, 512);
                v18.e().o();
                qtbVar.m();
                Runnable runnable2 = qtbVar.U;
                if (runnable2 != null) {
                    runnable2.run();
                    qtbVar.U = null;
                }
                qtbVar.r.invalidate();
                qtbVar.l0.invalidate();
                return;
        }
    }
}
