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
public final class jg4 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public jg4(View view) {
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
                ei4 ei4Var = (ei4) obj;
                AnimatorSet animatorSet = ei4Var.p1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ei4Var.p1 = null;
                    return;
                }
                return;
            case 6:
                ((ze5) obj).h = null;
                return;
            case 8:
                ev5 ev5Var = (ev5) obj;
                AnimatorSet animatorSet2 = ev5Var.R1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    ev5Var.R1 = null;
                    return;
                }
                return;
            case 20:
                ib8 ib8Var = (ib8) obj;
                AnimatorSet animatorSet3 = ib8Var.L;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    ib8Var.L = null;
                    return;
                }
                return;
            case 21:
                qc8 qc8Var = (qc8) obj;
                if (animator.equals(qc8Var.l0)) {
                    qc8Var.l0 = null;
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
        fi1 fi1Var;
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
                kg4 kg4Var = (kg4) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                kg4Var.s = f7;
                kg4Var.invalidate();
                return;
            case 1:
                ei4 ei4Var = (ei4) obj;
                AnimatorSet animatorSet = ei4Var.p1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z3) {
                        ei4Var.q1.setVisibility(4);
                    }
                    ei4Var.p1 = null;
                    return;
                }
                return;
            case 2:
                oo4 oo4Var = (oo4) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                oo4Var.n = f7;
                oo4Var.invalidate();
                return;
            case 3:
                if (!z3) {
                    ((cv4) obj).J.setVisibility(8);
                    return;
                }
                return;
            case 4:
                lb5 lb5Var = (lb5) obj;
                lb5Var.J4 = null;
                xpa subtitleTextView = lb5Var.H1.getSubtitleTextView();
                if (!z3) {
                    f8 = hl.M(20.0f);
                }
                subtitleTextView.setTranslationY(f8);
                return;
            case 5:
                tc5 tc5Var = (tc5) obj;
                rc5 rc5Var = tc5Var.a;
                if (!tc5Var.H) {
                    if (z3) {
                        f8 = 1.0f;
                    }
                    tc5Var.d0 = f8;
                    tc5Var.W.setPinnedProgress(f8);
                    rc5Var.setScaleX(1.0f - (tc5Var.d0 * 0.6f));
                    rc5Var.setScaleY(1.0f - (tc5Var.d0 * 0.6f));
                    if (tc5Var.Y) {
                        tc5Var.j();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                ze5 ze5Var = (ze5) obj;
                if (ze5Var.h != null && (fi1Var = ze5Var.f) != null) {
                    if (z3) {
                        fi1Var.setVisibility(4);
                    } else {
                        ze5Var.n.setVisibility(4);
                    }
                    ze5Var.h = null;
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
                ev5 ev5Var = (ev5) obj;
                AnimatorSet animatorSet2 = ev5Var.R1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z3) {
                        ev5Var.S1.setVisibility(4);
                    }
                    ev5Var.R1 = null;
                    return;
                }
                return;
            case 9:
                ov5 ov5Var = (ov5) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                ov5Var.b2 = f7;
                ov5Var.b.invalidate();
                if (!z3) {
                    ov5Var.P1.setVisibility(8);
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
                    hl.r(runnable);
                    limitPreviewView.l0.run();
                    return;
                }
                return;
            case 11:
                h88 h88Var = (h88) obj;
                fu fuVar = h88Var.c;
                if (z3) {
                    f7 = 0.0f;
                }
                fuVar.setAlpha(f7);
                View view2 = h88Var.a;
                if (!z3) {
                    f8 = 0.5f;
                }
                view2.setAlpha(f8);
                h88Var.invalidate();
                return;
            case 12:
                ak6 ak6Var = (ak6) obj;
                if (!z3) {
                    ak6Var.W.setVisibility(4);
                }
                AnimatorSet animatorSet3 = ak6Var.M;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    ak6Var.M = null;
                    return;
                }
                return;
            case 13:
                b87 b87Var = (b87) obj;
                if (b87Var.getParent() != null) {
                    ((ViewGroup) b87Var.getParent()).removeView(b87Var);
                }
                ms1 ms1Var = (ms1) b87Var;
                e77 e77Var = ms1Var.I.x5;
                if (e77Var != null) {
                    e77Var.x = null;
                }
                if (z3) {
                    hl.e3(new ls1(ms1Var, (byte) 1), 15L);
                    return;
                }
                return;
            case 14:
                v77 v77Var = (v77) obj;
                v77Var.Q = null;
                v77Var.g(z3, false);
                return;
            case 15:
                hf7 hf7Var = (hf7) obj;
                if (z3) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                hf7Var.e = f;
                hf7Var.invalidate();
                for (int i4 = 0; i4 < 2; i4++) {
                    hf7Var.c[i4].setTranslationX(hl.V1(hf7Var.e, 0, -hl.M(62.0f)));
                    TextView textView = hf7Var.c[i4];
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
                    TextView textView2 = hf7Var.c[i4];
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
                    textView2.setAlpha(hl.S1(f2, f3, hf7Var.e));
                    hf7Var.d[i4].setTranslationX(hl.V1(hf7Var.e, 0, -hl.M(62.0f)));
                    TextView textView3 = hf7Var.d[i4];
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
                    TextView textView4 = hf7Var.d[i4];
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
                    textView4.setAlpha(hl.S1(f4, f5, hf7Var.e));
                }
                return;
            case 16:
                if (!z3) {
                    ((yl7) obj).b.setVisibility(8);
                    return;
                }
                return;
            case 17:
                h08 h08Var = (h08) obj;
                if (!z3) {
                    h08Var.P1.setVisibility(8);
                    h08Var.P1.k();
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
                k28 k28Var = (k28) obj;
                TextView textView5 = k28Var.x;
                b6 b6Var = k28Var.e;
                if (z3) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                b6Var.setScaleX(hl.S1(0.8f, 1.0f, f6));
                b6Var.setScaleY(hl.S1(0.8f, 1.0f, f6));
                b6Var.setAlpha(hl.S1(0.0f, 1.0f, f6));
                textView5.setScaleX(hl.S1(1.0f, 0.9f, f6));
                textView5.setScaleY(hl.S1(1.0f, 0.9f, f6));
                textView5.setAlpha(hl.S1(1.0f, 0.0f, f6));
                k28Var.s.setAlpha(hl.S1(0.0f, 1.0f, f6));
                return;
            case 20:
                ib8 ib8Var = (ib8) obj;
                AnimatorSet animatorSet4 = ib8Var.L;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    ib8Var.L = null;
                    if (!z3) {
                        ib8Var.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                qc8 qc8Var = (qc8) obj;
                if (animator.equals(qc8Var.l0)) {
                    if (!z3) {
                        qc8Var.a0.setVisibility(4);
                        qc8Var.b0.setVisibility(4);
                    }
                    qc8Var.l0 = null;
                    return;
                }
                return;
            case 22:
                yh8 yh8Var = (yh8) obj;
                ((sm2) yh8Var).E.r1.e();
                if (z3) {
                    yh8Var.x.accept(Integer.valueOf(yh8Var.s));
                }
                if (yh8Var.getParent() != null) {
                    ((ViewGroup) yh8Var.getParent()).removeView(yh8Var);
                    return;
                }
                return;
            case 23:
                ul8 ul8Var = (ul8) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                ul8Var.F = f7;
                return;
            case 24:
                zn8 zn8Var = (zn8) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                zn8Var.P = f7;
                zn8Var.f.invalidate();
                xn8 xn8Var = zn8Var.h;
                if (xn8Var != null) {
                    xn8Var.invalidate();
                    return;
                }
                return;
            case 25:
                nv8 nv8Var = (nv8) obj;
                ProfileActivity profileActivity = nv8Var.n;
                if (nv8Var.h) {
                    kpa kpaVar = profileActivity.U0;
                    if (kpaVar != null) {
                        kpaVar.setClickable(false);
                    }
                } else {
                    nv8Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.Z6;
                profileActivity.h4(false);
                return;
            case 26:
                w09 w09Var = (w09) obj;
                if (z3) {
                    w09Var.c.setVisibility(8);
                    return;
                } else {
                    w09Var.f.setVisibility(8);
                    return;
                }
            case 27:
                if (!z3) {
                    ((eh9) obj).x.setVisibility(8);
                    return;
                }
                return;
            case 28:
                g0a g0aVar = (g0a) obj;
                if (animator == g0aVar.H) {
                    if (!z3) {
                        f7 = 0.0f;
                    }
                    g0aVar.G = f7;
                    g0aVar.setShown(f7);
                    if (!z3) {
                        g0aVar.setVisibility(8);
                    }
                    g0aVar.b(true);
                    return;
                }
                return;
            default:
                c2a c2aVar = (c2a) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                c2aVar.w = f7;
                if (c2aVar.T) {
                    c2aVar.O.invalidate();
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
                    ((ak6) obj).W.setVisibility(0);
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
                nv8 nv8Var = (nv8) obj;
                ProfileActivity profileActivity = nv8Var.n;
                kpa kpaVar = profileActivity.U0;
                if (kpaVar != null && !z) {
                    kpaVar.setClickable(true);
                }
                profileActivity.W3(true);
                nv8Var.setVisibility(0);
                profileActivity.h4(false);
                return;
            case 26:
                w09 w09Var = (w09) obj;
                ImageView imageView = w09Var.c;
                yg2 yg2Var = w09Var.f;
                if (z) {
                    yg2Var.setAlpha(0.0f);
                    yg2Var.setVisibility(0);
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

    public jg4(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public jg4(View view, boolean z) {
        this.a = (byte) 7;
        this.c = view;
        this.b = z;
    }
}
