package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
public final class rn4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final Runnable c;
    public final Object d;

    public rn4(Object obj, float f, Runnable runnable, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = runnable;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        l18 l18Var;
        z2b z2bVar;
        byte b = this.a;
        Runnable runnable = this.c;
        float f = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                un4 un4Var = (un4) obj;
                un4Var.h = f;
                un4Var.i();
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 1:
                gd5 gd5Var = (gd5) obj;
                gd5Var.h = f;
                gd5Var.a.invalidate();
                fd5 fd5Var = (fd5) runnable;
                if (fd5Var != null) {
                    fd5Var.run();
                    return;
                }
                return;
            case 2:
                n18 n18Var = (n18) obj;
                n18Var.n = f;
                n18Var.invalidate();
                if (animator == n18Var.r && (l18Var = (l18) runnable) != null) {
                    l18Var.run();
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
                    ze8 ze8Var = photoViewer.D1;
                    w53 w53Var = ze8Var.c;
                    if (w53Var != null) {
                        w53Var.b(0.0f);
                        w53Var.setRotated(false);
                    }
                    boolean m = ze8Var.b.m(f);
                    ImageView imageView = photoViewer.c1;
                    if (m) {
                        qwb.s(imageView, svb.og, photoViewer.w2, PorterDuff.Mode.MULTIPLY);
                    } else {
                        imageView.setColorFilter((ColorFilter) null);
                    }
                }
                us6 us6Var = photoViewer.W4.c;
                if (us6Var != null) {
                    us6Var.b = 0.0f;
                    us6Var.a = 0.0f;
                    us6Var.f = 1.0f;
                    us6Var.e = 1.0f;
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 4:
                a3b a3bVar = (a3b) obj;
                a3bVar.E = f;
                a3bVar.invalidate();
                if (animator == a3bVar.F && (z2bVar = (z2b) runnable) != null) {
                    z2bVar.run();
                    return;
                }
                return;
            default:
                kjb kjbVar = (kjb) obj;
                kjbVar.M = null;
                kjbVar.J = f;
                kjbVar.i();
                kjbVar.r.invalidate();
                kjbVar.n.invalidate();
                runnable.run();
                kjbVar.Q.e();
                yt7.e().k(102, 512);
                yt7.e().o();
                kjbVar.m();
                Runnable runnable2 = kjbVar.R;
                if (runnable2 != null) {
                    runnable2.run();
                    kjbVar.R = null;
                }
                kjbVar.r.invalidate();
                kjbVar.i0.invalidate();
                return;
        }
    }
}
