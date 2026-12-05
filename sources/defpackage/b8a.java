package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class b8a extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public b8a(byte b, Object obj, boolean z) {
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
                ((nia) obj).n = null;
                return;
            case 2:
                ((bqa) obj).T1 = null;
                return;
            case 12:
                efc efcVar = (efc) obj;
                AnimatorSet animatorSet = efcVar.J;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    efcVar.J = null;
                    return;
                }
                return;
            case 13:
                yhc yhcVar = (yhc) obj;
                AnimatorSet animatorSet2 = yhcVar.j1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    yhcVar.j1 = null;
                    return;
                }
                return;
            case 14:
                njc njcVar = (njc) obj;
                AnimatorSet animatorSet3 = njcVar.o1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    njcVar.o1 = null;
                    return;
                }
                return;
            case 16:
                f3d f3dVar = (f3d) obj;
                AnimatorSet animatorSet4 = f3dVar.f;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    f3dVar.f = null;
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
        yf5 yf5Var;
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
                c8a c8aVar = (c8a) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = c8aVar.w;
                if (z) {
                    f2 = 1.0f;
                }
                c8aVar.M = f2;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(j63.g.getInterpolation(c8aVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i2 = 0; i2 < itemsCount; i2++) {
                    float s = pl.s(c8aVar.M, i2, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2).setTranslationY((1.0f - s) * pl.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2).setAlpha(s);
                }
                c8aVar.O = null;
                return;
            case 1:
                nia niaVar = (nia) obj;
                if (niaVar.n != null && (yf5Var = niaVar.r) != null) {
                    if (!z) {
                        yf5Var.setVisibility(4);
                    }
                    niaVar.n = null;
                    return;
                }
                return;
            case 2:
                bqa bqaVar = (bqa) obj;
                if (bqaVar.T1 != null) {
                    bqaVar.T1 = null;
                    if (!z) {
                        bqaVar.E0.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                fqa fqaVar = (fqa) obj;
                ValueAnimator valueAnimator = fqaVar.B0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    if (!z) {
                        f = 0.0f;
                    }
                    fqaVar.C0 = f;
                    fqaVar.B0 = null;
                    return;
                }
                return;
            case 4:
                ygb ygbVar = (ygb) obj;
                if (z) {
                    ygbVar.setVisibility(8);
                }
                ygbVar.c = null;
                return;
            case 5:
                bjb bjbVar = (bjb) obj;
                if (!z) {
                    bjbVar.W0.setVisibility(8);
                }
                bjbVar.g2 = null;
                return;
            case 6:
                ujb ujbVar = (ujb) obj;
                ujbVar.J0.e();
                if (z) {
                    f2 = ujbVar.x.c;
                }
                ujbVar.f0 = f2;
                wc8 currentPeerView = ujbVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                ujbVar.w.invalidate();
                ujbVar.v1 = null;
                return;
            case 7:
                super.onAnimationEnd(animator);
                nyb nybVar = (nyb) obj;
                if (!z) {
                    f = 0.0f;
                }
                nybVar.N = f;
                nybVar.invalidate();
                return;
            case 8:
                y0c y0cVar = (y0c) obj;
                if (!z) {
                    f = 0.0f;
                }
                y0cVar.E = f;
                return;
            case 9:
                x8c x8cVar = (x8c) obj;
                long j = x8cVar.f;
                if (x8cVar.e0 == animator) {
                    if (!z) {
                        f = 0.0f;
                    }
                    x8cVar.V = f;
                    x8cVar.m();
                    x8cVar.W = false;
                    ImageView imageView = x8cVar.I;
                    int i3 = 2131231893;
                    if (x8cVar.T) {
                        i = 2131231893;
                    } else {
                        i = 2131231890;
                    }
                    imageView.setImageResource(i);
                    ImageView imageView2 = x8cVar.H;
                    if (!x8cVar.T) {
                        i3 = 2131231891;
                    }
                    imageView2.setImageResource(i3);
                    x8cVar.e0 = null;
                    kh7.s1(x8cVar.e).a4.edit().putBoolean(wx6.n(j, "topicssidetabs"), x8cVar.U).putBoolean(wx6.n(j, "topicssidetabsb"), x8cVar.T).apply();
                    Boolean bool = x8cVar.d0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = x8cVar.d0.booleanValue();
                        x8cVar.d0 = null;
                        x8cVar.a(booleanValue);
                    }
                    pl.e3(new pub(this, (byte) 11));
                    return;
                }
                return;
            case 10:
                s8c s8cVar = (s8c) obj;
                if (!z) {
                    f = 0.0f;
                }
                s8cVar.G = f;
                s8cVar.h();
                return;
            case 11:
                w8c w8cVar = (w8c) obj;
                if (!z) {
                    f = 0.0f;
                }
                w8cVar.V = f;
                w8cVar.h();
                w8cVar.g();
                return;
            case 12:
                efc efcVar = (efc) obj;
                AnimatorSet animatorSet = efcVar.J;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (z) {
                        efcVar.e.setVisibility(4);
                        return;
                    } else {
                        efcVar.b.setVisibility(4);
                        return;
                    }
                }
                return;
            case 13:
                yhc yhcVar = (yhc) obj;
                AnimatorSet animatorSet2 = yhcVar.j1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        yhcVar.k1.setVisibility(4);
                    }
                    yhcVar.j1 = null;
                    return;
                }
                return;
            case 14:
                njc njcVar = (njc) obj;
                AnimatorSet animatorSet3 = njcVar.o1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!z) {
                        njcVar.n1.setVisibility(4);
                    }
                    njcVar.o1 = null;
                    return;
                }
                return;
            case 15:
                cuc cucVar = (cuc) obj;
                cucVar.w = null;
                if (z) {
                    TextView[] textViewArr = cucVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!cucVar.H && (drawable = (drawableArr = cucVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                cucVar.H = false;
                if (!cucVar.P) {
                    cucVar.n = cucVar.r;
                }
                cucVar.s = 0.0f;
                cucVar.invalidate();
                return;
            case 16:
                f3d f3dVar = (f3d) obj;
                AnimatorSet animatorSet4 = f3dVar.f;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    f3dVar.f = null;
                    if (!z) {
                        f3dVar.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                k5d k5dVar = (k5d) obj;
                wt0 wt0Var = k5dVar.W;
                if (!k5dVar.U) {
                    wt0Var.setVisibility(8);
                    wt0Var.setText("");
                }
                if (!z) {
                    f = 0.0f;
                }
                k5dVar.V = f;
                wt0Var.setAlpha(f);
                k5dVar.invalidate();
                if (k5dVar.U) {
                    wt0Var.requestFocus();
                    pl.G3(wt0Var);
                    return;
                }
                wt0Var.clearFocus();
                pl.v1(wt0Var);
                return;
            default:
                ju juVar = (ju) obj;
                wt0 wt0Var2 = juVar.c0;
                if (!juVar.a0) {
                    wt0Var2.setVisibility(8);
                }
                if (!z) {
                    f = 0.0f;
                }
                juVar.b0 = f;
                wt0Var2.setAlpha(f);
                juVar.j(juVar.b0);
                juVar.S.setTranslationX(pl.M(56.0f) * juVar.b0);
                juVar.P.setTranslationX(pl.M(112.0f) * juVar.b0);
                juVar.invalidate();
                return;
        }
    }
}
