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
public final class ft1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final Object b;

    public ft1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean onPreDraw() {
        a aVar;
        t62 t62Var;
        mc9 mc9Var;
        wa waVar;
        boolean z;
        f7 f7Var;
        f7 f7Var2;
        f7 f7Var3;
        kub kubVar;
        kub kubVar2;
        kub kubVar3;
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
                aVar = ((e) ((gt1) obj).d).actionBar;
                aVar.invalidate();
                return true;
            case 1:
                x22 x22Var = (x22) obj;
                yy yyVar = x22Var.f3;
                x22Var.T();
                if (x22Var.H1 != null) {
                    if (yyVar.j != x22Var.Z3) {
                        x22Var.t1();
                    }
                    x22Var.C(yyVar);
                }
                RectF rectF = x22Var.o4;
                RectF rectF2 = x22Var.p4;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = x22Var.p1;
                if (chatAttachAlertPhotoLayout != null) {
                    t62Var = chatAttachAlertPhotoLayout.Q;
                } else {
                    t62Var = null;
                }
                if (chatAttachAlertPhotoLayout != null && t62Var != null && !x22Var.l1 && yyVar.x && x22Var.H1 == chatAttachAlertPhotoLayout && x22Var.I1 == null && !yyVar.m && !chatAttachAlertPhotoLayout.b1 && chatAttachAlertPhotoLayout.getVisibility() == 0 && chatAttachAlertPhotoLayout.getAlpha() == 1.0f && chatAttachAlertPhotoLayout.getTranslationX() == 0.0f && chatAttachAlertPhotoLayout.getScaleX() == 1.0f && chatAttachAlertPhotoLayout.getScaleY() == 1.0f && t62Var.getVisibility() == 0 && t62Var.getAlpha() == 1.0f && t62Var.getTranslationX() == 0.0f && t62Var.getScaleX() == 1.0f && t62Var.getScaleY() == 1.0f && t62Var.getWidth() > 0 && t62Var.getHeight() > 0 && !t62Var.d1()) {
                    z2 = true;
                }
                if (z2) {
                    float x = t62Var.getX() + chatAttachAlertPhotoLayout.getX();
                    float y = chatAttachAlertPhotoLayout.getY() + t62Var.getY();
                    rectF2.set(x + 1.0f, yyVar.u + pl.M(24.0f) + 1.0f, (x + t62Var.getWidth()) - 1.0f, (t62Var.getHeight() + y) - 1.0f);
                    z2 = !rectF2.isEmpty();
                    f = y;
                }
                if (z2 != x22Var.q4 || (z2 && !rectF2.equals(rectF))) {
                    x22Var.q4 = z2;
                    if (z2) {
                        rectF.set(rectF2);
                        x22Var.r4 = ((rectF.top - 1.0f) - f) - 1.0f;
                    } else {
                        x22Var.r4 = Float.NaN;
                    }
                    x22Var.d.invalidate();
                    if (t62Var != null) {
                        t62Var.invalidate();
                    }
                }
                return true;
            case 2:
                d62 d62Var = (d62) obj;
                r52 r52Var = d62Var.d.i2;
                if (r52Var != null) {
                    f = r52Var.d;
                }
                if (f != d62Var.R0) {
                    d62Var.R0 = f;
                    d62Var.w0();
                }
                return true;
            case 3:
                Field field = EditTextBoldCursor.F1;
                vn4 vn4Var = ((EditTextBoldCursor) obj).Z0;
                if (vn4Var != null) {
                    vn4Var.c();
                }
                return true;
            case 4:
                ((zx5) obj).invalidate();
                return true;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF3 = ProfileActivity.a7;
                profileActivity.U3();
                profileActivity.V3();
                return true;
            case 6:
                nqa nqaVar = (nqa) obj;
                if (nqaVar.a && nqaVar.b > 0) {
                    nqaVar.f("PRE_DRAW_BEFORE", null, 0, 0, true);
                }
                nqaVar.s();
                if (nqaVar.h0 && (mc9Var = nqaVar.F) != null && !mc9Var.e0()) {
                    float p = nqaVar.p();
                    if (!Float.isInfinite(p)) {
                        nqaVar.h0 = false;
                        nqaVar.u(nqaVar.F, Math.round(p - nqaVar.V));
                        nqaVar.C();
                    }
                }
                if (nqaVar.a && nqaVar.b > 0) {
                    nqaVar.f("PRE_DRAW_AFTER", null, 0, 0, true);
                    nqaVar.b--;
                    nqaVar.c++;
                }
                return true;
            case 7:
                ((p7b) obj).t0();
                return true;
            case 8:
                ywc ywcVar = (ywc) ((pvb) obj).b;
                if (ywcVar.G) {
                    ywcVar.a1();
                }
                return true;
            case 9:
                nwc nwcVar = (nwc) obj;
                ywc ywcVar2 = nwcVar.e;
                if (ywcVar2.f0 != null && (waVar = ywcVar2.a) != null) {
                    if (ywcVar2.w0 && !waVar.canScrollVertically(1)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (ywcVar2.h0 != z) {
                        ywcVar2.h0 = z;
                        ywcVar2.f0.animate().cancel();
                        oa6 oa6Var = ywcVar2.f0;
                        if (z) {
                            oa6Var.setVisibility(0);
                            ywcVar2.f0.animate().alpha(1.0f).setDuration(180L).setInterpolator(k63.g).start();
                        } else {
                            oa6Var.setAlpha(0.0f);
                            ywcVar2.f0.setVisibility(4);
                        }
                    }
                }
                ywcVar2.i1();
                View m = ywcVar2.a.f3.m(ywcVar2.h);
                if (m != null) {
                    f = m.getY();
                    i = m.getHeight();
                }
                if (m != nwcVar.a || f != nwcVar.b || i != nwcVar.c) {
                    nwcVar.a = m;
                    nwcVar.b = f;
                    nwcVar.c = i;
                    ywcVar2.b1();
                }
                return true;
            case 10:
                ezc ezcVar = (ezc) obj;
                lxc lxcVar = ezcVar.c;
                float cardRotationX = lxcVar.getCardRotationX();
                float cardRotationY = lxcVar.getCardRotationY();
                if (cardRotationX != ezcVar.b0 || cardRotationY != ezcVar.c0) {
                    ezcVar.b0 = cardRotationX;
                    ezcVar.c0 = cardRotationY;
                    ezcVar.M.invalidate();
                }
                return true;
            case 11:
                k0d k0dVar = (k0d) ((f7) obj).c;
                f7 f7Var4 = k0dVar.x;
                if (f7Var4 != null && k0dVar.a0 != null && f7Var4.getHeight() > 0 && k0dVar.a0.getHeight() > 0) {
                    float paddingTop = k0dVar.fragmentView.getPaddingTop();
                    if (k0dVar.w.getVisibility() == 0) {
                        paddingTop = Math.max(paddingTop, (k0dVar.w.getScaleY() * (k0dVar.w.getContentBottom() - k0dVar.w.getPivotY())) + k0dVar.w.getPivotY() + k0dVar.w.getY());
                    }
                    float max = Math.max(0.0f, Math.min(k0dVar.fragmentView.getHeight() - k0dVar.fragmentView.getPaddingBottom(), k0dVar.a0.getY()) - paddingTop);
                    float min = Math.min(1.0f, Math.max(0.0f, max - (Math.min(pl.M(12.0f), max / 4.0f) * 2.0f)) / k0dVar.x.getHeight());
                    k0dVar.x.setPivotX(f7Var.getWidth() / 2.0f);
                    k0dVar.x.setPivotY(f7Var2.getHeight() / 2.0f);
                    k0dVar.x.setScaleX(min);
                    k0dVar.x.setScaleY(min);
                    k0dVar.x.setTranslationY((((max / 2.0f) + paddingTop) - f7Var3.getTop()) - (k0dVar.x.getHeight() / 2.0f));
                }
                if (k0dVar.b0 != null || k0dVar.c0 < 1.0f) {
                    k0dVar.G0();
                }
                return true;
            default:
                z0d z0dVar = (z0d) obj;
                kub kubVar4 = z0dVar.n;
                if (kubVar4 != null && z0dVar.F != null && kubVar4.getHeight() > 0 && z0dVar.F.getHeight() > 0) {
                    float max2 = Math.max(z0dVar.fragmentView.getPaddingTop(), z0dVar.r.getY() + z0dVar.r.getHeight());
                    float max3 = Math.max(0.0f, Math.min(z0dVar.fragmentView.getHeight() - z0dVar.fragmentView.getPaddingBottom(), z0dVar.F.getY()) - max2);
                    float min2 = Math.min(1.0f, Math.max(0.0f, max3 - (Math.min(pl.M(12.0f), max3 / 4.0f) * 2.0f)) / z0dVar.n.getHeight());
                    z0dVar.n.setPivotX(kubVar.getWidth() / 2.0f);
                    z0dVar.n.setPivotY(kubVar2.getHeight() / 2.0f);
                    z0dVar.n.setScaleX(min2);
                    z0dVar.n.setScaleY(min2);
                    z0dVar.n.setTranslationY((((max3 / 2.0f) + max2) - kubVar3.getTop()) - (z0dVar.n.getHeight() / 2.0f));
                }
                return true;
        }
    }
}
