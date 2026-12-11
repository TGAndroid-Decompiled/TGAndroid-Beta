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
public final class ri4 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public ri4(View view) {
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
                ((ji5) obj).h = null;
                return;
            case 8:
                ny5 ny5Var = (ny5) obj;
                AnimatorSet animatorSet2 = ny5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    ny5Var.N1 = null;
                    return;
                }
                return;
            case 20:
                of8 of8Var = (of8) obj;
                AnimatorSet animatorSet3 = of8Var.L;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    of8Var.L = null;
                    return;
                }
                return;
            case 21:
                vg8 vg8Var = (vg8) obj;
                if (animator.equals(vg8Var.l0)) {
                    vg8Var.l0 = null;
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
        lj1 lj1Var;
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
                si4 si4Var = (si4) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                si4Var.s = f7;
                si4Var.invalidate();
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
                tq4 tq4Var = (tq4) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                tq4Var.n = f7;
                tq4Var.invalidate();
                return;
            case 3:
                if (!z3) {
                    ((kx4) obj).J.setVisibility(8);
                    return;
                }
                return;
            case 4:
                xe5 xe5Var = (xe5) obj;
                xe5Var.F4 = null;
                kua subtitleTextView = xe5Var.D1.getSubtitleTextView();
                if (!z3) {
                    f8 = am.M(20.0f);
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
                ji5 ji5Var = (ji5) obj;
                if (ji5Var.h != null && (lj1Var = ji5Var.f) != null) {
                    if (z3) {
                        lj1Var.setVisibility(4);
                    } else {
                        ji5Var.n.setVisibility(4);
                    }
                    ji5Var.h = null;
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
                ny5 ny5Var = (ny5) obj;
                AnimatorSet animatorSet2 = ny5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z3) {
                        ny5Var.O1.setVisibility(4);
                    }
                    ny5Var.N1 = null;
                    return;
                }
                return;
            case 9:
                yy5 yy5Var = (yy5) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                yy5Var.X1 = f7;
                yy5Var.b.invalidate();
                if (!z3) {
                    yy5Var.L1.setVisibility(8);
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
                    am.r(runnable);
                    limitPreviewView.l0.run();
                    return;
                }
                return;
            case 11:
                nc8 nc8Var = (nc8) obj;
                bv bvVar = nc8Var.c;
                if (z3) {
                    f7 = 0.0f;
                }
                bvVar.setAlpha(f7);
                View view2 = nc8Var.a;
                if (!z3) {
                    f8 = 0.5f;
                }
                view2.setAlpha(f8);
                nc8Var.invalidate();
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
                eb7 eb7Var = (eb7) obj;
                if (eb7Var.getParent() != null) {
                    ((ViewGroup) eb7Var.getParent()).removeView(eb7Var);
                }
                rt1 rt1Var = (rt1) eb7Var;
                ga7 ga7Var = rt1Var.I.x5;
                if (ga7Var != null) {
                    ga7Var.x = null;
                }
                if (z3) {
                    am.g3(new qt1(rt1Var, (byte) 1), 15L);
                    return;
                }
                return;
            case 14:
                ya7 ya7Var = (ya7) obj;
                ya7Var.Q = null;
                ya7Var.g(z3, false);
                return;
            case 15:
                oi7 oi7Var = (oi7) obj;
                if (z3) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                oi7Var.e = f;
                oi7Var.invalidate();
                for (int i4 = 0; i4 < 2; i4++) {
                    oi7Var.c[i4].setTranslationX(am.X1(oi7Var.e, 0, -am.M(62.0f)));
                    TextView textView = oi7Var.c[i4];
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
                    TextView textView2 = oi7Var.c[i4];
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
                    textView2.setAlpha(am.U1(f2, f3, oi7Var.e));
                    oi7Var.d[i4].setTranslationX(am.X1(oi7Var.e, 0, -am.M(62.0f)));
                    TextView textView3 = oi7Var.d[i4];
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
                    TextView textView4 = oi7Var.d[i4];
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
                    textView4.setAlpha(am.U1(f4, f5, oi7Var.e));
                }
                return;
            case 16:
                if (!z3) {
                    ((zo7) obj).b.setVisibility(8);
                    return;
                }
                return;
            case 17:
                m48 m48Var = (m48) obj;
                if (!z3) {
                    m48Var.z1.setVisibility(8);
                    m48Var.z1.k();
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
                q68 q68Var = (q68) obj;
                TextView textView5 = q68Var.x;
                b6 b6Var = q68Var.e;
                if (z3) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                b6Var.setScaleX(am.U1(0.8f, 1.0f, f6));
                b6Var.setScaleY(am.U1(0.8f, 1.0f, f6));
                b6Var.setAlpha(am.U1(0.0f, 1.0f, f6));
                textView5.setScaleX(am.U1(1.0f, 0.9f, f6));
                textView5.setScaleY(am.U1(1.0f, 0.9f, f6));
                textView5.setAlpha(am.U1(1.0f, 0.0f, f6));
                q68Var.s.setAlpha(am.U1(0.0f, 1.0f, f6));
                return;
            case 20:
                of8 of8Var = (of8) obj;
                AnimatorSet animatorSet4 = of8Var.L;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    of8Var.L = null;
                    if (!z3) {
                        of8Var.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                vg8 vg8Var = (vg8) obj;
                if (animator.equals(vg8Var.l0)) {
                    if (!z3) {
                        vg8Var.a0.setVisibility(4);
                        vg8Var.b0.setVisibility(4);
                    }
                    vg8Var.l0 = null;
                    return;
                }
                return;
            case 22:
                fm8 fm8Var = (fm8) obj;
                ((io2) fm8Var).E.n1.e();
                if (z3) {
                    fm8Var.x.accept(Integer.valueOf(fm8Var.s));
                }
                if (fm8Var.getParent() != null) {
                    ((ViewGroup) fm8Var.getParent()).removeView(fm8Var);
                    return;
                }
                return;
            case 23:
                aq8 aq8Var = (aq8) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                aq8Var.F = f7;
                return;
            case 24:
                fs8 fs8Var = (fs8) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                fs8Var.P = f7;
                fs8Var.f.invalidate();
                ds8 ds8Var = fs8Var.h;
                if (ds8Var != null) {
                    ds8Var.invalidate();
                    return;
                }
                return;
            case 25:
                wz8 wz8Var = (wz8) obj;
                ProfileActivity profileActivity = wz8Var.n;
                if (wz8Var.h) {
                    xta xtaVar = profileActivity.U0;
                    if (xtaVar != null) {
                        xtaVar.setClickable(false);
                    }
                } else {
                    wz8Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.s7;
                profileActivity.t4(false);
                return;
            case 26:
                i59 i59Var = (i59) obj;
                if (z3) {
                    i59Var.c.setVisibility(8);
                    return;
                } else {
                    i59Var.f.setVisibility(8);
                    return;
                }
            case 27:
                if (!z3) {
                    ((bl9) obj).r.setVisibility(8);
                    return;
                }
                return;
            case 28:
                d4a d4aVar = (d4a) obj;
                if (animator == d4aVar.H) {
                    if (!z3) {
                        f7 = 0.0f;
                    }
                    d4aVar.G = f7;
                    d4aVar.setShown(f7);
                    if (!z3) {
                        d4aVar.setVisibility(8);
                    }
                    d4aVar.b(true);
                    return;
                }
                return;
            default:
                z5a z5aVar = (z5a) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                z5aVar.w = f7;
                if (z5aVar.T) {
                    z5aVar.O.invalidate();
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
                wz8 wz8Var = (wz8) obj;
                ProfileActivity profileActivity = wz8Var.n;
                xta xtaVar = profileActivity.U0;
                if (xtaVar != null && !z) {
                    xtaVar.setClickable(true);
                }
                profileActivity.i4(true);
                wz8Var.setVisibility(0);
                profileActivity.t4(false);
                return;
            case 26:
                i59 i59Var = (i59) obj;
                ImageView imageView = i59Var.c;
                mi2 mi2Var = i59Var.f;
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

    public ri4(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public ri4(View view, boolean z) {
        this.a = (byte) 7;
        this.c = view;
        this.b = z;
    }
}
