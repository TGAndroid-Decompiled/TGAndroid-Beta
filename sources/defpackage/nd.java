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
public final class nd implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final Object b;

    public nd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean onPreDraw() {
        a aVar;
        eg9 eg9Var;
        za zaVar;
        boolean z;
        h7 h7Var;
        h7 h7Var2;
        h7 h7Var3;
        syb sybVar;
        syb sybVar2;
        syb sybVar3;
        byte b = this.a;
        x20 x20Var = null;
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
                pd pdVar = (pd) obj;
                if (pdVar.w.E0 != null && pdVar.a()) {
                    pdVar.invalidate();
                }
                return true;
            case 1:
                ce ceVar = (ce) obj;
                if (ceVar.h != null) {
                    ViewTreeObserver viewTreeObserver = ceVar.g.getViewTreeObserver();
                    if (viewTreeObserver.isAlive()) {
                        viewTreeObserver.removeOnPreDrawListener(ceVar.h);
                    }
                    ceVar.h = null;
                    ceVar.g = null;
                }
                AnimatorSet d = ceVar.d(1.0f, 1.0f, null);
                ceVar.a = d;
                d.start();
                ceVar.q();
                return true;
            case 2:
                aVar = ((e) ((mt1) obj).d).actionBar;
                aVar.invalidate();
                return true;
            case 3:
                b32 b32Var = (b32) obj;
                iz izVar = b32Var.f3;
                b32Var.T();
                if (b32Var.H1 != null) {
                    if (izVar.j != b32Var.Z3) {
                        b32Var.t1();
                    }
                    b32Var.D(izVar);
                }
                RectF rectF = b32Var.o4;
                RectF rectF2 = b32Var.p4;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
                if (chatAttachAlertPhotoLayout != null) {
                    x20Var = chatAttachAlertPhotoLayout.Q;
                }
                if (chatAttachAlertPhotoLayout != null && x20Var != null && !b32Var.l1 && izVar.x && b32Var.H1 == chatAttachAlertPhotoLayout && b32Var.I1 == null && !izVar.m && !chatAttachAlertPhotoLayout.n1 && chatAttachAlertPhotoLayout.getVisibility() == 0 && chatAttachAlertPhotoLayout.getAlpha() == 1.0f && chatAttachAlertPhotoLayout.getTranslationX() == 0.0f && chatAttachAlertPhotoLayout.getScaleX() == 1.0f && chatAttachAlertPhotoLayout.getScaleY() == 1.0f && x20Var.getVisibility() == 0 && x20Var.getAlpha() == 1.0f && x20Var.getTranslationX() == 0.0f && x20Var.getScaleX() == 1.0f && x20Var.getScaleY() == 1.0f && x20Var.getWidth() > 0 && x20Var.getHeight() > 0 && !x20Var.e1()) {
                    z2 = true;
                }
                if (z2) {
                    float x = x20Var.getX() + chatAttachAlertPhotoLayout.getX();
                    float y = chatAttachAlertPhotoLayout.getY() + x20Var.getY();
                    rectF2.set(x + 1.0f, izVar.u + bm.M(24.0f) + 1.0f, (x + x20Var.getWidth()) - 1.0f, (x20Var.getHeight() + y) - 1.0f);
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
                    if (x20Var != null) {
                        x20Var.invalidate();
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
                    i62Var.x0();
                }
                return true;
            case 5:
                Field field = EditTextBoldCursor.F1;
                ap4 ap4Var = ((EditTextBoldCursor) obj).Z0;
                if (ap4Var != null) {
                    ap4Var.c();
                }
                return true;
            case 6:
                ((p06) obj).invalidate();
                return true;
            case 7:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF3 = ProfileActivity.s7;
                profileActivity.f4();
                profileActivity.g4();
                profileActivity.h4();
                return true;
            case 8:
                iua iuaVar = (iua) obj;
                if (iuaVar.a && iuaVar.b > 0) {
                    iuaVar.f("PRE_DRAW_BEFORE", null, 0, 0, true);
                }
                iuaVar.s();
                if (iuaVar.h0 && (eg9Var = iuaVar.F) != null && !eg9Var.f0()) {
                    float p = iuaVar.p();
                    if (!Float.isInfinite(p)) {
                        iuaVar.h0 = false;
                        iuaVar.u(iuaVar.F, Math.round(p - iuaVar.V));
                        iuaVar.C();
                    }
                }
                if (iuaVar.a && iuaVar.b > 0) {
                    iuaVar.f("PRE_DRAW_AFTER", null, 0, 0, true);
                    iuaVar.b--;
                    iuaVar.c++;
                }
                return true;
            case 9:
                ((tbb) obj).u0();
                return true;
            case 10:
                k1d k1dVar = (k1d) ((o4b) obj).c;
                if (k1dVar.G) {
                    k1dVar.b1();
                }
                return true;
            case 11:
                z0d z0dVar = (z0d) obj;
                k1d k1dVar2 = z0dVar.e;
                if (k1dVar2.f0 != null && (zaVar = k1dVar2.a) != null) {
                    if (k1dVar2.w0 && !zaVar.canScrollVertically(1)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (k1dVar2.h0 != z) {
                        k1dVar2.h0 = z;
                        k1dVar2.f0.animate().cancel();
                        gd6 gd6Var = k1dVar2.f0;
                        if (z) {
                            gd6Var.setVisibility(0);
                            k1dVar2.f0.animate().alpha(1.0f).setDuration(180L).setInterpolator(f73.g).start();
                        } else {
                            gd6Var.setAlpha(0.0f);
                            k1dVar2.f0.setVisibility(4);
                        }
                    }
                }
                k1dVar2.j1();
                View m = k1dVar2.a.g3.m(k1dVar2.h);
                if (m != null) {
                    f = m.getY();
                    i = m.getHeight();
                }
                if (m != z0dVar.a || f != z0dVar.b || i != z0dVar.c) {
                    z0dVar.a = m;
                    z0dVar.b = f;
                    z0dVar.c = i;
                    k1dVar2.c1();
                }
                return true;
            case 12:
                p3d p3dVar = (p3d) obj;
                w1d w1dVar = p3dVar.c;
                float cardRotationX = w1dVar.getCardRotationX();
                float cardRotationY = w1dVar.getCardRotationY();
                if (cardRotationX != p3dVar.b0 || cardRotationY != p3dVar.c0) {
                    p3dVar.b0 = cardRotationX;
                    p3dVar.c0 = cardRotationY;
                    p3dVar.M.invalidate();
                }
                return true;
            case 13:
                v4d v4dVar = (v4d) ((h7) obj).c;
                h7 h7Var4 = v4dVar.x;
                if (h7Var4 != null && v4dVar.a0 != null && h7Var4.getHeight() > 0 && v4dVar.a0.getHeight() > 0) {
                    float paddingTop = v4dVar.fragmentView.getPaddingTop();
                    if (v4dVar.w.getVisibility() == 0) {
                        paddingTop = Math.max(paddingTop, (v4dVar.w.getScaleY() * (v4dVar.w.getContentBottom() - v4dVar.w.getPivotY())) + v4dVar.w.getPivotY() + v4dVar.w.getY());
                    }
                    float max = Math.max(0.0f, Math.min(v4dVar.fragmentView.getHeight() - v4dVar.fragmentView.getPaddingBottom(), v4dVar.a0.getY()) - paddingTop);
                    float min = Math.min(1.0f, Math.max(0.0f, max - (Math.min(bm.M(12.0f), max / 4.0f) * 2.0f)) / v4dVar.x.getHeight());
                    v4dVar.x.setPivotX(h7Var.getWidth() / 2.0f);
                    v4dVar.x.setPivotY(h7Var2.getHeight() / 2.0f);
                    v4dVar.x.setScaleX(min);
                    v4dVar.x.setScaleY(min);
                    v4dVar.x.setTranslationY((((max / 2.0f) + paddingTop) - h7Var3.getTop()) - (v4dVar.x.getHeight() / 2.0f));
                }
                if (v4dVar.b0 != null || v4dVar.c0 < 1.0f) {
                    v4dVar.H0();
                }
                return true;
            default:
                l5d l5dVar = (l5d) obj;
                syb sybVar4 = l5dVar.n;
                if (sybVar4 != null && l5dVar.F != null && sybVar4.getHeight() > 0 && l5dVar.F.getHeight() > 0) {
                    float max2 = Math.max(l5dVar.fragmentView.getPaddingTop(), l5dVar.r.getY() + l5dVar.r.getHeight());
                    float max3 = Math.max(0.0f, Math.min(l5dVar.fragmentView.getHeight() - l5dVar.fragmentView.getPaddingBottom(), l5dVar.F.getY()) - max2);
                    float min2 = Math.min(1.0f, Math.max(0.0f, max3 - (Math.min(bm.M(12.0f), max3 / 4.0f) * 2.0f)) / l5dVar.n.getHeight());
                    l5dVar.n.setPivotX(sybVar.getWidth() / 2.0f);
                    l5dVar.n.setPivotY(sybVar2.getHeight() / 2.0f);
                    l5dVar.n.setScaleX(min2);
                    l5dVar.n.setScaleY(min2);
                    l5dVar.n.setTranslationY((((max3 / 2.0f) + max2) - sybVar3.getTop()) - (l5dVar.n.getHeight() / 2.0f));
                }
                return true;
        }
    }
}
