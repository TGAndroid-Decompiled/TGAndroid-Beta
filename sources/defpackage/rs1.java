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
        qb9 qb9Var;
        va vaVar;
        boolean z;
        f7 f7Var;
        f7 f7Var2;
        f7 f7Var3;
        ntb ntbVar;
        ntb ntbVar2;
        ntb ntbVar3;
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
                profileActivity.T3();
                profileActivity.U3();
                return true;
            case 6:
                tpa tpaVar = (tpa) obj;
                if (tpaVar.a && tpaVar.b > 0) {
                    tpaVar.f("PRE_DRAW_BEFORE", null, 0, 0, true);
                }
                tpaVar.s();
                if (tpaVar.h0 && (qb9Var = tpaVar.F) != null && !qb9Var.e0()) {
                    float p = tpaVar.p();
                    if (!Float.isInfinite(p)) {
                        tpaVar.h0 = false;
                        tpaVar.u(tpaVar.F, Math.round(p - tpaVar.V));
                        tpaVar.C();
                    }
                }
                if (tpaVar.a && tpaVar.b > 0) {
                    tpaVar.f("PRE_DRAW_AFTER", null, 0, 0, true);
                    tpaVar.b--;
                    tpaVar.c++;
                }
                return true;
            case 7:
                ((s6b) obj).s0();
                return true;
            case 8:
                zvc zvcVar = (zvc) ((sub) obj).b;
                if (zvcVar.G) {
                    zvcVar.Z0();
                }
                return true;
            case 9:
                ovc ovcVar = (ovc) obj;
                zvc zvcVar2 = ovcVar.e;
                if (zvcVar2.f0 != null && (vaVar = zvcVar2.a) != null) {
                    if (zvcVar2.w0 && !vaVar.canScrollVertically(1)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (zvcVar2.h0 != z) {
                        zvcVar2.h0 = z;
                        zvcVar2.f0.animate().cancel();
                        t96 t96Var = zvcVar2.f0;
                        if (z) {
                            t96Var.setVisibility(0);
                            zvcVar2.f0.animate().alpha(1.0f).setDuration(180L).setInterpolator(q53.g).start();
                        } else {
                            t96Var.setAlpha(0.0f);
                            zvcVar2.f0.setVisibility(4);
                        }
                    }
                }
                zvcVar2.h1();
                View m = zvcVar2.a.f3.m(zvcVar2.h);
                if (m != null) {
                    f = m.getY();
                    i = m.getHeight();
                }
                if (m != ovcVar.a || f != ovcVar.b || i != ovcVar.c) {
                    ovcVar.a = m;
                    ovcVar.b = f;
                    ovcVar.c = i;
                    zvcVar2.a1();
                }
                return true;
            case 10:
                eyc eycVar = (eyc) obj;
                lwc lwcVar = eycVar.c;
                float cardRotationX = lwcVar.getCardRotationX();
                float cardRotationY = lwcVar.getCardRotationY();
                if (cardRotationX != eycVar.b0 || cardRotationY != eycVar.c0) {
                    eycVar.b0 = cardRotationX;
                    eycVar.c0 = cardRotationY;
                    eycVar.M.invalidate();
                }
                return true;
            case 11:
                kzc kzcVar = (kzc) ((f7) obj).c;
                f7 f7Var4 = kzcVar.x;
                if (f7Var4 != null && kzcVar.a0 != null && f7Var4.getHeight() > 0 && kzcVar.a0.getHeight() > 0) {
                    float paddingTop = kzcVar.fragmentView.getPaddingTop();
                    if (kzcVar.w.getVisibility() == 0) {
                        paddingTop = Math.max(paddingTop, (kzcVar.w.getScaleY() * (kzcVar.w.getContentBottom() - kzcVar.w.getPivotY())) + kzcVar.w.getPivotY() + kzcVar.w.getY());
                    }
                    float max = Math.max(0.0f, Math.min(kzcVar.fragmentView.getHeight() - kzcVar.fragmentView.getPaddingBottom(), kzcVar.a0.getY()) - paddingTop);
                    float min = Math.min(1.0f, Math.max(0.0f, max - (Math.min(gl.M(12.0f), max / 4.0f) * 2.0f)) / kzcVar.x.getHeight());
                    kzcVar.x.setPivotX(f7Var.getWidth() / 2.0f);
                    kzcVar.x.setPivotY(f7Var2.getHeight() / 2.0f);
                    kzcVar.x.setScaleX(min);
                    kzcVar.x.setScaleY(min);
                    kzcVar.x.setTranslationY((((max / 2.0f) + paddingTop) - f7Var3.getTop()) - (kzcVar.x.getHeight() / 2.0f));
                }
                if (kzcVar.b0 != null || kzcVar.c0 < 1.0f) {
                    kzcVar.F0();
                }
                return true;
            default:
                a0d a0dVar = (a0d) obj;
                ntb ntbVar4 = a0dVar.n;
                if (ntbVar4 != null && a0dVar.F != null && ntbVar4.getHeight() > 0 && a0dVar.F.getHeight() > 0) {
                    float max2 = Math.max(a0dVar.fragmentView.getPaddingTop(), a0dVar.r.getY() + a0dVar.r.getHeight());
                    float max3 = Math.max(0.0f, Math.min(a0dVar.fragmentView.getHeight() - a0dVar.fragmentView.getPaddingBottom(), a0dVar.F.getY()) - max2);
                    float min2 = Math.min(1.0f, Math.max(0.0f, max3 - (Math.min(gl.M(12.0f), max3 / 4.0f) * 2.0f)) / a0dVar.n.getHeight());
                    a0dVar.n.setPivotX(ntbVar.getWidth() / 2.0f);
                    a0dVar.n.setPivotY(ntbVar2.getHeight() / 2.0f);
                    a0dVar.n.setScaleX(min2);
                    a0dVar.n.setScaleY(min2);
                    a0dVar.n.setTranslationY((((max3 / 2.0f) + max2) - ntbVar3.getTop()) - (a0dVar.n.getHeight() / 2.0f));
                }
                return true;
        }
    }
}
