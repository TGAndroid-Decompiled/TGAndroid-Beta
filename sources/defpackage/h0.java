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
                gz gzVar = (gz) obj;
                AnimatorSet animatorSet = gzVar.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    gzVar.y = null;
                    gzVar.E = (byte) 0;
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
                ((oz8) t1Var).l0.f.c.r = false;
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
                ((gx2) obj).run();
                return;
            case 5:
                jb jbVar = (jb) obj;
                if (!jbVar.e) {
                    jbVar.j();
                    return;
                }
                return;
            case 6:
                HashMap hashMap = am.m0;
                if (hashMap != null) {
                    hashMap.remove((Window) obj);
                    return;
                }
                return;
            case 7:
                pn pnVar = (pn) obj;
                pnVar.d = null;
                pnVar.b.clear();
                return;
            case 8:
                AnimatedPhoneNumberEditText animatedPhoneNumberEditText = (AnimatedPhoneNumberEditText) obj;
                animatedPhoneNumberEditText.T1 = null;
                animatedPhoneNumberEditText.R1.clear();
                return;
            case 9:
                super.onAnimationEnd(animator);
                ho hoVar = (ho) obj;
                hoVar.b();
                hoVar.o = null;
                hoVar.j = 0.0f;
                hoVar.m = 0.0f;
                hoVar.l = 0.0f;
                hoVar.k = 0.0f;
                hoVar.r = 0.0f;
                hoVar.q = 0.0f;
                hoVar.invalidateSelf();
                Runnable runnable = hoVar.c0;
                if (runnable != null) {
                    runnable.run();
                }
                hoVar.t = null;
                CharSequence charSequence = hoVar.u;
                if (charSequence != null) {
                    hoVar.t(charSequence, true, hoVar.v);
                    hoVar.u = null;
                    hoVar.v = false;
                    return;
                }
                yn ynVar = hoVar.J;
                if (ynVar != null) {
                    ynVar.run();
                    return;
                }
                return;
            case 10:
                ct ctVar = (ct) obj;
                Button button = ctVar.n;
                u39 u39Var = ctVar.f;
                if (button == u39Var) {
                    ctVar.e.setVisibility(4);
                    return;
                } else {
                    u39Var.setVisibility(4);
                    return;
                }
            case 11:
                super.onAnimationEnd(animator);
                bu buVar = (bu) obj;
                if (buVar != null) {
                    buVar.run();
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
                ox oxVar = (ox) obj;
                oxVar.x = 1.0f;
                oxVar.A();
                oxVar.s();
                oxVar.r();
                oxVar.a.e();
                return;
            case 14:
                gz gzVar = (gz) obj;
                AnimatorSet animatorSet = gzVar.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    gzVar.y = null;
                    gzVar.E = (byte) 0;
                    am.f3(new c1(this, (byte) 28));
                }
                ru7.e().k(102, 512);
                return;
            case 15:
                dz dzVar = (dz) obj;
                AnimatorSet animatorSet2 = dzVar.c;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    dzVar.c = null;
                }
                ru7.e().k(102, 512);
                return;
            case 16:
                lf0 lf0Var = (lf0) obj;
                lf0Var.setVisibility(8);
                lf0Var.setImageDrawable(null);
                lf0Var.setAlpha(1.0f);
                return;
            case 17:
                wc0 wc0Var = (wc0) ((jc0) obj).i1;
                wc0Var.f = false;
                wc0Var.e.setVisibility(8);
                return;
            case 18:
                ((ad0) obj).setVisibility(8);
                return;
            case 19:
                dd0 dd0Var = (dd0) obj;
                dd0Var.c = false;
                dd0Var.invalidate();
                return;
            case 20:
                qd0 qd0Var = (qd0) obj;
                if (qd0Var.f != null) {
                    qd0Var.e = 1.0f;
                    qd0Var.k();
                    if (qd0Var.g) {
                        qd0Var.g = false;
                        Runnable runnable3 = qd0Var.j;
                        if (runnable3 != null) {
                            runnable3.run();
                        }
                    }
                    qd0Var.d();
                }
                qd0Var.f = null;
                return;
            case 21:
                super.onAnimationEnd(animator);
                xg0 xg0Var = (xg0) obj;
                if (!xg0Var.j1) {
                    xg0Var.v0 = false;
                    xg0Var.u0.setVisibility(8);
                    xg0Var.invalidate();
                }
                xg0Var.g0 = false;
                return;
            case 22:
                vn0 vn0Var = (vn0) obj;
                vn0Var.b = 1.0f;
                vn0Var.invalidate();
                return;
            case 23:
                ((up0) obj).i0.setVisibility(8);
                return;
            case 24:
                super.onAnimationEnd(animator);
                ((fq0) obj).x = null;
                return;
            case 25:
                jq0 jq0Var = (jq0) obj;
                jq0Var.setVisibility(8);
                jq0Var.a = null;
                return;
            case 26:
                ((zw0) obj).s.setVisibility(8);
                return;
            case 27:
                ((fy0) obj).F.setVisibility(8);
                return;
            case 28:
                hz0 hz0Var = (hz0) obj;
                if (hz0Var.G == animator) {
                    hz0Var.H = hz0Var.I;
                    Iterator it = hz0Var.J.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    return;
                }
                return;
            default:
                pz0 pz0Var = (pz0) obj;
                hz0 hz0Var2 = pz0Var.a;
                if (hz0Var2 != null) {
                    hz0Var2.b = true;
                    hz0Var2.invalidate();
                }
                if (pz0Var.V) {
                    f2 = 1.0f;
                }
                pz0Var.W = f2;
                pz0Var.invalidate();
                if (!pz0Var.V) {
                    pz0Var.S.clear();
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
                ((oz8) ((t1) obj)).l0.f.c.r = true;
                return;
            case 18:
                ((ad0) obj).setVisibility(0);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
