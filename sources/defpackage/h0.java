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
                ((wt8) t1Var).f0.e.c.r = false;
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
                ((kv2) obj).run();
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
                es esVar = (es) obj;
                Button button = esVar.n;
                ay8 ay8Var = esVar.f;
                if (button == ay8Var) {
                    esVar.e.setVisibility(4);
                    return;
                } else {
                    ay8Var.setVisibility(4);
                    return;
                }
            case 11:
                super.onAnimationEnd(animator);
                ct ctVar = (ct) obj;
                if (ctVar != null) {
                    ctVar.run();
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
                sw swVar = (sw) obj;
                swVar.x = 1.0f;
                swVar.A();
                swVar.t();
                swVar.r();
                swVar.a.e();
                return;
            case 14:
                de0 de0Var = (de0) obj;
                de0Var.setVisibility(8);
                de0Var.setImageDrawable(null);
                de0Var.setAlpha(1.0f);
                return;
            case 15:
                ob0 ob0Var = (ob0) ((ab0) obj).m1;
                ob0Var.f = false;
                ob0Var.e.setVisibility(8);
                return;
            case 16:
                ((sb0) obj).setVisibility(8);
                return;
            case 17:
                vb0 vb0Var = (vb0) obj;
                vb0Var.c = false;
                vb0Var.invalidate();
                return;
            case 18:
                ic0 ic0Var = (ic0) obj;
                if (ic0Var.f != null) {
                    ic0Var.e = 1.0f;
                    ic0Var.k();
                    if (ic0Var.g) {
                        ic0Var.g = false;
                        Runnable runnable3 = ic0Var.j;
                        if (runnable3 != null) {
                            runnable3.run();
                        }
                    }
                    ic0Var.d();
                }
                ic0Var.f = null;
                return;
            case 19:
                super.onAnimationEnd(animator);
                pf0 pf0Var = (pf0) obj;
                if (!pf0Var.j1) {
                    pf0Var.v0 = false;
                    pf0Var.u0.setVisibility(8);
                    pf0Var.invalidate();
                }
                pf0Var.g0 = false;
                return;
            case 20:
                mm0 mm0Var = (mm0) obj;
                mm0Var.b = 1.0f;
                mm0Var.invalidate();
                return;
            case 21:
                ((lo0) obj).i0.setVisibility(8);
                return;
            case 22:
                super.onAnimationEnd(animator);
                ((wo0) obj).x = null;
                return;
            case 23:
                ap0 ap0Var = (ap0) obj;
                ap0Var.setVisibility(8);
                ap0Var.a = null;
                return;
            case 24:
                ((rv0) obj).s.setVisibility(8);
                return;
            case 25:
                ((xw0) obj).F.setVisibility(8);
                return;
            case 26:
                zx0 zx0Var = (zx0) obj;
                if (zx0Var.G == animator) {
                    zx0Var.H = zx0Var.I;
                    Iterator it = zx0Var.J.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    return;
                }
                return;
            case 27:
                hy0 hy0Var = (hy0) obj;
                zx0 zx0Var2 = hy0Var.a;
                if (zx0Var2 != null) {
                    zx0Var2.b = true;
                    zx0Var2.invalidate();
                }
                if (hy0Var.V) {
                    f2 = 1.0f;
                }
                hy0Var.W = f2;
                hy0Var.invalidate();
                if (!hy0Var.V) {
                    hy0Var.S.clear();
                    return;
                }
                return;
            case 28:
            default:
                super.onAnimationEnd(animator);
                return;
            case 29:
                ((na1) obj).x = null;
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ((wt8) ((t1) obj)).f0.e.c.r = true;
                return;
            case 16:
                ((sb0) obj).setVisibility(0);
                return;
            case 28:
                l81 l81Var = (l81) obj;
                for (int i = 0; i < l81Var.b.getChildCount(); i++) {
                    int i2 = l81Var.Q;
                    int i3 = l81Var.R;
                    int i4 = i81.E;
                    ((i81) l81Var.b.getChildAt(i)).c(i2, i3);
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
