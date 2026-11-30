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
public final class dg4 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public dg4(View view) {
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
                xh4 xh4Var = (xh4) obj;
                AnimatorSet animatorSet = xh4Var.p1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    xh4Var.p1 = null;
                    return;
                }
                return;
            case 6:
                ((vd5) obj).h = null;
                return;
            case 8:
                bu5 bu5Var = (bu5) obj;
                AnimatorSet animatorSet2 = bu5Var.R1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    bu5Var.R1 = null;
                    return;
                }
                return;
            case 20:
                ba8 ba8Var = (ba8) obj;
                AnimatorSet animatorSet3 = ba8Var.L;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    ba8Var.L = null;
                    return;
                }
                return;
            case 21:
                jb8 jb8Var = (jb8) obj;
                if (animator.equals(jb8Var.l0)) {
                    jb8Var.l0 = null;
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
        fi1 fi1Var;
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
                eg4 eg4Var = (eg4) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                eg4Var.s = f7;
                eg4Var.invalidate();
                return;
            case 1:
                xh4 xh4Var = (xh4) obj;
                AnimatorSet animatorSet = xh4Var.p1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z3) {
                        xh4Var.q1.setVisibility(4);
                    }
                    xh4Var.p1 = null;
                    return;
                }
                return;
            case 2:
                jo4 jo4Var = (jo4) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                jo4Var.n = f7;
                jo4Var.invalidate();
                return;
            case 3:
                if (!z3) {
                    ((tu4) obj).J.setVisibility(8);
                    return;
                }
                return;
            case 4:
                ha5 ha5Var = (ha5) obj;
                ha5Var.J4 = null;
                qoa subtitleTextView = ha5Var.H1.getSubtitleTextView();
                if (!z3) {
                    f8 = gl.M(20.0f);
                }
                subtitleTextView.setTranslationY(f8);
                return;
            case 5:
                pb5 pb5Var = (pb5) obj;
                nb5 nb5Var = pb5Var.a;
                if (!pb5Var.H) {
                    if (z3) {
                        f8 = 1.0f;
                    }
                    pb5Var.d0 = f8;
                    pb5Var.W.setPinnedProgress(f8);
                    nb5Var.setScaleX(1.0f - (pb5Var.d0 * 0.6f));
                    nb5Var.setScaleY(1.0f - (pb5Var.d0 * 0.6f));
                    if (pb5Var.Y) {
                        pb5Var.j();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                vd5 vd5Var = (vd5) obj;
                if (vd5Var.h != null && (fi1Var = vd5Var.f) != null) {
                    if (z3) {
                        fi1Var.setVisibility(4);
                    } else {
                        vd5Var.n.setVisibility(4);
                    }
                    vd5Var.h = null;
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
                bu5 bu5Var = (bu5) obj;
                AnimatorSet animatorSet2 = bu5Var.R1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z3) {
                        bu5Var.S1.setVisibility(4);
                    }
                    bu5Var.R1 = null;
                    return;
                }
                return;
            case 9:
                lu5 lu5Var = (lu5) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                lu5Var.b2 = f7;
                lu5Var.b.invalidate();
                if (!z3) {
                    lu5Var.P1.setVisibility(8);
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
                    gl.r(runnable);
                    limitPreviewView.l0.run();
                    return;
                }
                return;
            case 11:
                a78 a78Var = (a78) obj;
                fu fuVar = a78Var.c;
                if (z3) {
                    f7 = 0.0f;
                }
                fuVar.setAlpha(f7);
                View view2 = a78Var.a;
                if (!z3) {
                    f8 = 0.5f;
                }
                view2.setAlpha(f8);
                a78Var.invalidate();
                return;
            case 12:
                vi6 vi6Var = (vi6) obj;
                if (!z3) {
                    vi6Var.W.setVisibility(4);
                }
                AnimatorSet animatorSet3 = vi6Var.M;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    vi6Var.M = null;
                    return;
                }
                return;
            case 13:
                z67 z67Var = (z67) obj;
                if (z67Var.getParent() != null) {
                    ((ViewGroup) z67Var.getParent()).removeView(z67Var);
                }
                ms1 ms1Var = (ms1) z67Var;
                c67 c67Var = ms1Var.I.x5;
                if (c67Var != null) {
                    c67Var.x = null;
                }
                if (z3) {
                    gl.e3(new ls1(ms1Var, (byte) 1), 15L);
                    return;
                }
                return;
            case 14:
                t67 t67Var = (t67) obj;
                t67Var.Q = null;
                t67Var.g(z3, false);
                return;
            case 15:
                fe7 fe7Var = (fe7) obj;
                if (z3) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                fe7Var.e = f;
                fe7Var.invalidate();
                for (int i4 = 0; i4 < 2; i4++) {
                    fe7Var.c[i4].setTranslationX(gl.V1(fe7Var.e, 0, -gl.M(62.0f)));
                    TextView textView = fe7Var.c[i4];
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
                    TextView textView2 = fe7Var.c[i4];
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
                    textView2.setAlpha(gl.S1(f2, f3, fe7Var.e));
                    fe7Var.d[i4].setTranslationX(gl.V1(fe7Var.e, 0, -gl.M(62.0f)));
                    TextView textView3 = fe7Var.d[i4];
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
                    TextView textView4 = fe7Var.d[i4];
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
                    textView4.setAlpha(gl.S1(f4, f5, fe7Var.e));
                }
                return;
            case 16:
                if (!z3) {
                    ((wk7) obj).b.setVisibility(8);
                    return;
                }
                return;
            case 17:
                az7 az7Var = (az7) obj;
                if (!z3) {
                    az7Var.J1.setVisibility(8);
                    az7Var.J1.k();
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
                e18 e18Var = (e18) obj;
                TextView textView5 = e18Var.x;
                b6 b6Var = e18Var.e;
                if (z3) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                b6Var.setScaleX(gl.S1(0.8f, 1.0f, f6));
                b6Var.setScaleY(gl.S1(0.8f, 1.0f, f6));
                b6Var.setAlpha(gl.S1(0.0f, 1.0f, f6));
                textView5.setScaleX(gl.S1(1.0f, 0.9f, f6));
                textView5.setScaleY(gl.S1(1.0f, 0.9f, f6));
                textView5.setAlpha(gl.S1(1.0f, 0.0f, f6));
                e18Var.s.setAlpha(gl.S1(0.0f, 1.0f, f6));
                return;
            case 20:
                ba8 ba8Var = (ba8) obj;
                AnimatorSet animatorSet4 = ba8Var.L;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    ba8Var.L = null;
                    if (!z3) {
                        ba8Var.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                jb8 jb8Var = (jb8) obj;
                if (animator.equals(jb8Var.l0)) {
                    if (!z3) {
                        jb8Var.a0.setVisibility(4);
                        jb8Var.b0.setVisibility(4);
                    }
                    jb8Var.l0 = null;
                    return;
                }
                return;
            case 22:
                qg8 qg8Var = (qg8) obj;
                ((rm2) qg8Var).E.r1.e();
                if (z3) {
                    qg8Var.x.accept(Integer.valueOf(qg8Var.s));
                }
                if (qg8Var.getParent() != null) {
                    ((ViewGroup) qg8Var.getParent()).removeView(qg8Var);
                    return;
                }
                return;
            case 23:
                lk8 lk8Var = (lk8) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                lk8Var.F = f7;
                return;
            case 24:
                rm8 rm8Var = (rm8) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                rm8Var.P = f7;
                rm8Var.f.invalidate();
                pm8 pm8Var = rm8Var.h;
                if (pm8Var != null) {
                    pm8Var.invalidate();
                    return;
                }
                return;
            case 25:
                eu8 eu8Var = (eu8) obj;
                ProfileActivity profileActivity = eu8Var.n;
                if (eu8Var.h) {
                    doa doaVar = profileActivity.U0;
                    if (doaVar != null) {
                        doaVar.setClickable(false);
                    }
                } else {
                    eu8Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.Z6;
                profileActivity.h4(false);
                return;
            case 26:
                nz8 nz8Var = (nz8) obj;
                if (z3) {
                    nz8Var.c.setVisibility(8);
                    return;
                } else {
                    nz8Var.f.setVisibility(8);
                    return;
                }
            case 27:
                if (!z3) {
                    ((xf9) obj).x.setVisibility(8);
                    return;
                }
                return;
            case 28:
                zy9 zy9Var = (zy9) obj;
                if (animator == zy9Var.H) {
                    if (!z3) {
                        f7 = 0.0f;
                    }
                    zy9Var.G = f7;
                    zy9Var.setShown(f7);
                    if (!z3) {
                        zy9Var.setVisibility(8);
                    }
                    zy9Var.b(true);
                    return;
                }
                return;
            default:
                v0a v0aVar = (v0a) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                v0aVar.w = f7;
                if (v0aVar.T) {
                    v0aVar.O.invalidate();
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
                    ((vi6) obj).W.setVisibility(0);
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
                eu8 eu8Var = (eu8) obj;
                ProfileActivity profileActivity = eu8Var.n;
                doa doaVar = profileActivity.U0;
                if (doaVar != null && !z) {
                    doaVar.setClickable(true);
                }
                profileActivity.W3(true);
                eu8Var.setVisibility(0);
                profileActivity.h4(false);
                return;
            case 26:
                nz8 nz8Var = (nz8) obj;
                ImageView imageView = nz8Var.c;
                xg2 xg2Var = nz8Var.f;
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

    public dg4(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public dg4(View view, boolean z) {
        this.a = (byte) 7;
        this.c = view;
        this.b = z;
    }
}
