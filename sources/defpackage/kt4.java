package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
public final class kt4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final Runnable c;
    public final Object d;

    public kt4(Object obj, float f, Runnable runnable, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = runnable;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        qb8 qb8Var;
        zeb zebVar;
        byte b = this.a;
        Runnable runnable = this.c;
        float f = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                nt4 nt4Var = (nt4) obj;
                nt4Var.h = f;
                nt4Var.i();
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 1:
                ll5 ll5Var = (ll5) obj;
                ll5Var.h = f;
                ll5Var.a.invalidate();
                kl5 kl5Var = (kl5) runnable;
                if (kl5Var != null) {
                    kl5Var.run();
                    return;
                }
                return;
            case 2:
                sb8 sb8Var = (sb8) obj;
                sb8Var.n = f;
                sb8Var.invalidate();
                if (animator == sb8Var.r && (qb8Var = (qb8) runnable) != null) {
                    qb8Var.run();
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
                    fp8 fp8Var = photoViewer.G1;
                    v83 v83Var = fp8Var.c;
                    if (v83Var != null) {
                        v83Var.b(0.0f);
                        v83Var.setRotated(false);
                    }
                    boolean m = fp8Var.b.m(f);
                    ImageView imageView = photoViewer.f1;
                    if (m) {
                        n9c.s(imageView, l8c.ig, photoViewer.z2, PorterDuff.Mode.MULTIPLY);
                    } else {
                        imageView.setColorFilter((ColorFilter) null);
                    }
                }
                s17 s17Var = photoViewer.Z4.c;
                if (s17Var != null) {
                    s17Var.b = 0.0f;
                    s17Var.a = 0.0f;
                    s17Var.f = 1.0f;
                    s17Var.e = 1.0f;
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 4:
                afb afbVar = (afb) obj;
                afbVar.H = f;
                afbVar.invalidate();
                if (animator == afbVar.I && (zebVar = (zeb) runnable) != null) {
                    zebVar.run();
                    return;
                }
                return;
            default:
                svb svbVar = (svb) obj;
                svbVar.P = null;
                svbVar.M = f;
                svbVar.i();
                svbVar.r.invalidate();
                svbVar.n.invalidate();
                runnable.run();
                svbVar.T.e();
                j38.e().k(102, 512);
                j38.e().o();
                svbVar.m();
                Runnable runnable2 = svbVar.U;
                if (runnable2 != null) {
                    runnable2.run();
                    svbVar.U = null;
                }
                svbVar.r.invalidate();
                svbVar.l0.invalidate();
                return;
        }
    }
}
