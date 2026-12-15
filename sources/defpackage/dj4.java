package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.ProfileActivity;
public final class dj4 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public dj4(View view) {
        this.a = (byte) 7;
        this.c = view;
        this.b = true;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 1:
                yk4 yk4Var = (yk4) obj;
                AnimatorSet animatorSet = yk4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    yk4Var.l1 = null;
                    return;
                }
                return;
            case 6:
                ((ej5) obj).h = null;
                return;
            case 8:
                jz5 jz5Var = (jz5) obj;
                AnimatorSet animatorSet2 = jz5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    jz5Var.N1 = null;
                    return;
                }
                return;
            case 20:
                qg8 qg8Var = (qg8) obj;
                AnimatorSet animatorSet3 = qg8Var.N;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    qg8Var.N = null;
                    return;
                }
                return;
            case 21:
                wh8 wh8Var = (wh8) obj;
                if (animator.equals(wh8Var.l0)) {
                    wh8Var.l0 = null;
                    return;
                }
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        oj1 oj1Var;
        float f;
        boolean z;
        int i;
        float f2;
        float f3;
        boolean z2;
        int i2;
        float f4;
        float f5;
        float f6;
        byte b = this.a;
        int i3 = 4;
        float f7 = 1.0f;
        float f8 = 0.0f;
        boolean z3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ej4 ej4Var = (ej4) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                ej4Var.s = f7;
                ej4Var.invalidate();
                return;
            case 1:
                yk4 yk4Var = (yk4) obj;
                AnimatorSet animatorSet = yk4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z3) {
                        yk4Var.m1.setVisibility(4);
                    }
                    yk4Var.l1 = null;
                    return;
                }
                return;
            case 2:
                gr4 gr4Var = (gr4) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                gr4Var.n = f7;
                gr4Var.invalidate();
                return;
            case 3:
                if (!z3) {
                    ((yx4) obj).J.setVisibility(8);
                    return;
                }
                return;
            case 4:
                sf5 sf5Var = (sf5) obj;
                sf5Var.F4 = null;
                sva subtitleTextView = sf5Var.D1.getSubtitleTextView();
                if (!z3) {
                    f8 = bm.M(20.0f);
                }
                subtitleTextView.setTranslationY(f8);
                return;
            case 5:
                ah5 ah5Var = (ah5) obj;
                yg5 yg5Var = ah5Var.a;
                if (!ah5Var.H) {
                    if (z3) {
                        f8 = 1.0f;
                    }
                    ah5Var.d0 = f8;
                    ah5Var.W.setPinnedProgress(f8);
                    yg5Var.setScaleX(1.0f - (ah5Var.d0 * 0.6f));
                    yg5Var.setScaleY(1.0f - (ah5Var.d0 * 0.6f));
                    if (ah5Var.Y) {
                        ah5Var.j();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                ej5 ej5Var = (ej5) obj;
                if (ej5Var.h != null && (oj1Var = ej5Var.f) != null) {
                    if (z3) {
                        oj1Var.setVisibility(4);
                    } else {
                        ej5Var.n.setVisibility(4);
                    }
                    ej5Var.h = null;
                    return;
                }
                return;
            case 7:
                super.onAnimationEnd(animator);
                View view = (View) obj;
                if (z3) {
                    i3 = 8;
                }
                view.setVisibility(i3);
                return;
            case 8:
                jz5 jz5Var = (jz5) obj;
                AnimatorSet animatorSet2 = jz5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z3) {
                        jz5Var.O1.setVisibility(4);
                    }
                    jz5Var.N1 = null;
                    return;
                }
                return;
            case 9:
                uz5 uz5Var = (uz5) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                uz5Var.X1 = f7;
                uz5Var.b.invalidate();
                if (!z3) {
                    uz5Var.L1.setVisibility(8);
                    return;
                }
                return;
            case 10:
                LimitPreviewView limitPreviewView = (LimitPreviewView) obj;
                if (z3) {
                    limitPreviewView.k0 = false;
                }
                Runnable runnable = limitPreviewView.l0;
                if (runnable != null) {
                    bm.r(runnable);
                    limitPreviewView.l0.run();
                    return;
                }
                return;
            case 11:
                pd8 pd8Var = (pd8) obj;
                cv cvVar = pd8Var.c;
                if (z3) {
                    f7 = 0.0f;
                }
                cvVar.setAlpha(f7);
                View view2 = pd8Var.a;
                if (!z3) {
                    f8 = 0.5f;
                }
                view2.setAlpha(f8);
                pd8Var.invalidate();
                return;
            case 12:
                io6 io6Var = (io6) obj;
                if (!z3) {
                    io6Var.W.setVisibility(4);
                }
                AnimatorSet animatorSet3 = io6Var.M;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    io6Var.M = null;
                    return;
                }
                return;
            case 13:
                yb7 yb7Var = (yb7) obj;
                if (yb7Var.getParent() != null) {
                    ((ViewGroup) yb7Var.getParent()).removeView(yb7Var);
                }
                rt1 rt1Var = (rt1) yb7Var;
                bb7 bb7Var = rt1Var.I.x5;
                if (bb7Var != null) {
                    bb7Var.x = null;
                }
                if (z3) {
                    bm.g3(new qt1(rt1Var, (byte) 1), 15L);
                    return;
                }
                return;
            case 14:
                sb7 sb7Var = (sb7) obj;
                sb7Var.Q = null;
                sb7Var.g(z3, false);
                return;
            case 15:
                lj7 lj7Var = (lj7) obj;
                if (z3) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                lj7Var.e = f;
                lj7Var.invalidate();
                for (int i4 = 0; i4 < 2; i4++) {
                    lj7Var.c[i4].setTranslationX(bm.X1(lj7Var.e, 0, -bm.M(62.0f)));
                    TextView textView = lj7Var.c[i4];
                    if (i4 == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z == z3) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    textView.setVisibility(i);
                    TextView textView2 = lj7Var.c[i4];
                    if (i4 == 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    if (i4 == 1) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    textView2.setAlpha(bm.U1(f2, f3, lj7Var.e));
                    lj7Var.d[i4].setTranslationX(bm.X1(lj7Var.e, 0, -bm.M(62.0f)));
                    TextView textView3 = lj7Var.d[i4];
                    if (i4 == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2 == z3) {
                        i2 = 0;
                    } else {
                        i2 = 8;
                    }
                    textView3.setVisibility(i2);
                    TextView textView4 = lj7Var.d[i4];
                    if (i4 == 0) {
                        f4 = 1.0f;
                    } else {
                        f4 = 0.0f;
                    }
                    if (i4 == 1) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.0f;
                    }
                    textView4.setAlpha(bm.U1(f4, f5, lj7Var.e));
                }
                return;
            case 16:
                if (!z3) {
                    ((vp7) obj).b.setVisibility(8);
                    return;
                }
                return;
            case 17:
                o58 o58Var = (o58) obj;
                if (!z3) {
                    o58Var.A1.setVisibility(8);
                    o58Var.A1.k();
                    return;
                }
                return;
            case 18:
                if (!z3) {
                    ((PasscodeActivity) obj).w.setVisibility(8);
                    return;
                }
                return;
            case 19:
                q78 q78Var = (q78) obj;
                TextView textView5 = q78Var.x;
                b6 b6Var = q78Var.e;
                if (z3) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                b6Var.setScaleX(bm.U1(0.8f, 1.0f, f6));
                b6Var.setScaleY(bm.U1(0.8f, 1.0f, f6));
                b6Var.setAlpha(bm.U1(0.0f, 1.0f, f6));
                textView5.setScaleX(bm.U1(1.0f, 0.9f, f6));
                textView5.setScaleY(bm.U1(1.0f, 0.9f, f6));
                textView5.setAlpha(bm.U1(1.0f, 0.0f, f6));
                q78Var.s.setAlpha(bm.U1(0.0f, 1.0f, f6));
                return;
            case 20:
                qg8 qg8Var = (qg8) obj;
                AnimatorSet animatorSet4 = qg8Var.N;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    qg8Var.N = null;
                    if (!z3) {
                        qg8Var.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                wh8 wh8Var = (wh8) obj;
                if (animator.equals(wh8Var.l0)) {
                    if (!z3) {
                        wh8Var.a0.setVisibility(4);
                        wh8Var.b0.setVisibility(4);
                    }
                    wh8Var.l0 = null;
                    return;
                }
                return;
            case 22:
                fn8 fn8Var = (fn8) obj;
                ((uo2) fn8Var).E.n1.e();
                if (z3) {
                    fn8Var.x.accept(Integer.valueOf(fn8Var.s));
                }
                if (fn8Var.getParent() != null) {
                    ((ViewGroup) fn8Var.getParent()).removeView(fn8Var);
                    return;
                }
                return;
            case 23:
                ar8 ar8Var = (ar8) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                ar8Var.F = f7;
                return;
            case 24:
                ft8 ft8Var = (ft8) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                ft8Var.P = f7;
                ft8Var.f.invalidate();
                dt8 dt8Var = ft8Var.h;
                if (dt8Var != null) {
                    dt8Var.invalidate();
                    return;
                }
                return;
            case 25:
                y09 y09Var = (y09) obj;
                ProfileActivity profileActivity = y09Var.n;
                if (y09Var.h) {
                    fva fvaVar = profileActivity.U0;
                    if (fvaVar != null) {
                        fvaVar.setClickable(false);
                    }
                } else {
                    y09Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.s7;
                profileActivity.t4(false);
                return;
            case 26:
                j69 j69Var = (j69) obj;
                if (z3) {
                    j69Var.c.setVisibility(8);
                    return;
                } else {
                    j69Var.f.setVisibility(8);
                    return;
                }
            case 27:
                if (!z3) {
                    ((em9) obj).w.setVisibility(8);
                    return;
                }
                return;
            case 28:
                i5a i5aVar = (i5a) obj;
                if (animator == i5aVar.H) {
                    if (!z3) {
                        f7 = 0.0f;
                    }
                    i5aVar.G = f7;
                    i5aVar.setShown(f7);
                    if (!z3) {
                        i5aVar.setVisibility(8);
                    }
                    i5aVar.b(true);
                    return;
                }
                return;
            default:
                d7a d7aVar = (d7a) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                d7aVar.w = f7;
                if (d7aVar.T) {
                    d7aVar.O.invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        boolean z = this.b;
        switch (b) {
            case 12:
                if (z) {
                    ((io6) obj).W.setVisibility(0);
                    return;
                }
                return;
            case 18:
                if (z) {
                    ((PasscodeActivity) obj).w.setVisibility(0);
                    return;
                }
                return;
            case 25:
                y09 y09Var = (y09) obj;
                ProfileActivity profileActivity = y09Var.n;
                fva fvaVar = profileActivity.U0;
                if (fvaVar != null && !z) {
                    fvaVar.setClickable(true);
                }
                profileActivity.i4(true);
                y09Var.setVisibility(0);
                profileActivity.t4(false);
                return;
            case 26:
                j69 j69Var = (j69) obj;
                ImageView imageView = j69Var.c;
                yi2 yi2Var = j69Var.f;
                if (z) {
                    yi2Var.setAlpha(0.0f);
                    yi2Var.setVisibility(0);
                    return;
                }
                imageView.setAlpha(0.0f);
                imageView.setVisibility(0);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public dj4(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public dj4(View view, boolean z) {
        this.a = (byte) 7;
        this.c = view;
        this.b = z;
    }
}
