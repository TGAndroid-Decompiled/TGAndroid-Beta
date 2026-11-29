package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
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
        switch (this.a) {
            case 2:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.b;
                actionBarOverlayLayout.N = null;
                actionBarOverlayLayout.w = false;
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
                ((fu8) t1Var).f0.e.c.r = false;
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
                ((hw2) obj).run();
                return;
            case 5:
                hb hbVar = (hb) obj;
                if (!hbVar.e) {
                    hbVar.j();
                    return;
                }
                return;
            case 6:
                jc jcVar = (jc) obj;
                if (jcVar.d == animator) {
                    jcVar.d = null;
                    jcVar.a();
                    return;
                }
                return;
            case 7:
                ((sc) obj).h = 0.0f;
                return;
            case 8:
                HashMap hashMap = hm.l0;
                if (hashMap != null) {
                    hashMap.remove((Window) obj);
                    return;
                }
                return;
            case 9:
                rn rnVar = (rn) obj;
                rnVar.d = null;
                rnVar.b.clear();
                return;
            case 10:
                AnimatedPhoneNumberEditText animatedPhoneNumberEditText = (AnimatedPhoneNumberEditText) obj;
                animatedPhoneNumberEditText.T1 = null;
                animatedPhoneNumberEditText.R1.clear();
                return;
            case 11:
                super.onAnimationEnd(animator);
                io ioVar = (io) obj;
                ioVar.b();
                ioVar.o = null;
                ioVar.j = 0.0f;
                ioVar.m = 0.0f;
                ioVar.l = 0.0f;
                ioVar.k = 0.0f;
                ioVar.r = 0.0f;
                ioVar.q = 0.0f;
                ioVar.invalidateSelf();
                Runnable runnable = ioVar.c0;
                if (runnable != null) {
                    runnable.run();
                }
                ioVar.t = null;
                CharSequence charSequence = ioVar.u;
                if (charSequence != null) {
                    ioVar.t(charSequence, true, ioVar.v);
                    ioVar.u = null;
                    ioVar.v = false;
                    return;
                }
                c1 c1Var = ioVar.J;
                if (c1Var != null) {
                    c1Var.run();
                    return;
                }
                return;
            case 12:
                et etVar = (et) obj;
                Button button = etVar.n;
                jy8 jy8Var = etVar.f;
                if (button == jy8Var) {
                    etVar.e.setVisibility(4);
                    return;
                } else {
                    jy8Var.setVisibility(4);
                    return;
                }
            case 13:
                super.onAnimationEnd(animator);
                du duVar = (du) obj;
                if (duVar != null) {
                    duVar.run();
                    return;
                }
                return;
            case 14:
                o oVar = (o) obj;
                Runnable runnable2 = oVar.b0;
                if (runnable2 != null) {
                    runnable2.run();
                    oVar.b0 = null;
                    return;
                }
                return;
            case 15:
                sx sxVar = (sx) obj;
                sxVar.x = 1.0f;
                sxVar.A();
                sxVar.u();
                sxVar.r();
                sxVar.a.e();
                return;
            case 16:
                df0 df0Var = (df0) obj;
                df0Var.setVisibility(8);
                df0Var.setImageDrawable(null);
                df0Var.setAlpha(1.0f);
                return;
            case 17:
                oc0 oc0Var = (oc0) ((ac0) obj).m1;
                oc0Var.f = false;
                oc0Var.e.setVisibility(8);
                return;
            case 18:
                ((sc0) obj).setVisibility(8);
                return;
            case 19:
                vc0 vc0Var = (vc0) obj;
                vc0Var.c = false;
                vc0Var.invalidate();
                return;
            case 20:
                id0 id0Var = (id0) obj;
                if (id0Var.f != null) {
                    id0Var.e = 1.0f;
                    id0Var.k();
                    if (id0Var.g) {
                        id0Var.g = false;
                        Runnable runnable3 = id0Var.j;
                        if (runnable3 != null) {
                            runnable3.run();
                        }
                    }
                    id0Var.d();
                }
                id0Var.f = null;
                return;
            case 21:
                super.onAnimationEnd(animator);
                pg0 pg0Var = (pg0) obj;
                if (!pg0Var.j1) {
                    pg0Var.v0 = false;
                    pg0Var.u0.setVisibility(8);
                    pg0Var.invalidate();
                }
                pg0Var.g0 = false;
                return;
            case 22:
                mn0 mn0Var = (mn0) obj;
                mn0Var.b = 1.0f;
                mn0Var.invalidate();
                return;
            case 23:
                ((lp0) obj).i0.setVisibility(8);
                return;
            case 24:
                super.onAnimationEnd(animator);
                ((wp0) obj).x = null;
                return;
            case 25:
                aq0 aq0Var = (aq0) obj;
                aq0Var.setVisibility(8);
                aq0Var.a = null;
                return;
            case 26:
                ((qw0) obj).s.setVisibility(8);
                return;
            case 27:
                ((wx0) obj).F.setVisibility(8);
                return;
            case 28:
                yy0 yy0Var = (yy0) obj;
                if (yy0Var.G == animator) {
                    yy0Var.H = yy0Var.I;
                    Iterator it = yy0Var.J.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    return;
                }
                return;
            default:
                gz0 gz0Var = (gz0) obj;
                yy0 yy0Var2 = gz0Var.a;
                if (yy0Var2 != null) {
                    yy0Var2.b = true;
                    yy0Var2.invalidate();
                }
                if (gz0Var.V) {
                    f2 = 1.0f;
                }
                gz0Var.W = f2;
                gz0Var.invalidate();
                if (!gz0Var.V) {
                    gz0Var.S.clear();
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
                ((fu8) ((t1) obj)).f0.e.c.r = true;
                return;
            case 18:
                ((sc0) obj).setVisibility(0);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
