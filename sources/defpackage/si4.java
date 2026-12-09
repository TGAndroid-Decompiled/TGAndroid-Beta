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
public final class si4 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public si4(View view) {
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
                mk4 mk4Var = (mk4) obj;
                AnimatorSet animatorSet = mk4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    mk4Var.l1 = null;
                    return;
                }
                return;
            case 6:
                ((ki5) obj).h = null;
                return;
            case 8:
                py5 py5Var = (py5) obj;
                AnimatorSet animatorSet2 = py5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    py5Var.N1 = null;
                    return;
                }
                return;
            case 20:
                xf8 xf8Var = (xf8) obj;
                AnimatorSet animatorSet3 = xf8Var.L;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    xf8Var.L = null;
                    return;
                }
                return;
            case 21:
                eh8 eh8Var = (eh8) obj;
                if (animator.equals(eh8Var.l0)) {
                    eh8Var.l0 = null;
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
                ti4 ti4Var = (ti4) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                ti4Var.s = f7;
                ti4Var.invalidate();
                return;
            case 1:
                mk4 mk4Var = (mk4) obj;
                AnimatorSet animatorSet = mk4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z3) {
                        mk4Var.m1.setVisibility(4);
                    }
                    mk4Var.l1 = null;
                    return;
                }
                return;
            case 2:
                vq4 vq4Var = (vq4) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                vq4Var.n = f7;
                vq4Var.invalidate();
                return;
            case 3:
                if (!z3) {
                    ((mx4) obj).J.setVisibility(8);
                    return;
                }
                return;
            case 4:
                xe5 xe5Var = (xe5) obj;
                xe5Var.F4 = null;
                qua subtitleTextView = xe5Var.D1.getSubtitleTextView();
                if (!z3) {
                    f8 = bm.M(20.0f);
                }
                subtitleTextView.setTranslationY(f8);
                return;
            case 5:
                fg5 fg5Var = (fg5) obj;
                dg5 dg5Var = fg5Var.a;
                if (!fg5Var.H) {
                    if (z3) {
                        f8 = 1.0f;
                    }
                    fg5Var.d0 = f8;
                    fg5Var.W.setPinnedProgress(f8);
                    dg5Var.setScaleX(1.0f - (fg5Var.d0 * 0.6f));
                    dg5Var.setScaleY(1.0f - (fg5Var.d0 * 0.6f));
                    if (fg5Var.Y) {
                        fg5Var.j();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                ki5 ki5Var = (ki5) obj;
                if (ki5Var.h != null && (oj1Var = ki5Var.f) != null) {
                    if (z3) {
                        oj1Var.setVisibility(4);
                    } else {
                        ki5Var.n.setVisibility(4);
                    }
                    ki5Var.h = null;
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
                py5 py5Var = (py5) obj;
                AnimatorSet animatorSet2 = py5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z3) {
                        py5Var.O1.setVisibility(4);
                    }
                    py5Var.N1 = null;
                    return;
                }
                return;
            case 9:
                az5 az5Var = (az5) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                az5Var.X1 = f7;
                az5Var.b.invalidate();
                if (!z3) {
                    az5Var.L1.setVisibility(8);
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
                wc8 wc8Var = (wc8) obj;
                cv cvVar = wc8Var.c;
                if (z3) {
                    f7 = 0.0f;
                }
                cvVar.setAlpha(f7);
                View view2 = wc8Var.a;
                if (!z3) {
                    f8 = 0.5f;
                }
                view2.setAlpha(f8);
                wc8Var.invalidate();
                return;
            case 12:
                nn6 nn6Var = (nn6) obj;
                if (!z3) {
                    nn6Var.W.setVisibility(4);
                }
                AnimatorSet animatorSet3 = nn6Var.M;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    nn6Var.M = null;
                    return;
                }
                return;
            case 13:
                rb7 rb7Var = (rb7) obj;
                if (rb7Var.getParent() != null) {
                    ((ViewGroup) rb7Var.getParent()).removeView(rb7Var);
                }
                ut1 ut1Var = (ut1) rb7Var;
                ta7 ta7Var = ut1Var.I.x5;
                if (ta7Var != null) {
                    ta7Var.x = null;
                }
                if (z3) {
                    bm.g3(new tt1(ut1Var, (byte) 1), 15L);
                    return;
                }
                return;
            case 14:
                lb7 lb7Var = (lb7) obj;
                lb7Var.Q = null;
                lb7Var.g(z3, false);
                return;
            case 15:
                aj7 aj7Var = (aj7) obj;
                if (z3) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                aj7Var.e = f;
                aj7Var.invalidate();
                for (int i4 = 0; i4 < 2; i4++) {
                    aj7Var.c[i4].setTranslationX(bm.X1(aj7Var.e, 0, -bm.M(62.0f)));
                    TextView textView = aj7Var.c[i4];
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
                    TextView textView2 = aj7Var.c[i4];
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
                    textView2.setAlpha(bm.U1(f2, f3, aj7Var.e));
                    aj7Var.d[i4].setTranslationX(bm.X1(aj7Var.e, 0, -bm.M(62.0f)));
                    TextView textView3 = aj7Var.d[i4];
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
                    TextView textView4 = aj7Var.d[i4];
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
                    textView4.setAlpha(bm.U1(f4, f5, aj7Var.e));
                }
                return;
            case 16:
                if (!z3) {
                    ((mp7) obj).b.setVisibility(8);
                    return;
                }
                return;
            case 17:
                y48 y48Var = (y48) obj;
                if (!z3) {
                    y48Var.z1.setVisibility(8);
                    y48Var.z1.k();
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
                b78 b78Var = (b78) obj;
                TextView textView5 = b78Var.x;
                b6 b6Var = b78Var.e;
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
                b78Var.s.setAlpha(bm.U1(0.0f, 1.0f, f6));
                return;
            case 20:
                xf8 xf8Var = (xf8) obj;
                AnimatorSet animatorSet4 = xf8Var.L;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    xf8Var.L = null;
                    if (!z3) {
                        xf8Var.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                eh8 eh8Var = (eh8) obj;
                if (animator.equals(eh8Var.l0)) {
                    if (!z3) {
                        eh8Var.a0.setVisibility(4);
                        eh8Var.b0.setVisibility(4);
                    }
                    eh8Var.l0 = null;
                    return;
                }
                return;
            case 22:
                pm8 pm8Var = (pm8) obj;
                ((io2) pm8Var).E.n1.e();
                if (z3) {
                    pm8Var.x.accept(Integer.valueOf(pm8Var.s));
                }
                if (pm8Var.getParent() != null) {
                    ((ViewGroup) pm8Var.getParent()).removeView(pm8Var);
                    return;
                }
                return;
            case 23:
                kq8 kq8Var = (kq8) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                kq8Var.F = f7;
                return;
            case 24:
                ps8 ps8Var = (ps8) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                ps8Var.P = f7;
                ps8Var.f.invalidate();
                ns8 ns8Var = ps8Var.h;
                if (ns8Var != null) {
                    ns8Var.invalidate();
                    return;
                }
                return;
            case 25:
                g09 g09Var = (g09) obj;
                ProfileActivity profileActivity = g09Var.n;
                if (g09Var.h) {
                    eua euaVar = profileActivity.U0;
                    if (euaVar != null) {
                        euaVar.setClickable(false);
                    }
                } else {
                    g09Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.s7;
                profileActivity.s4(false);
                return;
            case 26:
                s59 s59Var = (s59) obj;
                if (z3) {
                    s59Var.c.setVisibility(8);
                    return;
                } else {
                    s59Var.f.setVisibility(8);
                    return;
                }
            case 27:
                if (!z3) {
                    ((jl9) obj).r.setVisibility(8);
                    return;
                }
                return;
            case 28:
                m4a m4aVar = (m4a) obj;
                if (animator == m4aVar.H) {
                    if (!z3) {
                        f7 = 0.0f;
                    }
                    m4aVar.G = f7;
                    m4aVar.setShown(f7);
                    if (!z3) {
                        m4aVar.setVisibility(8);
                    }
                    m4aVar.b(true);
                    return;
                }
                return;
            default:
                h6a h6aVar = (h6a) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                h6aVar.w = f7;
                if (h6aVar.T) {
                    h6aVar.O.invalidate();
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
                    ((nn6) obj).W.setVisibility(0);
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
                g09 g09Var = (g09) obj;
                ProfileActivity profileActivity = g09Var.n;
                eua euaVar = profileActivity.U0;
                if (euaVar != null && !z) {
                    euaVar.setClickable(true);
                }
                profileActivity.h4(true);
                g09Var.setVisibility(0);
                profileActivity.s4(false);
                return;
            case 26:
                s59 s59Var = (s59) obj;
                ImageView imageView = s59Var.c;
                mi2 mi2Var = s59Var.f;
                if (z) {
                    mi2Var.setAlpha(0.0f);
                    mi2Var.setVisibility(0);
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

    public si4(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public si4(View view, boolean z) {
        this.a = (byte) 7;
        this.c = view;
        this.b = z;
    }
}
