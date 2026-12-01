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
        tb9 tb9Var;
        va vaVar;
        boolean z;
        f7 f7Var;
        f7 f7Var2;
        f7 f7Var3;
        qtb qtbVar;
        qtb qtbVar2;
        qtb qtbVar3;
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
                bn4 bn4Var = ((EditTextBoldCursor) obj).Z0;
                if (bn4Var != null) {
                    bn4Var.c();
                }
                return true;
            case 4:
                ((ex5) obj).invalidate();
                return true;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF3 = ProfileActivity.Z6;
                profileActivity.T3();
                profileActivity.U3();
                return true;
            case 6:
                wpa wpaVar = (wpa) obj;
                if (wpaVar.a && wpaVar.b > 0) {
                    wpaVar.f("PRE_DRAW_BEFORE", null, 0, 0, true);
                }
                wpaVar.s();
                if (wpaVar.h0 && (tb9Var = wpaVar.F) != null && !tb9Var.e0()) {
                    float p = wpaVar.p();
                    if (!Float.isInfinite(p)) {
                        wpaVar.h0 = false;
                        wpaVar.u(wpaVar.F, Math.round(p - wpaVar.V));
                        wpaVar.C();
                    }
                }
                if (wpaVar.a && wpaVar.b > 0) {
                    wpaVar.f("PRE_DRAW_AFTER", null, 0, 0, true);
                    wpaVar.b--;
                    wpaVar.c++;
                }
                return true;
            case 7:
                ((v6b) obj).s0();
                return true;
            case 8:
                cwc cwcVar = (cwc) ((vub) obj).b;
                if (cwcVar.G) {
                    cwcVar.Z0();
                }
                return true;
            case 9:
                rvc rvcVar = (rvc) obj;
                cwc cwcVar2 = rvcVar.e;
                if (cwcVar2.f0 != null && (vaVar = cwcVar2.a) != null) {
                    if (cwcVar2.w0 && !vaVar.canScrollVertically(1)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (cwcVar2.h0 != z) {
                        cwcVar2.h0 = z;
                        cwcVar2.f0.animate().cancel();
                        t96 t96Var = cwcVar2.f0;
                        if (z) {
                            t96Var.setVisibility(0);
                            cwcVar2.f0.animate().alpha(1.0f).setDuration(180L).setInterpolator(q53.g).start();
                        } else {
                            t96Var.setAlpha(0.0f);
                            cwcVar2.f0.setVisibility(4);
                        }
                    }
                }
                cwcVar2.h1();
                View m = cwcVar2.a.f3.m(cwcVar2.h);
                if (m != null) {
                    f = m.getY();
                    i = m.getHeight();
                }
                if (m != rvcVar.a || f != rvcVar.b || i != rvcVar.c) {
                    rvcVar.a = m;
                    rvcVar.b = f;
                    rvcVar.c = i;
                    cwcVar2.a1();
                }
                return true;
            case 10:
                hyc hycVar = (hyc) obj;
                owc owcVar = hycVar.c;
                float cardRotationX = owcVar.getCardRotationX();
                float cardRotationY = owcVar.getCardRotationY();
                if (cardRotationX != hycVar.b0 || cardRotationY != hycVar.c0) {
                    hycVar.b0 = cardRotationX;
                    hycVar.c0 = cardRotationY;
                    hycVar.M.invalidate();
                }
                return true;
            case 11:
                nzc nzcVar = (nzc) ((f7) obj).c;
                f7 f7Var4 = nzcVar.x;
                if (f7Var4 != null && nzcVar.a0 != null && f7Var4.getHeight() > 0 && nzcVar.a0.getHeight() > 0) {
                    float paddingTop = nzcVar.fragmentView.getPaddingTop();
                    if (nzcVar.w.getVisibility() == 0) {
                        paddingTop = Math.max(paddingTop, (nzcVar.w.getScaleY() * (nzcVar.w.getContentBottom() - nzcVar.w.getPivotY())) + nzcVar.w.getPivotY() + nzcVar.w.getY());
                    }
                    float max = Math.max(0.0f, Math.min(nzcVar.fragmentView.getHeight() - nzcVar.fragmentView.getPaddingBottom(), nzcVar.a0.getY()) - paddingTop);
                    float min = Math.min(1.0f, Math.max(0.0f, max - (Math.min(gl.M(12.0f), max / 4.0f) * 2.0f)) / nzcVar.x.getHeight());
                    nzcVar.x.setPivotX(f7Var.getWidth() / 2.0f);
                    nzcVar.x.setPivotY(f7Var2.getHeight() / 2.0f);
                    nzcVar.x.setScaleX(min);
                    nzcVar.x.setScaleY(min);
                    nzcVar.x.setTranslationY((((max / 2.0f) + paddingTop) - f7Var3.getTop()) - (nzcVar.x.getHeight() / 2.0f));
                }
                if (nzcVar.b0 != null || nzcVar.c0 < 1.0f) {
                    nzcVar.F0();
                }
                return true;
            default:
                d0d d0dVar = (d0d) obj;
                qtb qtbVar4 = d0dVar.n;
                if (qtbVar4 != null && d0dVar.F != null && qtbVar4.getHeight() > 0 && d0dVar.F.getHeight() > 0) {
                    float max2 = Math.max(d0dVar.fragmentView.getPaddingTop(), d0dVar.r.getY() + d0dVar.r.getHeight());
                    float max3 = Math.max(0.0f, Math.min(d0dVar.fragmentView.getHeight() - d0dVar.fragmentView.getPaddingBottom(), d0dVar.F.getY()) - max2);
                    float min2 = Math.min(1.0f, Math.max(0.0f, max3 - (Math.min(gl.M(12.0f), max3 / 4.0f) * 2.0f)) / d0dVar.n.getHeight());
                    d0dVar.n.setPivotX(qtbVar.getWidth() / 2.0f);
                    d0dVar.n.setPivotY(qtbVar2.getHeight() / 2.0f);
                    d0dVar.n.setScaleX(min2);
                    d0dVar.n.setScaleY(min2);
                    d0dVar.n.setTranslationY((((max3 / 2.0f) + max2) - qtbVar3.getTop()) - (d0dVar.n.getHeight() / 2.0f));
                }
                return true;
        }
    }
}
