package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class b4a extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public b4a(byte b, Object obj, boolean z) {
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
                ((mea) obj).n = null;
                return;
            case 2:
                ((zla) obj).R1 = null;
                return;
            case 12:
                rac racVar = (rac) obj;
                AnimatorSet animatorSet = racVar.J;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    racVar.J = null;
                    return;
                }
                return;
            case 13:
                ldc ldcVar = (ldc) obj;
                AnimatorSet animatorSet2 = ldcVar.n1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    ldcVar.n1 = null;
                    return;
                }
                return;
            case 14:
                zec zecVar = (zec) obj;
                AnimatorSet animatorSet3 = zecVar.s1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    zecVar.s1 = null;
                    return;
                }
                return;
            case 16:
                iyc iycVar = (iyc) obj;
                AnimatorSet animatorSet4 = iycVar.f;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    iycVar.f = null;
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
        pd5 pd5Var;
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
                c4a c4aVar = (c4a) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = c4aVar.w;
                if (z) {
                    f2 = 1.0f;
                }
                c4aVar.M = f2;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(r53.g.getInterpolation(c4aVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i2 = 0; i2 < itemsCount; i2++) {
                    float s = hm.s(c4aVar.M, i2, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2).setTranslationY((1.0f - s) * hm.L(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2).setAlpha(s);
                }
                c4aVar.O = null;
                return;
            case 1:
                mea meaVar = (mea) obj;
                if (meaVar.n != null && (pd5Var = meaVar.r) != null) {
                    if (!z) {
                        pd5Var.setVisibility(4);
                    }
                    meaVar.n = null;
                    return;
                }
                return;
            case 2:
                zla zlaVar = (zla) obj;
                if (zlaVar.R1 != null) {
                    zlaVar.R1 = null;
                    if (!z) {
                        zlaVar.E0.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                dma dmaVar = (dma) obj;
                ValueAnimator valueAnimator = dmaVar.B0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    if (!z) {
                        f = 0.0f;
                    }
                    dmaVar.C0 = f;
                    dmaVar.B0 = null;
                    return;
                }
                return;
            case 4:
                pcb pcbVar = (pcb) obj;
                if (z) {
                    pcbVar.setVisibility(8);
                }
                pcbVar.c = null;
                return;
            case 5:
                seb sebVar = (seb) obj;
                if (!z) {
                    sebVar.W0.setVisibility(8);
                }
                sebVar.g2 = null;
                return;
            case 6:
                lfb lfbVar = (lfb) obj;
                lfbVar.J0.e();
                if (z) {
                    f2 = lfbVar.x.c;
                }
                lfbVar.f0 = f2;
                x88 currentPeerView = lfbVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                lfbVar.w.invalidate();
                lfbVar.v1 = null;
                return;
            case 7:
                super.onAnimationEnd(animator);
                cub cubVar = (cub) obj;
                if (!z) {
                    f = 0.0f;
                }
                cubVar.N = f;
                cubVar.invalidate();
                return;
            case 8:
                lwb lwbVar = (lwb) obj;
                if (!z) {
                    f = 0.0f;
                }
                lwbVar.E = f;
                return;
            case 9:
                m4c m4cVar = (m4c) obj;
                long j = m4cVar.f;
                if (m4cVar.e0 == animator) {
                    if (!z) {
                        f = 0.0f;
                    }
                    m4cVar.V = f;
                    m4cVar.m();
                    m4cVar.W = false;
                    ImageView imageView = m4cVar.I;
                    int i3 = 2131231891;
                    if (m4cVar.T) {
                        i = 2131231891;
                    } else {
                        i = 2131231888;
                    }
                    imageView.setImageResource(i);
                    ImageView imageView2 = m4cVar.H;
                    if (!m4cVar.T) {
                        i3 = 2131231889;
                    }
                    imageView2.setImageResource(i3);
                    m4cVar.e0 = null;
                    ye7.t1(m4cVar.e).Y3.edit().putBoolean(ow6.n(j, "topicssidetabs"), m4cVar.U).putBoolean(ow6.n(j, "topicssidetabsb"), m4cVar.T).apply();
                    Boolean bool = m4cVar.d0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = m4cVar.d0.booleanValue();
                        m4cVar.d0 = null;
                        m4cVar.a(booleanValue);
                    }
                    hm.c3(new l0c(this, (byte) 4));
                    return;
                }
                return;
            case 10:
                h4c h4cVar = (h4c) obj;
                if (!z) {
                    f = 0.0f;
                }
                h4cVar.G = f;
                h4cVar.h();
                return;
            case 11:
                l4c l4cVar = (l4c) obj;
                if (!z) {
                    f = 0.0f;
                }
                l4cVar.V = f;
                l4cVar.h();
                l4cVar.g();
                return;
            case 12:
                rac racVar = (rac) obj;
                AnimatorSet animatorSet = racVar.J;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (z) {
                        racVar.e.setVisibility(4);
                        return;
                    } else {
                        racVar.b.setVisibility(4);
                        return;
                    }
                }
                return;
            case 13:
                ldc ldcVar = (ldc) obj;
                AnimatorSet animatorSet2 = ldcVar.n1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        ldcVar.o1.setVisibility(4);
                    }
                    ldcVar.n1 = null;
                    return;
                }
                return;
            case 14:
                zec zecVar = (zec) obj;
                AnimatorSet animatorSet3 = zecVar.s1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!z) {
                        zecVar.r1.setVisibility(4);
                    }
                    zecVar.s1 = null;
                    return;
                }
                return;
            case 15:
                npc npcVar = (npc) obj;
                npcVar.w = null;
                if (z) {
                    TextView[] textViewArr = npcVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!npcVar.H && (drawable = (drawableArr = npcVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                npcVar.H = false;
                if (!npcVar.P) {
                    npcVar.n = npcVar.r;
                }
                npcVar.s = 0.0f;
                npcVar.invalidate();
                return;
            case 16:
                iyc iycVar = (iyc) obj;
                AnimatorSet animatorSet4 = iycVar.f;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    iycVar.f = null;
                    if (!z) {
                        iycVar.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                l0d l0dVar = (l0d) obj;
                wc wcVar = l0dVar.W;
                if (!l0dVar.U) {
                    wcVar.setVisibility(8);
                    wcVar.setText("");
                }
                if (!z) {
                    f = 0.0f;
                }
                l0dVar.V = f;
                wcVar.setAlpha(f);
                l0dVar.invalidate();
                if (l0dVar.U) {
                    wcVar.requestFocus();
                    hm.E3(wcVar);
                    return;
                }
                wcVar.clearFocus();
                hm.t1(wcVar);
                return;
            default:
                wu wuVar = (wu) obj;
                wc wcVar2 = wuVar.c0;
                if (!wuVar.a0) {
                    wcVar2.setVisibility(8);
                }
                if (!z) {
                    f = 0.0f;
                }
                wuVar.b0 = f;
                wcVar2.setAlpha(f);
                wuVar.j(wuVar.b0);
                wuVar.S.setTranslationX(hm.L(56.0f) * wuVar.b0);
                wuVar.P.setTranslationX(hm.L(112.0f) * wuVar.b0);
                wuVar.invalidate();
                return;
        }
    }
}
