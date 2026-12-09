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
        hf9 hf9Var;
        za zaVar;
        boolean z;
        h7 h7Var;
        h7 h7Var2;
        h7 h7Var3;
        bxb bxbVar;
        bxb bxbVar2;
        bxb bxbVar3;
        byte b = this.a;
        b72 b72Var = null;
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
                aVar = ((e) ((pt1) obj).d).actionBar;
                aVar.invalidate();
                return true;
            case 3:
                f32 f32Var = (f32) obj;
                jz jzVar = f32Var.f3;
                f32Var.T();
                if (f32Var.H1 != null) {
                    if (jzVar.j != f32Var.Z3) {
                        f32Var.t1();
                    }
                    f32Var.E(jzVar);
                }
                RectF rectF = f32Var.o4;
                RectF rectF2 = f32Var.p4;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f32Var.p1;
                if (chatAttachAlertPhotoLayout != null) {
                    b72Var = chatAttachAlertPhotoLayout.Q;
                }
                if (chatAttachAlertPhotoLayout != null && b72Var != null && !f32Var.l1 && jzVar.x && f32Var.H1 == chatAttachAlertPhotoLayout && f32Var.I1 == null && !jzVar.m && !chatAttachAlertPhotoLayout.b1 && chatAttachAlertPhotoLayout.getVisibility() == 0 && chatAttachAlertPhotoLayout.getAlpha() == 1.0f && chatAttachAlertPhotoLayout.getTranslationX() == 0.0f && chatAttachAlertPhotoLayout.getScaleX() == 1.0f && chatAttachAlertPhotoLayout.getScaleY() == 1.0f && b72Var.getVisibility() == 0 && b72Var.getAlpha() == 1.0f && b72Var.getTranslationX() == 0.0f && b72Var.getScaleX() == 1.0f && b72Var.getScaleY() == 1.0f && b72Var.getWidth() > 0 && b72Var.getHeight() > 0 && !b72Var.e1()) {
                    z2 = true;
                }
                if (z2) {
                    float x = b72Var.getX() + chatAttachAlertPhotoLayout.getX();
                    float y = chatAttachAlertPhotoLayout.getY() + b72Var.getY();
                    rectF2.set(x + 1.0f, jzVar.u + bm.M(24.0f) + 1.0f, (x + b72Var.getWidth()) - 1.0f, (b72Var.getHeight() + y) - 1.0f);
                    z2 = !rectF2.isEmpty();
                    f = y;
                }
                if (z2 != f32Var.q4 || (z2 && !rectF2.equals(rectF))) {
                    f32Var.q4 = z2;
                    if (z2) {
                        rectF.set(rectF2);
                        f32Var.r4 = ((rectF.top - 1.0f) - f) - 1.0f;
                    } else {
                        f32Var.r4 = Float.NaN;
                    }
                    f32Var.d.invalidate();
                    if (b72Var != null) {
                        b72Var.invalidate();
                    }
                }
                return true;
            case 4:
                l62 l62Var = (l62) obj;
                z52 z52Var = l62Var.d.i2;
                if (z52Var != null) {
                    f = z52Var.d;
                }
                if (f != l62Var.R0) {
                    l62Var.R0 = f;
                    l62Var.w0();
                }
                return true;
            case 5:
                Field field = EditTextBoldCursor.F1;
                ko4 ko4Var = ((EditTextBoldCursor) obj).Z0;
                if (ko4Var != null) {
                    ko4Var.c();
                }
                return true;
            case 6:
                ((sz5) obj).invalidate();
                return true;
            case 7:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF3 = ProfileActivity.s7;
                profileActivity.e4();
                profileActivity.f4();
                profileActivity.g4();
                return true;
            case 8:
                cta ctaVar = (cta) obj;
                if (ctaVar.a && ctaVar.b > 0) {
                    ctaVar.f("PRE_DRAW_BEFORE", null, 0, 0, true);
                }
                ctaVar.s();
                if (ctaVar.h0 && (hf9Var = ctaVar.F) != null && !hf9Var.e0()) {
                    float p = ctaVar.p();
                    if (!Float.isInfinite(p)) {
                        ctaVar.h0 = false;
                        ctaVar.u(ctaVar.F, Math.round(p - ctaVar.V));
                        ctaVar.C();
                    }
                }
                if (ctaVar.a && ctaVar.b > 0) {
                    ctaVar.f("PRE_DRAW_AFTER", null, 0, 0, true);
                    ctaVar.b--;
                    ctaVar.c++;
                }
                return true;
            case 9:
                ((hab) obj).t0();
                return true;
            case 10:
                ozc ozcVar = (ozc) ((gyb) obj).b;
                if (ozcVar.G) {
                    ozcVar.a1();
                }
                return true;
            case 11:
                dzc dzcVar = (dzc) obj;
                ozc ozcVar2 = dzcVar.e;
                if (ozcVar2.f0 != null && (zaVar = ozcVar2.a) != null) {
                    if (ozcVar2.w0 && !zaVar.canScrollVertically(1)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (ozcVar2.h0 != z) {
                        ozcVar2.h0 = z;
                        ozcVar2.f0.animate().cancel();
                        ic6 ic6Var = ozcVar2.f0;
                        if (z) {
                            ic6Var.setVisibility(0);
                            ozcVar2.f0.animate().alpha(1.0f).setDuration(180L).setInterpolator(t63.g).start();
                        } else {
                            ic6Var.setAlpha(0.0f);
                            ozcVar2.f0.setVisibility(4);
                        }
                    }
                }
                ozcVar2.i1();
                View m = ozcVar2.a.g3.m(ozcVar2.h);
                if (m != null) {
                    f = m.getY();
                    i = m.getHeight();
                }
                if (m != dzcVar.a || f != dzcVar.b || i != dzcVar.c) {
                    dzcVar.a = m;
                    dzcVar.b = f;
                    dzcVar.c = i;
                    ozcVar2.b1();
                }
                return true;
            case 12:
                t1d t1dVar = (t1d) obj;
                b0d b0dVar = t1dVar.c;
                float cardRotationX = b0dVar.getCardRotationX();
                float cardRotationY = b0dVar.getCardRotationY();
                if (cardRotationX != t1dVar.b0 || cardRotationY != t1dVar.c0) {
                    t1dVar.b0 = cardRotationX;
                    t1dVar.c0 = cardRotationY;
                    t1dVar.M.invalidate();
                }
                return true;
            case 13:
                a3d a3dVar = (a3d) ((h7) obj).c;
                h7 h7Var4 = a3dVar.x;
                if (h7Var4 != null && a3dVar.a0 != null && h7Var4.getHeight() > 0 && a3dVar.a0.getHeight() > 0) {
                    float paddingTop = a3dVar.fragmentView.getPaddingTop();
                    if (a3dVar.w.getVisibility() == 0) {
                        paddingTop = Math.max(paddingTop, (a3dVar.w.getScaleY() * (a3dVar.w.getContentBottom() - a3dVar.w.getPivotY())) + a3dVar.w.getPivotY() + a3dVar.w.getY());
                    }
                    float max = Math.max(0.0f, Math.min(a3dVar.fragmentView.getHeight() - a3dVar.fragmentView.getPaddingBottom(), a3dVar.a0.getY()) - paddingTop);
                    float min = Math.min(1.0f, Math.max(0.0f, max - (Math.min(bm.M(12.0f), max / 4.0f) * 2.0f)) / a3dVar.x.getHeight());
                    a3dVar.x.setPivotX(h7Var.getWidth() / 2.0f);
                    a3dVar.x.setPivotY(h7Var2.getHeight() / 2.0f);
                    a3dVar.x.setScaleX(min);
                    a3dVar.x.setScaleY(min);
                    a3dVar.x.setTranslationY((((max / 2.0f) + paddingTop) - h7Var3.getTop()) - (a3dVar.x.getHeight() / 2.0f));
                }
                if (a3dVar.b0 != null || a3dVar.c0 < 1.0f) {
                    a3dVar.G0();
                }
                return true;
            default:
                q3d q3dVar = (q3d) obj;
                bxb bxbVar4 = q3dVar.n;
                if (bxbVar4 != null && q3dVar.F != null && bxbVar4.getHeight() > 0 && q3dVar.F.getHeight() > 0) {
                    float max2 = Math.max(q3dVar.fragmentView.getPaddingTop(), q3dVar.r.getY() + q3dVar.r.getHeight());
                    float max3 = Math.max(0.0f, Math.min(q3dVar.fragmentView.getHeight() - q3dVar.fragmentView.getPaddingBottom(), q3dVar.F.getY()) - max2);
                    float min2 = Math.min(1.0f, Math.max(0.0f, max3 - (Math.min(bm.M(12.0f), max3 / 4.0f) * 2.0f)) / q3dVar.n.getHeight());
                    q3dVar.n.setPivotX(bxbVar.getWidth() / 2.0f);
                    q3dVar.n.setPivotY(bxbVar2.getHeight() / 2.0f);
                    q3dVar.n.setScaleX(min2);
                    q3dVar.n.setScaleY(min2);
                    q3dVar.n.setTranslationY((((max3 / 2.0f) + max2) - bxbVar3.getTop()) - (q3dVar.n.getHeight() / 2.0f));
                }
                return true;
        }
    }
}
