package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
public final class fn4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final Runnable c;
    public final Object d;

    public fn4(Object obj, float f, Runnable runnable, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = runnable;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        wz7 wz7Var;
        c1b c1bVar;
        byte b = this.a;
        Runnable runnable = this.c;
        float f = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                in4 in4Var = (in4) obj;
                in4Var.h = f;
                in4Var.i();
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 1:
                pc5 pc5Var = (pc5) obj;
                pc5Var.h = f;
                pc5Var.a.invalidate();
                oc5 oc5Var = (oc5) runnable;
                if (oc5Var != null) {
                    oc5Var.run();
                    return;
                }
                return;
            case 2:
                yz7 yz7Var = (yz7) obj;
                yz7Var.n = f;
                yz7Var.invalidate();
                if (animator == yz7Var.r && (wz7Var = (wz7) runnable) != null) {
                    wz7Var.run();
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
                    jd8 jd8Var = photoViewer.D1;
                    s53 s53Var = jd8Var.c;
                    if (s53Var != null) {
                        s53Var.b(0.0f);
                        s53Var.setRotated(false);
                    }
                    boolean m = jd8Var.b.m(f);
                    ImageView imageView = photoViewer.c1;
                    if (m) {
                        uub.s(imageView, wtb.qg, photoViewer.w2, PorterDuff.Mode.MULTIPLY);
                    } else {
                        imageView.setColorFilter((ColorFilter) null);
                    }
                }
                cs6 cs6Var = photoViewer.W4.c;
                if (cs6Var != null) {
                    cs6Var.b = 0.0f;
                    cs6Var.a = 0.0f;
                    cs6Var.f = 1.0f;
                    cs6Var.e = 1.0f;
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 4:
                d1b d1bVar = (d1b) obj;
                d1bVar.E = f;
                d1bVar.invalidate();
                if (animator == d1bVar.F && (c1bVar = (c1b) runnable) != null) {
                    c1bVar.run();
                    return;
                }
                return;
            default:
                nhb nhbVar = (nhb) obj;
                nhbVar.M = null;
                nhbVar.J = f;
                nhbVar.i();
                nhbVar.r.invalidate();
                nhbVar.n.invalidate();
                runnable.run();
                nhbVar.Q.e();
                ds7.e().k(100, 512);
                ds7.e().o();
                nhbVar.m();
                Runnable runnable2 = nhbVar.R;
                if (runnable2 != null) {
                    runnable2.run();
                    nhbVar.R = null;
                }
                nhbVar.r.invalidate();
                nhbVar.i0.invalidate();
                return;
        }
    }
}
