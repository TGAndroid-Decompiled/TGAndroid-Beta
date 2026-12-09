package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class h9a extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public h9a(byte b, Object obj, boolean z) {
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
                ((tja) obj).n = null;
                return;
            case 2:
                ((kra) obj).T1 = null;
                return;
            case 12:
                fgc fgcVar = (fgc) obj;
                AnimatorSet animatorSet = fgcVar.J;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    fgcVar.J = null;
                    return;
                }
                return;
            case 13:
                zic zicVar = (zic) obj;
                AnimatorSet animatorSet2 = zicVar.j1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    zicVar.j1 = null;
                    return;
                }
                return;
            case 14:
                nkc nkcVar = (nkc) obj;
                AnimatorSet animatorSet3 = nkcVar.o1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    nkcVar.o1 = null;
                    return;
                }
                return;
            case 16:
                h4d h4dVar = (h4d) obj;
                AnimatorSet animatorSet4 = h4dVar.f;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    h4dVar.f = null;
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
        ih5 ih5Var;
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
                i9a i9aVar = (i9a) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = i9aVar.w;
                if (z) {
                    f2 = 1.0f;
                }
                i9aVar.M = f2;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(t63.g.getInterpolation(i9aVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i2 = 0; i2 < itemsCount; i2++) {
                    float s = bm.s(i9aVar.M, i2, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2).setTranslationY((1.0f - s) * bm.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2).setAlpha(s);
                }
                i9aVar.O = null;
                return;
            case 1:
                tja tjaVar = (tja) obj;
                if (tjaVar.n != null && (ih5Var = tjaVar.r) != null) {
                    if (!z) {
                        ih5Var.setVisibility(4);
                    }
                    tjaVar.n = null;
                    return;
                }
                return;
            case 2:
                kra kraVar = (kra) obj;
                if (kraVar.T1 != null) {
                    kraVar.T1 = null;
                    if (!z) {
                        kraVar.E0.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ora oraVar = (ora) obj;
                ValueAnimator valueAnimator = oraVar.B0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    if (!z) {
                        f = 0.0f;
                    }
                    oraVar.C0 = f;
                    oraVar.B0 = null;
                    return;
                }
                return;
            case 4:
                dib dibVar = (dib) obj;
                if (z) {
                    dibVar.setVisibility(8);
                }
                dibVar.c = null;
                return;
            case 5:
                gkb gkbVar = (gkb) obj;
                if (!z) {
                    gkbVar.W0.setVisibility(8);
                }
                gkbVar.g2 = null;
                return;
            case 6:
                zkb zkbVar = (zkb) obj;
                zkbVar.J0.e();
                if (z) {
                    f2 = zkbVar.x.c;
                }
                zkbVar.f0 = f2;
                ie8 currentPeerView = zkbVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                zkbVar.w.invalidate();
                zkbVar.v1 = null;
                return;
            case 7:
                super.onAnimationEnd(animator);
                ozb ozbVar = (ozb) obj;
                if (!z) {
                    f = 0.0f;
                }
                ozbVar.N = f;
                ozbVar.invalidate();
                return;
            case 8:
                z1c z1cVar = (z1c) obj;
                if (!z) {
                    f = 0.0f;
                }
                z1cVar.E = f;
                return;
            case 9:
                x9c x9cVar = (x9c) obj;
                long j = x9cVar.f;
                if (x9cVar.e0 == animator) {
                    if (!z) {
                        f = 0.0f;
                    }
                    x9cVar.V = f;
                    x9cVar.m();
                    x9cVar.W = false;
                    ImageView imageView = x9cVar.I;
                    int i3 = 2131231894;
                    if (x9cVar.T) {
                        i = 2131231894;
                    } else {
                        i = 2131231891;
                    }
                    imageView.setImageResource(i);
                    ImageView imageView2 = x9cVar.H;
                    if (!x9cVar.T) {
                        i3 = 2131231892;
                    }
                    imageView2.setImageResource(i3);
                    x9cVar.e0 = null;
                    xi7.s1(x9cVar.e).a4.edit().putBoolean(j07.n(j, "topicssidetabs"), x9cVar.U).putBoolean(j07.n(j, "topicssidetabsb"), x9cVar.T).apply();
                    Boolean bool = x9cVar.d0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = x9cVar.d0.booleanValue();
                        x9cVar.d0 = null;
                        x9cVar.a(booleanValue);
                    }
                    bm.f3(new psb(this, (byte) 17));
                    return;
                }
                return;
            case 10:
                s9c s9cVar = (s9c) obj;
                if (!z) {
                    f = 0.0f;
                }
                s9cVar.G = f;
                s9cVar.h();
                return;
            case 11:
                w9c w9cVar = (w9c) obj;
                if (!z) {
                    f = 0.0f;
                }
                w9cVar.V = f;
                w9cVar.h();
                w9cVar.g();
                return;
            case 12:
                fgc fgcVar = (fgc) obj;
                AnimatorSet animatorSet = fgcVar.J;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (z) {
                        fgcVar.e.setVisibility(4);
                        return;
                    } else {
                        fgcVar.b.setVisibility(4);
                        return;
                    }
                }
                return;
            case 13:
                zic zicVar = (zic) obj;
                AnimatorSet animatorSet2 = zicVar.j1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        zicVar.k1.setVisibility(4);
                    }
                    zicVar.j1 = null;
                    return;
                }
                return;
            case 14:
                nkc nkcVar = (nkc) obj;
                AnimatorSet animatorSet3 = nkcVar.o1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!z) {
                        nkcVar.n1.setVisibility(4);
                    }
                    nkcVar.o1 = null;
                    return;
                }
                return;
            case 15:
                bvc bvcVar = (bvc) obj;
                bvcVar.w = null;
                if (z) {
                    TextView[] textViewArr = bvcVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!bvcVar.H && (drawable = (drawableArr = bvcVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                bvcVar.H = false;
                if (!bvcVar.P) {
                    bvcVar.n = bvcVar.r;
                }
                bvcVar.s = 0.0f;
                bvcVar.invalidate();
                return;
            case 16:
                h4d h4dVar = (h4d) obj;
                AnimatorSet animatorSet4 = h4dVar.f;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    h4dVar.f = null;
                    if (!z) {
                        h4dVar.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                k6d k6dVar = (k6d) obj;
                gu0 gu0Var = k6dVar.W;
                if (!k6dVar.U) {
                    gu0Var.setVisibility(8);
                    gu0Var.setText("");
                }
                if (!z) {
                    f = 0.0f;
                }
                k6dVar.V = f;
                gu0Var.setAlpha(f);
                k6dVar.invalidate();
                if (k6dVar.U) {
                    gu0Var.requestFocus();
                    bm.H3(gu0Var);
                    return;
                }
                gu0Var.clearFocus();
                bm.w1(gu0Var);
                return;
            default:
                tu tuVar = (tu) obj;
                gu0 gu0Var2 = tuVar.c0;
                if (!tuVar.a0) {
                    gu0Var2.setVisibility(8);
                }
                if (!z) {
                    f = 0.0f;
                }
                tuVar.b0 = f;
                gu0Var2.setAlpha(f);
                tuVar.j(tuVar.b0);
                tuVar.S.setTranslationX(bm.M(56.0f) * tuVar.b0);
                tuVar.P.setTranslationX(bm.M(112.0f) * tuVar.b0);
                tuVar.invalidate();
                return;
        }
    }
}
