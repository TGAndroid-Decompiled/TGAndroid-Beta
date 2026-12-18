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
public final class od implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final Object b;

    public od(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean onPreDraw() {
        a aVar;
        bn9 bn9Var;
        za zaVar;
        boolean z;
        h7 h7Var;
        h7 h7Var2;
        h7 h7Var3;
        y6c y6cVar;
        y6c y6cVar2;
        y6c y6cVar3;
        byte b = this.a;
        a82 a82Var = null;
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
                qd qdVar = (qd) obj;
                if (qdVar.w.H0 != null && qdVar.a()) {
                    qdVar.invalidate();
                }
                return true;
            case 1:
                de deVar = (de) obj;
                if (deVar.h != null) {
                    ViewTreeObserver viewTreeObserver = deVar.g.getViewTreeObserver();
                    if (viewTreeObserver.isAlive()) {
                        viewTreeObserver.removeOnPreDrawListener(deVar.h);
                    }
                    deVar.h = null;
                    deVar.g = null;
                }
                AnimatorSet d = deVar.d(1.0f, 1.0f, null);
                deVar.a = d;
                d.start();
                deVar.q();
                return true;
            case 2:
                aVar = ((e) ((eu1) obj).d).actionBar;
                aVar.invalidate();
                return true;
            case 3:
                d42 d42Var = (d42) obj;
                nz nzVar = d42Var.i3;
                d42Var.S();
                if (d42Var.K1 != null) {
                    if (nzVar.j != d42Var.c4) {
                        d42Var.t1();
                    }
                    d42Var.C(nzVar);
                }
                RectF rectF = d42Var.r4;
                RectF rectF2 = d42Var.s4;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = d42Var.s1;
                if (chatAttachAlertPhotoLayout != null) {
                    a82Var = chatAttachAlertPhotoLayout.T;
                }
                if (chatAttachAlertPhotoLayout != null && a82Var != null && !d42Var.o1 && nzVar.x && d42Var.K1 == chatAttachAlertPhotoLayout && d42Var.L1 == null && !nzVar.m && !chatAttachAlertPhotoLayout.k1 && chatAttachAlertPhotoLayout.getVisibility() == 0 && chatAttachAlertPhotoLayout.getAlpha() == 1.0f && chatAttachAlertPhotoLayout.getTranslationX() == 0.0f && chatAttachAlertPhotoLayout.getScaleX() == 1.0f && chatAttachAlertPhotoLayout.getScaleY() == 1.0f && a82Var.getVisibility() == 0 && a82Var.getAlpha() == 1.0f && a82Var.getTranslationX() == 0.0f && a82Var.getScaleX() == 1.0f && a82Var.getScaleY() == 1.0f && a82Var.getWidth() > 0 && a82Var.getHeight() > 0 && !a82Var.e1()) {
                    z2 = true;
                }
                if (z2) {
                    float x = a82Var.getX() + chatAttachAlertPhotoLayout.getX();
                    float y = chatAttachAlertPhotoLayout.getY() + a82Var.getY();
                    rectF2.set(x + 1.0f, nzVar.u + cm.M(24.0f) + 1.0f, (x + a82Var.getWidth()) - 1.0f, (a82Var.getHeight() + y) - 1.0f);
                    z2 = !rectF2.isEmpty();
                    f = y;
                }
                if (z2 != d42Var.t4 || (z2 && !rectF2.equals(rectF))) {
                    d42Var.t4 = z2;
                    if (z2) {
                        rectF.set(rectF2);
                        d42Var.u4 = ((rectF.top - 1.0f) - f) - 1.0f;
                    } else {
                        d42Var.u4 = Float.NaN;
                    }
                    d42Var.d.invalidate();
                    if (a82Var != null) {
                        a82Var.invalidate();
                    }
                }
                return true;
            case 4:
                k72 k72Var = (k72) obj;
                x62 x62Var = k72Var.d.l2;
                if (x62Var != null) {
                    f = x62Var.d;
                }
                if (f != k72Var.U0) {
                    k72Var.U0 = f;
                    k72Var.w0();
                }
                return true;
            case 5:
                Field field = EditTextBoldCursor.I1;
                ss4 ss4Var = ((EditTextBoldCursor) obj).c1;
                if (ss4Var != null) {
                    ss4Var.c();
                }
                return true;
            case 6:
                ((u56) obj).invalidate();
                return true;
            case 7:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF3 = ProfileActivity.v7;
                profileActivity.m4();
                profileActivity.n4();
                profileActivity.o4();
                return true;
            case 8:
                e2b e2bVar = (e2b) obj;
                if (e2bVar.a && e2bVar.b > 0) {
                    e2bVar.f("PRE_DRAW_BEFORE", null, 0, 0, true);
                }
                e2bVar.s();
                if (e2bVar.k0 && (bn9Var = e2bVar.I) != null && !bn9Var.g0()) {
                    float p = e2bVar.p();
                    if (!Float.isInfinite(p)) {
                        e2bVar.k0 = false;
                        e2bVar.u(e2bVar.I, Math.round(p - e2bVar.b0));
                        e2bVar.C();
                    }
                }
                if (e2bVar.a && e2bVar.b > 0) {
                    e2bVar.f("PRE_DRAW_AFTER", null, 0, 0, true);
                    e2bVar.b--;
                    e2bVar.c++;
                }
                return true;
            case 9:
                ((njb) obj).B0();
                return true;
            case 10:
                vbd vbdVar = (vbd) ((i8c) obj).b;
                if (vbdVar.J) {
                    vbdVar.i1();
                }
                return true;
            case 11:
                kbd kbdVar = (kbd) obj;
                vbd vbdVar2 = kbdVar.e;
                if (vbdVar2.i0 != null && (zaVar = vbdVar2.a) != null) {
                    if (vbdVar2.z0 && !zaVar.canScrollVertically(1)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (vbdVar2.k0 != z) {
                        vbdVar2.k0 = z;
                        vbdVar2.i0.animate().cancel();
                        mi6 mi6Var = vbdVar2.i0;
                        if (z) {
                            mi6Var.setVisibility(0);
                            vbdVar2.i0.animate().alpha(1.0f).setDuration(180L).setInterpolator(i83.g).start();
                        } else {
                            mi6Var.setAlpha(0.0f);
                            vbdVar2.i0.setVisibility(4);
                        }
                    }
                }
                vbdVar2.q1();
                View m = vbdVar2.a.j3.m(vbdVar2.h);
                if (m != null) {
                    f = m.getY();
                    i = m.getHeight();
                }
                if (m != kbdVar.a || f != kbdVar.b || i != kbdVar.c) {
                    kbdVar.a = m;
                    kbdVar.b = f;
                    kbdVar.c = i;
                    vbdVar2.j1();
                }
                return true;
            case 12:
                zdd zddVar = (zdd) obj;
                hcd hcdVar = zddVar.c;
                float cardRotationX = hcdVar.getCardRotationX();
                float cardRotationY = hcdVar.getCardRotationY();
                if (cardRotationX != zddVar.e0 || cardRotationY != zddVar.f0) {
                    zddVar.e0 = cardRotationX;
                    zddVar.f0 = cardRotationY;
                    zddVar.P.invalidate();
                }
                return true;
            case 13:
                ffd ffdVar = (ffd) ((h7) obj).c;
                h7 h7Var4 = ffdVar.x;
                if (h7Var4 != null && ffdVar.d0 != null && h7Var4.getHeight() > 0 && ffdVar.d0.getHeight() > 0) {
                    float paddingTop = ffdVar.fragmentView.getPaddingTop();
                    if (ffdVar.w.getVisibility() == 0) {
                        paddingTop = Math.max(paddingTop, (ffdVar.w.getScaleY() * (ffdVar.w.getContentBottom() - ffdVar.w.getPivotY())) + ffdVar.w.getPivotY() + ffdVar.w.getY());
                    }
                    float max = Math.max(0.0f, Math.min(ffdVar.fragmentView.getHeight() - ffdVar.fragmentView.getPaddingBottom(), ffdVar.d0.getY()) - paddingTop);
                    float min = Math.min(1.0f, Math.max(0.0f, max - (Math.min(cm.M(12.0f), max / 4.0f) * 2.0f)) / ffdVar.x.getHeight());
                    ffdVar.x.setPivotX(h7Var.getWidth() / 2.0f);
                    ffdVar.x.setPivotY(h7Var2.getHeight() / 2.0f);
                    ffdVar.x.setScaleX(min);
                    ffdVar.x.setScaleY(min);
                    ffdVar.x.setTranslationY((((max / 2.0f) + paddingTop) - h7Var3.getTop()) - (ffdVar.x.getHeight() / 2.0f));
                }
                if (ffdVar.e0 != null || ffdVar.f0 < 1.0f) {
                    ffdVar.O0();
                }
                return true;
            default:
                vfd vfdVar = (vfd) obj;
                y6c y6cVar4 = vfdVar.n;
                if (y6cVar4 != null && vfdVar.I != null && y6cVar4.getHeight() > 0 && vfdVar.I.getHeight() > 0) {
                    float max2 = Math.max(vfdVar.fragmentView.getPaddingTop(), vfdVar.r.getY() + vfdVar.r.getHeight());
                    float max3 = Math.max(0.0f, Math.min(vfdVar.fragmentView.getHeight() - vfdVar.fragmentView.getPaddingBottom(), vfdVar.I.getY()) - max2);
                    float min2 = Math.min(1.0f, Math.max(0.0f, max3 - (Math.min(cm.M(12.0f), max3 / 4.0f) * 2.0f)) / vfdVar.n.getHeight());
                    vfdVar.n.setPivotX(y6cVar.getWidth() / 2.0f);
                    vfdVar.n.setPivotY(y6cVar2.getHeight() / 2.0f);
                    vfdVar.n.setScaleX(min2);
                    vfdVar.n.setScaleY(min2);
                    vfdVar.n.setTranslationY((((max3 / 2.0f) + max2) - y6cVar3.getTop()) - (vfdVar.n.getHeight() / 2.0f));
                }
                return true;
        }
    }
}
