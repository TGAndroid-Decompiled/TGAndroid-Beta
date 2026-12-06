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
public final class oi4 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public oi4(View view) {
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
                ik4 ik4Var = (ik4) obj;
                AnimatorSet animatorSet = ik4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ik4Var.l1 = null;
                    return;
                }
                return;
            case 6:
                ((gh5) obj).h = null;
                return;
            case 8:
                lx5 lx5Var = (lx5) obj;
                AnimatorSet animatorSet2 = lx5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    lx5Var.N1 = null;
                    return;
                }
                return;
            case 20:
                se8 se8Var = (se8) obj;
                AnimatorSet animatorSet3 = se8Var.L;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    se8Var.L = null;
                    return;
                }
                return;
            case 21:
                zf8 zf8Var = (zf8) obj;
                if (animator.equals(zf8Var.l0)) {
                    zf8Var.l0 = null;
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
        kj1 kj1Var;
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
                pi4 pi4Var = (pi4) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                pi4Var.s = f7;
                pi4Var.invalidate();
                return;
            case 1:
                ik4 ik4Var = (ik4) obj;
                AnimatorSet animatorSet = ik4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z3) {
                        ik4Var.m1.setVisibility(4);
                    }
                    ik4Var.l1 = null;
                    return;
                }
                return;
            case 2:
                pq4 pq4Var = (pq4) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                pq4Var.n = f7;
                pq4Var.invalidate();
                return;
            case 3:
                if (!z3) {
                    ((hx4) obj).J.setVisibility(8);
                    return;
                }
                return;
            case 4:
                td5 td5Var = (td5) obj;
                td5Var.F4 = null;
                tta subtitleTextView = td5Var.D1.getSubtitleTextView();
                if (!z3) {
                    f8 = ul.M(20.0f);
                }
                subtitleTextView.setTranslationY(f8);
                return;
            case 5:
                af5 af5Var = (af5) obj;
                ye5 ye5Var = af5Var.a;
                if (!af5Var.H) {
                    if (z3) {
                        f8 = 1.0f;
                    }
                    af5Var.d0 = f8;
                    af5Var.W.setPinnedProgress(f8);
                    ye5Var.setScaleX(1.0f - (af5Var.d0 * 0.6f));
                    ye5Var.setScaleY(1.0f - (af5Var.d0 * 0.6f));
                    if (af5Var.Y) {
                        af5Var.j();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                gh5 gh5Var = (gh5) obj;
                if (gh5Var.h != null && (kj1Var = gh5Var.f) != null) {
                    if (z3) {
                        kj1Var.setVisibility(4);
                    } else {
                        gh5Var.n.setVisibility(4);
                    }
                    gh5Var.h = null;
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
                lx5 lx5Var = (lx5) obj;
                AnimatorSet animatorSet2 = lx5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z3) {
                        lx5Var.O1.setVisibility(4);
                    }
                    lx5Var.N1 = null;
                    return;
                }
                return;
            case 9:
                vx5 vx5Var = (vx5) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                vx5Var.X1 = f7;
                vx5Var.b.invalidate();
                if (!z3) {
                    vx5Var.L1.setVisibility(8);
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
                    ul.r(runnable);
                    limitPreviewView.l0.run();
                    return;
                }
                return;
            case 11:
                rb8 rb8Var = (rb8) obj;
                xu xuVar = rb8Var.c;
                if (z3) {
                    f7 = 0.0f;
                }
                xuVar.setAlpha(f7);
                View view2 = rb8Var.a;
                if (!z3) {
                    f8 = 0.5f;
                }
                view2.setAlpha(f8);
                rb8Var.invalidate();
                return;
            case 12:
                im6 im6Var = (im6) obj;
                if (!z3) {
                    im6Var.W.setVisibility(4);
                }
                AnimatorSet animatorSet3 = im6Var.M;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    im6Var.M = null;
                    return;
                }
                return;
            case 13:
                ma7 ma7Var = (ma7) obj;
                if (ma7Var.getParent() != null) {
                    ((ViewGroup) ma7Var.getParent()).removeView(ma7Var);
                }
                qt1 qt1Var = (qt1) ma7Var;
                o97 o97Var = qt1Var.I.x5;
                if (o97Var != null) {
                    o97Var.x = null;
                }
                if (z3) {
                    ul.f3(new pt1(qt1Var, (byte) 1), 15L);
                    return;
                }
                return;
            case 14:
                ga7 ga7Var = (ga7) obj;
                ga7Var.Q = null;
                ga7Var.g(z3, false);
                return;
            case 15:
                th7 th7Var = (th7) obj;
                if (z3) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                th7Var.e = f;
                th7Var.invalidate();
                for (int i4 = 0; i4 < 2; i4++) {
                    th7Var.c[i4].setTranslationX(ul.W1(th7Var.e, 0, -ul.M(62.0f)));
                    TextView textView = th7Var.c[i4];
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
                    TextView textView2 = th7Var.c[i4];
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
                    textView2.setAlpha(ul.T1(f2, f3, th7Var.e));
                    th7Var.d[i4].setTranslationX(ul.W1(th7Var.e, 0, -ul.M(62.0f)));
                    TextView textView3 = th7Var.d[i4];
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
                    TextView textView4 = th7Var.d[i4];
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
                    textView4.setAlpha(ul.T1(f4, f5, th7Var.e));
                }
                return;
            case 16:
                if (!z3) {
                    ((fo7) obj).b.setVisibility(8);
                    return;
                }
                return;
            case 17:
                q38 q38Var = (q38) obj;
                if (!z3) {
                    q38Var.z1.setVisibility(8);
                    q38Var.z1.k();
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
                v58 v58Var = (v58) obj;
                TextView textView5 = v58Var.x;
                b6 b6Var = v58Var.e;
                if (z3) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                b6Var.setScaleX(ul.T1(0.8f, 1.0f, f6));
                b6Var.setScaleY(ul.T1(0.8f, 1.0f, f6));
                b6Var.setAlpha(ul.T1(0.0f, 1.0f, f6));
                textView5.setScaleX(ul.T1(1.0f, 0.9f, f6));
                textView5.setScaleY(ul.T1(1.0f, 0.9f, f6));
                textView5.setAlpha(ul.T1(1.0f, 0.0f, f6));
                v58Var.s.setAlpha(ul.T1(0.0f, 1.0f, f6));
                return;
            case 20:
                se8 se8Var = (se8) obj;
                AnimatorSet animatorSet4 = se8Var.L;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    se8Var.L = null;
                    if (!z3) {
                        se8Var.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                zf8 zf8Var = (zf8) obj;
                if (animator.equals(zf8Var.l0)) {
                    if (!z3) {
                        zf8Var.a0.setVisibility(4);
                        zf8Var.b0.setVisibility(4);
                    }
                    zf8Var.l0 = null;
                    return;
                }
                return;
            case 22:
                il8 il8Var = (il8) obj;
                ((do2) il8Var).E.n1.e();
                if (z3) {
                    il8Var.x.accept(Integer.valueOf(il8Var.s));
                }
                if (il8Var.getParent() != null) {
                    ((ViewGroup) il8Var.getParent()).removeView(il8Var);
                    return;
                }
                return;
            case 23:
                fp8 fp8Var = (fp8) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                fp8Var.F = f7;
                return;
            case 24:
                kr8 kr8Var = (kr8) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                kr8Var.P = f7;
                kr8Var.f.invalidate();
                ir8 ir8Var = kr8Var.h;
                if (ir8Var != null) {
                    ir8Var.invalidate();
                    return;
                }
                return;
            case 25:
                xy8 xy8Var = (xy8) obj;
                ProfileActivity profileActivity = xy8Var.n;
                if (xy8Var.h) {
                    hta htaVar = profileActivity.U0;
                    if (htaVar != null) {
                        htaVar.setClickable(false);
                    }
                } else {
                    xy8Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.s7;
                profileActivity.s4(false);
                return;
            case 26:
                i49 i49Var = (i49) obj;
                if (z3) {
                    i49Var.c.setVisibility(8);
                    return;
                } else {
                    i49Var.f.setVisibility(8);
                    return;
                }
            case 27:
                if (!z3) {
                    ((pk9) obj).x.setVisibility(8);
                    return;
                }
                return;
            case 28:
                r3a r3aVar = (r3a) obj;
                if (animator == r3aVar.H) {
                    if (!z3) {
                        f7 = 0.0f;
                    }
                    r3aVar.G = f7;
                    r3aVar.setShown(f7);
                    if (!z3) {
                        r3aVar.setVisibility(8);
                    }
                    r3aVar.b(true);
                    return;
                }
                return;
            default:
                n5a n5aVar = (n5a) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                n5aVar.w = f7;
                if (n5aVar.T) {
                    n5aVar.O.invalidate();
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
                    ((im6) obj).W.setVisibility(0);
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
                xy8 xy8Var = (xy8) obj;
                ProfileActivity profileActivity = xy8Var.n;
                hta htaVar = profileActivity.U0;
                if (htaVar != null && !z) {
                    htaVar.setClickable(true);
                }
                profileActivity.h4(true);
                xy8Var.setVisibility(0);
                profileActivity.s4(false);
                return;
            case 26:
                i49 i49Var = (i49) obj;
                ImageView imageView = i49Var.c;
                ii2 ii2Var = i49Var.f;
                if (z) {
                    ii2Var.setAlpha(0.0f);
                    ii2Var.setVisibility(0);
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

    public oi4(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public oi4(View view, boolean z) {
        this.a = (byte) 7;
        this.c = view;
        this.b = z;
    }
}
