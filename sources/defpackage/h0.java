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
                jy jyVar = (jy) obj;
                AnimatorSet animatorSet = jyVar.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    jyVar.y = null;
                    jyVar.E = (byte) 0;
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
                ((iw8) t1Var).f0.e.c.r = false;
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
                ((fw2) obj).run();
                return;
            case 5:
                gb gbVar = (gb) obj;
                if (!gbVar.e) {
                    gbVar.j();
                    return;
                }
                return;
            case 6:
                HashMap hashMap = gl.l0;
                if (hashMap != null) {
                    hashMap.remove((Window) obj);
                    return;
                }
                return;
            case 7:
                qm qmVar = (qm) obj;
                qmVar.d = null;
                qmVar.b.clear();
                return;
            case 8:
                AnimatedPhoneNumberEditText animatedPhoneNumberEditText = (AnimatedPhoneNumberEditText) obj;
                animatedPhoneNumberEditText.T1 = null;
                animatedPhoneNumberEditText.R1.clear();
                return;
            case 9:
                super.onAnimationEnd(animator);
                gn gnVar = (gn) obj;
                gnVar.b();
                gnVar.o = null;
                gnVar.j = 0.0f;
                gnVar.m = 0.0f;
                gnVar.l = 0.0f;
                gnVar.k = 0.0f;
                gnVar.r = 0.0f;
                gnVar.q = 0.0f;
                gnVar.invalidateSelf();
                Runnable runnable = gnVar.c0;
                if (runnable != null) {
                    runnable.run();
                }
                gnVar.t = null;
                CharSequence charSequence = gnVar.u;
                if (charSequence != null) {
                    gnVar.t(charSequence, true, gnVar.v);
                    gnVar.u = null;
                    gnVar.v = false;
                    return;
                }
                c1 c1Var = gnVar.J;
                if (c1Var != null) {
                    c1Var.run();
                    return;
                }
                return;
            case 10:
                ds dsVar = (ds) obj;
                Button button = dsVar.n;
                m09 m09Var = dsVar.f;
                if (button == m09Var) {
                    dsVar.e.setVisibility(4);
                    return;
                } else {
                    m09Var.setVisibility(4);
                    return;
                }
            case 11:
                super.onAnimationEnd(animator);
                bt btVar = (bt) obj;
                if (btVar != null) {
                    btVar.run();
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
                rw rwVar = (rw) obj;
                rwVar.x = 1.0f;
                rwVar.A();
                rwVar.u();
                rwVar.r();
                rwVar.a.e();
                return;
            case 14:
                jy jyVar = (jy) obj;
                AnimatorSet animatorSet = jyVar.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    jyVar.y = null;
                    jyVar.E = (byte) 0;
                    gl.d3(new c1(this, (byte) 27));
                }
                nr7.e().k(100, 512);
                return;
            case 15:
                gy gyVar = (gy) obj;
                AnimatorSet animatorSet2 = gyVar.c;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    gyVar.c = null;
                }
                nr7.e().k(100, 512);
                return;
            case 16:
                ne0 ne0Var = (ne0) obj;
                ne0Var.setVisibility(8);
                ne0Var.setImageDrawable(null);
                ne0Var.setAlpha(1.0f);
                return;
            case 17:
                yb0 yb0Var = (yb0) ((kb0) obj).i1;
                yb0Var.f = false;
                yb0Var.e.setVisibility(8);
                return;
            case 18:
                ((cc0) obj).setVisibility(8);
                return;
            case 19:
                fc0 fc0Var = (fc0) obj;
                fc0Var.c = false;
                fc0Var.invalidate();
                return;
            case 20:
                sc0 sc0Var = (sc0) obj;
                if (sc0Var.f != null) {
                    sc0Var.e = 1.0f;
                    sc0Var.k();
                    if (sc0Var.g) {
                        sc0Var.g = false;
                        Runnable runnable3 = sc0Var.j;
                        if (runnable3 != null) {
                            runnable3.run();
                        }
                    }
                    sc0Var.d();
                }
                sc0Var.f = null;
                return;
            case 21:
                super.onAnimationEnd(animator);
                zf0 zf0Var = (zf0) obj;
                if (!zf0Var.j1) {
                    zf0Var.v0 = false;
                    zf0Var.u0.setVisibility(8);
                    zf0Var.invalidate();
                }
                zf0Var.g0 = false;
                return;
            case 22:
                xm0 xm0Var = (xm0) obj;
                xm0Var.b = 1.0f;
                xm0Var.invalidate();
                return;
            case 23:
                ((wo0) obj).i0.setVisibility(8);
                return;
            case 24:
                super.onAnimationEnd(animator);
                ((hp0) obj).x = null;
                return;
            case 25:
                lp0 lp0Var = (lp0) obj;
                lp0Var.setVisibility(8);
                lp0Var.a = null;
                return;
            case 26:
                ((cw0) obj).s.setVisibility(8);
                return;
            case 27:
                ((ix0) obj).F.setVisibility(8);
                return;
            case 28:
                ky0 ky0Var = (ky0) obj;
                if (ky0Var.G == animator) {
                    ky0Var.H = ky0Var.I;
                    Iterator it = ky0Var.J.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    return;
                }
                return;
            default:
                sy0 sy0Var = (sy0) obj;
                ky0 ky0Var2 = sy0Var.a;
                if (ky0Var2 != null) {
                    ky0Var2.b = true;
                    ky0Var2.invalidate();
                }
                if (sy0Var.V) {
                    f2 = 1.0f;
                }
                sy0Var.W = f2;
                sy0Var.invalidate();
                if (!sy0Var.V) {
                    sy0Var.S.clear();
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
                ((iw8) ((t1) obj)).f0.e.c.r = true;
                return;
            case 18:
                ((cc0) obj).setVisibility(0);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
