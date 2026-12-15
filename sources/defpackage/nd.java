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
        gg9 gg9Var;
        za zaVar;
        boolean z;
        h7 h7Var;
        h7 h7Var2;
        h7 h7Var3;
        uyb uybVar;
        uyb uybVar2;
        uyb uybVar3;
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
                ((r06) obj).invalidate();
                return true;
            case 7:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF3 = ProfileActivity.s7;
                profileActivity.f4();
                profileActivity.g4();
                profileActivity.h4();
                return true;
            case 8:
                kua kuaVar = (kua) obj;
                if (kuaVar.a && kuaVar.b > 0) {
                    kuaVar.f("PRE_DRAW_BEFORE", null, 0, 0, true);
                }
                kuaVar.s();
                if (kuaVar.h0 && (gg9Var = kuaVar.F) != null && !gg9Var.f0()) {
                    float p = kuaVar.p();
                    if (!Float.isInfinite(p)) {
                        kuaVar.h0 = false;
                        kuaVar.u(kuaVar.F, Math.round(p - kuaVar.V));
                        kuaVar.C();
                    }
                }
                if (kuaVar.a && kuaVar.b > 0) {
                    kuaVar.f("PRE_DRAW_AFTER", null, 0, 0, true);
                    kuaVar.b--;
                    kuaVar.c++;
                }
                return true;
            case 9:
                ((vbb) obj).u0();
                return true;
            case 10:
                m1d m1dVar = (m1d) ((q4b) obj).c;
                if (m1dVar.G) {
                    m1dVar.b1();
                }
                return true;
            case 11:
                b1d b1dVar = (b1d) obj;
                m1d m1dVar2 = b1dVar.e;
                if (m1dVar2.f0 != null && (zaVar = m1dVar2.a) != null) {
                    if (m1dVar2.w0 && !zaVar.canScrollVertically(1)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (m1dVar2.h0 != z) {
                        m1dVar2.h0 = z;
                        m1dVar2.f0.animate().cancel();
                        id6 id6Var = m1dVar2.f0;
                        if (z) {
                            id6Var.setVisibility(0);
                            m1dVar2.f0.animate().alpha(1.0f).setDuration(180L).setInterpolator(f73.g).start();
                        } else {
                            id6Var.setAlpha(0.0f);
                            m1dVar2.f0.setVisibility(4);
                        }
                    }
                }
                m1dVar2.j1();
                View m = m1dVar2.a.g3.m(m1dVar2.h);
                if (m != null) {
                    f = m.getY();
                    i = m.getHeight();
                }
                if (m != b1dVar.a || f != b1dVar.b || i != b1dVar.c) {
                    b1dVar.a = m;
                    b1dVar.b = f;
                    b1dVar.c = i;
                    m1dVar2.c1();
                }
                return true;
            case 12:
                r3d r3dVar = (r3d) obj;
                y1d y1dVar = r3dVar.c;
                float cardRotationX = y1dVar.getCardRotationX();
                float cardRotationY = y1dVar.getCardRotationY();
                if (cardRotationX != r3dVar.b0 || cardRotationY != r3dVar.c0) {
                    r3dVar.b0 = cardRotationX;
                    r3dVar.c0 = cardRotationY;
                    r3dVar.M.invalidate();
                }
                return true;
            case 13:
                x4d x4dVar = (x4d) ((h7) obj).c;
                h7 h7Var4 = x4dVar.x;
                if (h7Var4 != null && x4dVar.a0 != null && h7Var4.getHeight() > 0 && x4dVar.a0.getHeight() > 0) {
                    float paddingTop = x4dVar.fragmentView.getPaddingTop();
                    if (x4dVar.w.getVisibility() == 0) {
                        paddingTop = Math.max(paddingTop, (x4dVar.w.getScaleY() * (x4dVar.w.getContentBottom() - x4dVar.w.getPivotY())) + x4dVar.w.getPivotY() + x4dVar.w.getY());
                    }
                    float max = Math.max(0.0f, Math.min(x4dVar.fragmentView.getHeight() - x4dVar.fragmentView.getPaddingBottom(), x4dVar.a0.getY()) - paddingTop);
                    float min = Math.min(1.0f, Math.max(0.0f, max - (Math.min(bm.M(12.0f), max / 4.0f) * 2.0f)) / x4dVar.x.getHeight());
                    x4dVar.x.setPivotX(h7Var.getWidth() / 2.0f);
                    x4dVar.x.setPivotY(h7Var2.getHeight() / 2.0f);
                    x4dVar.x.setScaleX(min);
                    x4dVar.x.setScaleY(min);
                    x4dVar.x.setTranslationY((((max / 2.0f) + paddingTop) - h7Var3.getTop()) - (x4dVar.x.getHeight() / 2.0f));
                }
                if (x4dVar.b0 != null || x4dVar.c0 < 1.0f) {
                    x4dVar.H0();
                }
                return true;
            default:
                n5d n5dVar = (n5d) obj;
                uyb uybVar4 = n5dVar.n;
                if (uybVar4 != null && n5dVar.F != null && uybVar4.getHeight() > 0 && n5dVar.F.getHeight() > 0) {
                    float max2 = Math.max(n5dVar.fragmentView.getPaddingTop(), n5dVar.r.getY() + n5dVar.r.getHeight());
                    float max3 = Math.max(0.0f, Math.min(n5dVar.fragmentView.getHeight() - n5dVar.fragmentView.getPaddingBottom(), n5dVar.F.getY()) - max2);
                    float min2 = Math.min(1.0f, Math.max(0.0f, max3 - (Math.min(bm.M(12.0f), max3 / 4.0f) * 2.0f)) / n5dVar.n.getHeight());
                    n5dVar.n.setPivotX(uybVar.getWidth() / 2.0f);
                    n5dVar.n.setPivotY(uybVar2.getHeight() / 2.0f);
                    n5dVar.n.setScaleX(min2);
                    n5dVar.n.setScaleY(min2);
                    n5dVar.n.setTranslationY((((max3 / 2.0f) + max2) - uybVar3.getTop()) - (n5dVar.n.getHeight() / 2.0f));
                }
                return true;
        }
    }
}
