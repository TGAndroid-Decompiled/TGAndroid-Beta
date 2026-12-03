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
                ((tg5) obj).h = null;
                return;
            case 8:
                yw5 yw5Var = (yw5) obj;
                AnimatorSet animatorSet2 = yw5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    yw5Var.N1 = null;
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
        fj1 fj1Var;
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
                fq4 fq4Var = (fq4) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                fq4Var.n = f7;
                fq4Var.invalidate();
                return;
            case 3:
                if (!z3) {
                    ((tw4) obj).J.setVisibility(8);
                    return;
                }
                return;
            case 4:
                fd5 fd5Var = (fd5) obj;
                fd5Var.F4 = null;
                ura subtitleTextView = fd5Var.D1.getSubtitleTextView();
                if (!z3) {
                    f8 = pl.M(20.0f);
                }
                subtitleTextView.setTranslationY(f8);
                return;
            case 5:
                ne5 ne5Var = (ne5) obj;
                le5 le5Var = ne5Var.a;
                if (!ne5Var.H) {
                    if (z3) {
                        f8 = 1.0f;
                    }
                    ne5Var.d0 = f8;
                    ne5Var.W.setPinnedProgress(f8);
                    le5Var.setScaleX(1.0f - (ne5Var.d0 * 0.6f));
                    le5Var.setScaleY(1.0f - (ne5Var.d0 * 0.6f));
                    if (ne5Var.Y) {
                        ne5Var.j();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                tg5 tg5Var = (tg5) obj;
                if (tg5Var.h != null && (fj1Var = tg5Var.f) != null) {
                    if (z3) {
                        fj1Var.setVisibility(4);
                    } else {
                        tg5Var.n.setVisibility(4);
                    }
                    tg5Var.h = null;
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
                yw5 yw5Var = (yw5) obj;
                AnimatorSet animatorSet2 = yw5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z3) {
                        yw5Var.O1.setVisibility(4);
                    }
                    yw5Var.N1 = null;
                    return;
                }
                return;
            case 9:
                ix5 ix5Var = (ix5) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                ix5Var.X1 = f7;
                ix5Var.b.invalidate();
                if (!z3) {
                    ix5Var.L1.setVisibility(8);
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
                ba8 ba8Var = (ba8) obj;
                su suVar = ba8Var.c;
                if (z3) {
                    f7 = 0.0f;
                }
                suVar.setAlpha(f7);
                View view2 = ba8Var.a;
                if (!z3) {
                    f8 = 0.5f;
                }
                view2.setAlpha(f8);
                ba8Var.invalidate();
                return;
            case 12:
                tl6 tl6Var = (tl6) obj;
                if (!z3) {
                    tl6Var.W.setVisibility(4);
                }
                AnimatorSet animatorSet3 = tl6Var.M;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    tl6Var.M = null;
                    return;
                }
                return;
            case 13:
                w97 w97Var = (w97) obj;
                if (w97Var.getParent() != null) {
                    ((ViewGroup) w97Var.getParent()).removeView(w97Var);
                }
                mt1 mt1Var = (mt1) w97Var;
                y87 y87Var = mt1Var.I.x5;
                if (y87Var != null) {
                    y87Var.x = null;
                }
                if (z3) {
                    pl.f3(new lt1(mt1Var, (byte) 1), 15L);
                    return;
                }
                return;
            case 14:
                q97 q97Var = (q97) obj;
                q97Var.Q = null;
                q97Var.g(z3, false);
                return;
            case 15:
                dh7 dh7Var = (dh7) obj;
                if (z3) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                dh7Var.e = f;
                dh7Var.invalidate();
                for (int i4 = 0; i4 < 2; i4++) {
                    dh7Var.c[i4].setTranslationX(pl.W1(dh7Var.e, 0, -pl.M(62.0f)));
                    TextView textView = dh7Var.c[i4];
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
                    TextView textView2 = dh7Var.c[i4];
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
                    textView2.setAlpha(pl.T1(f2, f3, dh7Var.e));
                    dh7Var.d[i4].setTranslationX(pl.W1(dh7Var.e, 0, -pl.M(62.0f)));
                    TextView textView3 = dh7Var.d[i4];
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
                    TextView textView4 = dh7Var.d[i4];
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
                    textView4.setAlpha(pl.T1(f4, f5, dh7Var.e));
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
                b6Var.setScaleX(pl.T1(0.8f, 1.0f, f6));
                b6Var.setScaleY(pl.T1(0.8f, 1.0f, f6));
                b6Var.setAlpha(pl.T1(0.0f, 1.0f, f6));
                textView5.setScaleX(pl.T1(1.0f, 0.9f, f6));
                textView5.setScaleY(pl.T1(1.0f, 0.9f, f6));
                textView5.setAlpha(pl.T1(1.0f, 0.0f, f6));
                e48Var.s.setAlpha(pl.T1(0.0f, 1.0f, f6));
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
                ((ao2) uj8Var).E.n1.e();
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
                RectF rectF = ProfileActivity.a7;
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
                    ((tl6) obj).W.setVisibility(0);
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
                ei2 ei2Var = r29Var.f;
                if (z) {
                    ei2Var.setAlpha(0.0f);
                    ei2Var.setVisibility(0);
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
