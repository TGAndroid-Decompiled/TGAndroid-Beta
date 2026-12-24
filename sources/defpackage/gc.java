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
        uo9 uo9Var;
        za zaVar;
        boolean z2;
        h7 h7Var;
        h7 h7Var2;
        h7 h7Var3;
        z8c z8cVar;
        z8c z8cVar2;
        z8c z8cVar3;
        byte b = this.a;
        x82 x82Var = null;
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
                    e5b e5bVar = hcVar.c;
                    if (e5bVar.d != null && (actionBarPopupWindow$ActionBarPopupWindowLayout = e5bVar.f) != null && actionBarPopupWindow$ActionBarPopupWindowLayout.getParent() == e5bVar && e5bVar.getWidth() != 0) {
                        e5bVar.onMeasure(View.MeasureSpec.makeMeasureSpec(e5bVar.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(e5bVar.getHeight(), 1073741824));
                        e5bVar.onLayout(false, e5bVar.getLeft(), e5bVar.getTop(), e5bVar.getRight(), e5bVar.getBottom());
                        e5bVar.invalidate();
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
                df dfVar = (df) obj;
                if (dfVar.h != null) {
                    ViewTreeObserver viewTreeObserver = dfVar.g.getViewTreeObserver();
                    if (viewTreeObserver.isAlive()) {
                        viewTreeObserver.removeOnPreDrawListener(dfVar.h);
                    }
                    dfVar.h = null;
                    dfVar.g = null;
                }
                AnimatorSet d = dfVar.d(1.0f, 1.0f, null);
                dfVar.a = d;
                d.start();
                dfVar.q();
                return true;
            case 3:
                aVar = ((e) ((bv1) obj).d).actionBar;
                aVar.invalidate();
                return true;
            case 4:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                float f2 = ChatActivityEnterView.s9;
                xz1 xz1Var = chatActivityEnterView.j2;
                tz1 tz1Var = chatActivityEnterView.i1;
                if (tz1Var != null && tz1Var.getVisibility() == 0) {
                    objArr = 1;
                } else {
                    objArr = null;
                }
                if (objArr == null || chatActivityEnterView.x3) {
                    chatActivityEnterView.q7 = false;
                }
                ut3 ut3Var = chatActivityEnterView.m1;
                if ((ut3Var == null || !ut3Var.q()) && !chatActivityEnterView.q7 && (chatActivityEnterView.x3 || (chatActivityEnterView.n <= 0.0f && (objArr != null || chatActivityEnterView.p7)))) {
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
                    io ioVar = chatActivityEnterView.m7;
                    ut3 ut3Var2 = chatActivityEnterView.m1;
                    if (ut3Var2 != null && ut3Var2.q()) {
                        z3 = true;
                    }
                    float e2 = ioVar.e(z3);
                    float max = Math.max(Math.min(Math.min(1.0f, chatActivityEnterView.n), e), e2);
                    float max2 = Math.max(Math.min(chatActivityEnterView.h, e), e2);
                    yc ycVar = chatActivityEnterView.j7;
                    xc xcVar = ycVar.d;
                    xcVar.setScaleX(max2);
                    xcVar.setScaleY(max2);
                    ycVar.setAlpha(max);
                    if (xz1Var != null && (xz1Var.getAlpha() != max || xz1Var.getScaleX() != max2 || xz1Var.getScaleY() != max2)) {
                        xz1Var.animate().cancel();
                        chatActivityEnterView.n2 = max;
                        xz1Var.setAlpha(max);
                        xz1Var.setScaleX(max2);
                        xz1Var.setScaleY(max2);
                    }
                }
                return true;
            case 5:
                a52 a52Var = (a52) obj;
                p00 p00Var = a52Var.i3;
                a52Var.S();
                if (a52Var.K1 != null) {
                    if (p00Var.j != a52Var.c4) {
                        a52Var.t1();
                    }
                    a52Var.D(p00Var);
                }
                RectF rectF = a52Var.r4;
                RectF rectF2 = a52Var.s4;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = a52Var.s1;
                if (chatAttachAlertPhotoLayout != null) {
                    x82Var = chatAttachAlertPhotoLayout.T;
                }
                if (chatAttachAlertPhotoLayout != null && x82Var != null && !a52Var.o1 && p00Var.x && a52Var.K1 == chatAttachAlertPhotoLayout && a52Var.L1 == null && !p00Var.m && !chatAttachAlertPhotoLayout.k1 && chatAttachAlertPhotoLayout.getVisibility() == 0 && chatAttachAlertPhotoLayout.getAlpha() == 1.0f && chatAttachAlertPhotoLayout.getTranslationX() == 0.0f && chatAttachAlertPhotoLayout.getScaleX() == 1.0f && chatAttachAlertPhotoLayout.getScaleY() == 1.0f && x82Var.getVisibility() == 0 && x82Var.getAlpha() == 1.0f && x82Var.getTranslationX() == 0.0f && x82Var.getScaleX() == 1.0f && x82Var.getScaleY() == 1.0f && x82Var.getWidth() > 0 && x82Var.getHeight() > 0 && !x82Var.f1()) {
                    z4 = true;
                }
                if (z4) {
                    float x = x82Var.getX() + chatAttachAlertPhotoLayout.getX();
                    float y = chatAttachAlertPhotoLayout.getY() + x82Var.getY();
                    rectF2.set(x + 1.0f, p00Var.u + cn.M(24.0f) + 1.0f, (x + x82Var.getWidth()) - 1.0f, (x82Var.getHeight() + y) - 1.0f);
                    z4 = !rectF2.isEmpty();
                    f = y;
                }
                if (z4 != a52Var.t4 || (z4 && !rectF2.equals(rectF))) {
                    a52Var.t4 = z4;
                    if (z4) {
                        rectF.set(rectF2);
                        a52Var.u4 = ((rectF.top - 1.0f) - f) - 1.0f;
                    } else {
                        a52Var.u4 = Float.NaN;
                    }
                    a52Var.d.invalidate();
                    if (x82Var != null) {
                        x82Var.invalidate();
                    }
                }
                return true;
            case 6:
                h82 h82Var = (h82) obj;
                u72 u72Var = h82Var.d.l2;
                if (u72Var != null) {
                    f = u72Var.d;
                }
                if (f != h82Var.U0) {
                    h82Var.U0 = f;
                    h82Var.x0();
                }
                return true;
            case 7:
                Field field = EditTextBoldCursor.I1;
                yt4 yt4Var = ((EditTextBoldCursor) obj).c1;
                if (yt4Var != null) {
                    yt4Var.c();
                }
                return true;
            case 8:
                ((c76) obj).invalidate();
                return true;
            case 9:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF3 = ProfileActivity.o7;
                profileActivity.r4();
                profileActivity.s4();
                return true;
            case 10:
                s3b s3bVar = (s3b) obj;
                if (s3bVar.a && s3bVar.b > 0) {
                    s3bVar.f("PRE_DRAW_BEFORE", null, 0, 0, true);
                }
                s3bVar.s();
                if (s3bVar.k0 && (uo9Var = s3bVar.I) != null && !uo9Var.g0()) {
                    float p = s3bVar.p();
                    if (!Float.isInfinite(p)) {
                        s3bVar.k0 = false;
                        s3bVar.u(s3bVar.I, Math.round(p - s3bVar.b0));
                        s3bVar.C();
                    }
                }
                if (s3bVar.a && s3bVar.b > 0) {
                    s3bVar.f("PRE_DRAW_AFTER", null, 0, 0, true);
                    s3bVar.b--;
                    s3bVar.c++;
                }
                return true;
            case 11:
                ((llb) obj).B0();
                return true;
            case 12:
                ied iedVar = (ied) ((kac) obj).b;
                if (iedVar.J) {
                    iedVar.i1();
                }
                return true;
            case 13:
                xdd xddVar = (xdd) obj;
                ied iedVar2 = xddVar.e;
                if (iedVar2.i0 != null && (zaVar = iedVar2.a) != null) {
                    if (iedVar2.z0 && !zaVar.canScrollVertically(1)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (iedVar2.k0 != z2) {
                        iedVar2.k0 = z2;
                        iedVar2.i0.animate().cancel();
                        vj6 vj6Var = iedVar2.i0;
                        if (z2) {
                            vj6Var.setVisibility(0);
                            iedVar2.i0.animate().alpha(1.0f).setDuration(180L).setInterpolator(m93.g).start();
                        } else {
                            vj6Var.setAlpha(0.0f);
                            iedVar2.i0.setVisibility(4);
                        }
                    }
                }
                iedVar2.q1();
                View m = iedVar2.a.i3.m(iedVar2.h);
                if (m != null) {
                    f = m.getY();
                    i = m.getHeight();
                }
                if (m != xddVar.a || f != xddVar.b || i != xddVar.c) {
                    xddVar.a = m;
                    xddVar.b = f;
                    xddVar.c = i;
                    iedVar2.j1();
                }
                return true;
            case 14:
                mgd mgdVar = (mgd) obj;
                ved vedVar = mgdVar.c;
                float cardRotationX = vedVar.getCardRotationX();
                float cardRotationY = vedVar.getCardRotationY();
                if (cardRotationX != mgdVar.e0 || cardRotationY != mgdVar.f0) {
                    mgdVar.e0 = cardRotationX;
                    mgdVar.f0 = cardRotationY;
                    mgdVar.P.invalidate();
                }
                return true;
            case 15:
                thd thdVar = (thd) ((h7) obj).c;
                h7 h7Var4 = thdVar.x;
                if (h7Var4 != null && thdVar.d0 != null && h7Var4.getHeight() > 0 && thdVar.d0.getHeight() > 0) {
                    float currentActionBarHeight = a.getCurrentActionBarHeight() + thdVar.getSimpleGlassTopInset();
                    if (thdVar.w.getVisibility() == 0) {
                        currentActionBarHeight = Math.max(currentActionBarHeight, (thdVar.w.getScaleY() * (thdVar.w.getContentBottom() - thdVar.w.getPivotY())) + thdVar.w.getPivotY() + thdVar.w.getY());
                    }
                    float max3 = Math.max(0.0f, Math.min(thdVar.fragmentView.getHeight() - thdVar.fragmentView.getPaddingBottom(), thdVar.d0.getY()) - currentActionBarHeight);
                    float min = Math.min(1.0f, Math.max(0.0f, max3 - (Math.min(cn.M(12.0f), max3 / 4.0f) * 2.0f)) / thdVar.x.getHeight());
                    thdVar.x.setPivotX(h7Var.getWidth() / 2.0f);
                    thdVar.x.setPivotY(h7Var2.getHeight() / 2.0f);
                    thdVar.x.setScaleX(min);
                    thdVar.x.setScaleY(min);
                    thdVar.x.setTranslationY((((max3 / 2.0f) + currentActionBarHeight) - h7Var3.getTop()) - (thdVar.x.getHeight() / 2.0f));
                }
                if (thdVar.e0 != null || thdVar.f0 < 1.0f) {
                    thdVar.O0();
                }
                return true;
            default:
                jid jidVar = (jid) obj;
                z8c z8cVar4 = jidVar.n;
                if (z8cVar4 != null && jidVar.I != null && z8cVar4.getHeight() > 0 && jidVar.I.getHeight() > 0) {
                    float max4 = Math.max(a.getCurrentActionBarHeight() + jidVar.getSimpleGlassTopInset(), jidVar.r.getY() + jidVar.r.getHeight());
                    float max5 = Math.max(0.0f, Math.min(jidVar.fragmentView.getHeight() - jidVar.fragmentView.getPaddingBottom(), jidVar.I.getY()) - max4);
                    float min2 = Math.min(1.0f, Math.max(0.0f, max5 - (Math.min(cn.M(12.0f), max5 / 4.0f) * 2.0f)) / jidVar.n.getHeight());
                    jidVar.n.setPivotX(z8cVar.getWidth() / 2.0f);
                    jidVar.n.setPivotY(z8cVar2.getHeight() / 2.0f);
                    jidVar.n.setScaleX(min2);
                    jidVar.n.setScaleY(min2);
                    jidVar.n.setTranslationY((((max5 / 2.0f) + max4) - z8cVar3.getTop()) - (jidVar.n.getHeight() / 2.0f));
                }
                return true;
        }
    }
}
