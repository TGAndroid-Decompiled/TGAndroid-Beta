package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
public final class fp4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final Runnable c;
    public final Object d;

    public fp4(Object obj, float f, Runnable runnable, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = runnable;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        t38 t38Var;
        p3b p3bVar;
        byte b = this.a;
        Runnable runnable = this.c;
        float f = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                ip4 ip4Var = (ip4) obj;
                ip4Var.h = f;
                ip4Var.i();
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 1:
                zf5 zf5Var = (zf5) obj;
                zf5Var.h = f;
                zf5Var.a.invalidate();
                yf5 yf5Var = (yf5) runnable;
                if (yf5Var != null) {
                    yf5Var.run();
                    return;
                }
                return;
            case 2:
                v38 v38Var = (v38) obj;
                v38Var.n = f;
                v38Var.invalidate();
                if (animator == v38Var.r && (t38Var = (t38) runnable) != null) {
                    t38Var.run();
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
                    sg8 sg8Var = photoViewer.G1;
                    q53 q53Var = sg8Var.c;
                    if (q53Var != null) {
                        q53Var.b(0.0f);
                        q53Var.setRotated(false);
                    }
                    boolean m = sg8Var.b.m(f);
                    ImageView imageView = photoViewer.f1;
                    if (m) {
                        cke.s(imageView, aje.ig, photoViewer.z2, PorterDuff.Mode.MULTIPLY);
                    } else {
                        imageView.setColorFilter((ColorFilter) null);
                    }
                }
                nu6 nu6Var = (nu6) photoViewer.Z4.d;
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
                q3b q3bVar = (q3b) obj;
                q3bVar.H = f;
                q3bVar.invalidate();
                if (animator == q3bVar.I && (p3bVar = (p3b) runnable) != null) {
                    p3bVar.run();
                    return;
                }
                return;
            default:
                xjb xjbVar = (xjb) obj;
                xjbVar.P = null;
                xjbVar.M = f;
                xjbVar.i();
                xjbVar.r.invalidate();
                xjbVar.n.invalidate();
                runnable.run();
                xjbVar.T.e();
                yv7.e().k(102, 512);
                yv7.e().o();
                xjbVar.m();
                Runnable runnable2 = xjbVar.U;
                if (runnable2 != null) {
                    runnable2.run();
                    xjbVar.U = null;
                }
                xjbVar.r.invalidate();
                xjbVar.l0.invalidate();
                return;
        }
    }
}
