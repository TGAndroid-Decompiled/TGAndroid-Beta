package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Stack;
import org.telegram.ui.SecretMediaViewer;
public final class rb9 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public rb9(wma wmaVar, ad9 ad9Var) {
        this.a = (byte) 15;
        this.b = wmaVar;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 16:
                voa voaVar = (voa) this.b;
                AnimatorSet animatorSet = voaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    voaVar.h = null;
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
        boolean z;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                mc9 mc9Var = (mc9) obj;
                View view = mc9Var.b1;
                if (view != null) {
                    view.setVisibility(8);
                }
                if (mc9Var.g1()) {
                    mc9Var.invalidate();
                    return;
                }
                return;
            case 1:
                super.onAnimationEnd(animator);
                ((op9) obj).w = null;
                return;
            case 2:
                au9 au9Var = (au9) obj;
                if (au9Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) au9Var.getParent()).removeView(au9Var);
                    return;
                }
                return;
            case 3:
                h0a h0aVar = (h0a) obj;
                if (h0aVar.s != null) {
                    h0aVar.j();
                    h0aVar.s.invalidate();
                    h0aVar.e.invalidate();
                    h0aVar.invalidate();
                    h0aVar.s = null;
                    return;
                }
                return;
            case 4:
                ((m0a) obj).d = false;
                return;
            case 5:
                ((z2a) obj).P0.setVisibility(8);
                return;
            case 6:
                ((l3a) obj).d.Z.k0 = 1.0f;
                return;
            case 7:
                SecretMediaViewer secretMediaViewer = ((l3a) obj).d;
                secretMediaViewer.Z.setVisibility(4);
                secretMediaViewer.Z.k0 = 1.0f;
                return;
            case 8:
                y6a y6aVar = ((o5a) obj).e;
                y6aVar.T0.H = 0.0f;
                y6aVar.T0 = null;
                y6aVar.i0.invalidate();
                return;
            case 9:
                nm5.a();
                y6a y6aVar2 = (y6a) obj;
                v5a v5aVar = y6aVar2.i0;
                v5a v5aVar2 = y6aVar2.i0;
                v5aVar.setLayerType(0, null);
                p5a p5aVar = y6aVar2.g0;
                p5aVar.setLayerType(0, null);
                y6aVar2.f0.setLayerType(0, null);
                y6aVar2.c0.setLayerType(0, null);
                i82 i82Var = y6aVar2.o0;
                if (i82Var != null) {
                    i82Var.setLayerType(0, null);
                }
                View view2 = y6aVar2.n0;
                if (view2 != null) {
                    view2.setLayerType(0, null);
                }
                p5aVar.a();
                y6aVar2.e0.m(false);
                es7.e().k(100, 512);
                y6aVar2.Y1.e();
                pl.e3(new vr7(es7.e(), (byte) 3));
                y6aVar2.f();
                y6aVar2.E(1.0f);
                for (int i2 = 0; i2 < v5aVar2.getChildCount(); i2++) {
                    View childAt = v5aVar2.getChildAt(i2);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                }
                while (true) {
                    int childCount = y6aVar2.e0.b.getChildCount();
                    b14 b14Var = y6aVar2.e0;
                    if (i < childCount) {
                        View childAt2 = b14Var.b.getChildAt(i);
                        childAt2.setScaleX(1.0f);
                        childAt2.setScaleY(1.0f);
                        i++;
                    } else {
                        b14Var.b.invalidate();
                        y6aVar2.l0.invalidate();
                        v5aVar2.invalidate();
                        return;
                    }
                }
            case 10:
                ((s8a) obj).N = null;
                return;
            case 11:
                c9a c9aVar = (c9a) obj;
                c9aVar.x = null;
                c9aVar.r = 1.0f;
                c9aVar.invalidate();
                return;
            case 12:
                pda pdaVar = (pda) obj;
                if (animator == pdaVar.h) {
                    pdaVar.h = null;
                    return;
                }
                return;
            case 13:
                ((nja) obj).f = null;
                return;
            case 14:
                sw8 sw8Var = (sw8) obj;
                if (sw8Var.getParent() != null) {
                    ((ViewGroup) sw8Var.getParent()).removeView(sw8Var);
                    return;
                }
                return;
            case 15:
                wma wmaVar = (wma) obj;
                mn4 mn4Var = wmaVar.c;
                mn4Var.setAlpha(1.0f);
                ad9.w0(mn4Var);
                wmaVar.a.removeView(mn4Var);
                return;
            case 16:
                voa voaVar = (voa) obj;
                AnimatorSet animatorSet = voaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    voaVar.h = null;
                    return;
                }
                return;
            case 17:
                yoa yoaVar = (yoa) obj;
                yoaVar.n.P0 = true;
                yoaVar.invalidate();
                return;
            case 18:
                mra mraVar = (mra) obj;
                if (mraVar.f == animator) {
                    mraVar.f = null;
                    return;
                }
                return;
            case 19:
                fva fvaVar = (fva) obj;
                Stack stack = fvaVar.c;
                Iterator it = fvaVar.h.iterator();
                while (it.hasNext()) {
                    bva bvaVar = (bva) it.next();
                    if (stack.size() < fvaVar.d) {
                        stack.push(bvaVar);
                    }
                    it.remove();
                }
                Runnable runnable = fvaVar.q;
                if (runnable != null) {
                    runnable.run();
                    fvaVar.q = null;
                }
                fvaVar.r = null;
                fvaVar.invalidateSelf();
                return;
            case 20:
                jza jzaVar = (jza) obj;
                jzaVar.F = 1.0f;
                jzaVar.G = -1;
                iza izaVar = jzaVar.I;
                if (izaVar != null && (z = izaVar.l) && z) {
                    izaVar.l = false;
                    izaVar.b();
                }
                jzaVar.H = null;
                return;
            case 21:
                hi2 hi2Var = ((u4b) obj).c;
                hi2Var.setScaleX(1.0f);
                hi2Var.setScaleY(1.0f);
                return;
            case 22:
                ((p7b) obj).b0.setVisibility(8);
                return;
            case 23:
                n8b n8bVar = (n8b) obj;
                n8b.G1(n8bVar, ((Float) n8bVar.x3.getAnimatedValue()).floatValue());
                n8bVar.x3 = null;
                return;
            case 24:
                nab nabVar = (nab) obj;
                nabVar.s1.setVisibility(8);
                nabVar.v1.setImageDrawable(null);
                return;
            case 25:
                int i3 = 0;
                while (true) {
                    d75[] d75VarArr = (d75[]) obj;
                    if (i3 < d75VarArr.length) {
                        d75 d75Var = d75VarArr[i3];
                        if (d75Var != null) {
                            d75Var.c = false;
                        }
                        i3++;
                    } else {
                        return;
                    }
                }
            case 26:
                super.onAnimationEnd(animator);
                ((wab) obj).I = null;
                return;
            case 27:
            default:
                super.onAnimationEnd(animator);
                return;
            case 28:
                adb adbVar = (adb) obj;
                adbVar.J = false;
                adbVar.I = 0.0f;
                adbVar.invalidate();
                adbVar.requestLayout();
                adbVar.L.requestLayout();
                return;
            case 29:
                ((nfb) obj).O = false;
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                m0a m0aVar = (m0a) obj;
                m0aVar.d = true;
                if (m0aVar.getParent() instanceof HorizontalScrollView) {
                    ((HorizontalScrollView) m0aVar.getParent()).requestDisallowInterceptTouchEvent(false);
                    return;
                }
                return;
            case 27:
                super.onAnimationStart(animator);
                ck9 ck9Var = (ck9) obj;
                l79 l79Var = ((acb) ((ArrayList) ck9Var.d).get(ck9Var.c)).c;
                l79Var.M = 2;
                l79Var.start();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public rb9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
