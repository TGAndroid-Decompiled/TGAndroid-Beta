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
                hz hzVar = (hz) obj;
                AnimatorSet animatorSet = hzVar.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    hzVar.y = null;
                    hzVar.E = (byte) 0;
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
                ((v09) t1Var).l0.f.c.r = false;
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
                ((ty2) obj).run();
                return;
            case 5:
                kb kbVar = (kb) obj;
                if (!kbVar.e) {
                    kbVar.j();
                    return;
                }
                return;
            case 6:
                HashMap hashMap = bm.m0;
                if (hashMap != null) {
                    hashMap.remove((Window) obj);
                    return;
                }
                return;
            case 7:
                qn qnVar = (qn) obj;
                qnVar.d = null;
                qnVar.b.clear();
                return;
            case 8:
                AnimatedPhoneNumberEditText animatedPhoneNumberEditText = (AnimatedPhoneNumberEditText) obj;
                animatedPhoneNumberEditText.T1 = null;
                animatedPhoneNumberEditText.R1.clear();
                return;
            case 9:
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
                zn znVar = ioVar.J;
                if (znVar != null) {
                    znVar.run();
                    return;
                }
                return;
            case 10:
                dt dtVar = (dt) obj;
                Button button = dtVar.n;
                c59 c59Var = dtVar.f;
                if (button == c59Var) {
                    dtVar.e.setVisibility(4);
                    return;
                } else {
                    c59Var.setVisibility(4);
                    return;
                }
            case 11:
                super.onAnimationEnd(animator);
                cu cuVar = (cu) obj;
                if (cuVar != null) {
                    cuVar.run();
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
                px pxVar = (px) obj;
                pxVar.x = 1.0f;
                pxVar.A();
                pxVar.u();
                pxVar.r();
                pxVar.a.e();
                return;
            case 14:
                hz hzVar = (hz) obj;
                AnimatorSet animatorSet = hzVar.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    hzVar.y = null;
                    hzVar.E = (byte) 0;
                    bm.f3(new c1(this, (byte) 28));
                }
                uv7.e().k(102, 512);
                return;
            case 15:
                ez ezVar = (ez) obj;
                AnimatorSet animatorSet2 = ezVar.c;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    ezVar.c = null;
                }
                uv7.e().k(102, 512);
                return;
            case 16:
                mf0 mf0Var = (mf0) obj;
                mf0Var.setVisibility(8);
                mf0Var.setImageDrawable(null);
                mf0Var.setAlpha(1.0f);
                return;
            case 17:
                xc0 xc0Var = (xc0) ((kc0) obj).i1;
                xc0Var.f = false;
                xc0Var.e.setVisibility(8);
                return;
            case 18:
                ((bd0) obj).setVisibility(8);
                return;
            case 19:
                ed0 ed0Var = (ed0) obj;
                ed0Var.c = false;
                ed0Var.invalidate();
                return;
            case 20:
                rd0 rd0Var = (rd0) obj;
                if (rd0Var.f != null) {
                    rd0Var.e = 1.0f;
                    rd0Var.k();
                    if (rd0Var.g) {
                        rd0Var.g = false;
                        Runnable runnable3 = rd0Var.j;
                        if (runnable3 != null) {
                            runnable3.run();
                        }
                    }
                    rd0Var.d();
                }
                rd0Var.f = null;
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
                ((v09) ((t1) obj)).l0.f.c.r = true;
                return;
            case 18:
                ((bd0) obj).setVisibility(0);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
