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
public final class vl4 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public vl4(View view) {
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
                wl4 wl4Var = (wl4) obj;
                AnimatorSet animatorSet = wl4Var.o1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    wl4Var.o1 = null;
                    return;
                }
                return;
            case 5:
                ((nj5) obj).h = null;
                return;
            case 7:
                b06 b06Var = (b06) obj;
                AnimatorSet animatorSet2 = b06Var.Q1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    b06Var.Q1 = null;
                    return;
                }
                return;
            case 19:
                lg8 lg8Var = (lg8) obj;
                AnimatorSet animatorSet3 = lg8Var.Q;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    lg8Var.Q = null;
                    return;
                }
                return;
            case 20:
                sh8 sh8Var = (sh8) obj;
                if (animator.equals(sh8Var.o0)) {
                    sh8Var.o0 = null;
                    return;
                }
                return;
            case 29:
                ((zja) obj).n = null;
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        qj1 qj1Var;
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
        oi5 oi5Var;
        byte b = this.a;
        int i3 = 4;
        float f7 = 1.0f;
        float f8 = 0.0f;
        boolean z3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                wl4 wl4Var = (wl4) obj;
                AnimatorSet animatorSet = wl4Var.o1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z3) {
                        wl4Var.p1.setVisibility(4);
                    }
                    wl4Var.o1 = null;
                    return;
                }
                return;
            case 1:
                es4 es4Var = (es4) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                es4Var.n = f7;
                es4Var.invalidate();
                return;
            case 2:
                if (!z3) {
                    ((cz4) obj).M.setVisibility(8);
                    return;
                }
                return;
            case 3:
                mg5 mg5Var = (mg5) obj;
                mg5Var.I4 = null;
                hua subtitleTextView = mg5Var.G1.getSubtitleTextView();
                if (!z3) {
                    f8 = nm.M(20.0f);
                }
                subtitleTextView.setTranslationY(f8);
                return;
            case 4:
                rh5 rh5Var = (rh5) obj;
                ph5 ph5Var = rh5Var.a;
                if (!rh5Var.K) {
                    if (z3) {
                        f8 = 1.0f;
                    }
                    rh5Var.g0 = f8;
                    rh5Var.Z.setPinnedProgress(f8);
                    ph5Var.setScaleX(1.0f - (rh5Var.g0 * 0.6f));
                    ph5Var.setScaleY(1.0f - (rh5Var.g0 * 0.6f));
                    if (rh5Var.b0) {
                        rh5Var.j();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                nj5 nj5Var = (nj5) obj;
                if (nj5Var.h != null && (qj1Var = nj5Var.f) != null) {
                    if (z3) {
                        qj1Var.setVisibility(4);
                    } else {
                        nj5Var.n.setVisibility(4);
                    }
                    nj5Var.h = null;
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
                b06 b06Var = (b06) obj;
                AnimatorSet animatorSet2 = b06Var.Q1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z3) {
                        b06Var.R1.setVisibility(4);
                    }
                    b06Var.Q1 = null;
                    return;
                }
                return;
            case 8:
                k06 k06Var = (k06) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                k06Var.a2 = f7;
                k06Var.b.invalidate();
                if (!z3) {
                    k06Var.O1.setVisibility(8);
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
                    nm.r(runnable);
                    limitPreviewView.o0.run();
                    return;
                }
                return;
            case 10:
                qd8 qd8Var = (qd8) obj;
                ov ovVar = qd8Var.c;
                if (z3) {
                    f7 = 0.0f;
                }
                ovVar.setAlpha(f7);
                View view2 = qd8Var.a;
                if (!z3) {
                    f8 = 0.5f;
                }
                view2.setAlpha(f8);
                qd8Var.invalidate();
                return;
            case 11:
                po6 po6Var = (po6) obj;
                if (!z3) {
                    po6Var.Z.setVisibility(4);
                }
                AnimatorSet animatorSet3 = po6Var.P;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    po6Var.P = null;
                    return;
                }
                return;
            case 12:
                wb7 wb7Var = (wb7) obj;
                if (wb7Var.getParent() != null) {
                    ((ViewGroup) wb7Var.getParent()).removeView(wb7Var);
                }
                mt1 mt1Var = (mt1) wb7Var;
                bb7 bb7Var = mt1Var.L.C5;
                if (bb7Var != null) {
                    bb7Var.x = null;
                }
                if (z3) {
                    nm.i3(new lt1(mt1Var, (byte) 0), 15L);
                    return;
                }
                return;
            case 13:
                qb7 qb7Var = (qb7) obj;
                qb7Var.T = null;
                qb7Var.g(z3, false);
                return;
            case 14:
                jj7 jj7Var = (jj7) obj;
                if (z3) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                jj7Var.e = f;
                jj7Var.invalidate();
                for (int i4 = 0; i4 < 2; i4++) {
                    jj7Var.c[i4].setTranslationX(nm.Y1(jj7Var.e, 0, -nm.M(62.0f)));
                    TextView textView = jj7Var.c[i4];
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
                    TextView textView2 = jj7Var.c[i4];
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
                    textView2.setAlpha(nm.V1(f2, f3, jj7Var.e));
                    jj7Var.d[i4].setTranslationX(nm.Y1(jj7Var.e, 0, -nm.M(62.0f)));
                    TextView textView3 = jj7Var.d[i4];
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
                    TextView textView4 = jj7Var.d[i4];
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
                    textView4.setAlpha(nm.V1(f4, f5, jj7Var.e));
                }
                return;
            case 15:
                if (!z3) {
                    ((dq7) obj).b.setVisibility(8);
                    return;
                }
                return;
            case 16:
                y58 y58Var = (y58) obj;
                if (!z3) {
                    y58Var.F1.setVisibility(8);
                    y58Var.F1.k();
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
                a88 a88Var = (a88) obj;
                TextView textView5 = a88Var.x;
                a6 a6Var = a88Var.e;
                if (z3) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                a6Var.setScaleX(nm.V1(0.8f, 1.0f, f6));
                a6Var.setScaleY(nm.V1(0.8f, 1.0f, f6));
                a6Var.setAlpha(nm.V1(0.0f, 1.0f, f6));
                textView5.setScaleX(nm.V1(1.0f, 0.9f, f6));
                textView5.setScaleY(nm.V1(1.0f, 0.9f, f6));
                textView5.setAlpha(nm.V1(1.0f, 0.0f, f6));
                a88Var.s.setAlpha(nm.V1(0.0f, 1.0f, f6));
                return;
            case 19:
                lg8 lg8Var = (lg8) obj;
                AnimatorSet animatorSet4 = lg8Var.Q;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    lg8Var.Q = null;
                    if (!z3) {
                        lg8Var.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                sh8 sh8Var = (sh8) obj;
                if (animator.equals(sh8Var.o0)) {
                    if (!z3) {
                        sh8Var.d0.setVisibility(4);
                        sh8Var.e0.setVisibility(4);
                    }
                    sh8Var.o0 = null;
                    return;
                }
                return;
            case 21:
                zm8 zm8Var = (zm8) obj;
                ((eo2) zm8Var).H.q1.e();
                if (z3) {
                    zm8Var.x.accept(Integer.valueOf(zm8Var.s));
                }
                if (zm8Var.getParent() != null) {
                    ((ViewGroup) zm8Var.getParent()).removeView(zm8Var);
                    return;
                }
                return;
            case 22:
                vq8 vq8Var = (vq8) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                vq8Var.I = f7;
                return;
            case 23:
                ct8 ct8Var = (ct8) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                ct8Var.U = f7;
                ct8Var.n.invalidate();
                at8 at8Var = ct8Var.r;
                if (at8Var != null) {
                    at8Var.invalidate();
                    return;
                }
                return;
            case 24:
                k09 k09Var = (k09) obj;
                ProfileActivity profileActivity = k09Var.n;
                if (k09Var.h) {
                    tta ttaVar = profileActivity.X0;
                    if (ttaVar != null) {
                        ttaVar.setClickable(false);
                    }
                } else {
                    k09Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.o7;
                profileActivity.F4(false);
                return;
            case 25:
                w59 w59Var = (w59) obj;
                if (z3) {
                    w59Var.c.setVisibility(8);
                    return;
                } else {
                    w59Var.f.setVisibility(8);
                    return;
                }
            case 26:
                r4a r4aVar = (r4a) obj;
                if (animator == r4aVar.K) {
                    if (!z3) {
                        f7 = 0.0f;
                    }
                    r4aVar.J = f7;
                    r4aVar.setShown(f7);
                    if (!z3) {
                        r4aVar.setVisibility(8);
                    }
                    r4aVar.b(true);
                    return;
                }
                return;
            case 27:
                n6a n6aVar = (n6a) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                n6aVar.w = f7;
                if (n6aVar.W) {
                    n6aVar.R.invalidate();
                    return;
                }
                return;
            case 28:
                r9a r9aVar = (r9a) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = r9aVar.w;
                if (z3) {
                    f8 = 1.0f;
                }
                r9aVar.P = f8;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f8);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(h63.g.getInterpolation(r9aVar.P));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i5 = 0; i5 < itemsCount; i5++) {
                    float s = nm.s(r9aVar.P, i5, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i5).setTranslationY((1.0f - s) * nm.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i5).setAlpha(s);
                }
                r9aVar.R = null;
                return;
            default:
                zja zjaVar = (zja) obj;
                if (zjaVar.n != null && (oi5Var = zjaVar.r) != null) {
                    if (!z3) {
                        oi5Var.setVisibility(4);
                    }
                    zjaVar.n = null;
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
                    ((po6) obj).Z.setVisibility(0);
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
                k09 k09Var = (k09) obj;
                ProfileActivity profileActivity = k09Var.n;
                tta ttaVar = profileActivity.X0;
                if (ttaVar != null && !z) {
                    ttaVar.setClickable(true);
                }
                profileActivity.u4(true);
                k09Var.setVisibility(0);
                profileActivity.F4(false);
                return;
            case 25:
                w59 w59Var = (w59) obj;
                ImageView imageView = w59Var.c;
                ji2 ji2Var = w59Var.f;
                if (z) {
                    ji2Var.setAlpha(0.0f);
                    ji2Var.setVisibility(0);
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

    public vl4(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public vl4(View view, boolean z) {
        this.a = (byte) 6;
        this.c = view;
        this.b = z;
    }
}
