package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.ProfileActivity;
public final class ro4 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public ro4(View view) {
        this.a = (byte) 6;
        this.c = view;
        this.b = true;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                so4 so4Var = (so4) obj;
                AnimatorSet animatorSet = so4Var.o1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    so4Var.o1 = null;
                    return;
                }
                return;
            case 5:
                ((co5) obj).h = null;
                return;
            case 7:
                r46 r46Var = (r46) obj;
                AnimatorSet animatorSet2 = r46Var.Q1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    r46Var.Q1 = null;
                    return;
                }
                return;
            case 19:
                mn8 mn8Var = (mn8) obj;
                AnimatorSet animatorSet3 = mn8Var.Q;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    mn8Var.Q = null;
                    return;
                }
                return;
            case 20:
                so8 so8Var = (so8) obj;
                if (animator.equals(so8Var.o0)) {
                    so8Var.o0 = null;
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
        ik1 ik1Var;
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
                so4 so4Var = (so4) obj;
                AnimatorSet animatorSet = so4Var.o1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z3) {
                        so4Var.p1.setVisibility(4);
                    }
                    so4Var.o1 = null;
                    return;
                }
                return;
            case 1:
                fv4 fv4Var = (fv4) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                fv4Var.n = f7;
                fv4Var.invalidate();
                return;
            case 2:
                if (!z3) {
                    ((e25) obj).M.setVisibility(8);
                    return;
                }
                return;
            case 3:
                rk5 rk5Var = (rk5) obj;
                rk5Var.I4 = null;
                t3b subtitleTextView = rk5Var.G1.getSubtitleTextView();
                if (!z3) {
                    f8 = cm.M(20.0f);
                }
                subtitleTextView.setTranslationY(f8);
                return;
            case 4:
                yl5 yl5Var = (yl5) obj;
                wl5 wl5Var = yl5Var.a;
                if (!yl5Var.K) {
                    if (z3) {
                        f8 = 1.0f;
                    }
                    yl5Var.g0 = f8;
                    yl5Var.Z.setPinnedProgress(f8);
                    wl5Var.setScaleX(1.0f - (yl5Var.g0 * 0.6f));
                    wl5Var.setScaleY(1.0f - (yl5Var.g0 * 0.6f));
                    if (yl5Var.b0) {
                        yl5Var.j();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                co5 co5Var = (co5) obj;
                if (co5Var.h != null && (ik1Var = co5Var.f) != null) {
                    if (z3) {
                        ik1Var.setVisibility(4);
                    } else {
                        co5Var.n.setVisibility(4);
                    }
                    co5Var.h = null;
                    return;
                }
                return;
            case 6:
                super.onAnimationEnd(animator);
                View view = (View) obj;
                if (z3) {
                    i3 = 8;
                }
                view.setVisibility(i3);
                return;
            case 7:
                r46 r46Var = (r46) obj;
                AnimatorSet animatorSet2 = r46Var.Q1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z3) {
                        r46Var.R1.setVisibility(4);
                    }
                    r46Var.Q1 = null;
                    return;
                }
                return;
            case 8:
                c56 c56Var = (c56) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                c56Var.a2 = f7;
                c56Var.b.invalidate();
                if (!z3) {
                    c56Var.O1.setVisibility(8);
                    return;
                }
                return;
            case 9:
                LimitPreviewView limitPreviewView = (LimitPreviewView) obj;
                if (z3) {
                    limitPreviewView.n0 = false;
                }
                Runnable runnable = limitPreviewView.o0;
                if (runnable != null) {
                    cm.r(runnable);
                    limitPreviewView.o0.run();
                    return;
                }
                return;
            case 10:
                mk8 mk8Var = (mk8) obj;
                ev evVar = mk8Var.c;
                if (z3) {
                    f7 = 0.0f;
                }
                evVar.setAlpha(f7);
                View view2 = mk8Var.a;
                if (!z3) {
                    f8 = 0.5f;
                }
                view2.setAlpha(f8);
                mk8Var.invalidate();
                return;
            case 11:
                ut6 ut6Var = (ut6) obj;
                if (!z3) {
                    ut6Var.Z.setVisibility(4);
                }
                AnimatorSet animatorSet3 = ut6Var.P;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    ut6Var.P = null;
                    return;
                }
                return;
            case 12:
                vh7 vh7Var = (vh7) obj;
                if (vh7Var.getParent() != null) {
                    ((ViewGroup) vh7Var.getParent()).removeView(vh7Var);
                }
                ju1 ju1Var = (ju1) vh7Var;
                yg7 yg7Var = ju1Var.L.A5;
                if (yg7Var != null) {
                    yg7Var.x = null;
                }
                if (z3) {
                    cm.g3(new iu1(ju1Var, (byte) 1), 15L);
                    return;
                }
                return;
            case 13:
                ph7 ph7Var = (ph7) obj;
                ph7Var.T = null;
                ph7Var.g(z3, false);
                return;
            case 14:
                hp7 hp7Var = (hp7) obj;
                if (z3) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                hp7Var.e = f;
                hp7Var.invalidate();
                for (int i4 = 0; i4 < 2; i4++) {
                    hp7Var.c[i4].setTranslationX(cm.X1(hp7Var.e, 0, -cm.M(62.0f)));
                    TextView textView = hp7Var.c[i4];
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
                    TextView textView2 = hp7Var.c[i4];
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
                    textView2.setAlpha(cm.U1(f2, f3, hp7Var.e));
                    hp7Var.d[i4].setTranslationX(cm.X1(hp7Var.e, 0, -cm.M(62.0f)));
                    TextView textView3 = hp7Var.d[i4];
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
                    TextView textView4 = hp7Var.d[i4];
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
                    textView4.setAlpha(cm.U1(f4, f5, hp7Var.e));
                }
                return;
            case 15:
                if (!z3) {
                    ((aw7) obj).b.setVisibility(8);
                    return;
                }
                return;
            case 16:
                ic8 ic8Var = (ic8) obj;
                if (!z3) {
                    ic8Var.D1.setVisibility(8);
                    ic8Var.D1.k();
                    return;
                }
                return;
            case 17:
                if (!z3) {
                    ((PasscodeActivity) obj).w.setVisibility(8);
                    return;
                }
                return;
            case 18:
                me8 me8Var = (me8) obj;
                TextView textView5 = me8Var.x;
                b6 b6Var = me8Var.e;
                if (z3) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                b6Var.setScaleX(cm.U1(0.8f, 1.0f, f6));
                b6Var.setScaleY(cm.U1(0.8f, 1.0f, f6));
                b6Var.setAlpha(cm.U1(0.0f, 1.0f, f6));
                textView5.setScaleX(cm.U1(1.0f, 0.9f, f6));
                textView5.setScaleY(cm.U1(1.0f, 0.9f, f6));
                textView5.setAlpha(cm.U1(1.0f, 0.0f, f6));
                me8Var.s.setAlpha(cm.U1(0.0f, 1.0f, f6));
                return;
            case 19:
                mn8 mn8Var = (mn8) obj;
                AnimatorSet animatorSet4 = mn8Var.Q;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    mn8Var.Q = null;
                    if (!z3) {
                        mn8Var.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                so8 so8Var = (so8) obj;
                if (animator.equals(so8Var.o0)) {
                    if (!z3) {
                        so8Var.d0.setVisibility(4);
                        so8Var.e0.setVisibility(4);
                    }
                    so8Var.o0 = null;
                    return;
                }
                return;
            case 21:
                bu8 bu8Var = (bu8) obj;
                ((yp2) bu8Var).H.q1.e();
                if (z3) {
                    bu8Var.x.accept(Integer.valueOf(bu8Var.s));
                }
                if (bu8Var.getParent() != null) {
                    ((ViewGroup) bu8Var.getParent()).removeView(bu8Var);
                    return;
                }
                return;
            case 22:
                xx8 xx8Var = (xx8) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                xx8Var.I = f7;
                return;
            case 23:
                d09 d09Var = (d09) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                d09Var.U = f7;
                d09Var.n.invalidate();
                b09 b09Var = d09Var.r;
                if (b09Var != null) {
                    b09Var.invalidate();
                    return;
                }
                return;
            case 24:
                w79 w79Var = (w79) obj;
                ProfileActivity profileActivity = w79Var.n;
                if (w79Var.h) {
                    g3b g3bVar = profileActivity.X0;
                    if (g3bVar != null) {
                        g3bVar.setClickable(false);
                    }
                } else {
                    w79Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.v7;
                profileActivity.A4(false);
                return;
            case 25:
                hd9 hd9Var = (hd9) obj;
                if (z3) {
                    hd9Var.c.setVisibility(8);
                    return;
                } else {
                    hd9Var.f.setVisibility(8);
                    return;
                }
            case 26:
                if (!z3) {
                    ((it9) obj).w.setVisibility(8);
                    return;
                }
                return;
            case 27:
                fda fdaVar = (fda) obj;
                if (animator == fdaVar.K) {
                    if (!z3) {
                        f7 = 0.0f;
                    }
                    fdaVar.J = f7;
                    fdaVar.setShown(f7);
                    if (!z3) {
                        fdaVar.setVisibility(8);
                    }
                    fdaVar.b(true);
                    return;
                }
                return;
            case 28:
                zea zeaVar = (zea) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                zeaVar.w = f7;
                if (zeaVar.W) {
                    zeaVar.R.invalidate();
                    return;
                }
                return;
            default:
                eia eiaVar = (eia) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = eiaVar.w;
                if (z3) {
                    f8 = 1.0f;
                }
                eiaVar.P = f8;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f8);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(i83.g.getInterpolation(eiaVar.P));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i5 = 0; i5 < itemsCount; i5++) {
                    float s = cm.s(eiaVar.P, i5, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i5).setTranslationY((1.0f - s) * cm.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i5).setAlpha(s);
                }
                eiaVar.R = null;
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        boolean z = this.b;
        switch (b) {
            case 11:
                if (z) {
                    ((ut6) obj).Z.setVisibility(0);
                    return;
                }
                return;
            case 17:
                if (z) {
                    ((PasscodeActivity) obj).w.setVisibility(0);
                    return;
                }
                return;
            case 24:
                w79 w79Var = (w79) obj;
                ProfileActivity profileActivity = w79Var.n;
                g3b g3bVar = profileActivity.X0;
                if (g3bVar != null && !z) {
                    g3bVar.setClickable(true);
                }
                profileActivity.p4(true);
                w79Var.setVisibility(0);
                profileActivity.A4(false);
                return;
            case 25:
                hd9 hd9Var = (hd9) obj;
                ImageView imageView = hd9Var.c;
                ck2 ck2Var = hd9Var.f;
                if (z) {
                    ck2Var.setAlpha(0.0f);
                    ck2Var.setVisibility(0);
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

    public ro4(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public ro4(View view, boolean z) {
        this.a = (byte) 6;
        this.c = view;
        this.b = z;
    }
}
