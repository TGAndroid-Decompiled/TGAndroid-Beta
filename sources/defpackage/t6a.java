package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class t6a extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public t6a(byte b, Object obj, boolean z) {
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
                ((gha) obj).n = null;
                return;
            case 2:
                ((uoa) obj).R1 = null;
                return;
            case 12:
                pdc pdcVar = (pdc) obj;
                AnimatorSet animatorSet = pdcVar.J;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    pdcVar.J = null;
                    return;
                }
                return;
            case 13:
                jgc jgcVar = (jgc) obj;
                AnimatorSet animatorSet2 = jgcVar.j1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    jgcVar.j1 = null;
                    return;
                }
                return;
            case 14:
                yhc yhcVar = (yhc) obj;
                AnimatorSet animatorSet3 = yhcVar.o1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    yhcVar.o1 = null;
                    return;
                }
                return;
            case 16:
                p1d p1dVar = (p1d) obj;
                AnimatorSet animatorSet4 = p1dVar.f;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    p1dVar.f = null;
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
        qf5 qf5Var;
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
                u6a u6aVar = (u6a) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = u6aVar.w;
                if (z) {
                    f2 = 1.0f;
                }
                u6aVar.M = f2;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(j63.g.getInterpolation(u6aVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i2 = 0; i2 < itemsCount; i2++) {
                    float s = ol.s(u6aVar.M, i2, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2).setTranslationY((1.0f - s) * ol.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2).setAlpha(s);
                }
                u6aVar.O = null;
                return;
            case 1:
                gha ghaVar = (gha) obj;
                if (ghaVar.n != null && (qf5Var = ghaVar.r) != null) {
                    if (!z) {
                        qf5Var.setVisibility(4);
                    }
                    ghaVar.n = null;
                    return;
                }
                return;
            case 2:
                uoa uoaVar = (uoa) obj;
                if (uoaVar.R1 != null) {
                    uoaVar.R1 = null;
                    if (!z) {
                        uoaVar.E0.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                yoa yoaVar = (yoa) obj;
                ValueAnimator valueAnimator = yoaVar.B0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    if (!z) {
                        f = 0.0f;
                    }
                    yoaVar.C0 = f;
                    yoaVar.B0 = null;
                    return;
                }
                return;
            case 4:
                lfb lfbVar = (lfb) obj;
                if (z) {
                    lfbVar.setVisibility(8);
                }
                lfbVar.c = null;
                return;
            case 5:
                ohb ohbVar = (ohb) obj;
                if (!z) {
                    ohbVar.W0.setVisibility(8);
                }
                ohbVar.g2 = null;
                return;
            case 6:
                hib hibVar = (hib) obj;
                hibVar.J0.e();
                if (z) {
                    f2 = hibVar.x.c;
                }
                hibVar.f0 = f2;
                ob8 currentPeerView = hibVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                hibVar.w.invalidate();
                hibVar.v1 = null;
                return;
            case 7:
                super.onAnimationEnd(animator);
                xwb xwbVar = (xwb) obj;
                if (!z) {
                    f = 0.0f;
                }
                xwbVar.N = f;
                xwbVar.invalidate();
                return;
            case 8:
                jzb jzbVar = (jzb) obj;
                if (!z) {
                    f = 0.0f;
                }
                jzbVar.E = f;
                return;
            case 9:
                j7c j7cVar = (j7c) obj;
                long j = j7cVar.f;
                if (j7cVar.e0 == animator) {
                    if (!z) {
                        f = 0.0f;
                    }
                    j7cVar.V = f;
                    j7cVar.m();
                    j7cVar.W = false;
                    ImageView imageView = j7cVar.I;
                    int i3 = 2131231893;
                    if (j7cVar.T) {
                        i = 2131231893;
                    } else {
                        i = 2131231890;
                    }
                    imageView.setImageResource(i);
                    ImageView imageView2 = j7cVar.H;
                    if (!j7cVar.T) {
                        i3 = 2131231891;
                    }
                    imageView2.setImageResource(i3);
                    j7cVar.e0 = null;
                    zg7.s1(j7cVar.e).Y3.edit().putBoolean(ny6.n(j, "topicssidetabs"), j7cVar.U).putBoolean(ny6.n(j, "topicssidetabsb"), j7cVar.T).apply();
                    Boolean bool = j7cVar.d0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = j7cVar.d0.booleanValue();
                        j7cVar.d0 = null;
                        j7cVar.a(booleanValue);
                    }
                    ol.d3(new dyb(this, (byte) 5));
                    return;
                }
                return;
            case 10:
                e7c e7cVar = (e7c) obj;
                if (!z) {
                    f = 0.0f;
                }
                e7cVar.G = f;
                e7cVar.h();
                return;
            case 11:
                i7c i7cVar = (i7c) obj;
                if (!z) {
                    f = 0.0f;
                }
                i7cVar.V = f;
                i7cVar.h();
                i7cVar.g();
                return;
            case 12:
                pdc pdcVar = (pdc) obj;
                AnimatorSet animatorSet = pdcVar.J;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (z) {
                        pdcVar.e.setVisibility(4);
                        return;
                    } else {
                        pdcVar.b.setVisibility(4);
                        return;
                    }
                }
                return;
            case 13:
                jgc jgcVar = (jgc) obj;
                AnimatorSet animatorSet2 = jgcVar.j1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        jgcVar.k1.setVisibility(4);
                    }
                    jgcVar.j1 = null;
                    return;
                }
                return;
            case 14:
                yhc yhcVar = (yhc) obj;
                AnimatorSet animatorSet3 = yhcVar.o1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!z) {
                        yhcVar.n1.setVisibility(4);
                    }
                    yhcVar.o1 = null;
                    return;
                }
                return;
            case 15:
                nsc nscVar = (nsc) obj;
                nscVar.w = null;
                if (z) {
                    TextView[] textViewArr = nscVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!nscVar.H && (drawable = (drawableArr = nscVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                nscVar.H = false;
                if (!nscVar.P) {
                    nscVar.n = nscVar.r;
                }
                nscVar.s = 0.0f;
                nscVar.invalidate();
                return;
            case 16:
                p1d p1dVar = (p1d) obj;
                AnimatorSet animatorSet4 = p1dVar.f;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    p1dVar.f = null;
                    if (!z) {
                        p1dVar.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                u3d u3dVar = (u3d) obj;
                vt0 vt0Var = u3dVar.W;
                if (!u3dVar.U) {
                    vt0Var.setVisibility(8);
                    vt0Var.setText("");
                }
                if (!z) {
                    f = 0.0f;
                }
                u3dVar.V = f;
                vt0Var.setAlpha(f);
                u3dVar.invalidate();
                if (u3dVar.U) {
                    vt0Var.requestFocus();
                    ol.F3(vt0Var);
                    return;
                }
                vt0Var.clearFocus();
                ol.u1(vt0Var);
                return;
            default:
                iu iuVar = (iu) obj;
                vt0 vt0Var2 = iuVar.c0;
                if (!iuVar.a0) {
                    vt0Var2.setVisibility(8);
                }
                if (!z) {
                    f = 0.0f;
                }
                iuVar.b0 = f;
                vt0Var2.setAlpha(f);
                iuVar.j(iuVar.b0);
                iuVar.S.setTranslationX(ol.M(56.0f) * iuVar.b0);
                iuVar.P.setTranslationX(ol.M(112.0f) * iuVar.b0);
                iuVar.invalidate();
                return;
        }
    }
}
