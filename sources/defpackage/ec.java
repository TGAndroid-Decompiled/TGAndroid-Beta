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
public final class ec implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final Object b;

    public ec(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean onPreDraw() {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        a aVar;
        Object[] objArr;
        boolean z;
        ch9 ch9Var;
        xa xaVar;
        boolean z2;
        f7 f7Var;
        f7 f7Var2;
        f7 f7Var3;
        mme mmeVar;
        mme mmeVar2;
        mme mmeVar3;
        byte b = this.a;
        r62 r62Var = null;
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
                fc fcVar = (fc) obj;
                View view = fcVar.b;
                int[] iArr = fcVar.r;
                view.getLocationInWindow(iArr);
                int i2 = iArr[1];
                if (i2 != fcVar.s) {
                    fcVar.s = i2;
                    pva pvaVar = fcVar.c;
                    if (pvaVar.d != null && (actionBarPopupWindow$ActionBarPopupWindowLayout = pvaVar.f) != null && actionBarPopupWindow$ActionBarPopupWindowLayout.getParent() == pvaVar && pvaVar.getWidth() != 0) {
                        pvaVar.onMeasure(View.MeasureSpec.makeMeasureSpec(pvaVar.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(pvaVar.getHeight(), 1073741824));
                        pvaVar.onLayout(false, pvaVar.getLeft(), pvaVar.getTop(), pvaVar.getRight(), pvaVar.getBottom());
                        pvaVar.invalidate();
                    }
                }
                return true;
            case 1:
                me meVar = (me) obj;
                if (meVar.w.H0 != null && meVar.a()) {
                    meVar.invalidate();
                }
                return true;
            case 2:
                ye yeVar = (ye) obj;
                if (yeVar.h != null) {
                    ViewTreeObserver viewTreeObserver = yeVar.g.getViewTreeObserver();
                    if (viewTreeObserver.isAlive()) {
                        viewTreeObserver.removeOnPreDrawListener(yeVar.h);
                    }
                    yeVar.h = null;
                    yeVar.g = null;
                }
                AnimatorSet d = yeVar.d(1.0f, 1.0f, null);
                yeVar.a = d;
                d.start();
                yeVar.q();
                return true;
            case 3:
                aVar = ((e) ((it1) obj).d).actionBar;
                aVar.invalidate();
                return true;
            case 4:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                float f2 = ChatActivityEnterView.s9;
                wx1 wx1Var = chatActivityEnterView.j2;
                tx1 tx1Var = chatActivityEnterView.i1;
                if (tx1Var != null && tx1Var.getVisibility() == 0) {
                    objArr = 1;
                } else {
                    objArr = null;
                }
                if (objArr == null || chatActivityEnterView.x3) {
                    chatActivityEnterView.q7 = false;
                }
                nq3 nq3Var = chatActivityEnterView.m1;
                if ((nq3Var == null || !nq3Var.o()) && !chatActivityEnterView.q7 && (chatActivityEnterView.x3 || (chatActivityEnterView.n <= 0.0f && (objArr != null || chatActivityEnterView.p7)))) {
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
                    sn snVar = chatActivityEnterView.m7;
                    nq3 nq3Var2 = chatActivityEnterView.m1;
                    if (nq3Var2 != null && nq3Var2.o()) {
                        z3 = true;
                    }
                    float e2 = snVar.e(z3);
                    float max = Math.max(Math.min(Math.min(1.0f, chatActivityEnterView.n), e), e2);
                    float max2 = Math.max(Math.min(chatActivityEnterView.h, e), e2);
                    uc ucVar = chatActivityEnterView.j7;
                    tc tcVar = ucVar.d;
                    tcVar.setScaleX(max2);
                    tcVar.setScaleY(max2);
                    ucVar.setAlpha(max);
                    if (wx1Var != null && (wx1Var.getAlpha() != max || wx1Var.getScaleX() != max2 || wx1Var.getScaleY() != max2)) {
                        wx1Var.animate().cancel();
                        chatActivityEnterView.n2 = max;
                        wx1Var.setAlpha(max);
                        wx1Var.setScaleX(max2);
                        wx1Var.setScaleY(max2);
                    }
                }
                return true;
            case 5:
                w22 w22Var = (w22) obj;
                yz yzVar = w22Var.i3;
                w22Var.S();
                if (w22Var.K1 != null) {
                    if (yzVar.j != w22Var.c4) {
                        w22Var.t1();
                    }
                    w22Var.C(yzVar);
                }
                RectF rectF = w22Var.r4;
                RectF rectF2 = w22Var.s4;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.s1;
                if (chatAttachAlertPhotoLayout != null) {
                    r62Var = chatAttachAlertPhotoLayout.T;
                }
                if (chatAttachAlertPhotoLayout != null && r62Var != null && !w22Var.o1 && yzVar.x && w22Var.K1 == chatAttachAlertPhotoLayout && w22Var.L1 == null && !yzVar.m && !chatAttachAlertPhotoLayout.k1 && chatAttachAlertPhotoLayout.getVisibility() == 0 && chatAttachAlertPhotoLayout.getAlpha() == 1.0f && chatAttachAlertPhotoLayout.getTranslationX() == 0.0f && chatAttachAlertPhotoLayout.getScaleX() == 1.0f && chatAttachAlertPhotoLayout.getScaleY() == 1.0f && r62Var.getVisibility() == 0 && r62Var.getAlpha() == 1.0f && r62Var.getTranslationX() == 0.0f && r62Var.getScaleX() == 1.0f && r62Var.getScaleY() == 1.0f && r62Var.getWidth() > 0 && r62Var.getHeight() > 0 && !r62Var.f1()) {
                    z4 = true;
                }
                if (z4) {
                    float x = r62Var.getX() + chatAttachAlertPhotoLayout.getX();
                    float y = chatAttachAlertPhotoLayout.getY() + r62Var.getY();
                    rectF2.set(x + 1.0f, yzVar.u + nm.M(24.0f) + 1.0f, (x + r62Var.getWidth()) - 1.0f, (r62Var.getHeight() + y) - 1.0f);
                    z4 = !rectF2.isEmpty();
                    f = y;
                }
                if (z4 != w22Var.t4 || (z4 && !rectF2.equals(rectF))) {
                    w22Var.t4 = z4;
                    if (z4) {
                        rectF.set(rectF2);
                        w22Var.u4 = ((rectF.top - 1.0f) - f) - 1.0f;
                    } else {
                        w22Var.u4 = Float.NaN;
                    }
                    w22Var.d.invalidate();
                    if (r62Var != null) {
                        r62Var.invalidate();
                    }
                }
                return true;
            case 6:
                b62 b62Var = (b62) obj;
                o52 o52Var = b62Var.d.l2;
                if (o52Var != null) {
                    f = o52Var.d;
                }
                if (f != b62Var.U0) {
                    b62Var.U0 = f;
                    b62Var.x0();
                }
                return true;
            case 7:
                Field field = EditTextBoldCursor.I1;
                up4 up4Var = ((EditTextBoldCursor) obj).c1;
                if (up4Var != null) {
                    up4Var.c();
                }
                return true;
            case 8:
                ((d16) obj).invalidate();
                return true;
            case 9:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF3 = ProfileActivity.o7;
                profileActivity.r4();
                profileActivity.s4();
                return true;
            case 10:
                fua fuaVar = (fua) obj;
                if (fuaVar.a && fuaVar.b > 0) {
                    fuaVar.f("PRE_DRAW_BEFORE", null, 0, 0, true);
                }
                fuaVar.s();
                if (fuaVar.k0 && (ch9Var = fuaVar.I) != null && !ch9Var.g0()) {
                    float p = fuaVar.p();
                    if (!Float.isInfinite(p)) {
                        fuaVar.k0 = false;
                        fuaVar.u(fuaVar.I, Math.round(p - fuaVar.b0));
                        fuaVar.C();
                    }
                }
                if (fuaVar.a && fuaVar.b > 0) {
                    fuaVar.f("PRE_DRAW_AFTER", null, 0, 0, true);
                    fuaVar.b--;
                    fuaVar.c++;
                }
                return true;
            case 11:
                ((sbb) obj).B0();
                return true;
            case 12:
                ((y1f) obj).a();
                return true;
            case 13:
                wrf wrfVar = (wrf) ((daa) obj).c;
                if (wrfVar.J) {
                    wrfVar.l1();
                }
                return true;
            case 14:
                krf krfVar = (krf) obj;
                wrf wrfVar2 = krfVar.e;
                if (wrfVar2.i0 != null && (xaVar = wrfVar2.a) != null) {
                    if (wrfVar2.z0 && !xaVar.canScrollVertically(1)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (wrfVar2.k0 != z2) {
                        wrfVar2.k0 = z2;
                        wrfVar2.i0.animate().cancel();
                        od6 od6Var = wrfVar2.i0;
                        if (z2) {
                            od6Var.setVisibility(0);
                            wrfVar2.i0.animate().alpha(1.0f).setDuration(180L).setInterpolator(i63.g).start();
                        } else {
                            od6Var.setAlpha(0.0f);
                            wrfVar2.i0.setVisibility(4);
                        }
                    }
                }
                wrfVar2.t1();
                View m = wrfVar2.a.i3.m(wrfVar2.h);
                if (m != null) {
                    f = m.getY();
                    i = m.getHeight();
                }
                if (m != krfVar.a || f != krfVar.b || i != krfVar.c) {
                    krfVar.a = m;
                    krfVar.b = f;
                    krfVar.c = i;
                    wrfVar2.m1();
                }
                return true;
            case 15:
                auf aufVar = (auf) obj;
                isf isfVar = aufVar.c;
                float cardRotationX = isfVar.getCardRotationX();
                float cardRotationY = isfVar.getCardRotationY();
                if (cardRotationX != aufVar.e0 || cardRotationY != aufVar.f0) {
                    aufVar.e0 = cardRotationX;
                    aufVar.f0 = cardRotationY;
                    aufVar.P.invalidate();
                }
                return true;
            case 16:
                gvf gvfVar = (gvf) ((f7) obj).c;
                f7 f7Var4 = gvfVar.x;
                if (f7Var4 != null && gvfVar.d0 != null && f7Var4.getHeight() > 0 && gvfVar.d0.getHeight() > 0) {
                    float currentActionBarHeight = a.getCurrentActionBarHeight() + gvfVar.getSimpleGlassTopInset();
                    if (gvfVar.w.getVisibility() == 0) {
                        currentActionBarHeight = Math.max(currentActionBarHeight, (gvfVar.w.getScaleY() * (gvfVar.w.getContentBottom() - gvfVar.w.getPivotY())) + gvfVar.w.getPivotY() + gvfVar.w.getY());
                    }
                    float max3 = Math.max(0.0f, Math.min(gvfVar.fragmentView.getHeight() - gvfVar.fragmentView.getPaddingBottom(), gvfVar.d0.getY()) - currentActionBarHeight);
                    float min = Math.min(1.0f, Math.max(0.0f, max3 - (Math.min(nm.M(12.0f), max3 / 4.0f) * 2.0f)) / gvfVar.x.getHeight());
                    gvfVar.x.setPivotX(f7Var.getWidth() / 2.0f);
                    gvfVar.x.setPivotY(f7Var2.getHeight() / 2.0f);
                    gvfVar.x.setScaleX(min);
                    gvfVar.x.setScaleY(min);
                    gvfVar.x.setTranslationY((((max3 / 2.0f) + currentActionBarHeight) - f7Var3.getTop()) - (gvfVar.x.getHeight() / 2.0f));
                }
                if (gvfVar.e0 != null || gvfVar.f0 < 1.0f) {
                    gvfVar.O0();
                }
                return true;
            default:
                xvf xvfVar = (xvf) obj;
                mme mmeVar4 = xvfVar.n;
                if (mmeVar4 != null && xvfVar.I != null && mmeVar4.getHeight() > 0 && xvfVar.I.getHeight() > 0) {
                    float max4 = Math.max(a.getCurrentActionBarHeight() + xvfVar.getSimpleGlassTopInset(), xvfVar.r.getY() + xvfVar.r.getHeight());
                    float max5 = Math.max(0.0f, Math.min(xvfVar.fragmentView.getHeight() - xvfVar.fragmentView.getPaddingBottom(), xvfVar.I.getY()) - max4);
                    float min2 = Math.min(1.0f, Math.max(0.0f, max5 - (Math.min(nm.M(12.0f), max5 / 4.0f) * 2.0f)) / xvfVar.n.getHeight());
                    xvfVar.n.setPivotX(mmeVar.getWidth() / 2.0f);
                    xvfVar.n.setPivotY(mmeVar2.getHeight() / 2.0f);
                    xvfVar.n.setScaleX(min2);
                    xvfVar.n.setScaleY(min2);
                    xvfVar.n.setTranslationY((((max5 / 2.0f) + max4) - mmeVar3.getTop()) - (xvfVar.n.getHeight() / 2.0f));
                }
                return true;
        }
    }
}
