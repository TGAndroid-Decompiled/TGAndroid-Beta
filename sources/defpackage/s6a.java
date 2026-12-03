package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class s6a extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public s6a(byte b, Object obj, boolean z) {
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
                ((fha) obj).n = null;
                return;
            case 2:
                ((toa) obj).R1 = null;
                return;
            case 12:
                odc odcVar = (odc) obj;
                AnimatorSet animatorSet = odcVar.J;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    odcVar.J = null;
                    return;
                }
                return;
            case 13:
                igc igcVar = (igc) obj;
                AnimatorSet animatorSet2 = igcVar.j1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    igcVar.j1 = null;
                    return;
                }
                return;
            case 14:
                xhc xhcVar = (xhc) obj;
                AnimatorSet animatorSet3 = xhcVar.o1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    xhcVar.o1 = null;
                    return;
                }
                return;
            case 16:
                o1d o1dVar = (o1d) obj;
                AnimatorSet animatorSet4 = o1dVar.f;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    o1dVar.f = null;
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
        pf5 pf5Var;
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
                t6a t6aVar = (t6a) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = t6aVar.w;
                if (z) {
                    f2 = 1.0f;
                }
                t6aVar.M = f2;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(j63.g.getInterpolation(t6aVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i2 = 0; i2 < itemsCount; i2++) {
                    float s = ol.s(t6aVar.M, i2, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2).setTranslationY((1.0f - s) * ol.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2).setAlpha(s);
                }
                t6aVar.O = null;
                return;
            case 1:
                fha fhaVar = (fha) obj;
                if (fhaVar.n != null && (pf5Var = fhaVar.r) != null) {
                    if (!z) {
                        pf5Var.setVisibility(4);
                    }
                    fhaVar.n = null;
                    return;
                }
                return;
            case 2:
                toa toaVar = (toa) obj;
                if (toaVar.R1 != null) {
                    toaVar.R1 = null;
                    if (!z) {
                        toaVar.E0.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                xoa xoaVar = (xoa) obj;
                ValueAnimator valueAnimator = xoaVar.B0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    if (!z) {
                        f = 0.0f;
                    }
                    xoaVar.C0 = f;
                    xoaVar.B0 = null;
                    return;
                }
                return;
            case 4:
                kfb kfbVar = (kfb) obj;
                if (z) {
                    kfbVar.setVisibility(8);
                }
                kfbVar.c = null;
                return;
            case 5:
                nhb nhbVar = (nhb) obj;
                if (!z) {
                    nhbVar.W0.setVisibility(8);
                }
                nhbVar.g2 = null;
                return;
            case 6:
                gib gibVar = (gib) obj;
                gibVar.J0.e();
                if (z) {
                    f2 = gibVar.x.c;
                }
                gibVar.f0 = f2;
                nb8 currentPeerView = gibVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                gibVar.w.invalidate();
                gibVar.v1 = null;
                return;
            case 7:
                super.onAnimationEnd(animator);
                wwb wwbVar = (wwb) obj;
                if (!z) {
                    f = 0.0f;
                }
                wwbVar.N = f;
                wwbVar.invalidate();
                return;
            case 8:
                izb izbVar = (izb) obj;
                if (!z) {
                    f = 0.0f;
                }
                izbVar.E = f;
                return;
            case 9:
                i7c i7cVar = (i7c) obj;
                long j = i7cVar.f;
                if (i7cVar.e0 == animator) {
                    if (!z) {
                        f = 0.0f;
                    }
                    i7cVar.V = f;
                    i7cVar.m();
                    i7cVar.W = false;
                    ImageView imageView = i7cVar.I;
                    int i3 = 2131231893;
                    if (i7cVar.T) {
                        i = 2131231893;
                    } else {
                        i = 2131231890;
                    }
                    imageView.setImageResource(i);
                    ImageView imageView2 = i7cVar.H;
                    if (!i7cVar.T) {
                        i3 = 2131231891;
                    }
                    imageView2.setImageResource(i3);
                    i7cVar.e0 = null;
                    yg7.s1(i7cVar.e).Y3.edit().putBoolean(my6.n(j, "topicssidetabs"), i7cVar.U).putBoolean(my6.n(j, "topicssidetabsb"), i7cVar.T).apply();
                    Boolean bool = i7cVar.d0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = i7cVar.d0.booleanValue();
                        i7cVar.d0 = null;
                        i7cVar.a(booleanValue);
                    }
                    ol.d3(new cyb(this, (byte) 5));
                    return;
                }
                return;
            case 10:
                d7c d7cVar = (d7c) obj;
                if (!z) {
                    f = 0.0f;
                }
                d7cVar.G = f;
                d7cVar.h();
                return;
            case 11:
                h7c h7cVar = (h7c) obj;
                if (!z) {
                    f = 0.0f;
                }
                h7cVar.V = f;
                h7cVar.h();
                h7cVar.g();
                return;
            case 12:
                odc odcVar = (odc) obj;
                AnimatorSet animatorSet = odcVar.J;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (z) {
                        odcVar.e.setVisibility(4);
                        return;
                    } else {
                        odcVar.b.setVisibility(4);
                        return;
                    }
                }
                return;
            case 13:
                igc igcVar = (igc) obj;
                AnimatorSet animatorSet2 = igcVar.j1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        igcVar.k1.setVisibility(4);
                    }
                    igcVar.j1 = null;
                    return;
                }
                return;
            case 14:
                xhc xhcVar = (xhc) obj;
                AnimatorSet animatorSet3 = xhcVar.o1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!z) {
                        xhcVar.n1.setVisibility(4);
                    }
                    xhcVar.o1 = null;
                    return;
                }
                return;
            case 15:
                msc mscVar = (msc) obj;
                mscVar.w = null;
                if (z) {
                    TextView[] textViewArr = mscVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!mscVar.H && (drawable = (drawableArr = mscVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                mscVar.H = false;
                if (!mscVar.P) {
                    mscVar.n = mscVar.r;
                }
                mscVar.s = 0.0f;
                mscVar.invalidate();
                return;
            case 16:
                o1d o1dVar = (o1d) obj;
                AnimatorSet animatorSet4 = o1dVar.f;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    o1dVar.f = null;
                    if (!z) {
                        o1dVar.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                t3d t3dVar = (t3d) obj;
                vt0 vt0Var = t3dVar.W;
                if (!t3dVar.U) {
                    vt0Var.setVisibility(8);
                    vt0Var.setText("");
                }
                if (!z) {
                    f = 0.0f;
                }
                t3dVar.V = f;
                vt0Var.setAlpha(f);
                t3dVar.invalidate();
                if (t3dVar.U) {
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
