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
                cz czVar = (cz) obj;
                AnimatorSet animatorSet = czVar.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    czVar.y = null;
                    czVar.E = (byte) 0;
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
                ((py8) t1Var).l0.f.c.r = false;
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
                    if (!(childAt instanceof l8)) {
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
                ((dx2) obj).run();
                return;
            case 5:
                jb jbVar = (jb) obj;
                if (!jbVar.e) {
                    jbVar.j();
                    return;
                }
                return;
            case 6:
                HashMap hashMap = ul.m0;
                if (hashMap != null) {
                    hashMap.remove((Window) obj);
                    return;
                }
                return;
            case 7:
                jn jnVar = (jn) obj;
                jnVar.d = null;
                jnVar.b.clear();
                return;
            case 8:
                AnimatedPhoneNumberEditText animatedPhoneNumberEditText = (AnimatedPhoneNumberEditText) obj;
                animatedPhoneNumberEditText.T1 = null;
                animatedPhoneNumberEditText.R1.clear();
                return;
            case 9:
                super.onAnimationEnd(animator);
                zn znVar = (zn) obj;
                znVar.b();
                znVar.o = null;
                znVar.j = 0.0f;
                znVar.m = 0.0f;
                znVar.l = 0.0f;
                znVar.k = 0.0f;
                znVar.r = 0.0f;
                znVar.q = 0.0f;
                znVar.invalidateSelf();
                Runnable runnable = znVar.c0;
                if (runnable != null) {
                    runnable.run();
                }
                znVar.t = null;
                CharSequence charSequence = znVar.u;
                if (charSequence != null) {
                    znVar.t(charSequence, true, znVar.v);
                    znVar.u = null;
                    znVar.v = false;
                    return;
                }
                c1 c1Var = znVar.J;
                if (c1Var != null) {
                    c1Var.run();
                    return;
                }
                return;
            case 10:
                ws wsVar = (ws) obj;
                Button button = wsVar.n;
                u29 u29Var = wsVar.f;
                if (button == u29Var) {
                    wsVar.e.setVisibility(4);
                    return;
                } else {
                    u29Var.setVisibility(4);
                    return;
                }
            case 11:
                super.onAnimationEnd(animator);
                vt vtVar = (vt) obj;
                if (vtVar != null) {
                    vtVar.run();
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
                kx kxVar = (kx) obj;
                kxVar.x = 1.0f;
                kxVar.A();
                kxVar.s();
                kxVar.r();
                kxVar.a.e();
                return;
            case 14:
                cz czVar = (cz) obj;
                AnimatorSet animatorSet = czVar.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    czVar.y = null;
                    czVar.E = (byte) 0;
                    ul.e3(new c1(this, (byte) 27));
                }
                yt7.e().k(102, 512);
                return;
            case 15:
                zy zyVar = (zy) obj;
                AnimatorSet animatorSet2 = zyVar.c;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    zyVar.c = null;
                }
                yt7.e().k(102, 512);
                return;
            case 16:
                gf0 gf0Var = (gf0) obj;
                gf0Var.setVisibility(8);
                gf0Var.setImageDrawable(null);
                gf0Var.setAlpha(1.0f);
                return;
            case 17:
                rc0 rc0Var = (rc0) ((dc0) obj).i1;
                rc0Var.f = false;
                rc0Var.e.setVisibility(8);
                return;
            case 18:
                ((vc0) obj).setVisibility(8);
                return;
            case 19:
                yc0 yc0Var = (yc0) obj;
                yc0Var.c = false;
                yc0Var.invalidate();
                return;
            case 20:
                ld0 ld0Var = (ld0) obj;
                if (ld0Var.f != null) {
                    ld0Var.e = 1.0f;
                    ld0Var.k();
                    if (ld0Var.g) {
                        ld0Var.g = false;
                        Runnable runnable3 = ld0Var.j;
                        if (runnable3 != null) {
                            runnable3.run();
                        }
                    }
                    ld0Var.d();
                }
                ld0Var.f = null;
                return;
            case 21:
                super.onAnimationEnd(animator);
                sg0 sg0Var = (sg0) obj;
                if (!sg0Var.j1) {
                    sg0Var.v0 = false;
                    sg0Var.u0.setVisibility(8);
                    sg0Var.invalidate();
                }
                sg0Var.g0 = false;
                return;
            case 22:
                pn0 pn0Var = (pn0) obj;
                pn0Var.b = 1.0f;
                pn0Var.invalidate();
                return;
            case 23:
                ((op0) obj).i0.setVisibility(8);
                return;
            case 24:
                super.onAnimationEnd(animator);
                ((zp0) obj).x = null;
                return;
            case 25:
                dq0 dq0Var = (dq0) obj;
                dq0Var.setVisibility(8);
                dq0Var.a = null;
                return;
            case 26:
                ((uw0) obj).s.setVisibility(8);
                return;
            case 27:
                ((ay0) obj).F.setVisibility(8);
                return;
            case 28:
                cz0 cz0Var = (cz0) obj;
                if (cz0Var.G == animator) {
                    cz0Var.H = cz0Var.I;
                    Iterator it = cz0Var.J.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    return;
                }
                return;
            default:
                kz0 kz0Var = (kz0) obj;
                cz0 cz0Var2 = kz0Var.a;
                if (cz0Var2 != null) {
                    cz0Var2.b = true;
                    cz0Var2.invalidate();
                }
                if (kz0Var.V) {
                    f2 = 1.0f;
                }
                kz0Var.W = f2;
                kz0Var.invalidate();
                if (!kz0Var.V) {
                    kz0Var.S.clear();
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
                ((py8) ((t1) obj)).l0.f.c.r = true;
                return;
            case 18:
                ((vc0) obj).setVisibility(0);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
