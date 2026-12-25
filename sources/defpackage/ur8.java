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
public final class ur8 extends AnimatorListenerAdapter {
    public final byte a;
    public final PhotoViewer b;

    public ur8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        boolean z;
        boolean z2;
        y42 y42Var;
        byte b = this.a;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                photoViewer.r6 = null;
                fo8 fo8Var = photoViewer.G1;
                if (fo8Var != null) {
                    boolean j = fo8Var.b.j();
                    ImageView imageView = photoViewer.e1;
                    if (j) {
                        f8c.s(imageView, d7c.ig, photoViewer.z2, PorterDuff.Mode.MULTIPLY);
                    } else {
                        imageView.setColorFilter((ColorFilter) null);
                    }
                    photoViewer.i6 = 0.0f;
                    photoViewer.i0.invalidate();
                    return;
                }
                return;
            case 1:
                photoViewer.w3 = null;
                return;
            case 2:
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.r2();
                return;
            case 3:
                photoViewer.P1.j0(false);
                fs8 fs8Var = photoViewer.P1;
                fs8Var.Y0.setTypeface(vm8.e(fs8Var.u1).j);
                fs8Var.D0.setVisibility(0);
                fs8Var.A0.setVisibility(0);
                fs8Var.B0.setVisibility(0);
                kd8 kd8Var = photoViewer.A4;
                kd8Var.f = true;
                int childCount = kd8Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    kd8Var.getChildAt(i).setVisibility(4);
                }
                photoViewer.r6 = null;
                photoViewer.w4 = (byte) 3;
                pa6 pa6Var = photoViewer.d0().P;
                if (photoViewer.w4 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                pa6Var.b(z);
                pa6 pa6Var2 = photoViewer.O1;
                if (pa6Var2 != null) {
                    if (photoViewer.w4 != 3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    pa6Var2.b(z2);
                }
                photoViewer.q6 = -1;
                float A1 = photoViewer.A1(false);
                photoViewer.c6 = A1;
                photoViewer.g6 = A1;
                photoViewer.e6 = 0.0f;
                photoViewer.f6 = 0.0f;
                photoViewer.J2(A1);
                photoViewer.x2 = true;
                photoViewer.i0.invalidate();
                ct8 ct8Var = photoViewer.d;
                if (ct8Var == null || !ct8Var.P()) {
                    photoViewer.X0();
                    return;
                }
                return;
            case 4:
                AnimatorSet animatorSet = photoViewer.F1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    photoViewer.s1.setVisibility(8);
                    photoViewer.F1 = null;
                    return;
                }
                return;
            case 5:
                cn.g3(new uo8(this, (byte) 10));
                return;
            case 6:
                photoViewer.o6 = 1.0f;
                Runnable runnable = photoViewer.r4;
                if (runnable != null) {
                    wx1 wx1Var = photoViewer.n4;
                    if (wx1Var == null && (y42Var = photoViewer.e2) != null) {
                        e eVar = y42Var.n1;
                        if (eVar instanceof wx1) {
                            wx1Var = (wx1) eVar;
                        }
                    }
                    if (wx1Var != null) {
                        vk8 vk8Var = new vk8(this, runnable, (byte) 14);
                        wx1Var.F6(vk8Var);
                        cn.h3(vk8Var, 1000L);
                        return;
                    }
                    runnable.run();
                    photoViewer.r4 = null;
                    return;
                }
                return;
            case 7:
                photoViewer.r6 = null;
                photoViewer.i0.invalidate();
                return;
            case 8:
                photoViewer.B3[0].setTag(null);
                return;
            default:
                photoViewer.B3[0].setTag(null);
                return;
        }
    }
}
