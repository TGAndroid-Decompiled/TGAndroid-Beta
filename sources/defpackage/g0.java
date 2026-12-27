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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;
import org.telegram.ui.o;
public final class g0 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public g0(Object obj, byte b) {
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
                actionBarOverlayLayout.Q = null;
                actionBarOverlayLayout.w = false;
                return;
            case 16:
                m00 m00Var = (m00) obj;
                AnimatorSet animatorSet = m00Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    m00Var.y = null;
                    m00Var.H = (byte) 0;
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
        Object obj = this.b;
        switch (b) {
            case 0:
                h0 h0Var = (h0) obj;
                h0Var.R = null;
                h0Var.P = h0Var.Q;
                h0Var.requestLayout();
                return;
            case 1:
                s1 s1Var = (s1) obj;
                ((v89) s1Var).i0.e.c.r = false;
                FrameLayout frameLayout = s1Var.N;
                if (frameLayout.getBackground() == null) {
                    frameLayout.setBackground(s1Var.O);
                    return;
                }
                return;
            case 2:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                actionBarOverlayLayout.Q = null;
                actionBarOverlayLayout.w = false;
                return;
            case 3:
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                actionBarPopupWindow$ActionBarPopupWindowLayout.n = false;
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i);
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
                ((sz2) obj).run();
                return;
            case 5:
                kb kbVar = (kb) obj;
                if (!kbVar.e) {
                    kbVar.j();
                    return;
                }
                return;
            case 6:
                mc mcVar = (mc) obj;
                if (mcVar.d == animator) {
                    mcVar.d = null;
                    mcVar.a();
                    return;
                }
                return;
            case 7:
                ((wc) obj).h = 0.0f;
                return;
            case 8:
                HashMap hashMap = an.m0;
                if (hashMap != null) {
                    hashMap.remove((Window) obj);
                    return;
                }
                return;
            case 9:
                qo qoVar = (qo) obj;
                qoVar.d = null;
                qoVar.b.clear();
                return;
            case 10:
                AnimatedPhoneNumberEditText animatedPhoneNumberEditText = (AnimatedPhoneNumberEditText) obj;
                animatedPhoneNumberEditText.W1 = null;
                animatedPhoneNumberEditText.U1.clear();
                return;
            case 11:
                super.onAnimationEnd(animator);
                hp hpVar = (hp) obj;
                hpVar.b();
                hpVar.o = null;
                hpVar.j = 0.0f;
                hpVar.m = 0.0f;
                hpVar.l = 0.0f;
                hpVar.k = 0.0f;
                hpVar.r = 0.0f;
                hpVar.q = 0.0f;
                hpVar.invalidateSelf();
                Runnable runnable = hpVar.c0;
                if (runnable != null) {
                    runnable.run();
                }
                hpVar.t = null;
                CharSequence charSequence = hpVar.u;
                if (charSequence != null) {
                    hpVar.t(charSequence, true, hpVar.v);
                    hpVar.u = null;
                    hpVar.v = false;
                    return;
                }
                zo zoVar = hpVar.J;
                if (zoVar != null) {
                    zoVar.run();
                    return;
                }
                return;
            case 12:
                du duVar = (du) obj;
                Button button = duVar.n;
                id9 id9Var = duVar.f;
                if (button == id9Var) {
                    duVar.e.setVisibility(4);
                    return;
                } else {
                    id9Var.setVisibility(4);
                    return;
                }
            case 13:
                super.onAnimationEnd(animator);
                cv cvVar = (cv) obj;
                if (cvVar != null) {
                    cvVar.run();
                    return;
                }
                return;
            case 14:
                o oVar = (o) obj;
                Runnable runnable2 = oVar.e0;
                if (runnable2 != null) {
                    runnable2.run();
                    oVar.e0 = null;
                    return;
                }
                return;
            case 15:
                qy qyVar = (qy) obj;
                qyVar.x = 1.0f;
                qyVar.A();
                qyVar.u();
                qyVar.r();
                qyVar.a.e();
                return;
            case 16:
                m00 m00Var = (m00) obj;
                AnimatorSet animatorSet = m00Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    m00Var.y = null;
                    m00Var.H = (byte) 0;
                    an.h3(new f00(this, (byte) 0));
                }
                e38.e().k(102, 512);
                return;
            case 17:
                j00 j00Var = (j00) obj;
                AnimatorSet animatorSet2 = j00Var.c;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    j00Var.c = null;
                }
                e38.e().k(102, 512);
                return;
            case 18:
                vg0 vg0Var = (vg0) obj;
                vg0Var.setVisibility(8);
                vg0Var.setImageDrawable(null);
                vg0Var.setAlpha(1.0f);
                return;
            case 19:
                ge0 ge0Var = (ge0) ((td0) obj).l1;
                ge0Var.f = false;
                ge0Var.e.setVisibility(8);
                return;
            case 20:
                ((ke0) obj).setVisibility(8);
                return;
            case 21:
                ne0 ne0Var = (ne0) obj;
                ne0Var.c = false;
                ne0Var.invalidate();
                return;
            case 22:
                af0 af0Var = (af0) obj;
                if (af0Var.f != null) {
                    af0Var.e = 1.0f;
                    af0Var.k();
                    if (af0Var.g) {
                        af0Var.g = false;
                        Runnable runnable3 = af0Var.j;
                        if (runnable3 != null) {
                            runnable3.run();
                        }
                    }
                    af0Var.d();
                }
                af0Var.f = null;
                return;
            case 23:
                super.onAnimationEnd(animator);
                gi0 gi0Var = (gi0) obj;
                if (!gi0Var.m1) {
                    gi0Var.y0 = false;
                    gi0Var.x0.setVisibility(8);
                    gi0Var.invalidate();
                }
                gi0Var.j0 = false;
                return;
            case 24:
                ip0 ip0Var = (ip0) obj;
                ip0Var.b = 1.0f;
                ip0Var.invalidate();
                return;
            case 25:
                ((fr0) obj).l0.setVisibility(8);
                return;
            case 26:
                super.onAnimationEnd(animator);
                ((qr0) obj).x = null;
                return;
            case 27:
                ur0 ur0Var = (ur0) obj;
                ur0Var.setVisibility(8);
                ur0Var.a = null;
                return;
            case 28:
                ((hy0) obj).s.setVisibility(8);
                return;
            default:
                ((nz0) obj).I.setVisibility(8);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ((v89) ((s1) obj)).i0.e.c.r = true;
                return;
            case 20:
                ((ke0) obj).setVisibility(0);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
