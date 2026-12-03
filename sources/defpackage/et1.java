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
public final class et1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final Object b;

    public et1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean onPreDraw() {
        a aVar;
        s62 s62Var;
        lc9 lc9Var;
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
                aVar = ((e) ((ft1) obj).d).actionBar;
                aVar.invalidate();
                return true;
            case 1:
                w22 w22Var = (w22) obj;
                xy xyVar = w22Var.f3;
                w22Var.T();
                if (w22Var.H1 != null) {
                    if (xyVar.j != w22Var.Z3) {
                        w22Var.t1();
                    }
                    w22Var.C(xyVar);
                }
                RectF rectF = w22Var.o4;
                RectF rectF2 = w22Var.p4;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.p1;
                if (chatAttachAlertPhotoLayout != null) {
                    s62Var = chatAttachAlertPhotoLayout.Q;
                } else {
                    s62Var = null;
                }
                if (chatAttachAlertPhotoLayout != null && s62Var != null && !w22Var.l1 && xyVar.x && w22Var.H1 == chatAttachAlertPhotoLayout && w22Var.I1 == null && !xyVar.m && !chatAttachAlertPhotoLayout.b1 && chatAttachAlertPhotoLayout.getVisibility() == 0 && chatAttachAlertPhotoLayout.getAlpha() == 1.0f && chatAttachAlertPhotoLayout.getTranslationX() == 0.0f && chatAttachAlertPhotoLayout.getScaleX() == 1.0f && chatAttachAlertPhotoLayout.getScaleY() == 1.0f && s62Var.getVisibility() == 0 && s62Var.getAlpha() == 1.0f && s62Var.getTranslationX() == 0.0f && s62Var.getScaleX() == 1.0f && s62Var.getScaleY() == 1.0f && s62Var.getWidth() > 0 && s62Var.getHeight() > 0 && !s62Var.d1()) {
                    z2 = true;
                }
                if (z2) {
                    float x = s62Var.getX() + chatAttachAlertPhotoLayout.getX();
                    float y = chatAttachAlertPhotoLayout.getY() + s62Var.getY();
                    rectF2.set(x + 1.0f, xyVar.u + ol.M(24.0f) + 1.0f, (x + s62Var.getWidth()) - 1.0f, (s62Var.getHeight() + y) - 1.0f);
                    z2 = !rectF2.isEmpty();
                    f = y;
                }
                if (z2 != w22Var.q4 || (z2 && !rectF2.equals(rectF))) {
                    w22Var.q4 = z2;
                    if (z2) {
                        rectF.set(rectF2);
                        w22Var.r4 = ((rectF.top - 1.0f) - f) - 1.0f;
                    } else {
                        w22Var.r4 = Float.NaN;
                    }
                    w22Var.d.invalidate();
                    if (s62Var != null) {
                        s62Var.invalidate();
                    }
                }
                return true;
            case 2:
                c62 c62Var = (c62) obj;
                q52 q52Var = c62Var.d.i2;
                if (q52Var != null) {
                    f = q52Var.d;
                }
                if (f != c62Var.R0) {
                    c62Var.R0 = f;
                    c62Var.w0();
                }
                return true;
            case 3:
                Field field = EditTextBoldCursor.F1;
                tn4 tn4Var = ((EditTextBoldCursor) obj).Z0;
                if (tn4Var != null) {
                    tn4Var.c();
                }
                return true;
            case 4:
                ((xx5) obj).invalidate();
                return true;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF3 = ProfileActivity.Z6;
                profileActivity.U3();
                profileActivity.V3();
                return true;
            case 6:
                mqa mqaVar = (mqa) obj;
                if (mqaVar.a && mqaVar.b > 0) {
                    mqaVar.f("PRE_DRAW_BEFORE", null, 0, 0, true);
                }
                mqaVar.s();
                if (mqaVar.h0 && (lc9Var = mqaVar.F) != null && !lc9Var.e0()) {
                    float p = mqaVar.p();
                    if (!Float.isInfinite(p)) {
                        mqaVar.h0 = false;
                        mqaVar.u(mqaVar.F, Math.round(p - mqaVar.V));
                        mqaVar.C();
                    }
                }
                if (mqaVar.a && mqaVar.b > 0) {
                    mqaVar.f("PRE_DRAW_AFTER", null, 0, 0, true);
                    mqaVar.b--;
                    mqaVar.c++;
                }
                return true;
            case 7:
                ((o7b) obj).t0();
                return true;
            case 8:
                xwc xwcVar = (xwc) ((pvb) obj).b;
                if (xwcVar.G) {
                    xwcVar.a1();
                }
                return true;
            case 9:
                mwc mwcVar = (mwc) obj;
                xwc xwcVar2 = mwcVar.e;
                if (xwcVar2.f0 != null && (waVar = xwcVar2.a) != null) {
                    if (xwcVar2.w0 && !waVar.canScrollVertically(1)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (xwcVar2.h0 != z) {
                        xwcVar2.h0 = z;
                        xwcVar2.f0.animate().cancel();
                        ma6 ma6Var = xwcVar2.f0;
                        if (z) {
                            ma6Var.setVisibility(0);
                            xwcVar2.f0.animate().alpha(1.0f).setDuration(180L).setInterpolator(j63.g).start();
                        } else {
                            ma6Var.setAlpha(0.0f);
                            xwcVar2.f0.setVisibility(4);
                        }
                    }
                }
                xwcVar2.i1();
                View m = xwcVar2.a.f3.m(xwcVar2.h);
                if (m != null) {
                    f = m.getY();
                    i = m.getHeight();
                }
                if (m != mwcVar.a || f != mwcVar.b || i != mwcVar.c) {
                    mwcVar.a = m;
                    mwcVar.b = f;
                    mwcVar.c = i;
                    xwcVar2.b1();
                }
                return true;
            case 10:
                dzc dzcVar = (dzc) obj;
                kxc kxcVar = dzcVar.c;
                float cardRotationX = kxcVar.getCardRotationX();
                float cardRotationY = kxcVar.getCardRotationY();
                if (cardRotationX != dzcVar.b0 || cardRotationY != dzcVar.c0) {
                    dzcVar.b0 = cardRotationX;
                    dzcVar.c0 = cardRotationY;
                    dzcVar.M.invalidate();
                }
                return true;
            case 11:
                j0d j0dVar = (j0d) ((f7) obj).c;
                f7 f7Var4 = j0dVar.x;
                if (f7Var4 != null && j0dVar.a0 != null && f7Var4.getHeight() > 0 && j0dVar.a0.getHeight() > 0) {
                    float paddingTop = j0dVar.fragmentView.getPaddingTop();
                    if (j0dVar.w.getVisibility() == 0) {
                        paddingTop = Math.max(paddingTop, (j0dVar.w.getScaleY() * (j0dVar.w.getContentBottom() - j0dVar.w.getPivotY())) + j0dVar.w.getPivotY() + j0dVar.w.getY());
                    }
                    float max = Math.max(0.0f, Math.min(j0dVar.fragmentView.getHeight() - j0dVar.fragmentView.getPaddingBottom(), j0dVar.a0.getY()) - paddingTop);
                    float min = Math.min(1.0f, Math.max(0.0f, max - (Math.min(ol.M(12.0f), max / 4.0f) * 2.0f)) / j0dVar.x.getHeight());
                    j0dVar.x.setPivotX(f7Var.getWidth() / 2.0f);
                    j0dVar.x.setPivotY(f7Var2.getHeight() / 2.0f);
                    j0dVar.x.setScaleX(min);
                    j0dVar.x.setScaleY(min);
                    j0dVar.x.setTranslationY((((max / 2.0f) + paddingTop) - f7Var3.getTop()) - (j0dVar.x.getHeight() / 2.0f));
                }
                if (j0dVar.b0 != null || j0dVar.c0 < 1.0f) {
                    j0dVar.G0();
                }
                return true;
            default:
                y0d y0dVar = (y0d) obj;
                kub kubVar4 = y0dVar.n;
                if (kubVar4 != null && y0dVar.F != null && kubVar4.getHeight() > 0 && y0dVar.F.getHeight() > 0) {
                    float max2 = Math.max(y0dVar.fragmentView.getPaddingTop(), y0dVar.r.getY() + y0dVar.r.getHeight());
                    float max3 = Math.max(0.0f, Math.min(y0dVar.fragmentView.getHeight() - y0dVar.fragmentView.getPaddingBottom(), y0dVar.F.getY()) - max2);
                    float min2 = Math.min(1.0f, Math.max(0.0f, max3 - (Math.min(ol.M(12.0f), max3 / 4.0f) * 2.0f)) / y0dVar.n.getHeight());
                    y0dVar.n.setPivotX(kubVar.getWidth() / 2.0f);
                    y0dVar.n.setPivotY(kubVar2.getHeight() / 2.0f);
                    y0dVar.n.setScaleX(min2);
                    y0dVar.n.setScaleY(min2);
                    y0dVar.n.setTranslationY((((max3 / 2.0f) + max2) - kubVar3.getTop()) - (y0dVar.n.getHeight() / 2.0f));
                }
                return true;
        }
    }
}
