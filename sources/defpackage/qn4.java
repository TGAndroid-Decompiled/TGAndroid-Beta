package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
public final class qn4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final Runnable c;
    public final Object d;

    public qn4(Object obj, float f, Runnable runnable, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = runnable;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        e18 e18Var;
        q2b q2bVar;
        byte b = this.a;
        Runnable runnable = this.c;
        float f = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                tn4 tn4Var = (tn4) obj;
                tn4Var.h = f;
                tn4Var.i();
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 1:
                ad5 ad5Var = (ad5) obj;
                ad5Var.h = f;
                ad5Var.a.invalidate();
                zc5 zc5Var = (zc5) runnable;
                if (zc5Var != null) {
                    zc5Var.run();
                    return;
                }
                return;
            case 2:
                g18 g18Var = (g18) obj;
                g18Var.n = f;
                g18Var.invalidate();
                if (animator == g18Var.r && (e18Var = (e18) runnable) != null) {
                    e18Var.run();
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
                    se8 se8Var = photoViewer.D1;
                    s53 s53Var = se8Var.c;
                    if (s53Var != null) {
                        s53Var.b(0.0f);
                        s53Var.setRotated(false);
                    }
                    boolean m = se8Var.b.m(f);
                    ImageView imageView = photoViewer.c1;
                    if (m) {
                        jwb.s(imageView, lvb.qg, photoViewer.w2, PorterDuff.Mode.MULTIPLY);
                    } else {
                        imageView.setColorFilter((ColorFilter) null);
                    }
                }
                os6 os6Var = photoViewer.W4.c;
                if (os6Var != null) {
                    os6Var.b = 0.0f;
                    os6Var.a = 0.0f;
                    os6Var.f = 1.0f;
                    os6Var.e = 1.0f;
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 4:
                r2b r2bVar = (r2b) obj;
                r2bVar.E = f;
                r2bVar.invalidate();
                if (animator == r2bVar.F && (q2bVar = (q2b) runnable) != null) {
                    q2bVar.run();
                    return;
                }
                return;
            default:
                bjb bjbVar = (bjb) obj;
                bjbVar.M = null;
                bjbVar.J = f;
                bjbVar.i();
                bjbVar.r.invalidate();
                bjbVar.n.invalidate();
                runnable.run();
                bjbVar.Q.e();
                rt7.e().k(102, 512);
                rt7.e().o();
                bjbVar.m();
                Runnable runnable2 = bjbVar.R;
                if (runnable2 != null) {
                    runnable2.run();
                    bjbVar.R = null;
                }
                bjbVar.r.invalidate();
                bjbVar.i0.invalidate();
                return;
        }
    }
}
