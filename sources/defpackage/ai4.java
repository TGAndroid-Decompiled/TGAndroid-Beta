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
public final class ai4 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public ai4(View view) {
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
                wj4 wj4Var = (wj4) obj;
                AnimatorSet animatorSet = wj4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    wj4Var.l1 = null;
                    return;
                }
                return;
            case 6:
                ((sg5) obj).h = null;
                return;
            case 8:
                xw5 xw5Var = (xw5) obj;
                AnimatorSet animatorSet2 = xw5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    xw5Var.N1 = null;
                    return;
                }
                return;
            case 20:
                dd8 dd8Var = (dd8) obj;
                AnimatorSet animatorSet3 = dd8Var.L;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    dd8Var.L = null;
                    return;
                }
                return;
            case 21:
                ke8 ke8Var = (ke8) obj;
                if (animator.equals(ke8Var.l0)) {
                    ke8Var.l0 = null;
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
                bi4 bi4Var = (bi4) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                bi4Var.s = f7;
                bi4Var.invalidate();
                return;
            case 1:
                wj4 wj4Var = (wj4) obj;
                AnimatorSet animatorSet = wj4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z3) {
                        wj4Var.m1.setVisibility(4);
                    }
                    wj4Var.l1 = null;
                    return;
                }
                return;
            case 2:
                eq4 eq4Var = (eq4) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                eq4Var.n = f7;
                eq4Var.invalidate();
                return;
            case 3:
                if (!z3) {
                    ((sw4) obj).J.setVisibility(8);
                    return;
                }
                return;
            case 4:
                ed5 ed5Var = (ed5) obj;
                ed5Var.F4 = null;
                ura subtitleTextView = ed5Var.D1.getSubtitleTextView();
                if (!z3) {
                    f8 = ol.M(20.0f);
                }
                subtitleTextView.setTranslationY(f8);
                return;
            case 5:
                me5 me5Var = (me5) obj;
                ke5 ke5Var = me5Var.a;
                if (!me5Var.H) {
                    if (z3) {
                        f8 = 1.0f;
                    }
                    me5Var.d0 = f8;
                    me5Var.W.setPinnedProgress(f8);
                    ke5Var.setScaleX(1.0f - (me5Var.d0 * 0.6f));
                    ke5Var.setScaleY(1.0f - (me5Var.d0 * 0.6f));
                    if (me5Var.Y) {
                        me5Var.j();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                sg5 sg5Var = (sg5) obj;
                if (sg5Var.h != null && (ej1Var = sg5Var.f) != null) {
                    if (z3) {
                        ej1Var.setVisibility(4);
                    } else {
                        sg5Var.n.setVisibility(4);
                    }
                    sg5Var.h = null;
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
                xw5 xw5Var = (xw5) obj;
                AnimatorSet animatorSet2 = xw5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z3) {
                        xw5Var.O1.setVisibility(4);
                    }
                    xw5Var.N1 = null;
                    return;
                }
                return;
            case 9:
                hx5 hx5Var = (hx5) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                hx5Var.X1 = f7;
                hx5Var.b.invalidate();
                if (!z3) {
                    hx5Var.L1.setVisibility(8);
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
                    ol.r(runnable);
                    limitPreviewView.l0.run();
                    return;
                }
                return;
            case 11:
                ba8 ba8Var = (ba8) obj;
                ru ruVar = ba8Var.c;
                if (z3) {
                    f7 = 0.0f;
                }
                ruVar.setAlpha(f7);
                View view2 = ba8Var.a;
                if (!z3) {
                    f8 = 0.5f;
                }
                view2.setAlpha(f8);
                ba8Var.invalidate();
                return;
            case 12:
                sl6 sl6Var = (sl6) obj;
                if (!z3) {
                    sl6Var.W.setVisibility(4);
                }
                AnimatorSet animatorSet3 = sl6Var.M;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    sl6Var.M = null;
                    return;
                }
                return;
            case 13:
                v97 v97Var = (v97) obj;
                if (v97Var.getParent() != null) {
                    ((ViewGroup) v97Var.getParent()).removeView(v97Var);
                }
                lt1 lt1Var = (lt1) v97Var;
                x87 x87Var = lt1Var.I.x5;
                if (x87Var != null) {
                    x87Var.x = null;
                }
                if (z3) {
                    ol.e3(new kt1(lt1Var, (byte) 1), 15L);
                    return;
                }
                return;
            case 14:
                p97 p97Var = (p97) obj;
                p97Var.Q = null;
                p97Var.g(z3, false);
                return;
            case 15:
                ch7 ch7Var = (ch7) obj;
                if (z3) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                ch7Var.e = f;
                ch7Var.invalidate();
                for (int i4 = 0; i4 < 2; i4++) {
                    ch7Var.c[i4].setTranslationX(ol.V1(ch7Var.e, 0, -ol.M(62.0f)));
                    TextView textView = ch7Var.c[i4];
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
                    TextView textView2 = ch7Var.c[i4];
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
                    textView2.setAlpha(ol.S1(f2, f3, ch7Var.e));
                    ch7Var.d[i4].setTranslationX(ol.V1(ch7Var.e, 0, -ol.M(62.0f)));
                    TextView textView3 = ch7Var.d[i4];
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
                    TextView textView4 = ch7Var.d[i4];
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
                    textView4.setAlpha(ol.S1(f4, f5, ch7Var.e));
                }
                return;
            case 16:
                if (!z3) {
                    ((on7) obj).b.setVisibility(8);
                    return;
                }
                return;
            case 17:
                c28 c28Var = (c28) obj;
                if (!z3) {
                    c28Var.T1.setVisibility(8);
                    c28Var.T1.k();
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
                e48 e48Var = (e48) obj;
                TextView textView5 = e48Var.x;
                b6 b6Var = e48Var.e;
                if (z3) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                b6Var.setScaleX(ol.S1(0.8f, 1.0f, f6));
                b6Var.setScaleY(ol.S1(0.8f, 1.0f, f6));
                b6Var.setAlpha(ol.S1(0.0f, 1.0f, f6));
                textView5.setScaleX(ol.S1(1.0f, 0.9f, f6));
                textView5.setScaleY(ol.S1(1.0f, 0.9f, f6));
                textView5.setAlpha(ol.S1(1.0f, 0.0f, f6));
                e48Var.s.setAlpha(ol.S1(0.0f, 1.0f, f6));
                return;
            case 20:
                dd8 dd8Var = (dd8) obj;
                AnimatorSet animatorSet4 = dd8Var.L;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    dd8Var.L = null;
                    if (!z3) {
                        dd8Var.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                ke8 ke8Var = (ke8) obj;
                if (animator.equals(ke8Var.l0)) {
                    if (!z3) {
                        ke8Var.a0.setVisibility(4);
                        ke8Var.b0.setVisibility(4);
                    }
                    ke8Var.l0 = null;
                    return;
                }
                return;
            case 22:
                uj8 uj8Var = (uj8) obj;
                ((zn2) uj8Var).E.n1.e();
                if (z3) {
                    uj8Var.x.accept(Integer.valueOf(uj8Var.s));
                }
                if (uj8Var.getParent() != null) {
                    ((ViewGroup) uj8Var.getParent()).removeView(uj8Var);
                    return;
                }
                return;
            case 23:
                pn8 pn8Var = (pn8) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                pn8Var.F = f7;
                return;
            case 24:
                up8 up8Var = (up8) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                up8Var.P = f7;
                up8Var.f.invalidate();
                sp8 sp8Var = up8Var.h;
                if (sp8Var != null) {
                    sp8Var.invalidate();
                    return;
                }
                return;
            case 25:
                ix8 ix8Var = (ix8) obj;
                ProfileActivity profileActivity = ix8Var.n;
                if (ix8Var.h) {
                    ira iraVar = profileActivity.U0;
                    if (iraVar != null) {
                        iraVar.setClickable(false);
                    }
                } else {
                    ix8Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.Z6;
                profileActivity.i4(false);
                return;
            case 26:
                r29 r29Var = (r29) obj;
                if (z3) {
                    r29Var.c.setVisibility(8);
                    return;
                } else {
                    r29Var.f.setVisibility(8);
                    return;
                }
            case 27:
                if (!z3) {
                    ((yi9) obj).x.setVisibility(8);
                    return;
                }
                return;
            case 28:
                a2a a2aVar = (a2a) obj;
                if (animator == a2aVar.H) {
                    if (!z3) {
                        f7 = 0.0f;
                    }
                    a2aVar.G = f7;
                    a2aVar.setShown(f7);
                    if (!z3) {
                        a2aVar.setVisibility(8);
                    }
                    a2aVar.b(true);
                    return;
                }
                return;
            default:
                v3a v3aVar = (v3a) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                v3aVar.w = f7;
                if (v3aVar.T) {
                    v3aVar.O.invalidate();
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
                    ((sl6) obj).W.setVisibility(0);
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
                ix8 ix8Var = (ix8) obj;
                ProfileActivity profileActivity = ix8Var.n;
                ira iraVar = profileActivity.U0;
                if (iraVar != null && !z) {
                    iraVar.setClickable(true);
                }
                profileActivity.X3(true);
                ix8Var.setVisibility(0);
                profileActivity.i4(false);
                return;
            case 26:
                r29 r29Var = (r29) obj;
                ImageView imageView = r29Var.c;
                di2 di2Var = r29Var.f;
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

    public ai4(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public ai4(View view, boolean z) {
        this.a = (byte) 7;
        this.c = view;
        this.b = z;
    }
}
