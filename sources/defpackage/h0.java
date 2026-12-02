package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;
import org.telegram.ui.o;
public final class h0 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public h0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                actionBarOverlayLayout.N = null;
                actionBarOverlayLayout.w = false;
                return;
            case 14:
                wy wyVar = (wy) obj;
                AnimatorSet animatorSet = wyVar.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    wyVar.y = null;
                    wyVar.E = (byte) 0;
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
        float f;
        byte b = this.a;
        float f2 = 0.0f;
        Object obj = this.b;
        switch (b) {
            case 0:
                i0 i0Var = (i0) obj;
                i0Var.O = null;
                i0Var.M = i0Var.N;
                i0Var.requestLayout();
                return;
            case 1:
                t1 t1Var = (t1) obj;
                ((ax8) t1Var).f0.e.c.r = false;
                FrameLayout frameLayout = t1Var.K;
                if (frameLayout.getBackground() == null) {
                    frameLayout.setBackground(t1Var.L);
                    return;
                }
                return;
            case 2:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                actionBarOverlayLayout.N = null;
                actionBarOverlayLayout.w = false;
                return;
            case 3:
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                actionBarPopupWindow$ActionBarPopupWindowLayout.n = false;
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i);
                    if (!(childAt instanceof j8)) {
                        childAt.setTranslationY(0.0f);
                        if (childAt.isEnabled()) {
                            f = 1.0f;
                        } else {
                            f = 0.5f;
                        }
                        childAt.setAlpha(f);
                    }
                }
                return;
            case 4:
                ((yw2) obj).run();
                return;
            case 5:
                hb hbVar = (hb) obj;
                if (!hbVar.e) {
                    hbVar.j();
                    return;
                }
                return;
            case 6:
                HashMap hashMap = ol.l0;
                if (hashMap != null) {
                    hashMap.remove((Window) obj);
                    return;
                }
                return;
            case 7:
                dn dnVar = (dn) obj;
                dnVar.d = null;
                dnVar.b.clear();
                return;
            case 8:
                AnimatedPhoneNumberEditText animatedPhoneNumberEditText = (AnimatedPhoneNumberEditText) obj;
                animatedPhoneNumberEditText.T1 = null;
                animatedPhoneNumberEditText.R1.clear();
                return;
            case 9:
                super.onAnimationEnd(animator);
                tn tnVar = (tn) obj;
                tnVar.b();
                tnVar.o = null;
                tnVar.j = 0.0f;
                tnVar.m = 0.0f;
                tnVar.l = 0.0f;
                tnVar.k = 0.0f;
                tnVar.r = 0.0f;
                tnVar.q = 0.0f;
                tnVar.invalidateSelf();
                Runnable runnable = tnVar.c0;
                if (runnable != null) {
                    runnable.run();
                }
                tnVar.t = null;
                CharSequence charSequence = tnVar.u;
                if (charSequence != null) {
                    tnVar.t(charSequence, true, tnVar.v);
                    tnVar.u = null;
                    tnVar.v = false;
                    return;
                }
                c1 c1Var = tnVar.J;
                if (c1Var != null) {
                    c1Var.run();
                    return;
                }
                return;
            case 10:
                qs qsVar = (qs) obj;
                Button button = qsVar.n;
                e19 e19Var = qsVar.f;
                if (button == e19Var) {
                    qsVar.e.setVisibility(4);
                    return;
                } else {
                    e19Var.setVisibility(4);
                    return;
                }
            case 11:
                super.onAnimationEnd(animator);
                pt ptVar = (pt) obj;
                if (ptVar != null) {
                    ptVar.run();
                    return;
                }
                return;
            case 12:
                o oVar = (o) obj;
                Runnable runnable2 = oVar.b0;
                if (runnable2 != null) {
                    runnable2.run();
                    oVar.b0 = null;
                    return;
                }
                return;
            case 13:
                ex exVar = (ex) obj;
                exVar.x = 1.0f;
                exVar.A();
                exVar.u();
                exVar.r();
                exVar.a.e();
                return;
            case 14:
                wy wyVar = (wy) obj;
                AnimatorSet animatorSet = wyVar.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    wyVar.y = null;
                    wyVar.E = (byte) 0;
                    ol.d3(new c1(this, (byte) 27));
                }
                es7.e().k(100, 512);
                return;
            case 15:
                ty tyVar = (ty) obj;
                AnimatorSet animatorSet2 = tyVar.c;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    tyVar.c = null;
                }
                es7.e().k(100, 512);
                return;
            case 16:
                af0 af0Var = (af0) obj;
                af0Var.setVisibility(8);
                af0Var.setImageDrawable(null);
                af0Var.setAlpha(1.0f);
                return;
            case 17:
                lc0 lc0Var = (lc0) ((xb0) obj).i1;
                lc0Var.f = false;
                lc0Var.e.setVisibility(8);
                return;
            case 18:
                ((pc0) obj).setVisibility(8);
                return;
            case 19:
                sc0 sc0Var = (sc0) obj;
                sc0Var.c = false;
                sc0Var.invalidate();
                return;
            case 20:
                fd0 fd0Var = (fd0) obj;
                if (fd0Var.f != null) {
                    fd0Var.e = 1.0f;
                    fd0Var.k();
                    if (fd0Var.g) {
                        fd0Var.g = false;
                        Runnable runnable3 = fd0Var.j;
                        if (runnable3 != null) {
                            runnable3.run();
                        }
                    }
                    fd0Var.d();
                }
                fd0Var.f = null;
                return;
            case 21:
                super.onAnimationEnd(animator);
                mg0 mg0Var = (mg0) obj;
                if (!mg0Var.j1) {
                    mg0Var.v0 = false;
                    mg0Var.u0.setVisibility(8);
                    mg0Var.invalidate();
                }
                mg0Var.g0 = false;
                return;
            case 22:
                jn0 jn0Var = (jn0) obj;
                jn0Var.b = 1.0f;
                jn0Var.invalidate();
                return;
            case 23:
                ((ip0) obj).i0.setVisibility(8);
                return;
            case 24:
                super.onAnimationEnd(animator);
                ((tp0) obj).x = null;
                return;
            case 25:
                xp0 xp0Var = (xp0) obj;
                xp0Var.setVisibility(8);
                xp0Var.a = null;
                return;
            case 26:
                ((ow0) obj).s.setVisibility(8);
                return;
            case 27:
                ((ux0) obj).F.setVisibility(8);
                return;
            case 28:
                wy0 wy0Var = (wy0) obj;
                if (wy0Var.G == animator) {
                    wy0Var.H = wy0Var.I;
                    Iterator it = wy0Var.J.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    return;
                }
                return;
            default:
                ez0 ez0Var = (ez0) obj;
                wy0 wy0Var2 = ez0Var.a;
                if (wy0Var2 != null) {
                    wy0Var2.b = true;
                    wy0Var2.invalidate();
                }
                if (ez0Var.V) {
                    f2 = 1.0f;
                }
                ez0Var.W = f2;
                ez0Var.invalidate();
                if (!ez0Var.V) {
                    ez0Var.S.clear();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ((ax8) ((t1) obj)).f0.e.c.r = true;
                return;
            case 18:
                ((pc0) obj).setVisibility(0);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
