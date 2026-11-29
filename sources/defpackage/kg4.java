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
public final class kg4 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public kg4(View view) {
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
                gi4 gi4Var = (gi4) obj;
                AnimatorSet animatorSet = gi4Var.p1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    gi4Var.p1 = null;
                    return;
                }
                return;
            case 6:
                ((re5) obj).h = null;
                return;
            case 8:
                wu5 wu5Var = (wu5) obj;
                AnimatorSet animatorSet2 = wu5Var.R1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    wu5Var.R1 = null;
                    return;
                }
                return;
            case 20:
                ma8 ma8Var = (ma8) obj;
                AnimatorSet animatorSet3 = ma8Var.L;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    ma8Var.L = null;
                    return;
                }
                return;
            case 21:
                sb8 sb8Var = (sb8) obj;
                if (animator.equals(sb8Var.l0)) {
                    sb8Var.l0 = null;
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
        dj1 dj1Var;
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
                lg4 lg4Var = (lg4) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                lg4Var.s = f7;
                lg4Var.invalidate();
                return;
            case 1:
                gi4 gi4Var = (gi4) obj;
                AnimatorSet animatorSet = gi4Var.p1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z3) {
                        gi4Var.q1.setVisibility(4);
                    }
                    gi4Var.p1 = null;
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
                db5 db5Var = (db5) obj;
                db5Var.J4 = null;
                yoa subtitleTextView = db5Var.H1.getSubtitleTextView();
                if (!z3) {
                    f8 = hm.L(20.0f);
                }
                subtitleTextView.setTranslationY(f8);
                return;
            case 5:
                mc5 mc5Var = (mc5) obj;
                kc5 kc5Var = mc5Var.a;
                if (!mc5Var.H) {
                    if (z3) {
                        f8 = 1.0f;
                    }
                    mc5Var.d0 = f8;
                    mc5Var.W.setPinnedProgress(f8);
                    kc5Var.setScaleX(1.0f - (mc5Var.d0 * 0.6f));
                    kc5Var.setScaleY(1.0f - (mc5Var.d0 * 0.6f));
                    if (mc5Var.Y) {
                        mc5Var.j();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                re5 re5Var = (re5) obj;
                if (re5Var.h != null && (dj1Var = re5Var.f) != null) {
                    if (z3) {
                        dj1Var.setVisibility(4);
                    } else {
                        re5Var.n.setVisibility(4);
                    }
                    re5Var.h = null;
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
                wu5 wu5Var = (wu5) obj;
                AnimatorSet animatorSet2 = wu5Var.R1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z3) {
                        wu5Var.S1.setVisibility(4);
                    }
                    wu5Var.R1 = null;
                    return;
                }
                return;
            case 9:
                gv5 gv5Var = (gv5) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                gv5Var.b2 = f7;
                gv5Var.b.invalidate();
                if (!z3) {
                    gv5Var.P1.setVisibility(8);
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
                    hm.r(runnable);
                    limitPreviewView.l0.run();
                    return;
                }
                return;
            case 11:
                k78 k78Var = (k78) obj;
                fv fvVar = k78Var.c;
                if (z3) {
                    f7 = 0.0f;
                }
                fvVar.setAlpha(f7);
                View view2 = k78Var.a;
                if (!z3) {
                    f8 = 0.5f;
                }
                view2.setAlpha(f8);
                k78Var.invalidate();
                return;
            case 12:
                rj6 rj6Var = (rj6) obj;
                if (!z3) {
                    rj6Var.W.setVisibility(4);
                }
                AnimatorSet animatorSet3 = rj6Var.M;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    rj6Var.M = null;
                    return;
                }
                return;
            case 13:
                t77 t77Var = (t77) obj;
                if (t77Var.getParent() != null) {
                    ((ViewGroup) t77Var.getParent()).removeView(t77Var);
                }
                kt1 kt1Var = (kt1) t77Var;
                w67 w67Var = kt1Var.I.x5;
                if (w67Var != null) {
                    w67Var.x = null;
                }
                if (z3) {
                    hm.d3(new jt1(kt1Var, (byte) 1), 15L);
                    return;
                }
                return;
            case 14:
                n77 n77Var = (n77) obj;
                n77Var.Q = null;
                n77Var.g(z3, false);
                return;
            case 15:
                bf7 bf7Var = (bf7) obj;
                if (z3) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                bf7Var.e = f;
                bf7Var.invalidate();
                for (int i4 = 0; i4 < 2; i4++) {
                    bf7Var.c[i4].setTranslationX(hm.U1(bf7Var.e, 0, -hm.L(62.0f)));
                    TextView textView = bf7Var.c[i4];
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
                    TextView textView2 = bf7Var.c[i4];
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
                    textView2.setAlpha(hm.R1(f2, f3, bf7Var.e));
                    bf7Var.d[i4].setTranslationX(hm.U1(bf7Var.e, 0, -hm.L(62.0f)));
                    TextView textView3 = bf7Var.d[i4];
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
                    TextView textView4 = bf7Var.d[i4];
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
                    textView4.setAlpha(hm.R1(f4, f5, bf7Var.e));
                }
                return;
            case 16:
                if (!z3) {
                    ((rl7) obj).b.setVisibility(8);
                    return;
                }
                return;
            case 17:
                mz7 mz7Var = (mz7) obj;
                if (!z3) {
                    mz7Var.P1.setVisibility(8);
                    mz7Var.P1.k();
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
                o18 o18Var = (o18) obj;
                TextView textView5 = o18Var.x;
                b6 b6Var = o18Var.e;
                if (z3) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                b6Var.setScaleX(hm.R1(0.8f, 1.0f, f6));
                b6Var.setScaleY(hm.R1(0.8f, 1.0f, f6));
                b6Var.setAlpha(hm.R1(0.0f, 1.0f, f6));
                textView5.setScaleX(hm.R1(1.0f, 0.9f, f6));
                textView5.setScaleY(hm.R1(1.0f, 0.9f, f6));
                textView5.setAlpha(hm.R1(1.0f, 0.0f, f6));
                o18Var.s.setAlpha(hm.R1(0.0f, 1.0f, f6));
                return;
            case 20:
                ma8 ma8Var = (ma8) obj;
                AnimatorSet animatorSet4 = ma8Var.L;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    ma8Var.L = null;
                    if (!z3) {
                        ma8Var.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                sb8 sb8Var = (sb8) obj;
                if (animator.equals(sb8Var.l0)) {
                    if (!z3) {
                        sb8Var.a0.setVisibility(4);
                        sb8Var.b0.setVisibility(4);
                    }
                    sb8Var.l0 = null;
                    return;
                }
                return;
            case 22:
                zg8 zg8Var = (zg8) obj;
                ((pn2) zg8Var).E.r1.e();
                if (z3) {
                    zg8Var.x.accept(Integer.valueOf(zg8Var.s));
                }
                if (zg8Var.getParent() != null) {
                    ((ViewGroup) zg8Var.getParent()).removeView(zg8Var);
                    return;
                }
                return;
            case 23:
                vk8 vk8Var = (vk8) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                vk8Var.F = f7;
                return;
            case 24:
                an8 an8Var = (an8) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                an8Var.P = f7;
                an8Var.f.invalidate();
                ym8 ym8Var = an8Var.h;
                if (ym8Var != null) {
                    ym8Var.invalidate();
                    return;
                }
                return;
            case 25:
                nu8 nu8Var = (nu8) obj;
                ProfileActivity profileActivity = nu8Var.n;
                if (nu8Var.h) {
                    moa moaVar = profileActivity.U0;
                    if (moaVar != null) {
                        moaVar.setClickable(false);
                    }
                } else {
                    nu8Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.e7;
                profileActivity.l4(false);
                return;
            case 26:
                wz8 wz8Var = (wz8) obj;
                if (z3) {
                    wz8Var.c.setVisibility(8);
                    return;
                } else {
                    wz8Var.f.setVisibility(8);
                    return;
                }
            case 27:
                if (!z3) {
                    ((hg9) obj).x.setVisibility(8);
                    return;
                }
                return;
            case 28:
                iz9 iz9Var = (iz9) obj;
                if (animator == iz9Var.H) {
                    if (!z3) {
                        f7 = 0.0f;
                    }
                    iz9Var.G = f7;
                    iz9Var.setShown(f7);
                    if (!z3) {
                        iz9Var.setVisibility(8);
                    }
                    iz9Var.b(true);
                    return;
                }
                return;
            default:
                d1a d1aVar = (d1a) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                d1aVar.w = f7;
                if (d1aVar.T) {
                    d1aVar.O.invalidate();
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
                    ((rj6) obj).W.setVisibility(0);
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
                nu8 nu8Var = (nu8) obj;
                ProfileActivity profileActivity = nu8Var.n;
                moa moaVar = profileActivity.U0;
                if (moaVar != null && !z) {
                    moaVar.setClickable(true);
                }
                profileActivity.a4(true);
                nu8Var.setVisibility(0);
                profileActivity.l4(false);
                return;
            case 26:
                wz8 wz8Var = (wz8) obj;
                ImageView imageView = wz8Var.c;
                vh2 vh2Var = wz8Var.f;
                if (z) {
                    vh2Var.setAlpha(0.0f);
                    vh2Var.setVisibility(0);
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

    public kg4(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public kg4(View view, boolean z) {
        this.a = (byte) 7;
        this.c = view;
        this.b = z;
    }
}
