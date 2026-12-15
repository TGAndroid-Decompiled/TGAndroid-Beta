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
        ag9 ag9Var;
        za zaVar;
        boolean z;
        h7 h7Var;
        h7 h7Var2;
        h7 h7Var3;
        jyb jybVar;
        jyb jybVar2;
        jyb jybVar3;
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
                xo4 xo4Var = ((EditTextBoldCursor) obj).Z0;
                if (xo4Var != null) {
                    xo4Var.c();
                }
                return true;
            case 6:
                ((m06) obj).invalidate();
                return true;
            case 7:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF3 = ProfileActivity.s7;
                profileActivity.f4();
                profileActivity.g4();
                profileActivity.h4();
                return true;
            case 8:
                eua euaVar = (eua) obj;
                if (euaVar.a && euaVar.b > 0) {
                    euaVar.f("PRE_DRAW_BEFORE", null, 0, 0, true);
                }
                euaVar.s();
                if (euaVar.h0 && (ag9Var = euaVar.F) != null && !ag9Var.f0()) {
                    float p = euaVar.p();
                    if (!Float.isInfinite(p)) {
                        euaVar.h0 = false;
                        euaVar.u(euaVar.F, Math.round(p - euaVar.V));
                        euaVar.C();
                    }
                }
                if (euaVar.a && euaVar.b > 0) {
                    euaVar.f("PRE_DRAW_AFTER", null, 0, 0, true);
                    euaVar.b--;
                    euaVar.c++;
                }
                return true;
            case 9:
                ((pbb) obj).u0();
                return true;
            case 10:
                z0d z0dVar = (z0d) ((k4b) obj).c;
                if (z0dVar.G) {
                    z0dVar.b1();
                }
                return true;
            case 11:
                o0d o0dVar = (o0d) obj;
                z0d z0dVar2 = o0dVar.e;
                if (z0dVar2.f0 != null && (zaVar = z0dVar2.a) != null) {
                    if (z0dVar2.w0 && !zaVar.canScrollVertically(1)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z0dVar2.h0 != z) {
                        z0dVar2.h0 = z;
                        z0dVar2.f0.animate().cancel();
                        dd6 dd6Var = z0dVar2.f0;
                        if (z) {
                            dd6Var.setVisibility(0);
                            z0dVar2.f0.animate().alpha(1.0f).setDuration(180L).setInterpolator(f73.g).start();
                        } else {
                            dd6Var.setAlpha(0.0f);
                            z0dVar2.f0.setVisibility(4);
                        }
                    }
                }
                z0dVar2.j1();
                View m = z0dVar2.a.g3.m(z0dVar2.h);
                if (m != null) {
                    f = m.getY();
                    i = m.getHeight();
                }
                if (m != o0dVar.a || f != o0dVar.b || i != o0dVar.c) {
                    o0dVar.a = m;
                    o0dVar.b = f;
                    o0dVar.c = i;
                    z0dVar2.c1();
                }
                return true;
            case 12:
                e3d e3dVar = (e3d) obj;
                l1d l1dVar = e3dVar.c;
                float cardRotationX = l1dVar.getCardRotationX();
                float cardRotationY = l1dVar.getCardRotationY();
                if (cardRotationX != e3dVar.b0 || cardRotationY != e3dVar.c0) {
                    e3dVar.b0 = cardRotationX;
                    e3dVar.c0 = cardRotationY;
                    e3dVar.M.invalidate();
                }
                return true;
            case 13:
                j4d j4dVar = (j4d) ((h7) obj).c;
                h7 h7Var4 = j4dVar.x;
                if (h7Var4 != null && j4dVar.a0 != null && h7Var4.getHeight() > 0 && j4dVar.a0.getHeight() > 0) {
                    float paddingTop = j4dVar.fragmentView.getPaddingTop();
                    if (j4dVar.w.getVisibility() == 0) {
                        paddingTop = Math.max(paddingTop, (j4dVar.w.getScaleY() * (j4dVar.w.getContentBottom() - j4dVar.w.getPivotY())) + j4dVar.w.getPivotY() + j4dVar.w.getY());
                    }
                    float max = Math.max(0.0f, Math.min(j4dVar.fragmentView.getHeight() - j4dVar.fragmentView.getPaddingBottom(), j4dVar.a0.getY()) - paddingTop);
                    float min = Math.min(1.0f, Math.max(0.0f, max - (Math.min(bm.M(12.0f), max / 4.0f) * 2.0f)) / j4dVar.x.getHeight());
                    j4dVar.x.setPivotX(h7Var.getWidth() / 2.0f);
                    j4dVar.x.setPivotY(h7Var2.getHeight() / 2.0f);
                    j4dVar.x.setScaleX(min);
                    j4dVar.x.setScaleY(min);
                    j4dVar.x.setTranslationY((((max / 2.0f) + paddingTop) - h7Var3.getTop()) - (j4dVar.x.getHeight() / 2.0f));
                }
                if (j4dVar.b0 != null || j4dVar.c0 < 1.0f) {
                    j4dVar.H0();
                }
                return true;
            default:
                z4d z4dVar = (z4d) obj;
                jyb jybVar4 = z4dVar.n;
                if (jybVar4 != null && z4dVar.F != null && jybVar4.getHeight() > 0 && z4dVar.F.getHeight() > 0) {
                    float max2 = Math.max(z4dVar.fragmentView.getPaddingTop(), z4dVar.r.getY() + z4dVar.r.getHeight());
                    float max3 = Math.max(0.0f, Math.min(z4dVar.fragmentView.getHeight() - z4dVar.fragmentView.getPaddingBottom(), z4dVar.F.getY()) - max2);
                    float min2 = Math.min(1.0f, Math.max(0.0f, max3 - (Math.min(bm.M(12.0f), max3 / 4.0f) * 2.0f)) / z4dVar.n.getHeight());
                    z4dVar.n.setPivotX(jybVar.getWidth() / 2.0f);
                    z4dVar.n.setPivotY(jybVar2.getHeight() / 2.0f);
                    z4dVar.n.setScaleX(min2);
                    z4dVar.n.setScaleY(min2);
                    z4dVar.n.setTranslationY((((max3 / 2.0f) + max2) - jybVar3.getTop()) - (z4dVar.n.getHeight() / 2.0f));
                }
                return true;
        }
    }
}
