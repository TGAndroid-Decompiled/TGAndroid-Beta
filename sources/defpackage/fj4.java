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
public final class fj4 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public fj4(View view) {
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
                al4 al4Var = (al4) obj;
                AnimatorSet animatorSet = al4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    al4Var.l1 = null;
                    return;
                }
                return;
            case 6:
                ((gj5) obj).h = null;
                return;
            case 8:
                lz5 lz5Var = (lz5) obj;
                AnimatorSet animatorSet2 = lz5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    lz5Var.N1 = null;
                    return;
                }
                return;
            case 20:
                tg8 tg8Var = (tg8) obj;
                AnimatorSet animatorSet3 = tg8Var.N;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    tg8Var.N = null;
                    return;
                }
                return;
            case 21:
                zh8 zh8Var = (zh8) obj;
                if (animator.equals(zh8Var.l0)) {
                    zh8Var.l0 = null;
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
                gj4 gj4Var = (gj4) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                gj4Var.s = f7;
                gj4Var.invalidate();
                return;
            case 1:
                al4 al4Var = (al4) obj;
                AnimatorSet animatorSet = al4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z3) {
                        al4Var.m1.setVisibility(4);
                    }
                    al4Var.l1 = null;
                    return;
                }
                return;
            case 2:
                ir4 ir4Var = (ir4) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                ir4Var.n = f7;
                ir4Var.invalidate();
                return;
            case 3:
                if (!z3) {
                    ((ay4) obj).J.setVisibility(8);
                    return;
                }
                return;
            case 4:
                uf5 uf5Var = (uf5) obj;
                uf5Var.F4 = null;
                vva subtitleTextView = uf5Var.D1.getSubtitleTextView();
                if (!z3) {
                    f8 = bm.M(20.0f);
                }
                subtitleTextView.setTranslationY(f8);
                return;
            case 5:
                ch5 ch5Var = (ch5) obj;
                ah5 ah5Var = ch5Var.a;
                if (!ch5Var.H) {
                    if (z3) {
                        f8 = 1.0f;
                    }
                    ch5Var.d0 = f8;
                    ch5Var.W.setPinnedProgress(f8);
                    ah5Var.setScaleX(1.0f - (ch5Var.d0 * 0.6f));
                    ah5Var.setScaleY(1.0f - (ch5Var.d0 * 0.6f));
                    if (ch5Var.Y) {
                        ch5Var.j();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                gj5 gj5Var = (gj5) obj;
                if (gj5Var.h != null && (oj1Var = gj5Var.f) != null) {
                    if (z3) {
                        oj1Var.setVisibility(4);
                    } else {
                        gj5Var.n.setVisibility(4);
                    }
                    gj5Var.h = null;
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
                lz5 lz5Var = (lz5) obj;
                AnimatorSet animatorSet2 = lz5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z3) {
                        lz5Var.O1.setVisibility(4);
                    }
                    lz5Var.N1 = null;
                    return;
                }
                return;
            case 9:
                wz5 wz5Var = (wz5) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                wz5Var.X1 = f7;
                wz5Var.b.invalidate();
                if (!z3) {
                    wz5Var.L1.setVisibility(8);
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
                sd8 sd8Var = (sd8) obj;
                cv cvVar = sd8Var.c;
                if (z3) {
                    f7 = 0.0f;
                }
                cvVar.setAlpha(f7);
                View view2 = sd8Var.a;
                if (!z3) {
                    f8 = 0.5f;
                }
                view2.setAlpha(f8);
                sd8Var.invalidate();
                return;
            case 12:
                ko6 ko6Var = (ko6) obj;
                if (!z3) {
                    ko6Var.W.setVisibility(4);
                }
                AnimatorSet animatorSet3 = ko6Var.M;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    ko6Var.M = null;
                    return;
                }
                return;
            case 13:
                cc7 cc7Var = (cc7) obj;
                if (cc7Var.getParent() != null) {
                    ((ViewGroup) cc7Var.getParent()).removeView(cc7Var);
                }
                rt1 rt1Var = (rt1) cc7Var;
                eb7 eb7Var = rt1Var.I.x5;
                if (eb7Var != null) {
                    eb7Var.x = null;
                }
                if (z3) {
                    bm.g3(new qt1(rt1Var, (byte) 1), 15L);
                    return;
                }
                return;
            case 14:
                wb7 wb7Var = (wb7) obj;
                wb7Var.Q = null;
                wb7Var.g(z3, false);
                return;
            case 15:
                oj7 oj7Var = (oj7) obj;
                if (z3) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                oj7Var.e = f;
                oj7Var.invalidate();
                for (int i4 = 0; i4 < 2; i4++) {
                    oj7Var.c[i4].setTranslationX(bm.X1(oj7Var.e, 0, -bm.M(62.0f)));
                    TextView textView = oj7Var.c[i4];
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
                    TextView textView2 = oj7Var.c[i4];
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
                    textView2.setAlpha(bm.U1(f2, f3, oj7Var.e));
                    oj7Var.d[i4].setTranslationX(bm.X1(oj7Var.e, 0, -bm.M(62.0f)));
                    TextView textView3 = oj7Var.d[i4];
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
                    TextView textView4 = oj7Var.d[i4];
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
                    textView4.setAlpha(bm.U1(f4, f5, oj7Var.e));
                }
                return;
            case 16:
                if (!z3) {
                    ((yp7) obj).b.setVisibility(8);
                    return;
                }
                return;
            case 17:
                r58 r58Var = (r58) obj;
                if (!z3) {
                    r58Var.A1.setVisibility(8);
                    r58Var.A1.k();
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
                t78 t78Var = (t78) obj;
                TextView textView5 = t78Var.x;
                b6 b6Var = t78Var.e;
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
                t78Var.s.setAlpha(bm.U1(0.0f, 1.0f, f6));
                return;
            case 20:
                tg8 tg8Var = (tg8) obj;
                AnimatorSet animatorSet4 = tg8Var.N;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    tg8Var.N = null;
                    if (!z3) {
                        tg8Var.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                zh8 zh8Var = (zh8) obj;
                if (animator.equals(zh8Var.l0)) {
                    if (!z3) {
                        zh8Var.a0.setVisibility(4);
                        zh8Var.b0.setVisibility(4);
                    }
                    zh8Var.l0 = null;
                    return;
                }
                return;
            case 22:
                in8 in8Var = (in8) obj;
                ((uo2) in8Var).E.n1.e();
                if (z3) {
                    in8Var.x.accept(Integer.valueOf(in8Var.s));
                }
                if (in8Var.getParent() != null) {
                    ((ViewGroup) in8Var.getParent()).removeView(in8Var);
                    return;
                }
                return;
            case 23:
                dr8 dr8Var = (dr8) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                dr8Var.F = f7;
                return;
            case 24:
                it8 it8Var = (it8) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                it8Var.P = f7;
                it8Var.f.invalidate();
                gt8 gt8Var = it8Var.h;
                if (gt8Var != null) {
                    gt8Var.invalidate();
                    return;
                }
                return;
            case 25:
                b19 b19Var = (b19) obj;
                ProfileActivity profileActivity = b19Var.n;
                if (b19Var.h) {
                    iva ivaVar = profileActivity.U0;
                    if (ivaVar != null) {
                        ivaVar.setClickable(false);
                    }
                } else {
                    b19Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.s7;
                profileActivity.t4(false);
                return;
            case 26:
                m69 m69Var = (m69) obj;
                if (z3) {
                    m69Var.c.setVisibility(8);
                    return;
                } else {
                    m69Var.f.setVisibility(8);
                    return;
                }
            case 27:
                if (!z3) {
                    ((hm9) obj).w.setVisibility(8);
                    return;
                }
                return;
            case 28:
                l5a l5aVar = (l5a) obj;
                if (animator == l5aVar.H) {
                    if (!z3) {
                        f7 = 0.0f;
                    }
                    l5aVar.G = f7;
                    l5aVar.setShown(f7);
                    if (!z3) {
                        l5aVar.setVisibility(8);
                    }
                    l5aVar.b(true);
                    return;
                }
                return;
            default:
                g7a g7aVar = (g7a) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                g7aVar.w = f7;
                if (g7aVar.T) {
                    g7aVar.O.invalidate();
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
                    ((ko6) obj).W.setVisibility(0);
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
                b19 b19Var = (b19) obj;
                ProfileActivity profileActivity = b19Var.n;
                iva ivaVar = profileActivity.U0;
                if (ivaVar != null && !z) {
                    ivaVar.setClickable(true);
                }
                profileActivity.i4(true);
                b19Var.setVisibility(0);
                profileActivity.t4(false);
                return;
            case 26:
                m69 m69Var = (m69) obj;
                ImageView imageView = m69Var.c;
                yi2 yi2Var = m69Var.f;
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

    public fj4(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public fj4(View view, boolean z) {
        this.a = (byte) 7;
        this.c = view;
        this.b = z;
    }
}
