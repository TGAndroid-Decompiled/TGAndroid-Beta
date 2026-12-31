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
public final class ij4 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public ij4(View view) {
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
                jj4 jj4Var = (jj4) obj;
                AnimatorSet animatorSet = jj4Var.o1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    jj4Var.o1 = null;
                    return;
                }
                return;
            case 5:
                ((qg5) obj).h = null;
                return;
            case 7:
                qw5 qw5Var = (qw5) obj;
                AnimatorSet animatorSet2 = qw5Var.Q1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    qw5Var.Q1 = null;
                    return;
                }
                return;
            case 19:
                id8 id8Var = (id8) obj;
                AnimatorSet animatorSet3 = id8Var.Q;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    id8Var.Q = null;
                    return;
                }
                return;
            case 20:
                pe8 pe8Var = (pe8) obj;
                if (animator.equals(pe8Var.o0)) {
                    pe8Var.o0 = null;
                    return;
                }
                return;
            case 29:
                ((jfa) obj).n = null;
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        aj1 aj1Var;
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
        rf5 rf5Var;
        byte b = this.a;
        int i3 = 4;
        float f7 = 1.0f;
        float f8 = 0.0f;
        boolean z3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                jj4 jj4Var = (jj4) obj;
                AnimatorSet animatorSet = jj4Var.o1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z3) {
                        jj4Var.p1.setVisibility(4);
                    }
                    jj4Var.o1 = null;
                    return;
                }
                return;
            case 1:
                rp4 rp4Var = (rp4) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                rp4Var.n = f7;
                rp4Var.invalidate();
                return;
            case 2:
                if (!z3) {
                    ((nw4) obj).M.setVisibility(8);
                    return;
                }
                return;
            case 3:
                rd5 rd5Var = (rd5) obj;
                rd5Var.I4 = null;
                kpa subtitleTextView = rd5Var.G1.getSubtitleTextView();
                if (!z3) {
                    f8 = pm.M(20.0f);
                }
                subtitleTextView.setTranslationY(f8);
                return;
            case 4:
                we5 we5Var = (we5) obj;
                ue5 ue5Var = we5Var.a;
                if (!we5Var.K) {
                    if (z3) {
                        f8 = 1.0f;
                    }
                    we5Var.g0 = f8;
                    we5Var.Z.setPinnedProgress(f8);
                    ue5Var.setScaleX(1.0f - (we5Var.g0 * 0.6f));
                    ue5Var.setScaleY(1.0f - (we5Var.g0 * 0.6f));
                    if (we5Var.b0) {
                        we5Var.j();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                qg5 qg5Var = (qg5) obj;
                if (qg5Var.h != null && (aj1Var = qg5Var.f) != null) {
                    if (z3) {
                        aj1Var.setVisibility(4);
                    } else {
                        qg5Var.n.setVisibility(4);
                    }
                    qg5Var.h = null;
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
                qw5 qw5Var = (qw5) obj;
                AnimatorSet animatorSet2 = qw5Var.Q1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z3) {
                        qw5Var.R1.setVisibility(4);
                    }
                    qw5Var.Q1 = null;
                    return;
                }
                return;
            case 8:
                zw5 zw5Var = (zw5) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                zw5Var.a2 = f7;
                zw5Var.b.invalidate();
                if (!z3) {
                    zw5Var.O1.setVisibility(8);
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
                    pm.r(runnable);
                    limitPreviewView.o0.run();
                    return;
                }
                return;
            case 10:
                ra8 ra8Var = (ra8) obj;
                pv pvVar = ra8Var.c;
                if (z3) {
                    f7 = 0.0f;
                }
                pvVar.setAlpha(f7);
                View view2 = ra8Var.a;
                if (!z3) {
                    f8 = 0.5f;
                }
                view2.setAlpha(f8);
                ra8Var.invalidate();
                return;
            case 11:
                tl6 tl6Var = (tl6) obj;
                if (!z3) {
                    tl6Var.Z.setVisibility(4);
                }
                AnimatorSet animatorSet3 = tl6Var.P;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    tl6Var.P = null;
                    return;
                }
                return;
            case 12:
                y87 y87Var = (y87) obj;
                if (y87Var.getParent() != null) {
                    ((ViewGroup) y87Var.getParent()).removeView(y87Var);
                }
                qs1 qs1Var = (qs1) y87Var;
                d87 d87Var = qs1Var.L.C5;
                if (d87Var != null) {
                    d87Var.x = null;
                }
                if (z3) {
                    pm.i3(new ps1(qs1Var, (byte) 0), 15L);
                    return;
                }
                return;
            case 13:
                s87 s87Var = (s87) obj;
                s87Var.T = null;
                s87Var.g(z3, false);
                return;
            case 14:
                jg7 jg7Var = (jg7) obj;
                if (z3) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                jg7Var.e = f;
                jg7Var.invalidate();
                for (int i4 = 0; i4 < 2; i4++) {
                    jg7Var.c[i4].setTranslationX(pm.Y1(jg7Var.e, 0, -pm.M(62.0f)));
                    TextView textView = jg7Var.c[i4];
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
                    TextView textView2 = jg7Var.c[i4];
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
                    textView2.setAlpha(pm.V1(f2, f3, jg7Var.e));
                    jg7Var.d[i4].setTranslationX(pm.Y1(jg7Var.e, 0, -pm.M(62.0f)));
                    TextView textView3 = jg7Var.d[i4];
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
                    TextView textView4 = jg7Var.d[i4];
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
                    textView4.setAlpha(pm.V1(f4, f5, jg7Var.e));
                }
                return;
            case 15:
                if (!z3) {
                    ((dn7) obj).b.setVisibility(8);
                    return;
                }
                return;
            case 16:
                g38 g38Var = (g38) obj;
                if (!z3) {
                    g38Var.F1.setVisibility(8);
                    g38Var.F1.k();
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
                g58 g58Var = (g58) obj;
                TextView textView5 = g58Var.x;
                c6 c6Var = g58Var.e;
                if (z3) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                c6Var.setScaleX(pm.V1(0.8f, 1.0f, f6));
                c6Var.setScaleY(pm.V1(0.8f, 1.0f, f6));
                c6Var.setAlpha(pm.V1(0.0f, 1.0f, f6));
                textView5.setScaleX(pm.V1(1.0f, 0.9f, f6));
                textView5.setScaleY(pm.V1(1.0f, 0.9f, f6));
                textView5.setAlpha(pm.V1(1.0f, 0.0f, f6));
                g58Var.s.setAlpha(pm.V1(0.0f, 1.0f, f6));
                return;
            case 19:
                id8 id8Var = (id8) obj;
                AnimatorSet animatorSet4 = id8Var.Q;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    id8Var.Q = null;
                    if (!z3) {
                        id8Var.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                pe8 pe8Var = (pe8) obj;
                if (animator.equals(pe8Var.o0)) {
                    if (!z3) {
                        pe8Var.d0.setVisibility(4);
                        pe8Var.e0.setVisibility(4);
                    }
                    pe8Var.o0 = null;
                    return;
                }
                return;
            case 21:
                xj8 xj8Var = (xj8) obj;
                ((rm2) xj8Var).H.q1.e();
                if (z3) {
                    xj8Var.x.accept(Integer.valueOf(xj8Var.s));
                }
                if (xj8Var.getParent() != null) {
                    ((ViewGroup) xj8Var.getParent()).removeView(xj8Var);
                    return;
                }
                return;
            case 22:
                sn8 sn8Var = (sn8) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                sn8Var.I = f7;
                return;
            case 23:
                xp8 xp8Var = (xp8) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                xp8Var.U = f7;
                xp8Var.n.invalidate();
                vp8 vp8Var = xp8Var.r;
                if (vp8Var != null) {
                    vp8Var.invalidate();
                    return;
                }
                return;
            case 24:
                yw8 yw8Var = (yw8) obj;
                ProfileActivity profileActivity = yw8Var.n;
                if (yw8Var.h) {
                    woa woaVar = profileActivity.X0;
                    if (woaVar != null) {
                        woaVar.setClickable(false);
                    }
                } else {
                    yw8Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.o7;
                profileActivity.F4(false);
                return;
            case 25:
                g29 g29Var = (g29) obj;
                if (z3) {
                    g29Var.c.setVisibility(8);
                    return;
                } else {
                    g29Var.f.setVisibility(8);
                    return;
                }
            case 26:
                n0a n0aVar = (n0a) obj;
                if (animator == n0aVar.K) {
                    if (!z3) {
                        f7 = 0.0f;
                    }
                    n0aVar.J = f7;
                    n0aVar.setShown(f7);
                    if (!z3) {
                        n0aVar.setVisibility(8);
                    }
                    n0aVar.b(true);
                    return;
                }
                return;
            case 27:
                i2a i2aVar = (i2a) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                i2aVar.w = f7;
                if (i2aVar.W) {
                    i2aVar.R.invalidate();
                    return;
                }
                return;
            case 28:
                m5a m5aVar = (m5a) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = m5aVar.w;
                if (z3) {
                    f8 = 1.0f;
                }
                m5aVar.P = f8;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f8);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(t43.g.getInterpolation(m5aVar.P));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i5 = 0; i5 < itemsCount; i5++) {
                    float s = pm.s(m5aVar.P, i5, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i5).setTranslationY((1.0f - s) * pm.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i5).setAlpha(s);
                }
                m5aVar.R = null;
                return;
            default:
                jfa jfaVar = (jfa) obj;
                if (jfaVar.n != null && (rf5Var = jfaVar.r) != null) {
                    if (!z3) {
                        rf5Var.setVisibility(4);
                    }
                    jfaVar.n = null;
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
            case 11:
                if (z) {
                    ((tl6) obj).Z.setVisibility(0);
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
                yw8 yw8Var = (yw8) obj;
                ProfileActivity profileActivity = yw8Var.n;
                woa woaVar = profileActivity.X0;
                if (woaVar != null && !z) {
                    woaVar.setClickable(true);
                }
                profileActivity.u4(true);
                yw8Var.setVisibility(0);
                profileActivity.F4(false);
                return;
            case 25:
                g29 g29Var = (g29) obj;
                ImageView imageView = g29Var.c;
                xg2 xg2Var = g29Var.f;
                if (z) {
                    xg2Var.setAlpha(0.0f);
                    xg2Var.setVisibility(0);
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

    public ij4(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public ij4(View view, boolean z) {
        this.a = (byte) 6;
        this.c = view;
        this.b = z;
    }
}
