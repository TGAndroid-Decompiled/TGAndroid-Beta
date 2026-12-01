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
public final class va9 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public va9(dma dmaVar, gc9 gc9Var) {
        this.a = (byte) 15;
        this.b = dmaVar;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 16:
                doa doaVar = (doa) this.b;
                AnimatorSet animatorSet = doaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    doaVar.h = null;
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
                qb9 qb9Var = (qb9) obj;
                View view = qb9Var.b1;
                if (view != null) {
                    view.setVisibility(8);
                }
                if (qb9Var.g1()) {
                    qb9Var.invalidate();
                    return;
                }
                return;
            case 1:
                super.onAnimationEnd(animator);
                ((to9) obj).w = null;
                return;
            case 2:
                gt9 gt9Var = (gt9) obj;
                if (gt9Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) gt9Var.getParent()).removeView(gt9Var);
                    return;
                }
                return;
            case 3:
                nz9 nz9Var = (nz9) obj;
                if (nz9Var.s != null) {
                    nz9Var.j();
                    nz9Var.s.invalidate();
                    nz9Var.e.invalidate();
                    nz9Var.invalidate();
                    nz9Var.s = null;
                    return;
                }
                return;
            case 4:
                ((sz9) obj).d = false;
                return;
            case 5:
                ((f2a) obj).P0.setVisibility(8);
                return;
            case 6:
                ((r2a) obj).d.Z.k0 = 1.0f;
                return;
            case 7:
                SecretMediaViewer secretMediaViewer = ((r2a) obj).d;
                secretMediaViewer.Z.setVisibility(4);
                secretMediaViewer.Z.k0 = 1.0f;
                return;
            case 8:
                e6a e6aVar = ((u4a) obj).e;
                e6aVar.T0.H = 0.0f;
                e6aVar.T0 = null;
                e6aVar.i0.invalidate();
                return;
            case 9:
                rl5.a();
                e6a e6aVar2 = (e6a) obj;
                b5a b5aVar = e6aVar2.i0;
                b5a b5aVar2 = e6aVar2.i0;
                b5aVar.setLayerType(0, null);
                v4a v4aVar = e6aVar2.g0;
                v4aVar.setLayerType(0, null);
                e6aVar2.f0.setLayerType(0, null);
                e6aVar2.c0.setLayerType(0, null);
                u72 u72Var = e6aVar2.o0;
                if (u72Var != null) {
                    u72Var.setLayerType(0, null);
                }
                View view2 = e6aVar2.n0;
                if (view2 != null) {
                    view2.setLayerType(0, null);
                }
                v4aVar.a();
                e6aVar2.e0.m(false);
                kr7.e().k(100, 512);
                e6aVar2.Y1.e();
                gl.d3(new br7(kr7.e(), (byte) 3));
                e6aVar2.f();
                e6aVar2.E(1.0f);
                for (int i2 = 0; i2 < b5aVar2.getChildCount(); i2++) {
                    View childAt = b5aVar2.getChildAt(i2);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                }
                while (true) {
                    int childCount = e6aVar2.e0.b.getChildCount();
                    f04 f04Var = e6aVar2.e0;
                    if (i < childCount) {
                        View childAt2 = f04Var.b.getChildAt(i);
                        childAt2.setScaleX(1.0f);
                        childAt2.setScaleY(1.0f);
                        i++;
                    } else {
                        f04Var.b.invalidate();
                        e6aVar2.l0.invalidate();
                        b5aVar2.invalidate();
                        return;
                    }
                }
            case 10:
                ((z7a) obj).N = null;
                return;
            case 11:
                j8a j8aVar = (j8a) obj;
                j8aVar.x = null;
                j8aVar.r = 1.0f;
                j8aVar.invalidate();
                return;
            case 12:
                wca wcaVar = (wca) obj;
                if (animator == wcaVar.h) {
                    wcaVar.h = null;
                    return;
                }
                return;
            case 13:
                ((tia) obj).f = null;
                return;
            case 14:
                xv8 xv8Var = (xv8) obj;
                if (xv8Var.getParent() != null) {
                    ((ViewGroup) xv8Var.getParent()).removeView(xv8Var);
                    return;
                }
                return;
            case 15:
                dma dmaVar = (dma) obj;
                rm4 rm4Var = dmaVar.c;
                rm4Var.setAlpha(1.0f);
                gc9.w0(rm4Var);
                dmaVar.a.removeView(rm4Var);
                return;
            case 16:
                doa doaVar = (doa) obj;
                AnimatorSet animatorSet = doaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    doaVar.h = null;
                    return;
                }
                return;
            case 17:
                foa foaVar = (foa) obj;
                foaVar.n.P0 = true;
                foaVar.invalidate();
                return;
            case 18:
                sqa sqaVar = (sqa) obj;
                if (sqaVar.f == animator) {
                    sqaVar.f = null;
                    return;
                }
                return;
            case 19:
                iua iuaVar = (iua) obj;
                Stack stack = iuaVar.c;
                Iterator it = iuaVar.h.iterator();
                while (it.hasNext()) {
                    eua euaVar = (eua) it.next();
                    if (stack.size() < iuaVar.d) {
                        stack.push(euaVar);
                    }
                    it.remove();
                }
                Runnable runnable = iuaVar.q;
                if (runnable != null) {
                    runnable.run();
                    iuaVar.q = null;
                }
                iuaVar.r = null;
                iuaVar.invalidateSelf();
                return;
            case 20:
                mya myaVar = (mya) obj;
                myaVar.F = 1.0f;
                myaVar.G = -1;
                lya lyaVar = myaVar.I;
                if (lyaVar != null && (z = lyaVar.l) && z) {
                    lyaVar.l = false;
                    lyaVar.b();
                }
                myaVar.H = null;
                return;
            case 21:
                th2 th2Var = ((x3b) obj).c;
                th2Var.setScaleX(1.0f);
                th2Var.setScaleY(1.0f);
                return;
            case 22:
                ((s6b) obj).b0.setVisibility(8);
                return;
            case 23:
                q7b q7bVar = (q7b) obj;
                q7b.F1(q7bVar, ((Float) q7bVar.x3.getAnimatedValue()).floatValue());
                q7bVar.x3 = null;
                return;
            case 24:
                q9b q9bVar = (q9b) obj;
                q9bVar.s1.setVisibility(8);
                q9bVar.v1.setImageDrawable(null);
                return;
            case 25:
                int i3 = 0;
                while (true) {
                    h65[] h65VarArr = (h65[]) obj;
                    if (i3 < h65VarArr.length) {
                        h65 h65Var = h65VarArr[i3];
                        if (h65Var != null) {
                            h65Var.c = false;
                        }
                        i3++;
                    } else {
                        return;
                    }
                }
            case 26:
                super.onAnimationEnd(animator);
                ((z9b) obj).I = null;
                return;
            case 27:
            default:
                super.onAnimationEnd(animator);
                return;
            case 28:
                dcb dcbVar = (dcb) obj;
                dcbVar.J = false;
                dcbVar.I = 0.0f;
                dcbVar.invalidate();
                dcbVar.requestLayout();
                dcbVar.L.requestLayout();
                return;
            case 29:
                ((qeb) obj).O = false;
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                sz9 sz9Var = (sz9) obj;
                sz9Var.d = true;
                if (sz9Var.getParent() instanceof HorizontalScrollView) {
                    ((HorizontalScrollView) sz9Var.getParent()).requestDisallowInterceptTouchEvent(false);
                    return;
                }
                return;
            case 27:
                super.onAnimationStart(animator);
                jj9 jj9Var = (jj9) obj;
                o69 o69Var = ((dbb) ((ArrayList) jj9Var.d).get(jj9Var.c)).c;
                o69Var.M = 2;
                o69Var.start();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public va9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
