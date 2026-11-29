package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
public final class sl4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final Runnable c;
    public final Object d;

    public sl4(Object obj, float f, Runnable runnable, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = runnable;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        gx7 gx7Var;
        fya fyaVar;
        byte b = this.a;
        Runnable runnable = this.c;
        float f = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                vl4 vl4Var = (vl4) obj;
                vl4Var.h = f;
                vl4Var.i();
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 1:
                qa5 qa5Var = (qa5) obj;
                qa5Var.h = f;
                qa5Var.a.invalidate();
                pa5 pa5Var = (pa5) runnable;
                if (pa5Var != null) {
                    pa5Var.run();
                    return;
                }
                return;
            case 2:
                ix7 ix7Var = (ix7) obj;
                ix7Var.n = f;
                ix7Var.invalidate();
                if (animator == ix7Var.r && (gx7Var = (gx7) runnable) != null) {
                    gx7Var.run();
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
                    ta8 ta8Var = photoViewer.D1;
                    a53 a53Var = ta8Var.c;
                    if (a53Var != null) {
                        a53Var.b(0.0f);
                        a53Var.setRotated(false);
                    }
                    boolean m = ta8Var.b.m(f);
                    ImageView imageView = photoViewer.c1;
                    if (m) {
                        asb.s(imageView, brb.qg, photoViewer.w2, PorterDuff.Mode.MULTIPLY);
                    } else {
                        imageView.setColorFilter((ColorFilter) null);
                    }
                }
                dq6 dq6Var = photoViewer.W4.c;
                if (dq6Var != null) {
                    dq6Var.b = 0.0f;
                    dq6Var.a = 0.0f;
                    dq6Var.f = 1.0f;
                    dq6Var.e = 1.0f;
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 4:
                gya gyaVar = (gya) obj;
                gyaVar.E = f;
                gyaVar.invalidate();
                if (animator == gyaVar.F && (fyaVar = (fya) runnable) != null) {
                    fyaVar.run();
                    return;
                }
                return;
            default:
                seb sebVar = (seb) obj;
                sebVar.M = null;
                sebVar.J = f;
                sebVar.i();
                sebVar.r.invalidate();
                sebVar.n.invalidate();
                runnable.run();
                sebVar.Q.e();
                op7.e().k(100, 512);
                op7.e().o();
                sebVar.m();
                Runnable runnable2 = sebVar.R;
                if (runnable2 != null) {
                    runnable2.run();
                    sebVar.R = null;
                }
                sebVar.r.invalidate();
                sebVar.i0.invalidate();
                return;
        }
    }
}
