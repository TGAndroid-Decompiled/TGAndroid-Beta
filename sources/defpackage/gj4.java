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
public final class gj4 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public gj4(View view) {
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
                bl4 bl4Var = (bl4) obj;
                AnimatorSet animatorSet = bl4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    bl4Var.l1 = null;
                    return;
                }
                return;
            case 6:
                ((hj5) obj).h = null;
                return;
            case 8:
                mz5 mz5Var = (mz5) obj;
                AnimatorSet animatorSet2 = mz5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    mz5Var.N1 = null;
                    return;
                }
                return;
            case 20:
                ug8 ug8Var = (ug8) obj;
                AnimatorSet animatorSet3 = ug8Var.N;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    ug8Var.N = null;
                    return;
                }
                return;
            case 21:
                ai8 ai8Var = (ai8) obj;
                if (animator.equals(ai8Var.l0)) {
                    ai8Var.l0 = null;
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
                hj4 hj4Var = (hj4) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                hj4Var.s = f7;
                hj4Var.invalidate();
                return;
            case 1:
                bl4 bl4Var = (bl4) obj;
                AnimatorSet animatorSet = bl4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z3) {
                        bl4Var.m1.setVisibility(4);
                    }
                    bl4Var.l1 = null;
                    return;
                }
                return;
            case 2:
                jr4 jr4Var = (jr4) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                jr4Var.n = f7;
                jr4Var.invalidate();
                return;
            case 3:
                if (!z3) {
                    ((by4) obj).J.setVisibility(8);
                    return;
                }
                return;
            case 4:
                vf5 vf5Var = (vf5) obj;
                vf5Var.F4 = null;
                wva subtitleTextView = vf5Var.D1.getSubtitleTextView();
                if (!z3) {
                    f8 = bm.M(20.0f);
                }
                subtitleTextView.setTranslationY(f8);
                return;
            case 5:
                dh5 dh5Var = (dh5) obj;
                bh5 bh5Var = dh5Var.a;
                if (!dh5Var.H) {
                    if (z3) {
                        f8 = 1.0f;
                    }
                    dh5Var.d0 = f8;
                    dh5Var.W.setPinnedProgress(f8);
                    bh5Var.setScaleX(1.0f - (dh5Var.d0 * 0.6f));
                    bh5Var.setScaleY(1.0f - (dh5Var.d0 * 0.6f));
                    if (dh5Var.Y) {
                        dh5Var.j();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                hj5 hj5Var = (hj5) obj;
                if (hj5Var.h != null && (oj1Var = hj5Var.f) != null) {
                    if (z3) {
                        oj1Var.setVisibility(4);
                    } else {
                        hj5Var.n.setVisibility(4);
                    }
                    hj5Var.h = null;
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
                mz5 mz5Var = (mz5) obj;
                AnimatorSet animatorSet2 = mz5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z3) {
                        mz5Var.O1.setVisibility(4);
                    }
                    mz5Var.N1 = null;
                    return;
                }
                return;
            case 9:
                xz5 xz5Var = (xz5) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                xz5Var.X1 = f7;
                xz5Var.b.invalidate();
                if (!z3) {
                    xz5Var.L1.setVisibility(8);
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
                td8 td8Var = (td8) obj;
                cv cvVar = td8Var.c;
                if (z3) {
                    f7 = 0.0f;
                }
                cvVar.setAlpha(f7);
                View view2 = td8Var.a;
                if (!z3) {
                    f8 = 0.5f;
                }
                view2.setAlpha(f8);
                td8Var.invalidate();
                return;
            case 12:
                lo6 lo6Var = (lo6) obj;
                if (!z3) {
                    lo6Var.W.setVisibility(4);
                }
                AnimatorSet animatorSet3 = lo6Var.M;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    lo6Var.M = null;
                    return;
                }
                return;
            case 13:
                dc7 dc7Var = (dc7) obj;
                if (dc7Var.getParent() != null) {
                    ((ViewGroup) dc7Var.getParent()).removeView(dc7Var);
                }
                rt1 rt1Var = (rt1) dc7Var;
                fb7 fb7Var = rt1Var.I.x5;
                if (fb7Var != null) {
                    fb7Var.x = null;
                }
                if (z3) {
                    bm.g3(new qt1(rt1Var, (byte) 1), 15L);
                    return;
                }
                return;
            case 14:
                xb7 xb7Var = (xb7) obj;
                xb7Var.Q = null;
                xb7Var.g(z3, false);
                return;
            case 15:
                pj7 pj7Var = (pj7) obj;
                if (z3) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                pj7Var.e = f;
                pj7Var.invalidate();
                for (int i4 = 0; i4 < 2; i4++) {
                    pj7Var.c[i4].setTranslationX(bm.X1(pj7Var.e, 0, -bm.M(62.0f)));
                    TextView textView = pj7Var.c[i4];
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
                    TextView textView2 = pj7Var.c[i4];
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
                    textView2.setAlpha(bm.U1(f2, f3, pj7Var.e));
                    pj7Var.d[i4].setTranslationX(bm.X1(pj7Var.e, 0, -bm.M(62.0f)));
                    TextView textView3 = pj7Var.d[i4];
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
                    TextView textView4 = pj7Var.d[i4];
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
                    textView4.setAlpha(bm.U1(f4, f5, pj7Var.e));
                }
                return;
            case 16:
                if (!z3) {
                    ((zp7) obj).b.setVisibility(8);
                    return;
                }
                return;
            case 17:
                s58 s58Var = (s58) obj;
                if (!z3) {
                    s58Var.A1.setVisibility(8);
                    s58Var.A1.k();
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
                u78 u78Var = (u78) obj;
                TextView textView5 = u78Var.x;
                b6 b6Var = u78Var.e;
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
                u78Var.s.setAlpha(bm.U1(0.0f, 1.0f, f6));
                return;
            case 20:
                ug8 ug8Var = (ug8) obj;
                AnimatorSet animatorSet4 = ug8Var.N;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    ug8Var.N = null;
                    if (!z3) {
                        ug8Var.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                ai8 ai8Var = (ai8) obj;
                if (animator.equals(ai8Var.l0)) {
                    if (!z3) {
                        ai8Var.a0.setVisibility(4);
                        ai8Var.b0.setVisibility(4);
                    }
                    ai8Var.l0 = null;
                    return;
                }
                return;
            case 22:
                jn8 jn8Var = (jn8) obj;
                ((uo2) jn8Var).E.n1.e();
                if (z3) {
                    jn8Var.x.accept(Integer.valueOf(jn8Var.s));
                }
                if (jn8Var.getParent() != null) {
                    ((ViewGroup) jn8Var.getParent()).removeView(jn8Var);
                    return;
                }
                return;
            case 23:
                er8 er8Var = (er8) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                er8Var.F = f7;
                return;
            case 24:
                jt8 jt8Var = (jt8) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                jt8Var.P = f7;
                jt8Var.f.invalidate();
                ht8 ht8Var = jt8Var.h;
                if (ht8Var != null) {
                    ht8Var.invalidate();
                    return;
                }
                return;
            case 25:
                c19 c19Var = (c19) obj;
                ProfileActivity profileActivity = c19Var.n;
                if (c19Var.h) {
                    jva jvaVar = profileActivity.U0;
                    if (jvaVar != null) {
                        jvaVar.setClickable(false);
                    }
                } else {
                    c19Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.s7;
                profileActivity.t4(false);
                return;
            case 26:
                n69 n69Var = (n69) obj;
                if (z3) {
                    n69Var.c.setVisibility(8);
                    return;
                } else {
                    n69Var.f.setVisibility(8);
                    return;
                }
            case 27:
                if (!z3) {
                    ((im9) obj).w.setVisibility(8);
                    return;
                }
                return;
            case 28:
                m5a m5aVar = (m5a) obj;
                if (animator == m5aVar.H) {
                    if (!z3) {
                        f7 = 0.0f;
                    }
                    m5aVar.G = f7;
                    m5aVar.setShown(f7);
                    if (!z3) {
                        m5aVar.setVisibility(8);
                    }
                    m5aVar.b(true);
                    return;
                }
                return;
            default:
                h7a h7aVar = (h7a) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                h7aVar.w = f7;
                if (h7aVar.T) {
                    h7aVar.O.invalidate();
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
                    ((lo6) obj).W.setVisibility(0);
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
                c19 c19Var = (c19) obj;
                ProfileActivity profileActivity = c19Var.n;
                jva jvaVar = profileActivity.U0;
                if (jvaVar != null && !z) {
                    jvaVar.setClickable(true);
                }
                profileActivity.i4(true);
                c19Var.setVisibility(0);
                profileActivity.t4(false);
                return;
            case 26:
                n69 n69Var = (n69) obj;
                ImageView imageView = n69Var.c;
                yi2 yi2Var = n69Var.f;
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

    public gj4(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public gj4(View view, boolean z) {
        this.a = (byte) 7;
        this.c = view;
        this.b = z;
    }
}
