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
public final class gj4 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public gj4(View view) {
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
                bl4 bl4Var = (bl4) obj;
                AnimatorSet animatorSet = bl4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    bl4Var.l1 = null;
                    return;
                }
                return;
            case 6:
                ((jj5) obj).h = null;
                return;
            case 8:
                oz5 oz5Var = (oz5) obj;
                AnimatorSet animatorSet2 = oz5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    oz5Var.N1 = null;
                    return;
                }
                return;
            case 20:
                wg8 wg8Var = (wg8) obj;
                AnimatorSet animatorSet3 = wg8Var.N;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    wg8Var.N = null;
                    return;
                }
                return;
            case 21:
                ci8 ci8Var = (ci8) obj;
                if (animator.equals(ci8Var.l0)) {
                    ci8Var.l0 = null;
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
                hj4 hj4Var = (hj4) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                hj4Var.s = f7;
                hj4Var.invalidate();
                return;
            case 1:
                bl4 bl4Var = (bl4) obj;
                AnimatorSet animatorSet = bl4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z3) {
                        bl4Var.m1.setVisibility(4);
                    }
                    bl4Var.l1 = null;
                    return;
                }
                return;
            case 2:
                jr4 jr4Var = (jr4) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                jr4Var.n = f7;
                jr4Var.invalidate();
                return;
            case 3:
                if (!z3) {
                    ((dy4) obj).J.setVisibility(8);
                    return;
                }
                return;
            case 4:
                xf5 xf5Var = (xf5) obj;
                xf5Var.F4 = null;
                yva subtitleTextView = xf5Var.D1.getSubtitleTextView();
                if (!z3) {
                    f8 = bm.M(20.0f);
                }
                subtitleTextView.setTranslationY(f8);
                return;
            case 5:
                fh5 fh5Var = (fh5) obj;
                dh5 dh5Var = fh5Var.a;
                if (!fh5Var.H) {
                    if (z3) {
                        f8 = 1.0f;
                    }
                    fh5Var.d0 = f8;
                    fh5Var.W.setPinnedProgress(f8);
                    dh5Var.setScaleX(1.0f - (fh5Var.d0 * 0.6f));
                    dh5Var.setScaleY(1.0f - (fh5Var.d0 * 0.6f));
                    if (fh5Var.Y) {
                        fh5Var.j();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                jj5 jj5Var = (jj5) obj;
                if (jj5Var.h != null && (oj1Var = jj5Var.f) != null) {
                    if (z3) {
                        oj1Var.setVisibility(4);
                    } else {
                        jj5Var.n.setVisibility(4);
                    }
                    jj5Var.h = null;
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
                oz5 oz5Var = (oz5) obj;
                AnimatorSet animatorSet2 = oz5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z3) {
                        oz5Var.O1.setVisibility(4);
                    }
                    oz5Var.N1 = null;
                    return;
                }
                return;
            case 9:
                zz5 zz5Var = (zz5) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                zz5Var.X1 = f7;
                zz5Var.b.invalidate();
                if (!z3) {
                    zz5Var.L1.setVisibility(8);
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
                vd8 vd8Var = (vd8) obj;
                cv cvVar = vd8Var.c;
                if (z3) {
                    f7 = 0.0f;
                }
                cvVar.setAlpha(f7);
                View view2 = vd8Var.a;
                if (!z3) {
                    f8 = 0.5f;
                }
                view2.setAlpha(f8);
                vd8Var.invalidate();
                return;
            case 12:
                no6 no6Var = (no6) obj;
                if (!z3) {
                    no6Var.W.setVisibility(4);
                }
                AnimatorSet animatorSet3 = no6Var.M;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    no6Var.M = null;
                    return;
                }
                return;
            case 13:
                fc7 fc7Var = (fc7) obj;
                if (fc7Var.getParent() != null) {
                    ((ViewGroup) fc7Var.getParent()).removeView(fc7Var);
                }
                rt1 rt1Var = (rt1) fc7Var;
                hb7 hb7Var = rt1Var.I.x5;
                if (hb7Var != null) {
                    hb7Var.x = null;
                }
                if (z3) {
                    bm.g3(new qt1(rt1Var, (byte) 1), 15L);
                    return;
                }
                return;
            case 14:
                zb7 zb7Var = (zb7) obj;
                zb7Var.Q = null;
                zb7Var.g(z3, false);
                return;
            case 15:
                rj7 rj7Var = (rj7) obj;
                if (z3) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                rj7Var.e = f;
                rj7Var.invalidate();
                for (int i4 = 0; i4 < 2; i4++) {
                    rj7Var.c[i4].setTranslationX(bm.X1(rj7Var.e, 0, -bm.M(62.0f)));
                    TextView textView = rj7Var.c[i4];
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
                    TextView textView2 = rj7Var.c[i4];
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
                    textView2.setAlpha(bm.U1(f2, f3, rj7Var.e));
                    rj7Var.d[i4].setTranslationX(bm.X1(rj7Var.e, 0, -bm.M(62.0f)));
                    TextView textView3 = rj7Var.d[i4];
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
                    TextView textView4 = rj7Var.d[i4];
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
                    textView4.setAlpha(bm.U1(f4, f5, rj7Var.e));
                }
                return;
            case 16:
                if (!z3) {
                    ((bq7) obj).b.setVisibility(8);
                    return;
                }
                return;
            case 17:
                u58 u58Var = (u58) obj;
                if (!z3) {
                    u58Var.A1.setVisibility(8);
                    u58Var.A1.k();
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
                w78 w78Var = (w78) obj;
                TextView textView5 = w78Var.x;
                b6 b6Var = w78Var.e;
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
                w78Var.s.setAlpha(bm.U1(0.0f, 1.0f, f6));
                return;
            case 20:
                wg8 wg8Var = (wg8) obj;
                AnimatorSet animatorSet4 = wg8Var.N;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    wg8Var.N = null;
                    if (!z3) {
                        wg8Var.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                ci8 ci8Var = (ci8) obj;
                if (animator.equals(ci8Var.l0)) {
                    if (!z3) {
                        ci8Var.a0.setVisibility(4);
                        ci8Var.b0.setVisibility(4);
                    }
                    ci8Var.l0 = null;
                    return;
                }
                return;
            case 22:
                ln8 ln8Var = (ln8) obj;
                ((uo2) ln8Var).E.n1.e();
                if (z3) {
                    ln8Var.x.accept(Integer.valueOf(ln8Var.s));
                }
                if (ln8Var.getParent() != null) {
                    ((ViewGroup) ln8Var.getParent()).removeView(ln8Var);
                    return;
                }
                return;
            case 23:
                gr8 gr8Var = (gr8) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                gr8Var.F = f7;
                return;
            case 24:
                lt8 lt8Var = (lt8) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                lt8Var.P = f7;
                lt8Var.f.invalidate();
                jt8 jt8Var = lt8Var.h;
                if (jt8Var != null) {
                    jt8Var.invalidate();
                    return;
                }
                return;
            case 25:
                e19 e19Var = (e19) obj;
                ProfileActivity profileActivity = e19Var.n;
                if (e19Var.h) {
                    lva lvaVar = profileActivity.U0;
                    if (lvaVar != null) {
                        lvaVar.setClickable(false);
                    }
                } else {
                    e19Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.s7;
                profileActivity.t4(false);
                return;
            case 26:
                p69 p69Var = (p69) obj;
                if (z3) {
                    p69Var.c.setVisibility(8);
                    return;
                } else {
                    p69Var.f.setVisibility(8);
                    return;
                }
            case 27:
                if (!z3) {
                    ((km9) obj).w.setVisibility(8);
                    return;
                }
                return;
            case 28:
                o5a o5aVar = (o5a) obj;
                if (animator == o5aVar.H) {
                    if (!z3) {
                        f7 = 0.0f;
                    }
                    o5aVar.G = f7;
                    o5aVar.setShown(f7);
                    if (!z3) {
                        o5aVar.setVisibility(8);
                    }
                    o5aVar.b(true);
                    return;
                }
                return;
            default:
                j7a j7aVar = (j7a) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                j7aVar.w = f7;
                if (j7aVar.T) {
                    j7aVar.O.invalidate();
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
                    ((no6) obj).W.setVisibility(0);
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
                e19 e19Var = (e19) obj;
                ProfileActivity profileActivity = e19Var.n;
                lva lvaVar = profileActivity.U0;
                if (lvaVar != null && !z) {
                    lvaVar.setClickable(true);
                }
                profileActivity.i4(true);
                e19Var.setVisibility(0);
                profileActivity.t4(false);
                return;
            case 26:
                p69 p69Var = (p69) obj;
                ImageView imageView = p69Var.c;
                yi2 yi2Var = p69Var.f;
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

    public gj4(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public gj4(View view, boolean z) {
        this.a = (byte) 7;
        this.c = view;
        this.b = z;
    }
}
