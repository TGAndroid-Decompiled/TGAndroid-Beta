package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
public final class mm4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final Runnable c;
    public final Object d;

    public mm4(Object obj, float f, Runnable runnable, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = runnable;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        hz7 hz7Var;
        k0b k0bVar;
        byte b = this.a;
        Runnable runnable = this.c;
        float f = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                pm4 pm4Var = (pm4) obj;
                pm4Var.h = f;
                pm4Var.i();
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
                jz7 jz7Var = (jz7) obj;
                jz7Var.n = f;
                jz7Var.invalidate();
                if (animator == jz7Var.r && (hz7Var = (hz7) runnable) != null) {
                    hz7Var.run();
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
                    uc8 uc8Var = photoViewer.D1;
                    z43 z43Var = uc8Var.c;
                    if (z43Var != null) {
                        z43Var.b(0.0f);
                        z43Var.setRotated(false);
                    }
                    boolean m = uc8Var.b.m(f);
                    ImageView imageView = photoViewer.c1;
                    if (m) {
                        cub.s(imageView, etb.qg, photoViewer.w2, PorterDuff.Mode.MULTIPLY);
                    } else {
                        imageView.setColorFilter((ColorFilter) null);
                    }
                }
                jr6 jr6Var = photoViewer.W4.c;
                if (jr6Var != null) {
                    jr6Var.b = 0.0f;
                    jr6Var.a = 0.0f;
                    jr6Var.f = 1.0f;
                    jr6Var.e = 1.0f;
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 4:
                l0b l0bVar = (l0b) obj;
                l0bVar.E = f;
                l0bVar.invalidate();
                if (animator == l0bVar.F && (k0bVar = (k0b) runnable) != null) {
                    k0bVar.run();
                    return;
                }
                return;
            default:
                vgb vgbVar = (vgb) obj;
                vgbVar.M = null;
                vgbVar.J = f;
                vgbVar.i();
                vgbVar.r.invalidate();
                vgbVar.n.invalidate();
                runnable.run();
                vgbVar.Q.e();
                or7.e().k(100, 512);
                or7.e().o();
                vgbVar.m();
                Runnable runnable2 = vgbVar.R;
                if (runnable2 != null) {
                    runnable2.run();
                    vgbVar.R = null;
                }
                vgbVar.r.invalidate();
                vgbVar.i0.invalidate();
                return;
        }
    }
}
