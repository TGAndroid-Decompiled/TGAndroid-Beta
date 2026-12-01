package defpackage;

import android.graphics.RectF;
import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.reflect.Field;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ProfileActivity;
public final class rs1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final Object b;

    public rs1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean onPreDraw() {
        a aVar;
        f62 f62Var;
        ub9 ub9Var;
        va vaVar;
        boolean z;
        f7 f7Var;
        f7 f7Var2;
        f7 f7Var3;
        stb stbVar;
        stb stbVar2;
        stb stbVar3;
        byte b = this.a;
        boolean z2 = false;
        int i = 0;
        z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        float f = 0.0f;
        Object obj = this.b;
        switch (b) {
            case 0:
                aVar = ((e) ((ss1) obj).d).actionBar;
                aVar.invalidate();
                return true;
            case 1:
                j22 j22Var = (j22) obj;
                ky kyVar = j22Var.f3;
                j22Var.T();
                if (j22Var.H1 != null) {
                    if (kyVar.j != j22Var.Z3) {
                        j22Var.t1();
                    }
                    j22Var.E(kyVar);
                }
                RectF rectF = j22Var.o4;
                RectF rectF2 = j22Var.p4;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = j22Var.p1;
                if (chatAttachAlertPhotoLayout != null) {
                    f62Var = chatAttachAlertPhotoLayout.Q;
                } else {
                    f62Var = null;
                }
                if (chatAttachAlertPhotoLayout != null && f62Var != null && !j22Var.l1 && kyVar.x && j22Var.H1 == chatAttachAlertPhotoLayout && j22Var.I1 == null && !kyVar.m && !chatAttachAlertPhotoLayout.b1 && chatAttachAlertPhotoLayout.getVisibility() == 0 && chatAttachAlertPhotoLayout.getAlpha() == 1.0f && chatAttachAlertPhotoLayout.getTranslationX() == 0.0f && chatAttachAlertPhotoLayout.getScaleX() == 1.0f && chatAttachAlertPhotoLayout.getScaleY() == 1.0f && f62Var.getVisibility() == 0 && f62Var.getAlpha() == 1.0f && f62Var.getTranslationX() == 0.0f && f62Var.getScaleX() == 1.0f && f62Var.getScaleY() == 1.0f && f62Var.getWidth() > 0 && f62Var.getHeight() > 0 && !f62Var.d1()) {
                    z2 = true;
                }
                if (z2) {
                    float x = f62Var.getX() + chatAttachAlertPhotoLayout.getX();
                    float y = chatAttachAlertPhotoLayout.getY() + f62Var.getY();
                    rectF2.set(x + 1.0f, kyVar.u + gl.M(24.0f) + 1.0f, (x + f62Var.getWidth()) - 1.0f, (f62Var.getHeight() + y) - 1.0f);
                    z2 = !rectF2.isEmpty();
                    f = y;
                }
                if (z2 != j22Var.q4 || (z2 && !rectF2.equals(rectF))) {
                    j22Var.q4 = z2;
                    if (z2) {
                        rectF.set(rectF2);
                        j22Var.r4 = ((rectF.top - 1.0f) - f) - 1.0f;
                    } else {
                        j22Var.r4 = Float.NaN;
                    }
                    j22Var.d.invalidate();
                    if (f62Var != null) {
                        f62Var.invalidate();
                    }
                }
                return true;
            case 2:
                p52 p52Var = (p52) obj;
                d52 d52Var = p52Var.d.i2;
                if (d52Var != null) {
                    f = d52Var.d;
                }
                if (f != p52Var.R0) {
                    p52Var.R0 = f;
                    p52Var.w0();
                }
                return true;
            case 3:
                Field field = EditTextBoldCursor.F1;
                an4 an4Var = ((EditTextBoldCursor) obj).Z0;
                if (an4Var != null) {
                    an4Var.c();
                }
                return true;
            case 4:
                ((dx5) obj).invalidate();
                return true;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF3 = ProfileActivity.Z6;
                profileActivity.U3();
                profileActivity.V3();
                return true;
            case 6:
                xpa xpaVar = (xpa) obj;
                if (xpaVar.a && xpaVar.b > 0) {
                    xpaVar.f("PRE_DRAW_BEFORE", null, 0, 0, true);
                }
                xpaVar.s();
                if (xpaVar.h0 && (ub9Var = xpaVar.F) != null && !ub9Var.e0()) {
                    float p = xpaVar.p();
                    if (!Float.isInfinite(p)) {
                        xpaVar.h0 = false;
                        xpaVar.u(xpaVar.F, Math.round(p - xpaVar.V));
                        xpaVar.C();
                    }
                }
                if (xpaVar.a && xpaVar.b > 0) {
                    xpaVar.f("PRE_DRAW_AFTER", null, 0, 0, true);
                    xpaVar.b--;
                    xpaVar.c++;
                }
                return true;
            case 7:
                ((w6b) obj).t0();
                return true;
            case 8:
                dwc dwcVar = (dwc) ((xub) obj).b;
                if (dwcVar.G) {
                    dwcVar.a1();
                }
                return true;
            case 9:
                svc svcVar = (svc) obj;
                dwc dwcVar2 = svcVar.e;
                if (dwcVar2.f0 != null && (vaVar = dwcVar2.a) != null) {
                    if (dwcVar2.w0 && !vaVar.canScrollVertically(1)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (dwcVar2.h0 != z) {
                        dwcVar2.h0 = z;
                        dwcVar2.f0.animate().cancel();
                        t96 t96Var = dwcVar2.f0;
                        if (z) {
                            t96Var.setVisibility(0);
                            dwcVar2.f0.animate().alpha(1.0f).setDuration(180L).setInterpolator(q53.g).start();
                        } else {
                            t96Var.setAlpha(0.0f);
                            dwcVar2.f0.setVisibility(4);
                        }
                    }
                }
                dwcVar2.i1();
                View m = dwcVar2.a.f3.m(dwcVar2.h);
                if (m != null) {
                    f = m.getY();
                    i = m.getHeight();
                }
                if (m != svcVar.a || f != svcVar.b || i != svcVar.c) {
                    svcVar.a = m;
                    svcVar.b = f;
                    svcVar.c = i;
                    dwcVar2.b1();
                }
                return true;
            case 10:
                iyc iycVar = (iyc) obj;
                pwc pwcVar = iycVar.c;
                float cardRotationX = pwcVar.getCardRotationX();
                float cardRotationY = pwcVar.getCardRotationY();
                if (cardRotationX != iycVar.b0 || cardRotationY != iycVar.c0) {
                    iycVar.b0 = cardRotationX;
                    iycVar.c0 = cardRotationY;
                    iycVar.M.invalidate();
                }
                return true;
            case 11:
                pzc pzcVar = (pzc) ((f7) obj).c;
                f7 f7Var4 = pzcVar.x;
                if (f7Var4 != null && pzcVar.a0 != null && f7Var4.getHeight() > 0 && pzcVar.a0.getHeight() > 0) {
                    float paddingTop = pzcVar.fragmentView.getPaddingTop();
                    if (pzcVar.w.getVisibility() == 0) {
                        paddingTop = Math.max(paddingTop, (pzcVar.w.getScaleY() * (pzcVar.w.getContentBottom() - pzcVar.w.getPivotY())) + pzcVar.w.getPivotY() + pzcVar.w.getY());
                    }
                    float max = Math.max(0.0f, Math.min(pzcVar.fragmentView.getHeight() - pzcVar.fragmentView.getPaddingBottom(), pzcVar.a0.getY()) - paddingTop);
                    float min = Math.min(1.0f, Math.max(0.0f, max - (Math.min(gl.M(12.0f), max / 4.0f) * 2.0f)) / pzcVar.x.getHeight());
                    pzcVar.x.setPivotX(f7Var.getWidth() / 2.0f);
                    pzcVar.x.setPivotY(f7Var2.getHeight() / 2.0f);
                    pzcVar.x.setScaleX(min);
                    pzcVar.x.setScaleY(min);
                    pzcVar.x.setTranslationY((((max / 2.0f) + paddingTop) - f7Var3.getTop()) - (pzcVar.x.getHeight() / 2.0f));
                }
                if (pzcVar.b0 != null || pzcVar.c0 < 1.0f) {
                    pzcVar.G0();
                }
                return true;
            default:
                e0d e0dVar = (e0d) obj;
                stb stbVar4 = e0dVar.n;
                if (stbVar4 != null && e0dVar.F != null && stbVar4.getHeight() > 0 && e0dVar.F.getHeight() > 0) {
                    float max2 = Math.max(e0dVar.fragmentView.getPaddingTop(), e0dVar.r.getY() + e0dVar.r.getHeight());
                    float max3 = Math.max(0.0f, Math.min(e0dVar.fragmentView.getHeight() - e0dVar.fragmentView.getPaddingBottom(), e0dVar.F.getY()) - max2);
                    float min2 = Math.min(1.0f, Math.max(0.0f, max3 - (Math.min(gl.M(12.0f), max3 / 4.0f) * 2.0f)) / e0dVar.n.getHeight());
                    e0dVar.n.setPivotX(stbVar.getWidth() / 2.0f);
                    e0dVar.n.setPivotY(stbVar2.getHeight() / 2.0f);
                    e0dVar.n.setScaleX(min2);
                    e0dVar.n.setScaleY(min2);
                    e0dVar.n.setTranslationY((((max3 / 2.0f) + max2) - stbVar3.getTop()) - (e0dVar.n.getHeight() / 2.0f));
                }
                return true;
        }
    }
}
