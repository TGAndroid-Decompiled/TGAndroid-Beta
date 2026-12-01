package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class ig8 extends AnimatorListenerAdapter {
    public final byte a;
    public final PhotoViewer b;

    public ig8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        boolean z;
        boolean z2;
        j22 j22Var;
        byte b = this.a;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                photoViewer.o6 = null;
                tc8 tc8Var = photoViewer.D1;
                if (tc8Var != null) {
                    boolean j = tc8Var.b.j();
                    ImageView imageView = photoViewer.b1;
                    if (j) {
                        aub.s(imageView, ctb.qg, photoViewer.w2, PorterDuff.Mode.MULTIPLY);
                    } else {
                        imageView.setColorFilter((ColorFilter) null);
                    }
                    photoViewer.f6 = 0.0f;
                    photoViewer.f0.invalidate();
                    return;
                }
                return;
            case 1:
                photoViewer.t3 = null;
                return;
            case 2:
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.q2();
                return;
            case 3:
                photoViewer.M1.p0(false);
                tg8 tg8Var = photoViewer.M1;
                tg8Var.k1.setTypeface(jb8.e(tg8Var.F1).j);
                tg8Var.P0.setVisibility(0);
                tg8Var.M0.setVisibility(0);
                tg8Var.N0.setVisibility(0);
                y18 y18Var = photoViewer.x4;
                y18Var.f = true;
                int childCount = y18Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    y18Var.getChildAt(i).setVisibility(4);
                }
                photoViewer.o6 = null;
                photoViewer.t4 = (byte) 3;
                t06 t06Var = photoViewer.d0().M;
                if (photoViewer.t4 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                t06Var.b(z);
                t06 t06Var2 = photoViewer.L1;
                if (t06Var2 != null) {
                    if (photoViewer.t4 != 3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    t06Var2.b(z2);
                }
                photoViewer.n6 = -1;
                float z1 = photoViewer.z1(false);
                photoViewer.Z5 = z1;
                photoViewer.d6 = z1;
                photoViewer.b6 = 0.0f;
                photoViewer.c6 = 0.0f;
                photoViewer.I2(z1);
                photoViewer.u2 = true;
                photoViewer.f0.invalidate();
                qh8 qh8Var = photoViewer.d;
                if (qh8Var == null || !qh8Var.P()) {
                    photoViewer.W0();
                    return;
                }
                return;
            case 4:
                AnimatorSet animatorSet = photoViewer.C1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    photoViewer.p1.setVisibility(8);
                    photoViewer.C1 = null;
                    return;
                }
                return;
            case 5:
                gl.d3(new a78(this, (byte) 19));
                return;
            case 6:
                photoViewer.l6 = 1.0f;
                Runnable runnable = photoViewer.o4;
                if (runnable != null) {
                    ov1 ov1Var = photoViewer.k4;
                    if (ov1Var == null && (j22Var = photoViewer.b2) != null) {
                        e eVar = j22Var.k1;
                        if (eVar instanceof ov1) {
                            ov1Var = (ov1) eVar;
                        }
                    }
                    if (ov1Var != null) {
                        l68 l68Var = new l68(this, runnable, (byte) 17);
                        ov1Var.y6(l68Var);
                        gl.e3(l68Var, 1000L);
                        return;
                    }
                    runnable.run();
                    photoViewer.o4 = null;
                    return;
                }
                return;
            case 7:
                photoViewer.o6 = null;
                photoViewer.f0.invalidate();
                return;
            case 8:
                photoViewer.y3[0].setTag(null);
                return;
            default:
                photoViewer.y3[0].setTag(null);
                return;
        }
    }
}
