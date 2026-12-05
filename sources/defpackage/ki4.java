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
public final class ki4 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public ki4(View view) {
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
                gk4 gk4Var = (gk4) obj;
                AnimatorSet animatorSet = gk4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    gk4Var.l1 = null;
                    return;
                }
                return;
            case 6:
                ((ah5) obj).h = null;
                return;
            case 8:
                gx5 gx5Var = (gx5) obj;
                AnimatorSet animatorSet2 = gx5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    gx5Var.N1 = null;
                    return;
                }
                return;
            case 20:
                le8 le8Var = (le8) obj;
                AnimatorSet animatorSet3 = le8Var.L;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    le8Var.L = null;
                    return;
                }
                return;
            case 21:
                sf8 sf8Var = (sf8) obj;
                if (animator.equals(sf8Var.l0)) {
                    sf8Var.l0 = null;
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
        ej1 ej1Var;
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
                li4 li4Var = (li4) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                li4Var.s = f7;
                li4Var.invalidate();
                return;
            case 1:
                gk4 gk4Var = (gk4) obj;
                AnimatorSet animatorSet = gk4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z3) {
                        gk4Var.m1.setVisibility(4);
                    }
                    gk4Var.l1 = null;
                    return;
                }
                return;
            case 2:
                nq4 nq4Var = (nq4) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                nq4Var.n = f7;
                nq4Var.invalidate();
                return;
            case 3:
                if (!z3) {
                    ((cx4) obj).J.setVisibility(8);
                    return;
                }
                return;
            case 4:
                nd5 nd5Var = (nd5) obj;
                nd5Var.F4 = null;
                gta subtitleTextView = nd5Var.D1.getSubtitleTextView();
                if (!z3) {
                    f8 = pl.M(20.0f);
                }
                subtitleTextView.setTranslationY(f8);
                return;
            case 5:
                ue5 ue5Var = (ue5) obj;
                se5 se5Var = ue5Var.a;
                if (!ue5Var.H) {
                    if (z3) {
                        f8 = 1.0f;
                    }
                    ue5Var.d0 = f8;
                    ue5Var.W.setPinnedProgress(f8);
                    se5Var.setScaleX(1.0f - (ue5Var.d0 * 0.6f));
                    se5Var.setScaleY(1.0f - (ue5Var.d0 * 0.6f));
                    if (ue5Var.Y) {
                        ue5Var.j();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                ah5 ah5Var = (ah5) obj;
                if (ah5Var.h != null && (ej1Var = ah5Var.f) != null) {
                    if (z3) {
                        ej1Var.setVisibility(4);
                    } else {
                        ah5Var.n.setVisibility(4);
                    }
                    ah5Var.h = null;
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
                gx5 gx5Var = (gx5) obj;
                AnimatorSet animatorSet2 = gx5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z3) {
                        gx5Var.O1.setVisibility(4);
                    }
                    gx5Var.N1 = null;
                    return;
                }
                return;
            case 9:
                qx5 qx5Var = (qx5) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                qx5Var.X1 = f7;
                qx5Var.b.invalidate();
                if (!z3) {
                    qx5Var.L1.setVisibility(8);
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
                    pl.r(runnable);
                    limitPreviewView.l0.run();
                    return;
                }
                return;
            case 11:
                kb8 kb8Var = (kb8) obj;
                su suVar = kb8Var.c;
                if (z3) {
                    f7 = 0.0f;
                }
                suVar.setAlpha(f7);
                View view2 = kb8Var.a;
                if (!z3) {
                    f8 = 0.5f;
                }
                view2.setAlpha(f8);
                kb8Var.invalidate();
                return;
            case 12:
                dm6 dm6Var = (dm6) obj;
                if (!z3) {
                    dm6Var.W.setVisibility(4);
                }
                AnimatorSet animatorSet3 = dm6Var.M;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    dm6Var.M = null;
                    return;
                }
                return;
            case 13:
                ga7 ga7Var = (ga7) obj;
                if (ga7Var.getParent() != null) {
                    ((ViewGroup) ga7Var.getParent()).removeView(ga7Var);
                }
                lt1 lt1Var = (lt1) ga7Var;
                i97 i97Var = lt1Var.I.x5;
                if (i97Var != null) {
                    i97Var.x = null;
                }
                if (z3) {
                    pl.f3(new kt1(lt1Var, (byte) 1), 15L);
                    return;
                }
                return;
            case 14:
                aa7 aa7Var = (aa7) obj;
                aa7Var.Q = null;
                aa7Var.g(z3, false);
                return;
            case 15:
                nh7 nh7Var = (nh7) obj;
                if (z3) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                nh7Var.e = f;
                nh7Var.invalidate();
                for (int i4 = 0; i4 < 2; i4++) {
                    nh7Var.c[i4].setTranslationX(pl.W1(nh7Var.e, 0, -pl.M(62.0f)));
                    TextView textView = nh7Var.c[i4];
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
                    TextView textView2 = nh7Var.c[i4];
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
                    textView2.setAlpha(pl.T1(f2, f3, nh7Var.e));
                    nh7Var.d[i4].setTranslationX(pl.W1(nh7Var.e, 0, -pl.M(62.0f)));
                    TextView textView3 = nh7Var.d[i4];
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
                    TextView textView4 = nh7Var.d[i4];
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
                    textView4.setAlpha(pl.T1(f4, f5, nh7Var.e));
                }
                return;
            case 16:
                if (!z3) {
                    ((zn7) obj).b.setVisibility(8);
                    return;
                }
                return;
            case 17:
                j38 j38Var = (j38) obj;
                if (!z3) {
                    j38Var.T1.setVisibility(8);
                    j38Var.T1.k();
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
                n58 n58Var = (n58) obj;
                TextView textView5 = n58Var.x;
                b6 b6Var = n58Var.e;
                if (z3) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                b6Var.setScaleX(pl.T1(0.8f, 1.0f, f6));
                b6Var.setScaleY(pl.T1(0.8f, 1.0f, f6));
                b6Var.setAlpha(pl.T1(0.0f, 1.0f, f6));
                textView5.setScaleX(pl.T1(1.0f, 0.9f, f6));
                textView5.setScaleY(pl.T1(1.0f, 0.9f, f6));
                textView5.setAlpha(pl.T1(1.0f, 0.0f, f6));
                n58Var.s.setAlpha(pl.T1(0.0f, 1.0f, f6));
                return;
            case 20:
                le8 le8Var = (le8) obj;
                AnimatorSet animatorSet4 = le8Var.L;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    le8Var.L = null;
                    if (!z3) {
                        le8Var.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                sf8 sf8Var = (sf8) obj;
                if (animator.equals(sf8Var.l0)) {
                    if (!z3) {
                        sf8Var.a0.setVisibility(4);
                        sf8Var.b0.setVisibility(4);
                    }
                    sf8Var.l0 = null;
                    return;
                }
                return;
            case 22:
                bl8 bl8Var = (bl8) obj;
                ((zn2) bl8Var).E.n1.e();
                if (z3) {
                    bl8Var.x.accept(Integer.valueOf(bl8Var.s));
                }
                if (bl8Var.getParent() != null) {
                    ((ViewGroup) bl8Var.getParent()).removeView(bl8Var);
                    return;
                }
                return;
            case 23:
                xo8 xo8Var = (xo8) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                xo8Var.F = f7;
                return;
            case 24:
                dr8 dr8Var = (dr8) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                dr8Var.P = f7;
                dr8Var.f.invalidate();
                br8 br8Var = dr8Var.h;
                if (br8Var != null) {
                    br8Var.invalidate();
                    return;
                }
                return;
            case 25:
                oy8 oy8Var = (oy8) obj;
                ProfileActivity profileActivity = oy8Var.n;
                if (oy8Var.h) {
                    usa usaVar = profileActivity.U0;
                    if (usaVar != null) {
                        usaVar.setClickable(false);
                    }
                } else {
                    oy8Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.a7;
                profileActivity.i4(false);
                return;
            case 26:
                z39 z39Var = (z39) obj;
                if (z3) {
                    z39Var.c.setVisibility(8);
                    return;
                } else {
                    z39Var.f.setVisibility(8);
                    return;
                }
            case 27:
                if (!z3) {
                    ((ek9) obj).x.setVisibility(8);
                    return;
                }
                return;
            case 28:
                g3a g3aVar = (g3a) obj;
                if (animator == g3aVar.H) {
                    if (!z3) {
                        f7 = 0.0f;
                    }
                    g3aVar.G = f7;
                    g3aVar.setShown(f7);
                    if (!z3) {
                        g3aVar.setVisibility(8);
                    }
                    g3aVar.b(true);
                    return;
                }
                return;
            default:
                d5a d5aVar = (d5a) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                d5aVar.w = f7;
                if (d5aVar.T) {
                    d5aVar.O.invalidate();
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
                    ((dm6) obj).W.setVisibility(0);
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
                oy8 oy8Var = (oy8) obj;
                ProfileActivity profileActivity = oy8Var.n;
                usa usaVar = profileActivity.U0;
                if (usaVar != null && !z) {
                    usaVar.setClickable(true);
                }
                profileActivity.X3(true);
                oy8Var.setVisibility(0);
                profileActivity.i4(false);
                return;
            case 26:
                z39 z39Var = (z39) obj;
                ImageView imageView = z39Var.c;
                di2 di2Var = z39Var.f;
                if (z) {
                    di2Var.setAlpha(0.0f);
                    di2Var.setVisibility(0);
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

    public ki4(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public ki4(View view, boolean z) {
        this.a = (byte) 7;
        this.c = view;
        this.b = z;
    }
}
