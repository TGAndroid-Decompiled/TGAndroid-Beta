package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class a5a extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public a5a(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 1:
                ((mfa) obj).n = null;
                return;
            case 2:
                ((yma) obj).R1 = null;
                return;
            case 12:
                nbc nbcVar = (nbc) obj;
                AnimatorSet animatorSet = nbcVar.J;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    nbcVar.J = null;
                    return;
                }
                return;
            case 13:
                hec hecVar = (hec) obj;
                AnimatorSet animatorSet2 = hecVar.n1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    hecVar.n1 = null;
                    return;
                }
                return;
            case 14:
                vfc vfcVar = (vfc) obj;
                AnimatorSet animatorSet3 = vfcVar.s1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    vfcVar.s1 = null;
                    return;
                }
                return;
            case 16:
                qzc qzcVar = (qzc) obj;
                AnimatorSet animatorSet4 = qzcVar.f;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    qzcVar.f = null;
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
        xd5 xd5Var;
        int i;
        Drawable[] drawableArr;
        Drawable drawable;
        byte b = this.a;
        float f = 1.0f;
        float f2 = 0.0f;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                b5a b5aVar = (b5a) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = b5aVar.w;
                if (z) {
                    f2 = 1.0f;
                }
                b5aVar.M = f2;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(v43.g.getInterpolation(b5aVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i2 = 0; i2 < itemsCount; i2++) {
                    float s = hl.s(b5aVar.M, i2, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2).setTranslationY((1.0f - s) * hl.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2).setAlpha(s);
                }
                b5aVar.O = null;
                return;
            case 1:
                mfa mfaVar = (mfa) obj;
                if (mfaVar.n != null && (xd5Var = mfaVar.r) != null) {
                    if (!z) {
                        xd5Var.setVisibility(4);
                    }
                    mfaVar.n = null;
                    return;
                }
                return;
            case 2:
                yma ymaVar = (yma) obj;
                if (ymaVar.R1 != null) {
                    ymaVar.R1 = null;
                    if (!z) {
                        ymaVar.E0.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                cna cnaVar = (cna) obj;
                ValueAnimator valueAnimator = cnaVar.B0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    if (!z) {
                        f = 0.0f;
                    }
                    cnaVar.C0 = f;
                    cnaVar.B0 = null;
                    return;
                }
                return;
            case 4:
                ndb ndbVar = (ndb) obj;
                if (z) {
                    ndbVar.setVisibility(8);
                }
                ndbVar.c = null;
                return;
            case 5:
                qfb qfbVar = (qfb) obj;
                if (!z) {
                    qfbVar.W0.setVisibility(8);
                }
                qfbVar.g2 = null;
                return;
            case 6:
                jgb jgbVar = (jgb) obj;
                jgbVar.J0.e();
                if (z) {
                    f2 = jgbVar.x.c;
                }
                jgbVar.f0 = f2;
                t98 currentPeerView = jgbVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                jgbVar.w.invalidate();
                jgbVar.v1 = null;
                return;
            case 7:
                super.onAnimationEnd(animator);
                xub xubVar = (xub) obj;
                if (!z) {
                    f = 0.0f;
                }
                xubVar.N = f;
                xubVar.invalidate();
                return;
            case 8:
                ixb ixbVar = (ixb) obj;
                if (!z) {
                    f = 0.0f;
                }
                ixbVar.E = f;
                return;
            case 9:
                j5c j5cVar = (j5c) obj;
                long j = j5cVar.f;
                if (j5cVar.e0 == animator) {
                    if (!z) {
                        f = 0.0f;
                    }
                    j5cVar.V = f;
                    j5cVar.m();
                    j5cVar.W = false;
                    ImageView imageView = j5cVar.I;
                    int i3 = 2131231893;
                    if (j5cVar.T) {
                        i = 2131231893;
                    } else {
                        i = 2131231890;
                    }
                    imageView.setImageResource(i);
                    ImageView imageView2 = j5cVar.H;
                    if (!j5cVar.T) {
                        i3 = 2131231891;
                    }
                    imageView2.setImageResource(i3);
                    j5cVar.e0 = null;
                    ef7.s1(j5cVar.e).Y3.edit().putBoolean(uv6.n(j, "topicssidetabs"), j5cVar.U).putBoolean(uv6.n(j, "topicssidetabsb"), j5cVar.T).apply();
                    Boolean bool = j5cVar.d0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = j5cVar.d0.booleanValue();
                        j5cVar.d0 = null;
                        j5cVar.a(booleanValue);
                    }
                    hl.d3(new y1c(this, (byte) 3));
                    return;
                }
                return;
            case 10:
                e5c e5cVar = (e5c) obj;
                if (!z) {
                    f = 0.0f;
                }
                e5cVar.G = f;
                e5cVar.h();
                return;
            case 11:
                i5c i5cVar = (i5c) obj;
                if (!z) {
                    f = 0.0f;
                }
                i5cVar.V = f;
                i5cVar.h();
                i5cVar.g();
                return;
            case 12:
                nbc nbcVar = (nbc) obj;
                AnimatorSet animatorSet = nbcVar.J;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (z) {
                        nbcVar.e.setVisibility(4);
                        return;
                    } else {
                        nbcVar.b.setVisibility(4);
                        return;
                    }
                }
                return;
            case 13:
                hec hecVar = (hec) obj;
                AnimatorSet animatorSet2 = hecVar.n1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        hecVar.o1.setVisibility(4);
                    }
                    hecVar.n1 = null;
                    return;
                }
                return;
            case 14:
                vfc vfcVar = (vfc) obj;
                AnimatorSet animatorSet3 = vfcVar.s1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!z) {
                        vfcVar.r1.setVisibility(4);
                    }
                    vfcVar.s1 = null;
                    return;
                }
                return;
            case 15:
                nqc nqcVar = (nqc) obj;
                nqcVar.w = null;
                if (z) {
                    TextView[] textViewArr = nqcVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!nqcVar.H && (drawable = (drawableArr = nqcVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                nqcVar.H = false;
                if (!nqcVar.P) {
                    nqcVar.n = nqcVar.r;
                }
                nqcVar.s = 0.0f;
                nqcVar.invalidate();
                return;
            case 16:
                qzc qzcVar = (qzc) obj;
                AnimatorSet animatorSet4 = qzcVar.f;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    qzcVar.f = null;
                    if (!z) {
                        qzcVar.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                r1d r1dVar = (r1d) obj;
                xs0 xs0Var = r1dVar.W;
                if (!r1dVar.U) {
                    xs0Var.setVisibility(8);
                    xs0Var.setText("");
                }
                if (!z) {
                    f = 0.0f;
                }
                r1dVar.V = f;
                xs0Var.setAlpha(f);
                r1dVar.invalidate();
                if (r1dVar.U) {
                    xs0Var.requestFocus();
                    hl.F3(xs0Var);
                    return;
                }
                xs0Var.clearFocus();
                hl.u1(xs0Var);
                return;
            default:
                wt wtVar = (wt) obj;
                xs0 xs0Var2 = wtVar.c0;
                if (!wtVar.a0) {
                    xs0Var2.setVisibility(8);
                }
                if (!z) {
                    f = 0.0f;
                }
                wtVar.b0 = f;
                xs0Var2.setAlpha(f);
                wtVar.j(wtVar.b0);
                wtVar.S.setTranslationX(hl.M(56.0f) * wtVar.b0);
                wtVar.P.setTranslationX(hl.M(112.0f) * wtVar.b0);
                wtVar.invalidate();
                return;
        }
    }
}
