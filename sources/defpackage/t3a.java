package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class t3a extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public t3a(byte b, Object obj, boolean z) {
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
                ((gea) obj).n = null;
                return;
            case 2:
                ((sla) obj).R1 = null;
                return;
            case 12:
                gac gacVar = (gac) obj;
                AnimatorSet animatorSet = gacVar.J;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    gacVar.J = null;
                    return;
                }
                return;
            case 13:
                adc adcVar = (adc) obj;
                AnimatorSet animatorSet2 = adcVar.n1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    adcVar.n1 = null;
                    return;
                }
                return;
            case 14:
                oec oecVar = (oec) obj;
                AnimatorSet animatorSet3 = oecVar.s1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    oecVar.s1 = null;
                    return;
                }
                return;
            case 16:
                yxc yxcVar = (yxc) obj;
                AnimatorSet animatorSet4 = yxcVar.f;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    yxcVar.f = null;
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
        tc5 tc5Var;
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
                u3a u3aVar = (u3a) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = u3aVar.w;
                if (z) {
                    f2 = 1.0f;
                }
                u3aVar.M = f2;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(t43.g.getInterpolation(u3aVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i2 = 0; i2 < itemsCount; i2++) {
                    float s = gl.s(u3aVar.M, i2, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2).setTranslationY((1.0f - s) * gl.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2).setAlpha(s);
                }
                u3aVar.O = null;
                return;
            case 1:
                gea geaVar = (gea) obj;
                if (geaVar.n != null && (tc5Var = geaVar.r) != null) {
                    if (!z) {
                        tc5Var.setVisibility(4);
                    }
                    geaVar.n = null;
                    return;
                }
                return;
            case 2:
                sla slaVar = (sla) obj;
                if (slaVar.R1 != null) {
                    slaVar.R1 = null;
                    if (!z) {
                        slaVar.E0.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                vla vlaVar = (vla) obj;
                ValueAnimator valueAnimator = vlaVar.B0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    if (!z) {
                        f = 0.0f;
                    }
                    vlaVar.C0 = f;
                    vlaVar.B0 = null;
                    return;
                }
                return;
            case 4:
                hcb hcbVar = (hcb) obj;
                if (z) {
                    hcbVar.setVisibility(8);
                }
                hcbVar.c = null;
                return;
            case 5:
                jeb jebVar = (jeb) obj;
                if (!z) {
                    jebVar.W0.setVisibility(8);
                }
                jebVar.g2 = null;
                return;
            case 6:
                cfb cfbVar = (cfb) obj;
                cfbVar.J0.e();
                if (z) {
                    f2 = cfbVar.x.c;
                }
                cfbVar.f0 = f2;
                m88 currentPeerView = cfbVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                cfbVar.w.invalidate();
                cfbVar.v1 = null;
                return;
            case 7:
                super.onAnimationEnd(animator);
                ptb ptbVar = (ptb) obj;
                if (!z) {
                    f = 0.0f;
                }
                ptbVar.N = f;
                ptbVar.invalidate();
                return;
            case 8:
                bwb bwbVar = (bwb) obj;
                if (!z) {
                    f = 0.0f;
                }
                bwbVar.E = f;
                return;
            case 9:
                c4c c4cVar = (c4c) obj;
                long j = c4cVar.f;
                if (c4cVar.e0 == animator) {
                    if (!z) {
                        f = 0.0f;
                    }
                    c4cVar.V = f;
                    c4cVar.m();
                    c4cVar.W = false;
                    ImageView imageView = c4cVar.I;
                    int i3 = 2131231893;
                    if (c4cVar.T) {
                        i = 2131231893;
                    } else {
                        i = 2131231890;
                    }
                    imageView.setImageResource(i);
                    ImageView imageView2 = c4cVar.H;
                    if (!c4cVar.T) {
                        i3 = 2131231891;
                    }
                    imageView2.setImageResource(i3);
                    c4cVar.e0 = null;
                    ce7.s1(c4cVar.e).Y3.edit().putBoolean(uv6.n(j, "topicssidetabs"), c4cVar.U).putBoolean(uv6.n(j, "topicssidetabsb"), c4cVar.T).apply();
                    Boolean bool = c4cVar.d0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = c4cVar.d0.booleanValue();
                        c4cVar.d0 = null;
                        c4cVar.a(booleanValue);
                    }
                    gl.d3(new l1c(this, (byte) 2));
                    return;
                }
                return;
            case 10:
                x3c x3cVar = (x3c) obj;
                if (!z) {
                    f = 0.0f;
                }
                x3cVar.G = f;
                x3cVar.h();
                return;
            case 11:
                b4c b4cVar = (b4c) obj;
                if (!z) {
                    f = 0.0f;
                }
                b4cVar.V = f;
                b4cVar.h();
                b4cVar.g();
                return;
            case 12:
                gac gacVar = (gac) obj;
                AnimatorSet animatorSet = gacVar.J;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (z) {
                        gacVar.e.setVisibility(4);
                        return;
                    } else {
                        gacVar.b.setVisibility(4);
                        return;
                    }
                }
                return;
            case 13:
                adc adcVar = (adc) obj;
                AnimatorSet animatorSet2 = adcVar.n1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        adcVar.o1.setVisibility(4);
                    }
                    adcVar.n1 = null;
                    return;
                }
                return;
            case 14:
                oec oecVar = (oec) obj;
                AnimatorSet animatorSet3 = oecVar.s1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!z) {
                        oecVar.r1.setVisibility(4);
                    }
                    oecVar.s1 = null;
                    return;
                }
                return;
            case 15:
                dpc dpcVar = (dpc) obj;
                dpcVar.w = null;
                if (z) {
                    TextView[] textViewArr = dpcVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!dpcVar.H && (drawable = (drawableArr = dpcVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                dpcVar.H = false;
                if (!dpcVar.P) {
                    dpcVar.n = dpcVar.r;
                }
                dpcVar.s = 0.0f;
                dpcVar.invalidate();
                return;
            case 16:
                yxc yxcVar = (yxc) obj;
                AnimatorSet animatorSet4 = yxcVar.f;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    yxcVar.f = null;
                    if (!z) {
                        yxcVar.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                a0d a0dVar = (a0d) obj;
                xs0 xs0Var = a0dVar.W;
                if (!a0dVar.U) {
                    xs0Var.setVisibility(8);
                    xs0Var.setText("");
                }
                if (!z) {
                    f = 0.0f;
                }
                a0dVar.V = f;
                xs0Var.setAlpha(f);
                a0dVar.invalidate();
                if (a0dVar.U) {
                    xs0Var.requestFocus();
                    gl.F3(xs0Var);
                    return;
                }
                xs0Var.clearFocus();
                gl.u1(xs0Var);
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
                wtVar.S.setTranslationX(gl.M(56.0f) * wtVar.b0);
                wtVar.P.setTranslationX(gl.M(112.0f) * wtVar.b0);
                wtVar.invalidate();
                return;
        }
    }
}
