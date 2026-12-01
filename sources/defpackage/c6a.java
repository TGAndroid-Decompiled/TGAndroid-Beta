package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class c6a extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public c6a(byte b, Object obj, boolean z) {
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
                ((qga) obj).n = null;
                return;
            case 2:
                ((eoa) obj).R1 = null;
                return;
            case 12:
                scc sccVar = (scc) obj;
                AnimatorSet animatorSet = sccVar.J;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    sccVar.J = null;
                    return;
                }
                return;
            case 13:
                mfc mfcVar = (mfc) obj;
                AnimatorSet animatorSet2 = mfcVar.j1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    mfcVar.j1 = null;
                    return;
                }
                return;
            case 14:
                ahc ahcVar = (ahc) obj;
                AnimatorSet animatorSet3 = ahcVar.o1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    ahcVar.o1 = null;
                    return;
                }
                return;
            case 16:
                t0d t0dVar = (t0d) obj;
                AnimatorSet animatorSet4 = t0dVar.f;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    t0dVar.f = null;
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
        we5 we5Var;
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
                d6a d6aVar = (d6a) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = d6aVar.w;
                if (z) {
                    f2 = 1.0f;
                }
                d6aVar.M = f2;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(q53.g.getInterpolation(d6aVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i2 = 0; i2 < itemsCount; i2++) {
                    float s = gl.s(d6aVar.M, i2, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2).setTranslationY((1.0f - s) * gl.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2).setAlpha(s);
                }
                d6aVar.O = null;
                return;
            case 1:
                qga qgaVar = (qga) obj;
                if (qgaVar.n != null && (we5Var = qgaVar.r) != null) {
                    if (!z) {
                        we5Var.setVisibility(4);
                    }
                    qgaVar.n = null;
                    return;
                }
                return;
            case 2:
                eoa eoaVar = (eoa) obj;
                if (eoaVar.R1 != null) {
                    eoaVar.R1 = null;
                    if (!z) {
                        eoaVar.E0.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ioa ioaVar = (ioa) obj;
                ValueAnimator valueAnimator = ioaVar.B0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    if (!z) {
                        f = 0.0f;
                    }
                    ioaVar.C0 = f;
                    ioaVar.B0 = null;
                    return;
                }
                return;
            case 4:
                reb rebVar = (reb) obj;
                if (z) {
                    rebVar.setVisibility(8);
                }
                rebVar.c = null;
                return;
            case 5:
                ugb ugbVar = (ugb) obj;
                if (!z) {
                    ugbVar.W0.setVisibility(8);
                }
                ugbVar.g2 = null;
                return;
            case 6:
                nhb nhbVar = (nhb) obj;
                nhbVar.J0.e();
                if (z) {
                    f2 = nhbVar.x.c;
                }
                nhbVar.f0 = f2;
                xa8 currentPeerView = nhbVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                nhbVar.w.invalidate();
                nhbVar.v1 = null;
                return;
            case 7:
                super.onAnimationEnd(animator);
                cwb cwbVar = (cwb) obj;
                if (!z) {
                    f = 0.0f;
                }
                cwbVar.N = f;
                cwbVar.invalidate();
                return;
            case 8:
                oyb oybVar = (oyb) obj;
                if (!z) {
                    f = 0.0f;
                }
                oybVar.E = f;
                return;
            case 9:
                o6c o6cVar = (o6c) obj;
                long j = o6cVar.f;
                if (o6cVar.e0 == animator) {
                    if (!z) {
                        f = 0.0f;
                    }
                    o6cVar.V = f;
                    o6cVar.m();
                    o6cVar.W = false;
                    ImageView imageView = o6cVar.I;
                    int i3 = 2131231893;
                    if (o6cVar.T) {
                        i = 2131231893;
                    } else {
                        i = 2131231890;
                    }
                    imageView.setImageResource(i);
                    ImageView imageView2 = o6cVar.H;
                    if (!o6cVar.T) {
                        i3 = 2131231891;
                    }
                    imageView2.setImageResource(i3);
                    o6cVar.e0 = null;
                    fg7.s1(o6cVar.e).Y3.edit().putBoolean(sw6.n(j, "topicssidetabs"), o6cVar.U).putBoolean(sw6.n(j, "topicssidetabsb"), o6cVar.T).apply();
                    Boolean bool = o6cVar.d0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = o6cVar.d0.booleanValue();
                        o6cVar.d0 = null;
                        o6cVar.a(booleanValue);
                    }
                    gl.d3(new ixb(this, (byte) 5));
                    return;
                }
                return;
            case 10:
                j6c j6cVar = (j6c) obj;
                if (!z) {
                    f = 0.0f;
                }
                j6cVar.G = f;
                j6cVar.h();
                return;
            case 11:
                n6c n6cVar = (n6c) obj;
                if (!z) {
                    f = 0.0f;
                }
                n6cVar.V = f;
                n6cVar.h();
                n6cVar.g();
                return;
            case 12:
                scc sccVar = (scc) obj;
                AnimatorSet animatorSet = sccVar.J;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (z) {
                        sccVar.e.setVisibility(4);
                        return;
                    } else {
                        sccVar.b.setVisibility(4);
                        return;
                    }
                }
                return;
            case 13:
                mfc mfcVar = (mfc) obj;
                AnimatorSet animatorSet2 = mfcVar.j1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        mfcVar.k1.setVisibility(4);
                    }
                    mfcVar.j1 = null;
                    return;
                }
                return;
            case 14:
                ahc ahcVar = (ahc) obj;
                AnimatorSet animatorSet3 = ahcVar.o1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!z) {
                        ahcVar.n1.setVisibility(4);
                    }
                    ahcVar.o1 = null;
                    return;
                }
                return;
            case 15:
                qrc qrcVar = (qrc) obj;
                qrcVar.w = null;
                if (z) {
                    TextView[] textViewArr = qrcVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!qrcVar.H && (drawable = (drawableArr = qrcVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                qrcVar.H = false;
                if (!qrcVar.P) {
                    qrcVar.n = qrcVar.r;
                }
                qrcVar.s = 0.0f;
                qrcVar.invalidate();
                return;
            case 16:
                t0d t0dVar = (t0d) obj;
                AnimatorSet animatorSet4 = t0dVar.f;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    t0dVar.f = null;
                    if (!z) {
                        t0dVar.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                u2d u2dVar = (u2d) obj;
                jt0 jt0Var = u2dVar.W;
                if (!u2dVar.U) {
                    jt0Var.setVisibility(8);
                    jt0Var.setText("");
                }
                if (!z) {
                    f = 0.0f;
                }
                u2dVar.V = f;
                jt0Var.setAlpha(f);
                u2dVar.invalidate();
                if (u2dVar.U) {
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
