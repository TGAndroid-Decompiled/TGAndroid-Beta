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
public final class fh4 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public fh4(View view) {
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
                cj4 cj4Var = (cj4) obj;
                AnimatorSet animatorSet = cj4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    cj4Var.l1 = null;
                    return;
                }
                return;
            case 6:
                ((yf5) obj).h = null;
                return;
            case 8:
                dw5 dw5Var = (dw5) obj;
                AnimatorSet animatorSet2 = dw5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    dw5Var.N1 = null;
                    return;
                }
                return;
            case 20:
                mc8 mc8Var = (mc8) obj;
                AnimatorSet animatorSet3 = mc8Var.L;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    mc8Var.L = null;
                    return;
                }
                return;
            case 21:
                td8 td8Var = (td8) obj;
                if (animator.equals(td8Var.l0)) {
                    td8Var.l0 = null;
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
        ri1 ri1Var;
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
                gh4 gh4Var = (gh4) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                gh4Var.s = f7;
                gh4Var.invalidate();
                return;
            case 1:
                cj4 cj4Var = (cj4) obj;
                AnimatorSet animatorSet = cj4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z3) {
                        cj4Var.m1.setVisibility(4);
                    }
                    cj4Var.l1 = null;
                    return;
                }
                return;
            case 2:
                lp4 lp4Var = (lp4) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                lp4Var.n = f7;
                lp4Var.invalidate();
                return;
            case 3:
                if (!z3) {
                    ((zv4) obj).J.setVisibility(8);
                    return;
                }
                return;
            case 4:
                jc5 jc5Var = (jc5) obj;
                jc5Var.F4 = null;
                dra subtitleTextView = jc5Var.D1.getSubtitleTextView();
                if (!z3) {
                    f8 = gl.M(20.0f);
                }
                subtitleTextView.setTranslationY(f8);
                return;
            case 5:
                sd5 sd5Var = (sd5) obj;
                qd5 qd5Var = sd5Var.a;
                if (!sd5Var.H) {
                    if (z3) {
                        f8 = 1.0f;
                    }
                    sd5Var.d0 = f8;
                    sd5Var.W.setPinnedProgress(f8);
                    qd5Var.setScaleX(1.0f - (sd5Var.d0 * 0.6f));
                    qd5Var.setScaleY(1.0f - (sd5Var.d0 * 0.6f));
                    if (sd5Var.Y) {
                        sd5Var.j();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                yf5 yf5Var = (yf5) obj;
                if (yf5Var.h != null && (ri1Var = yf5Var.f) != null) {
                    if (z3) {
                        ri1Var.setVisibility(4);
                    } else {
                        yf5Var.n.setVisibility(4);
                    }
                    yf5Var.h = null;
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
                dw5 dw5Var = (dw5) obj;
                AnimatorSet animatorSet2 = dw5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z3) {
                        dw5Var.O1.setVisibility(4);
                    }
                    dw5Var.N1 = null;
                    return;
                }
                return;
            case 9:
                nw5 nw5Var = (nw5) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                nw5Var.X1 = f7;
                nw5Var.b.invalidate();
                if (!z3) {
                    nw5Var.L1.setVisibility(8);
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
                k98 k98Var = (k98) obj;
                eu euVar = k98Var.c;
                if (z3) {
                    f7 = 0.0f;
                }
                euVar.setAlpha(f7);
                View view2 = k98Var.a;
                if (!z3) {
                    f8 = 0.5f;
                }
                view2.setAlpha(f8);
                k98Var.invalidate();
                return;
            case 12:
                yk6 yk6Var = (yk6) obj;
                if (!z3) {
                    yk6Var.W.setVisibility(4);
                }
                AnimatorSet animatorSet3 = yk6Var.M;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    yk6Var.M = null;
                    return;
                }
                return;
            case 13:
                c97 c97Var = (c97) obj;
                if (c97Var.getParent() != null) {
                    ((ViewGroup) c97Var.getParent()).removeView(c97Var);
                }
                ys1 ys1Var = (ys1) c97Var;
                e87 e87Var = ys1Var.I.x5;
                if (e87Var != null) {
                    e87Var.x = null;
                }
                if (z3) {
                    gl.e3(new xs1(ys1Var, (byte) 1), 15L);
                    return;
                }
                return;
            case 14:
                w87 w87Var = (w87) obj;
                w87Var.Q = null;
                w87Var.g(z3, false);
                return;
            case 15:
                jg7 jg7Var = (jg7) obj;
                if (z3) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                jg7Var.e = f;
                jg7Var.invalidate();
                for (int i4 = 0; i4 < 2; i4++) {
                    jg7Var.c[i4].setTranslationX(gl.V1(jg7Var.e, 0, -gl.M(62.0f)));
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
                    textView2.setAlpha(gl.S1(f2, f3, jg7Var.e));
                    jg7Var.d[i4].setTranslationX(gl.V1(jg7Var.e, 0, -gl.M(62.0f)));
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
                    textView4.setAlpha(gl.S1(f4, f5, jg7Var.e));
                }
                return;
            case 16:
                if (!z3) {
                    ((ym7) obj).b.setVisibility(8);
                    return;
                }
                return;
            case 17:
                l18 l18Var = (l18) obj;
                if (!z3) {
                    l18Var.P1.setVisibility(8);
                    l18Var.P1.k();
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
                o38 o38Var = (o38) obj;
                TextView textView5 = o38Var.x;
                b6 b6Var = o38Var.e;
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
                o38Var.s.setAlpha(gl.S1(0.0f, 1.0f, f6));
                return;
            case 20:
                mc8 mc8Var = (mc8) obj;
                AnimatorSet animatorSet4 = mc8Var.L;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    mc8Var.L = null;
                    if (!z3) {
                        mc8Var.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                td8 td8Var = (td8) obj;
                if (animator.equals(td8Var.l0)) {
                    if (!z3) {
                        td8Var.a0.setVisibility(4);
                        td8Var.b0.setVisibility(4);
                    }
                    td8Var.l0 = null;
                    return;
                }
                return;
            case 22:
                cj8 cj8Var = (cj8) obj;
                ((ln2) cj8Var).E.n1.e();
                if (z3) {
                    cj8Var.x.accept(Integer.valueOf(cj8Var.s));
                }
                if (cj8Var.getParent() != null) {
                    ((ViewGroup) cj8Var.getParent()).removeView(cj8Var);
                    return;
                }
                return;
            case 23:
                zm8 zm8Var = (zm8) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                zm8Var.F = f7;
                return;
            case 24:
                ep8 ep8Var = (ep8) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                ep8Var.P = f7;
                ep8Var.f.invalidate();
                cp8 cp8Var = ep8Var.h;
                if (cp8Var != null) {
                    cp8Var.invalidate();
                    return;
                }
                return;
            case 25:
                qw8 qw8Var = (qw8) obj;
                ProfileActivity profileActivity = qw8Var.n;
                if (qw8Var.h) {
                    rqa rqaVar = profileActivity.U0;
                    if (rqaVar != null) {
                        rqaVar.setClickable(false);
                    }
                } else {
                    qw8Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.Z6;
                profileActivity.h4(false);
                return;
            case 26:
                z19 z19Var = (z19) obj;
                if (z3) {
                    z19Var.c.setVisibility(8);
                    return;
                } else {
                    z19Var.f.setVisibility(8);
                    return;
                }
            case 27:
                if (!z3) {
                    ((ii9) obj).x.setVisibility(8);
                    return;
                }
                return;
            case 28:
                j1a j1aVar = (j1a) obj;
                if (animator == j1aVar.H) {
                    if (!z3) {
                        f7 = 0.0f;
                    }
                    j1aVar.G = f7;
                    j1aVar.setShown(f7);
                    if (!z3) {
                        j1aVar.setVisibility(8);
                    }
                    j1aVar.b(true);
                    return;
                }
                return;
            default:
                e3a e3aVar = (e3a) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                e3aVar.w = f7;
                if (e3aVar.T) {
                    e3aVar.O.invalidate();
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
                    ((yk6) obj).W.setVisibility(0);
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
                qw8 qw8Var = (qw8) obj;
                ProfileActivity profileActivity = qw8Var.n;
                rqa rqaVar = profileActivity.U0;
                if (rqaVar != null && !z) {
                    rqaVar.setClickable(true);
                }
                profileActivity.W3(true);
                qw8Var.setVisibility(0);
                profileActivity.h4(false);
                return;
            case 26:
                z19 z19Var = (z19) obj;
                ImageView imageView = z19Var.c;
                qh2 qh2Var = z19Var.f;
                if (z) {
                    qh2Var.setAlpha(0.0f);
                    qh2Var.setVisibility(0);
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

    public fh4(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public fh4(View view, boolean z) {
        this.a = (byte) 7;
        this.c = view;
        this.b = z;
    }
}
