package defpackage;

import android.animation.AnimatorSet;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.reflect.Field;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ProfileActivity;
public final class gc implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final Object b;

    public gc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean onPreDraw() {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        a aVar;
        Object[] objArr;
        boolean z;
        oo9 oo9Var;
        za zaVar;
        boolean z2;
        h7 h7Var;
        h7 h7Var2;
        h7 h7Var3;
        csd csdVar;
        csd csdVar2;
        csd csdVar3;
        byte b = this.a;
        q82 q82Var = null;
        boolean z3 = false;
        int i = 0;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        boolean z4 = false;
        z3 = false;
        float f = 0.0f;
        Object obj = this.b;
        switch (b) {
            case 0:
                hc hcVar = (hc) obj;
                View view = hcVar.b;
                int[] iArr = hcVar.r;
                view.getLocationInWindow(iArr);
                int i2 = iArr[1];
                if (i2 != hcVar.s) {
                    hcVar.s = i2;
                    w4b w4bVar = hcVar.c;
                    if (w4bVar.d != null && (actionBarPopupWindow$ActionBarPopupWindowLayout = w4bVar.f) != null && actionBarPopupWindow$ActionBarPopupWindowLayout.getParent() == w4bVar && w4bVar.getWidth() != 0) {
                        w4bVar.onMeasure(View.MeasureSpec.makeMeasureSpec(w4bVar.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(w4bVar.getHeight(), 1073741824));
                        w4bVar.onLayout(false, w4bVar.getLeft(), w4bVar.getTop(), w4bVar.getRight(), w4bVar.getBottom());
                        w4bVar.invalidate();
                    }
                }
                return true;
            case 1:
                qe qeVar = (qe) obj;
                if (qeVar.w.H0 != null && qeVar.a()) {
                    qeVar.invalidate();
                }
                return true;
            case 2:
                cf cfVar = (cf) obj;
                if (cfVar.h != null) {
                    ViewTreeObserver viewTreeObserver = cfVar.g.getViewTreeObserver();
                    if (viewTreeObserver.isAlive()) {
                        viewTreeObserver.removeOnPreDrawListener(cfVar.h);
                    }
                    cfVar.h = null;
                    cfVar.g = null;
                }
                AnimatorSet d = cfVar.d(1.0f, 1.0f, null);
                cfVar.a = d;
                d.start();
                cfVar.q();
                return true;
            case 3:
                aVar = ((e) ((uu1) obj).d).actionBar;
                aVar.invalidate();
                return true;
            case 4:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                float f2 = ChatActivityEnterView.s9;
                qz1 qz1Var = chatActivityEnterView.j2;
                mz1 mz1Var = chatActivityEnterView.i1;
                if (mz1Var != null && mz1Var.getVisibility() == 0) {
                    objArr = 1;
                } else {
                    objArr = null;
                }
                if (objArr == null || chatActivityEnterView.x3) {
                    chatActivityEnterView.q7 = false;
                }
                nt3 nt3Var = chatActivityEnterView.m1;
                if ((nt3Var == null || !nt3Var.q()) && !chatActivityEnterView.q7 && (chatActivityEnterView.x3 || (chatActivityEnterView.n <= 0.0f && (objArr != null || chatActivityEnterView.p7)))) {
                    z = true;
                } else {
                    z = false;
                }
                if (chatActivityEnterView.p7 != z && chatActivityEnterView.j7 != null) {
                    chatActivityEnterView.p7 = z;
                    chatActivityEnterView.v2();
                    chatActivityEnterView.requestLayout();
                }
                if (chatActivityEnterView.W0()) {
                    float e = chatActivityEnterView.n7.e(!chatActivityEnterView.p7);
                    go goVar = chatActivityEnterView.m7;
                    nt3 nt3Var2 = chatActivityEnterView.m1;
                    if (nt3Var2 != null && nt3Var2.q()) {
                        z3 = true;
                    }
                    float e2 = goVar.e(z3);
                    float max = Math.max(Math.min(Math.min(1.0f, chatActivityEnterView.n), e), e2);
                    float max2 = Math.max(Math.min(chatActivityEnterView.h, e), e2);
                    yc ycVar = chatActivityEnterView.j7;
                    xc xcVar = ycVar.d;
                    xcVar.setScaleX(max2);
                    xcVar.setScaleY(max2);
                    ycVar.setAlpha(max);
                    if (qz1Var != null && (qz1Var.getAlpha() != max || qz1Var.getScaleX() != max2 || qz1Var.getScaleY() != max2)) {
                        qz1Var.animate().cancel();
                        chatActivityEnterView.n2 = max;
                        qz1Var.setAlpha(max);
                        qz1Var.setScaleX(max2);
                        qz1Var.setScaleY(max2);
                    }
                }
                return true;
            case 5:
                t42 t42Var = (t42) obj;
                n00 n00Var = t42Var.i3;
                t42Var.S();
                if (t42Var.K1 != null) {
                    if (n00Var.j != t42Var.c4) {
                        t42Var.t1();
                    }
                    t42Var.C(n00Var);
                }
                RectF rectF = t42Var.r4;
                RectF rectF2 = t42Var.s4;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = t42Var.s1;
                if (chatAttachAlertPhotoLayout != null) {
                    q82Var = chatAttachAlertPhotoLayout.T;
                }
                if (chatAttachAlertPhotoLayout != null && q82Var != null && !t42Var.o1 && n00Var.x && t42Var.K1 == chatAttachAlertPhotoLayout && t42Var.L1 == null && !n00Var.m && !chatAttachAlertPhotoLayout.k1 && chatAttachAlertPhotoLayout.getVisibility() == 0 && chatAttachAlertPhotoLayout.getAlpha() == 1.0f && chatAttachAlertPhotoLayout.getTranslationX() == 0.0f && chatAttachAlertPhotoLayout.getScaleX() == 1.0f && chatAttachAlertPhotoLayout.getScaleY() == 1.0f && q82Var.getVisibility() == 0 && q82Var.getAlpha() == 1.0f && q82Var.getTranslationX() == 0.0f && q82Var.getScaleX() == 1.0f && q82Var.getScaleY() == 1.0f && q82Var.getWidth() > 0 && q82Var.getHeight() > 0 && !q82Var.f1()) {
                    z4 = true;
                }
                if (z4) {
                    float x = q82Var.getX() + chatAttachAlertPhotoLayout.getX();
                    float y = chatAttachAlertPhotoLayout.getY() + q82Var.getY();
                    rectF2.set(x + 1.0f, n00Var.u + an.M(24.0f) + 1.0f, (x + q82Var.getWidth()) - 1.0f, (q82Var.getHeight() + y) - 1.0f);
                    z4 = !rectF2.isEmpty();
                    f = y;
                }
                if (z4 != t42Var.t4 || (z4 && !rectF2.equals(rectF))) {
                    t42Var.t4 = z4;
                    if (z4) {
                        rectF.set(rectF2);
                        t42Var.u4 = ((rectF.top - 1.0f) - f) - 1.0f;
                    } else {
                        t42Var.u4 = Float.NaN;
                    }
                    t42Var.d.invalidate();
                    if (q82Var != null) {
                        q82Var.invalidate();
                    }
                }
                return true;
            case 6:
                a82 a82Var = (a82) obj;
                n72 n72Var = a82Var.d.l2;
                if (n72Var != null) {
                    f = n72Var.d;
                }
                if (f != a82Var.U0) {
                    a82Var.U0 = f;
                    a82Var.x0();
                }
                return true;
            case 7:
                Field field = EditTextBoldCursor.I1;
                rt4 rt4Var = ((EditTextBoldCursor) obj).c1;
                if (rt4Var != null) {
                    rt4Var.c();
                }
                return true;
            case 8:
                ((u66) obj).invalidate();
                return true;
            case 9:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF3 = ProfileActivity.o7;
                profileActivity.r4();
                profileActivity.s4();
                return true;
            case 10:
                k3b k3bVar = (k3b) obj;
                if (k3bVar.a && k3bVar.b > 0) {
                    k3bVar.f("PRE_DRAW_BEFORE", null, 0, 0, true);
                }
                k3bVar.s();
                if (k3bVar.k0 && (oo9Var = k3bVar.I) != null && !oo9Var.g0()) {
                    float p = k3bVar.p();
                    if (!Float.isInfinite(p)) {
                        k3bVar.k0 = false;
                        k3bVar.u(k3bVar.I, Math.round(p - k3bVar.b0));
                        k3bVar.C();
                    }
                }
                if (k3bVar.a && k3bVar.b > 0) {
                    k3bVar.f("PRE_DRAW_AFTER", null, 0, 0, true);
                    k3bVar.b--;
                    k3bVar.c++;
                }
                return true;
            case 11:
                ((elb) obj).B0();
                return true;
            case 12:
                pxe pxeVar = (pxe) ((mtd) obj).b;
                if (pxeVar.J) {
                    pxeVar.l1();
                }
                return true;
            case 13:
                dxe dxeVar = (dxe) obj;
                pxe pxeVar2 = dxeVar.e;
                if (pxeVar2.i0 != null && (zaVar = pxeVar2.a) != null) {
                    if (pxeVar2.z0 && !zaVar.canScrollVertically(1)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (pxeVar2.k0 != z2) {
                        pxeVar2.k0 = z2;
                        pxeVar2.i0.animate().cancel();
                        pj6 pj6Var = pxeVar2.i0;
                        if (z2) {
                            pj6Var.setVisibility(0);
                            pxeVar2.i0.animate().alpha(1.0f).setDuration(180L).setInterpolator(d93.g).start();
                        } else {
                            pj6Var.setAlpha(0.0f);
                            pxeVar2.i0.setVisibility(4);
                        }
                    }
                }
                pxeVar2.t1();
                View m = pxeVar2.a.i3.m(pxeVar2.h);
                if (m != null) {
                    f = m.getY();
                    i = m.getHeight();
                }
                if (m != dxeVar.a || f != dxeVar.b || i != dxeVar.c) {
                    dxeVar.a = m;
                    dxeVar.b = f;
                    dxeVar.c = i;
                    pxeVar2.m1();
                }
                return true;
            case 14:
                uze uzeVar = (uze) obj;
                cye cyeVar = uzeVar.c;
                float cardRotationX = cyeVar.getCardRotationX();
                float cardRotationY = cyeVar.getCardRotationY();
                if (cardRotationX != uzeVar.e0 || cardRotationY != uzeVar.f0) {
                    uzeVar.e0 = cardRotationX;
                    uzeVar.f0 = cardRotationY;
                    uzeVar.P.invalidate();
                }
                return true;
            case 15:
                c1f c1fVar = (c1f) ((h7) obj).c;
                h7 h7Var4 = c1fVar.x;
                if (h7Var4 != null && c1fVar.d0 != null && h7Var4.getHeight() > 0 && c1fVar.d0.getHeight() > 0) {
                    float currentActionBarHeight = a.getCurrentActionBarHeight() + c1fVar.getSimpleGlassTopInset();
                    if (c1fVar.w.getVisibility() == 0) {
                        currentActionBarHeight = Math.max(currentActionBarHeight, (c1fVar.w.getScaleY() * (c1fVar.w.getContentBottom() - c1fVar.w.getPivotY())) + c1fVar.w.getPivotY() + c1fVar.w.getY());
                    }
                    float max3 = Math.max(0.0f, Math.min(c1fVar.fragmentView.getHeight() - c1fVar.fragmentView.getPaddingBottom(), c1fVar.d0.getY()) - currentActionBarHeight);
                    float min = Math.min(1.0f, Math.max(0.0f, max3 - (Math.min(an.M(12.0f), max3 / 4.0f) * 2.0f)) / c1fVar.x.getHeight());
                    c1fVar.x.setPivotX(h7Var.getWidth() / 2.0f);
                    c1fVar.x.setPivotY(h7Var2.getHeight() / 2.0f);
                    c1fVar.x.setScaleX(min);
                    c1fVar.x.setScaleY(min);
                    c1fVar.x.setTranslationY((((max3 / 2.0f) + currentActionBarHeight) - h7Var3.getTop()) - (c1fVar.x.getHeight() / 2.0f));
                }
                if (c1fVar.e0 != null || c1fVar.f0 < 1.0f) {
                    c1fVar.O0();
                }
                return true;
            default:
                r1f r1fVar = (r1f) obj;
                csd csdVar4 = r1fVar.n;
                if (csdVar4 != null && r1fVar.I != null && csdVar4.getHeight() > 0 && r1fVar.I.getHeight() > 0) {
                    float max4 = Math.max(a.getCurrentActionBarHeight() + r1fVar.getSimpleGlassTopInset(), r1fVar.r.getY() + r1fVar.r.getHeight());
                    float max5 = Math.max(0.0f, Math.min(r1fVar.fragmentView.getHeight() - r1fVar.fragmentView.getPaddingBottom(), r1fVar.I.getY()) - max4);
                    float min2 = Math.min(1.0f, Math.max(0.0f, max5 - (Math.min(an.M(12.0f), max5 / 4.0f) * 2.0f)) / r1fVar.n.getHeight());
                    r1fVar.n.setPivotX(csdVar.getWidth() / 2.0f);
                    r1fVar.n.setPivotY(csdVar2.getHeight() / 2.0f);
                    r1fVar.n.setScaleX(min2);
                    r1fVar.n.setScaleY(min2);
                    r1fVar.n.setTranslationY((((max5 / 2.0f) + max4) - csdVar3.getTop()) - (r1fVar.n.getHeight() / 2.0f));
                }
                return true;
        }
    }
}
