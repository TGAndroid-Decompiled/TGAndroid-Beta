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
public final class pp4 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public pp4(View view) {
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
                qp4 qp4Var = (qp4) obj;
                AnimatorSet animatorSet = qp4Var.o1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    qp4Var.o1 = null;
                    return;
                }
                return;
            case 5:
                ((ap5) obj).h = null;
                return;
            case 7:
                s56 s56Var = (s56) obj;
                AnimatorSet animatorSet2 = s56Var.Q1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    s56Var.Q1 = null;
                    return;
                }
                return;
            case 19:
                uo8 uo8Var = (uo8) obj;
                AnimatorSet animatorSet3 = uo8Var.Q;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    uo8Var.Q = null;
                    return;
                }
                return;
            case 20:
                bq8 bq8Var = (bq8) obj;
                if (animator.equals(bq8Var.o0)) {
                    bq8Var.o0 = null;
                    return;
                }
                return;
            case 29:
                ((jua) obj).n = null;
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        bl1 bl1Var;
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
        zn5 zn5Var;
        byte b = this.a;
        int i3 = 4;
        float f7 = 1.0f;
        float f8 = 0.0f;
        boolean z3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                qp4 qp4Var = (qp4) obj;
                AnimatorSet animatorSet = qp4Var.o1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z3) {
                        qp4Var.p1.setVisibility(4);
                    }
                    qp4Var.o1 = null;
                    return;
                }
                return;
            case 1:
                dw4 dw4Var = (dw4) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                dw4Var.n = f7;
                dw4Var.invalidate();
                return;
            case 2:
                if (!z3) {
                    ((c35) obj).M.setVisibility(8);
                    return;
                }
                return;
            case 3:
                pl5 pl5Var = (pl5) obj;
                pl5Var.I4 = null;
                i5b subtitleTextView = pl5Var.G1.getSubtitleTextView();
                if (!z3) {
                    f8 = an.M(20.0f);
                }
                subtitleTextView.setTranslationY(f8);
                return;
            case 4:
                wm5 wm5Var = (wm5) obj;
                um5 um5Var = wm5Var.a;
                if (!wm5Var.K) {
                    if (z3) {
                        f8 = 1.0f;
                    }
                    wm5Var.g0 = f8;
                    wm5Var.Z.setPinnedProgress(f8);
                    um5Var.setScaleX(1.0f - (wm5Var.g0 * 0.6f));
                    um5Var.setScaleY(1.0f - (wm5Var.g0 * 0.6f));
                    if (wm5Var.b0) {
                        wm5Var.j();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ap5 ap5Var = (ap5) obj;
                if (ap5Var.h != null && (bl1Var = ap5Var.f) != null) {
                    if (z3) {
                        bl1Var.setVisibility(4);
                    } else {
                        ap5Var.n.setVisibility(4);
                    }
                    ap5Var.h = null;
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
                s56 s56Var = (s56) obj;
                AnimatorSet animatorSet2 = s56Var.Q1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z3) {
                        s56Var.R1.setVisibility(4);
                    }
                    s56Var.Q1 = null;
                    return;
                }
                return;
            case 8:
                c66 c66Var = (c66) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                c66Var.a2 = f7;
                c66Var.b.invalidate();
                if (!z3) {
                    c66Var.O1.setVisibility(8);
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
                    an.r(runnable);
                    limitPreviewView.o0.run();
                    return;
                }
                return;
            case 10:
                tl8 tl8Var = (tl8) obj;
                cw cwVar = tl8Var.c;
                if (z3) {
                    f7 = 0.0f;
                }
                cwVar.setAlpha(f7);
                View view2 = tl8Var.a;
                if (!z3) {
                    f8 = 0.5f;
                }
                view2.setAlpha(f8);
                tl8Var.invalidate();
                return;
            case 11:
                xu6 xu6Var = (xu6) obj;
                if (!z3) {
                    xu6Var.Z.setVisibility(4);
                }
                AnimatorSet animatorSet3 = xu6Var.P;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    xu6Var.P = null;
                    return;
                }
                return;
            case 12:
                xi7 xi7Var = (xi7) obj;
                if (xi7Var.getParent() != null) {
                    ((ViewGroup) xi7Var.getParent()).removeView(xi7Var);
                }
                av1 av1Var = (av1) xi7Var;
                zh7 zh7Var = av1Var.L.C5;
                if (zh7Var != null) {
                    zh7Var.x = null;
                }
                if (z3) {
                    an.i3(new zu1(av1Var, (byte) 0), 15L);
                    return;
                }
                return;
            case 13:
                ri7 ri7Var = (ri7) obj;
                ri7Var.T = null;
                ri7Var.g(z3, false);
                return;
            case 14:
                nq7 nq7Var = (nq7) obj;
                if (z3) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                nq7Var.e = f;
                nq7Var.invalidate();
                for (int i4 = 0; i4 < 2; i4++) {
                    nq7Var.c[i4].setTranslationX(an.Y1(nq7Var.e, 0, -an.M(62.0f)));
                    TextView textView = nq7Var.c[i4];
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
                    TextView textView2 = nq7Var.c[i4];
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
                    textView2.setAlpha(an.V1(f2, f3, nq7Var.e));
                    nq7Var.d[i4].setTranslationX(an.Y1(nq7Var.e, 0, -an.M(62.0f)));
                    TextView textView3 = nq7Var.d[i4];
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
                    TextView textView4 = nq7Var.d[i4];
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
                    textView4.setAlpha(an.V1(f4, f5, nq7Var.e));
                }
                return;
            case 15:
                if (!z3) {
                    ((hx7) obj).b.setVisibility(8);
                    return;
                }
                return;
            case 16:
                sd8 sd8Var = (sd8) obj;
                if (!z3) {
                    sd8Var.F1.setVisibility(8);
                    sd8Var.F1.k();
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
                vf8 vf8Var = (vf8) obj;
                TextView textView5 = vf8Var.x;
                b6 b6Var = vf8Var.e;
                if (z3) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                b6Var.setScaleX(an.V1(0.8f, 1.0f, f6));
                b6Var.setScaleY(an.V1(0.8f, 1.0f, f6));
                b6Var.setAlpha(an.V1(0.0f, 1.0f, f6));
                textView5.setScaleX(an.V1(1.0f, 0.9f, f6));
                textView5.setScaleY(an.V1(1.0f, 0.9f, f6));
                textView5.setAlpha(an.V1(1.0f, 0.0f, f6));
                vf8Var.s.setAlpha(an.V1(0.0f, 1.0f, f6));
                return;
            case 19:
                uo8 uo8Var = (uo8) obj;
                AnimatorSet animatorSet4 = uo8Var.Q;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    uo8Var.Q = null;
                    if (!z3) {
                        uo8Var.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                bq8 bq8Var = (bq8) obj;
                if (animator.equals(bq8Var.o0)) {
                    if (!z3) {
                        bq8Var.d0.setVisibility(4);
                        bq8Var.e0.setVisibility(4);
                    }
                    bq8Var.o0 = null;
                    return;
                }
                return;
            case 21:
                jv8 jv8Var = (jv8) obj;
                ((tq2) jv8Var).H.q1.e();
                if (z3) {
                    jv8Var.x.accept(Integer.valueOf(jv8Var.s));
                }
                if (jv8Var.getParent() != null) {
                    ((ViewGroup) jv8Var.getParent()).removeView(jv8Var);
                    return;
                }
                return;
            case 22:
                fz8 fz8Var = (fz8) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                fz8Var.I = f7;
                return;
            case 23:
                n19 n19Var = (n19) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                n19Var.U = f7;
                n19Var.n.invalidate();
                l19 l19Var = n19Var.r;
                if (l19Var != null) {
                    l19Var.invalidate();
                    return;
                }
                return;
            case 24:
                e99 e99Var = (e99) obj;
                ProfileActivity profileActivity = e99Var.n;
                if (e99Var.h) {
                    u4b u4bVar = profileActivity.X0;
                    if (u4bVar != null) {
                        u4bVar.setClickable(false);
                    }
                } else {
                    e99Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.o7;
                profileActivity.F4(false);
                return;
            case 25:
                we9 we9Var = (we9) obj;
                if (z3) {
                    we9Var.c.setVisibility(8);
                    return;
                } else {
                    we9Var.f.setVisibility(8);
                    return;
                }
            case 26:
                mea meaVar = (mea) obj;
                if (animator == meaVar.K) {
                    if (!z3) {
                        f7 = 0.0f;
                    }
                    meaVar.J = f7;
                    meaVar.setShown(f7);
                    if (!z3) {
                        meaVar.setVisibility(8);
                    }
                    meaVar.b(true);
                    return;
                }
                return;
            case 27:
                iga igaVar = (iga) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                igaVar.w = f7;
                if (igaVar.W) {
                    igaVar.R.invalidate();
                    return;
                }
                return;
            case 28:
                lja ljaVar = (lja) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ljaVar.w;
                if (z3) {
                    f8 = 1.0f;
                }
                ljaVar.P = f8;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f8);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(d93.g.getInterpolation(ljaVar.P));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i5 = 0; i5 < itemsCount; i5++) {
                    float s = an.s(ljaVar.P, i5, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i5).setTranslationY((1.0f - s) * an.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i5).setAlpha(s);
                }
                ljaVar.R = null;
                return;
            default:
                jua juaVar = (jua) obj;
                if (juaVar.n != null && (zn5Var = juaVar.r) != null) {
                    if (!z3) {
                        zn5Var.setVisibility(4);
                    }
                    juaVar.n = null;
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
                    ((xu6) obj).Z.setVisibility(0);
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
                e99 e99Var = (e99) obj;
                ProfileActivity profileActivity = e99Var.n;
                u4b u4bVar = profileActivity.X0;
                if (u4bVar != null && !z) {
                    u4bVar.setClickable(true);
                }
                profileActivity.u4(true);
                e99Var.setVisibility(0);
                profileActivity.F4(false);
                return;
            case 25:
                we9 we9Var = (we9) obj;
                ImageView imageView = we9Var.c;
                wk2 wk2Var = we9Var.f;
                if (z) {
                    wk2Var.setAlpha(0.0f);
                    wk2Var.setVisibility(0);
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

    public pp4(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public pp4(View view, boolean z) {
        this.a = (byte) 6;
        this.c = view;
        this.b = z;
    }
}
