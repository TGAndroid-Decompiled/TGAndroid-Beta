package defpackage;

import android.animation.AnimatorSet;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.reflect.Field;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ProfileActivity;
public final class md implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final Object b;

    public md(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean onPreDraw() {
        a aVar;
        ye9 ye9Var;
        ya yaVar;
        boolean z;
        h7 h7Var;
        h7 h7Var2;
        h7 h7Var3;
        xwb xwbVar;
        xwb xwbVar2;
        xwb xwbVar3;
        byte b = this.a;
        y62 y62Var = null;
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
                od odVar = (od) obj;
                if (odVar.w.E0 != null && odVar.a()) {
                    odVar.invalidate();
                }
                return true;
            case 1:
                be beVar = (be) obj;
                if (beVar.h != null) {
                    ViewTreeObserver viewTreeObserver = beVar.g.getViewTreeObserver();
                    if (viewTreeObserver.isAlive()) {
                        viewTreeObserver.removeOnPreDrawListener(beVar.h);
                    }
                    beVar.h = null;
                    beVar.g = null;
                }
                AnimatorSet d = beVar.d(1.0f, 1.0f, null);
                beVar.a = d;
                d.start();
                beVar.q();
                return true;
            case 2:
                aVar = ((e) ((mt1) obj).d).actionBar;
                aVar.invalidate();
                return true;
            case 3:
                b32 b32Var = (b32) obj;
                hz hzVar = b32Var.f3;
                b32Var.T();
                if (b32Var.H1 != null) {
                    if (hzVar.j != b32Var.Z3) {
                        b32Var.t1();
                    }
                    b32Var.D(hzVar);
                }
                RectF rectF = b32Var.o4;
                RectF rectF2 = b32Var.p4;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
                if (chatAttachAlertPhotoLayout != null) {
                    y62Var = chatAttachAlertPhotoLayout.Q;
                }
                if (chatAttachAlertPhotoLayout != null && y62Var != null && !b32Var.l1 && hzVar.x && b32Var.H1 == chatAttachAlertPhotoLayout && b32Var.I1 == null && !hzVar.m && !chatAttachAlertPhotoLayout.b1 && chatAttachAlertPhotoLayout.getVisibility() == 0 && chatAttachAlertPhotoLayout.getAlpha() == 1.0f && chatAttachAlertPhotoLayout.getTranslationX() == 0.0f && chatAttachAlertPhotoLayout.getScaleX() == 1.0f && chatAttachAlertPhotoLayout.getScaleY() == 1.0f && y62Var.getVisibility() == 0 && y62Var.getAlpha() == 1.0f && y62Var.getTranslationX() == 0.0f && y62Var.getScaleX() == 1.0f && y62Var.getScaleY() == 1.0f && y62Var.getWidth() > 0 && y62Var.getHeight() > 0 && !y62Var.e1()) {
                    z2 = true;
                }
                if (z2) {
                    float x = y62Var.getX() + chatAttachAlertPhotoLayout.getX();
                    float y = chatAttachAlertPhotoLayout.getY() + y62Var.getY();
                    rectF2.set(x + 1.0f, hzVar.u + am.M(24.0f) + 1.0f, (x + y62Var.getWidth()) - 1.0f, (y62Var.getHeight() + y) - 1.0f);
                    z2 = !rectF2.isEmpty();
                    f = y;
                }
                if (z2 != b32Var.q4 || (z2 && !rectF2.equals(rectF))) {
                    b32Var.q4 = z2;
                    if (z2) {
                        rectF.set(rectF2);
                        b32Var.r4 = ((rectF.top - 1.0f) - f) - 1.0f;
                    } else {
                        b32Var.r4 = Float.NaN;
                    }
                    b32Var.d.invalidate();
                    if (y62Var != null) {
                        y62Var.invalidate();
                    }
                }
                return true;
            case 4:
                i62 i62Var = (i62) obj;
                v52 v52Var = i62Var.d.i2;
                if (v52Var != null) {
                    f = v52Var.d;
                }
                if (f != i62Var.R0) {
                    i62Var.R0 = f;
                    i62Var.w0();
                }
                return true;
            case 5:
                Field field = EditTextBoldCursor.F1;
                jo4 jo4Var = ((EditTextBoldCursor) obj).Z0;
                if (jo4Var != null) {
                    jo4Var.c();
                }
                return true;
            case 6:
                ((qz5) obj).invalidate();
                return true;
            case 7:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF3 = ProfileActivity.s7;
                profileActivity.f4();
                profileActivity.g4();
                profileActivity.h4();
                return true;
            case 8:
                vsa vsaVar = (vsa) obj;
                if (vsaVar.a && vsaVar.b > 0) {
                    vsaVar.f("PRE_DRAW_BEFORE", null, 0, 0, true);
                }
                vsaVar.s();
                if (vsaVar.h0 && (ye9Var = vsaVar.F) != null && !ye9Var.e0()) {
                    float p = vsaVar.p();
                    if (!Float.isInfinite(p)) {
                        vsaVar.h0 = false;
                        vsaVar.u(vsaVar.F, Math.round(p - vsaVar.V));
                        vsaVar.C();
                    }
                }
                if (vsaVar.a && vsaVar.b > 0) {
                    vsaVar.f("PRE_DRAW_AFTER", null, 0, 0, true);
                    vsaVar.b--;
                    vsaVar.c++;
                }
                return true;
            case 9:
                ((cab) obj).u0();
                return true;
            case 10:
                hzc hzcVar = (hzc) ((y2b) obj).c;
                if (hzcVar.G) {
                    hzcVar.b1();
                }
                return true;
            case 11:
                wyc wycVar = (wyc) obj;
                hzc hzcVar2 = wycVar.e;
                if (hzcVar2.f0 != null && (yaVar = hzcVar2.a) != null) {
                    if (hzcVar2.w0 && !yaVar.canScrollVertically(1)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (hzcVar2.h0 != z) {
                        hzcVar2.h0 = z;
                        hzcVar2.f0.animate().cancel();
                        hc6 hc6Var = hzcVar2.f0;
                        if (z) {
                            hc6Var.setVisibility(0);
                            hzcVar2.f0.animate().alpha(1.0f).setDuration(180L).setInterpolator(r63.g).start();
                        } else {
                            hc6Var.setAlpha(0.0f);
                            hzcVar2.f0.setVisibility(4);
                        }
                    }
                }
                hzcVar2.j1();
                View m = hzcVar2.a.g3.m(hzcVar2.h);
                if (m != null) {
                    f = m.getY();
                    i = m.getHeight();
                }
                if (m != wycVar.a || f != wycVar.b || i != wycVar.c) {
                    wycVar.a = m;
                    wycVar.b = f;
                    wycVar.c = i;
                    hzcVar2.c1();
                }
                return true;
            case 12:
                k1d k1dVar = (k1d) obj;
                tzc tzcVar = k1dVar.c;
                float cardRotationX = tzcVar.getCardRotationX();
                float cardRotationY = tzcVar.getCardRotationY();
                if (cardRotationX != k1dVar.b0 || cardRotationY != k1dVar.c0) {
                    k1dVar.b0 = cardRotationX;
                    k1dVar.c0 = cardRotationY;
                    k1dVar.M.invalidate();
                }
                return true;
            case 13:
                p2d p2dVar = (p2d) ((h7) obj).c;
                h7 h7Var4 = p2dVar.x;
                if (h7Var4 != null && p2dVar.a0 != null && h7Var4.getHeight() > 0 && p2dVar.a0.getHeight() > 0) {
                    float paddingTop = p2dVar.fragmentView.getPaddingTop();
                    if (p2dVar.w.getVisibility() == 0) {
                        paddingTop = Math.max(paddingTop, (p2dVar.w.getScaleY() * (p2dVar.w.getContentBottom() - p2dVar.w.getPivotY())) + p2dVar.w.getPivotY() + p2dVar.w.getY());
                    }
                    float max = Math.max(0.0f, Math.min(p2dVar.fragmentView.getHeight() - p2dVar.fragmentView.getPaddingBottom(), p2dVar.a0.getY()) - paddingTop);
                    float min = Math.min(1.0f, Math.max(0.0f, max - (Math.min(am.M(12.0f), max / 4.0f) * 2.0f)) / p2dVar.x.getHeight());
                    p2dVar.x.setPivotX(h7Var.getWidth() / 2.0f);
                    p2dVar.x.setPivotY(h7Var2.getHeight() / 2.0f);
                    p2dVar.x.setScaleX(min);
                    p2dVar.x.setScaleY(min);
                    p2dVar.x.setTranslationY((((max / 2.0f) + paddingTop) - h7Var3.getTop()) - (p2dVar.x.getHeight() / 2.0f));
                }
                if (p2dVar.b0 != null || p2dVar.c0 < 1.0f) {
                    p2dVar.H0();
                }
                return true;
            default:
                g3d g3dVar = (g3d) obj;
                xwb xwbVar4 = g3dVar.n;
                if (xwbVar4 != null && g3dVar.F != null && xwbVar4.getHeight() > 0 && g3dVar.F.getHeight() > 0) {
                    float max2 = Math.max(g3dVar.fragmentView.getPaddingTop(), g3dVar.r.getY() + g3dVar.r.getHeight());
                    float max3 = Math.max(0.0f, Math.min(g3dVar.fragmentView.getHeight() - g3dVar.fragmentView.getPaddingBottom(), g3dVar.F.getY()) - max2);
                    float min2 = Math.min(1.0f, Math.max(0.0f, max3 - (Math.min(am.M(12.0f), max3 / 4.0f) * 2.0f)) / g3dVar.n.getHeight());
                    g3dVar.n.setPivotX(xwbVar.getWidth() / 2.0f);
                    g3dVar.n.setPivotY(xwbVar2.getHeight() / 2.0f);
                    g3dVar.n.setScaleX(min2);
                    g3dVar.n.setScaleY(min2);
                    g3dVar.n.setTranslationY((((max3 / 2.0f) + max2) - xwbVar3.getTop()) - (g3dVar.n.getHeight() / 2.0f));
                }
                return true;
        }
    }
}
