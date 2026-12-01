package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class d6a extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public d6a(byte b, Object obj, boolean z) {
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
                ((rga) obj).n = null;
                return;
            case 2:
                ((foa) obj).R1 = null;
                return;
            case 12:
                ucc uccVar = (ucc) obj;
                AnimatorSet animatorSet = uccVar.J;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    uccVar.J = null;
                    return;
                }
                return;
            case 13:
                ofc ofcVar = (ofc) obj;
                AnimatorSet animatorSet2 = ofcVar.j1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    ofcVar.j1 = null;
                    return;
                }
                return;
            case 14:
                dhc dhcVar = (dhc) obj;
                AnimatorSet animatorSet3 = dhcVar.o1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    dhcVar.o1 = null;
                    return;
                }
                return;
            case 16:
                u0d u0dVar = (u0d) obj;
                AnimatorSet animatorSet4 = u0dVar.f;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    u0dVar.f = null;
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
        ve5 ve5Var;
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
                e6a e6aVar = (e6a) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = e6aVar.w;
                if (z) {
                    f2 = 1.0f;
                }
                e6aVar.M = f2;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(q53.g.getInterpolation(e6aVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i2 = 0; i2 < itemsCount; i2++) {
                    float s = gl.s(e6aVar.M, i2, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2).setTranslationY((1.0f - s) * gl.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2).setAlpha(s);
                }
                e6aVar.O = null;
                return;
            case 1:
                rga rgaVar = (rga) obj;
                if (rgaVar.n != null && (ve5Var = rgaVar.r) != null) {
                    if (!z) {
                        ve5Var.setVisibility(4);
                    }
                    rgaVar.n = null;
                    return;
                }
                return;
            case 2:
                foa foaVar = (foa) obj;
                if (foaVar.R1 != null) {
                    foaVar.R1 = null;
                    if (!z) {
                        foaVar.E0.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                joa joaVar = (joa) obj;
                ValueAnimator valueAnimator = joaVar.B0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    if (!z) {
                        f = 0.0f;
                    }
                    joaVar.C0 = f;
                    joaVar.B0 = null;
                    return;
                }
                return;
            case 4:
                seb sebVar = (seb) obj;
                if (z) {
                    sebVar.setVisibility(8);
                }
                sebVar.c = null;
                return;
            case 5:
                vgb vgbVar = (vgb) obj;
                if (!z) {
                    vgbVar.W0.setVisibility(8);
                }
                vgbVar.g2 = null;
                return;
            case 6:
                ohb ohbVar = (ohb) obj;
                ohbVar.J0.e();
                if (z) {
                    f2 = ohbVar.x.c;
                }
                ohbVar.f0 = f2;
                ya8 currentPeerView = ohbVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                ohbVar.w.invalidate();
                ohbVar.v1 = null;
                return;
            case 7:
                super.onAnimationEnd(animator);
                ewb ewbVar = (ewb) obj;
                if (!z) {
                    f = 0.0f;
                }
                ewbVar.N = f;
                ewbVar.invalidate();
                return;
            case 8:
                qyb qybVar = (qyb) obj;
                if (!z) {
                    f = 0.0f;
                }
                qybVar.E = f;
                return;
            case 9:
                q6c q6cVar = (q6c) obj;
                long j = q6cVar.f;
                if (q6cVar.e0 == animator) {
                    if (!z) {
                        f = 0.0f;
                    }
                    q6cVar.V = f;
                    q6cVar.m();
                    q6cVar.W = false;
                    ImageView imageView = q6cVar.I;
                    int i3 = 2131231893;
                    if (q6cVar.T) {
                        i = 2131231893;
                    } else {
                        i = 2131231890;
                    }
                    imageView.setImageResource(i);
                    ImageView imageView2 = q6cVar.H;
                    if (!q6cVar.T) {
                        i3 = 2131231891;
                    }
                    imageView2.setImageResource(i3);
                    q6cVar.e0 = null;
                    fg7.s1(q6cVar.e).Y3.edit().putBoolean(rw6.n(j, "topicssidetabs"), q6cVar.U).putBoolean(rw6.n(j, "topicssidetabsb"), q6cVar.T).apply();
                    Boolean bool = q6cVar.d0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = q6cVar.d0.booleanValue();
                        q6cVar.d0 = null;
                        q6cVar.a(booleanValue);
                    }
                    gl.d3(new hxb(this, (byte) 7));
                    return;
                }
                return;
            case 10:
                l6c l6cVar = (l6c) obj;
                if (!z) {
                    f = 0.0f;
                }
                l6cVar.G = f;
                l6cVar.h();
                return;
            case 11:
                p6c p6cVar = (p6c) obj;
                if (!z) {
                    f = 0.0f;
                }
                p6cVar.V = f;
                p6cVar.h();
                p6cVar.g();
                return;
            case 12:
                ucc uccVar = (ucc) obj;
                AnimatorSet animatorSet = uccVar.J;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (z) {
                        uccVar.e.setVisibility(4);
                        return;
                    } else {
                        uccVar.b.setVisibility(4);
                        return;
                    }
                }
                return;
            case 13:
                ofc ofcVar = (ofc) obj;
                AnimatorSet animatorSet2 = ofcVar.j1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        ofcVar.k1.setVisibility(4);
                    }
                    ofcVar.j1 = null;
                    return;
                }
                return;
            case 14:
                dhc dhcVar = (dhc) obj;
                AnimatorSet animatorSet3 = dhcVar.o1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!z) {
                        dhcVar.n1.setVisibility(4);
                    }
                    dhcVar.o1 = null;
                    return;
                }
                return;
            case 15:
                src srcVar = (src) obj;
                srcVar.w = null;
                if (z) {
                    TextView[] textViewArr = srcVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!srcVar.H && (drawable = (drawableArr = srcVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                srcVar.H = false;
                if (!srcVar.P) {
                    srcVar.n = srcVar.r;
                }
                srcVar.s = 0.0f;
                srcVar.invalidate();
                return;
            case 16:
                u0d u0dVar = (u0d) obj;
                AnimatorSet animatorSet4 = u0dVar.f;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    u0dVar.f = null;
                    if (!z) {
                        u0dVar.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                v2d v2dVar = (v2d) obj;
                jt0 jt0Var = v2dVar.W;
                if (!v2dVar.U) {
                    jt0Var.setVisibility(8);
                    jt0Var.setText("");
                }
                if (!z) {
                    f = 0.0f;
                }
                v2dVar.V = f;
                jt0Var.setAlpha(f);
                v2dVar.invalidate();
                if (v2dVar.U) {
                    jt0Var.requestFocus();
                    gl.F3(jt0Var);
                    return;
                }
                jt0Var.clearFocus();
                gl.u1(jt0Var);
                return;
            default:
                vt vtVar = (vt) obj;
                jt0 jt0Var2 = vtVar.c0;
                if (!vtVar.a0) {
                    jt0Var2.setVisibility(8);
                }
                if (!z) {
                    f = 0.0f;
                }
                vtVar.b0 = f;
                jt0Var2.setAlpha(f);
                vtVar.j(vtVar.b0);
                vtVar.S.setTranslationX(gl.M(56.0f) * vtVar.b0);
                vtVar.P.setTranslationX(gl.M(112.0f) * vtVar.b0);
                vtVar.invalidate();
                return;
        }
    }
}
