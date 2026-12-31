package defpackage;

import android.animation.AnimatorSet;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.reflect.Field;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ProfileActivity;
public final class gc implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final Object b;

    public gc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean onPreDraw() {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        a aVar;
        Object[] objArr;
        boolean z;
        rb9 rb9Var;
        za zaVar;
        boolean z2;
        h7 h7Var;
        h7 h7Var2;
        h7 h7Var3;
        nve nveVar;
        nve nveVar2;
        nve nveVar3;
        byte b = this.a;
        n52 n52Var = null;
        boolean z3 = false;
        int i = 0;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        boolean z4 = false;
        z3 = false;
        float f = 0.0f;
        Object obj = this.b;
        switch (b) {
            case 0:
                dd ddVar = (dd) obj;
                View view = ddVar.b;
                int[] iArr = ddVar.r;
                view.getLocationInWindow(iArr);
                int i2 = iArr[1];
                if (i2 != ddVar.s) {
                    ddVar.s = i2;
                    yoa yoaVar = ddVar.c;
                    if (yoaVar.d != null && (actionBarPopupWindow$ActionBarPopupWindowLayout = yoaVar.f) != null && actionBarPopupWindow$ActionBarPopupWindowLayout.getParent() == yoaVar && yoaVar.getWidth() != 0) {
                        yoaVar.onMeasure(View.MeasureSpec.makeMeasureSpec(yoaVar.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(yoaVar.getHeight(), 1073741824));
                        yoaVar.onLayout(false, yoaVar.getLeft(), yoaVar.getTop(), yoaVar.getRight(), yoaVar.getBottom());
                        yoaVar.invalidate();
                    }
                }
                return true;
            case 1:
                oe oeVar = (oe) obj;
                if (oeVar.w.H0 != null && oeVar.a()) {
                    oeVar.invalidate();
                }
                return true;
            case 2:
                af afVar = (af) obj;
                if (afVar.h != null) {
                    ViewTreeObserver viewTreeObserver = afVar.g.getViewTreeObserver();
                    if (viewTreeObserver.isAlive()) {
                        viewTreeObserver.removeOnPreDrawListener(afVar.h);
                    }
                    afVar.h = null;
                    afVar.g = null;
                }
                AnimatorSet d = afVar.d(1.0f, 1.0f, null);
                afVar.a = d;
                d.start();
                afVar.q();
                return true;
            case 3:
                aVar = ((e) ((ks1) obj).d).actionBar;
                aVar.invalidate();
                return true;
            case 4:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                float f2 = ChatActivityEnterView.s9;
                vw1 vw1Var = chatActivityEnterView.j2;
                rw1 rw1Var = chatActivityEnterView.i1;
                if (rw1Var != null && rw1Var.getVisibility() == 0) {
                    objArr = 1;
                } else {
                    objArr = null;
                }
                if (objArr == null || chatActivityEnterView.x3) {
                    chatActivityEnterView.q7 = false;
                }
                xo3 xo3Var = chatActivityEnterView.m1;
                if ((xo3Var == null || !xo3Var.q()) && !chatActivityEnterView.q7 && (chatActivityEnterView.x3 || (chatActivityEnterView.n <= 0.0f && (objArr != null || chatActivityEnterView.p7)))) {
                    z = true;
                } else {
                    z = false;
                }
                if (chatActivityEnterView.p7 != z && chatActivityEnterView.j7 != null) {
                    chatActivityEnterView.p7 = z;
                    chatActivityEnterView.w2();
                    chatActivityEnterView.requestLayout();
                }
                if (chatActivityEnterView.X0()) {
                    float e = chatActivityEnterView.n7.e(!chatActivityEnterView.p7);
                    un unVar = chatActivityEnterView.m7;
                    xo3 xo3Var2 = chatActivityEnterView.m1;
                    if (xo3Var2 != null && xo3Var2.q()) {
                        z3 = true;
                    }
                    float e2 = unVar.e(z3);
                    float max = Math.max(Math.min(Math.min(1.0f, chatActivityEnterView.n), e), e2);
                    float max2 = Math.max(Math.min(chatActivityEnterView.h, e), e2);
                    wc wcVar = chatActivityEnterView.j7;
                    vc vcVar = wcVar.d;
                    vcVar.setScaleX(max2);
                    vcVar.setScaleY(max2);
                    wcVar.setAlpha(max);
                    if (vw1Var != null && (vw1Var.getAlpha() != max || vw1Var.getScaleX() != max2 || vw1Var.getScaleY() != max2)) {
                        vw1Var.animate().cancel();
                        chatActivityEnterView.n2 = max;
                        vw1Var.setAlpha(max);
                        vw1Var.setScaleX(max2);
                        vw1Var.setScaleY(max2);
                    }
                }
                return true;
            case 5:
                s12 s12Var = (s12) obj;
                uz uzVar = s12Var.i3;
                s12Var.S();
                if (s12Var.K1 != null) {
                    if (uzVar.j != s12Var.c4) {
                        s12Var.t1();
                    }
                    s12Var.C(uzVar);
                }
                RectF rectF = s12Var.r4;
                RectF rectF2 = s12Var.s4;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.s1;
                if (chatAttachAlertPhotoLayout != null) {
                    n52Var = chatAttachAlertPhotoLayout.T;
                }
                if (chatAttachAlertPhotoLayout != null && n52Var != null && !s12Var.o1 && uzVar.x && s12Var.K1 == chatAttachAlertPhotoLayout && s12Var.L1 == null && !uzVar.m && !chatAttachAlertPhotoLayout.k1 && chatAttachAlertPhotoLayout.getVisibility() == 0 && chatAttachAlertPhotoLayout.getAlpha() == 1.0f && chatAttachAlertPhotoLayout.getTranslationX() == 0.0f && chatAttachAlertPhotoLayout.getScaleX() == 1.0f && chatAttachAlertPhotoLayout.getScaleY() == 1.0f && n52Var.getVisibility() == 0 && n52Var.getAlpha() == 1.0f && n52Var.getTranslationX() == 0.0f && n52Var.getScaleX() == 1.0f && n52Var.getScaleY() == 1.0f && n52Var.getWidth() > 0 && n52Var.getHeight() > 0 && !n52Var.f1()) {
                    z4 = true;
                }
                if (z4) {
                    float x = n52Var.getX() + chatAttachAlertPhotoLayout.getX();
                    float y = chatAttachAlertPhotoLayout.getY() + n52Var.getY();
                    rectF2.set(x + 1.0f, uzVar.u + pm.M(24.0f) + 1.0f, (x + n52Var.getWidth()) - 1.0f, (n52Var.getHeight() + y) - 1.0f);
                    z4 = !rectF2.isEmpty();
                    f = y;
                }
                if (z4 != s12Var.t4 || (z4 && !rectF2.equals(rectF))) {
                    s12Var.t4 = z4;
                    if (z4) {
                        rectF.set(rectF2);
                        s12Var.u4 = ((rectF.top - 1.0f) - f) - 1.0f;
                    } else {
                        s12Var.u4 = Float.NaN;
                    }
                    s12Var.d.invalidate();
                    if (n52Var != null) {
                        n52Var.invalidate();
                    }
                }
                return true;
            case 6:
                x42 x42Var = (x42) obj;
                k42 k42Var = x42Var.d.l2;
                if (k42Var != null) {
                    f = k42Var.d;
                }
                if (f != x42Var.U0) {
                    x42Var.U0 = f;
                    x42Var.w0();
                }
                return true;
            case 7:
                Field field = EditTextBoldCursor.I1;
                in4 in4Var = ((EditTextBoldCursor) obj).c1;
                if (in4Var != null) {
                    in4Var.c();
                }
                return true;
            case 8:
                ((sx5) obj).invalidate();
                return true;
            case 9:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF3 = ProfileActivity.o7;
                profileActivity.r4();
                profileActivity.s4();
                return true;
            case 10:
                ona onaVar = (ona) obj;
                if (onaVar.a && onaVar.b > 0) {
                    onaVar.f("PRE_DRAW_BEFORE", null, 0, 0, true);
                }
                onaVar.s();
                if (onaVar.k0 && (rb9Var = onaVar.I) != null && !rb9Var.g0()) {
                    float p = onaVar.p();
                    if (!Float.isInfinite(p)) {
                        onaVar.k0 = false;
                        onaVar.u(onaVar.I, Math.round(p - onaVar.b0));
                        onaVar.C();
                    }
                }
                if (onaVar.a && onaVar.b > 0) {
                    onaVar.f("PRE_DRAW_AFTER", null, 0, 0, true);
                    onaVar.b--;
                    onaVar.c++;
                }
                return true;
            case 11:
                ((t4b) obj).A0();
                return true;
            case 12:
                ((gaf) obj).a();
                return true;
            case 13:
                wzf wzfVar = (wzf) ((c4a) obj).c;
                if (wzfVar.J) {
                    wzfVar.l1();
                }
                return true;
            case 14:
                kzf kzfVar = (kzf) obj;
                wzf wzfVar2 = kzfVar.e;
                if (wzfVar2.i0 != null && (zaVar = wzfVar2.a) != null) {
                    if (wzfVar2.z0 && !zaVar.canScrollVertically(1)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (wzfVar2.k0 != z2) {
                        wzfVar2.k0 = z2;
                        wzfVar2.i0.animate().cancel();
                        aa6 aa6Var = wzfVar2.i0;
                        if (z2) {
                            aa6Var.setVisibility(0);
                            wzfVar2.i0.animate().alpha(1.0f).setDuration(180L).setInterpolator(t43.g).start();
                        } else {
                            aa6Var.setAlpha(0.0f);
                            wzfVar2.i0.setVisibility(4);
                        }
                    }
                }
                wzfVar2.t1();
                View m = wzfVar2.a.i3.m(wzfVar2.h);
                if (m != null) {
                    f = m.getY();
                    i = m.getHeight();
                }
                if (m != kzfVar.a || f != kzfVar.b || i != kzfVar.c) {
                    kzfVar.a = m;
                    kzfVar.b = f;
                    kzfVar.c = i;
                    wzfVar2.m1();
                }
                return true;
            case 15:
                y1g y1gVar = (y1g) obj;
                i0g i0gVar = y1gVar.c;
                float cardRotationX = i0gVar.getCardRotationX();
                float cardRotationY = i0gVar.getCardRotationY();
                if (cardRotationX != y1gVar.e0 || cardRotationY != y1gVar.f0) {
                    y1gVar.e0 = cardRotationX;
                    y1gVar.f0 = cardRotationY;
                    y1gVar.P.invalidate();
                }
                return true;
            case 16:
                e3g e3gVar = (e3g) ((h7) obj).c;
                h7 h7Var4 = e3gVar.x;
                if (h7Var4 != null && e3gVar.d0 != null && h7Var4.getHeight() > 0 && e3gVar.d0.getHeight() > 0) {
                    float currentActionBarHeight = a.getCurrentActionBarHeight() + e3gVar.getSimpleGlassTopInset();
                    if (e3gVar.w.getVisibility() == 0) {
                        currentActionBarHeight = Math.max(currentActionBarHeight, (e3gVar.w.getScaleY() * (e3gVar.w.getContentBottom() - e3gVar.w.getPivotY())) + e3gVar.w.getPivotY() + e3gVar.w.getY());
                    }
                    float max3 = Math.max(0.0f, Math.min(e3gVar.fragmentView.getHeight() - e3gVar.fragmentView.getPaddingBottom(), e3gVar.d0.getY()) - currentActionBarHeight);
                    float min = Math.min(1.0f, Math.max(0.0f, max3 - (Math.min(pm.M(12.0f), max3 / 4.0f) * 2.0f)) / e3gVar.x.getHeight());
                    e3gVar.x.setPivotX(h7Var.getWidth() / 2.0f);
                    e3gVar.x.setPivotY(h7Var2.getHeight() / 2.0f);
                    e3gVar.x.setScaleX(min);
                    e3gVar.x.setScaleY(min);
                    e3gVar.x.setTranslationY((((max3 / 2.0f) + currentActionBarHeight) - h7Var3.getTop()) - (e3gVar.x.getHeight() / 2.0f));
                }
                if (e3gVar.e0 != null || e3gVar.f0 < 1.0f) {
                    e3gVar.O0();
                }
                return true;
            default:
                t3g t3gVar = (t3g) obj;
                nve nveVar4 = t3gVar.n;
                if (nveVar4 != null && t3gVar.I != null && nveVar4.getHeight() > 0 && t3gVar.I.getHeight() > 0) {
                    float max4 = Math.max(a.getCurrentActionBarHeight() + t3gVar.getSimpleGlassTopInset(), t3gVar.r.getY() + t3gVar.r.getHeight());
                    float max5 = Math.max(0.0f, Math.min(t3gVar.fragmentView.getHeight() - t3gVar.fragmentView.getPaddingBottom(), t3gVar.I.getY()) - max4);
                    float min2 = Math.min(1.0f, Math.max(0.0f, max5 - (Math.min(pm.M(12.0f), max5 / 4.0f) * 2.0f)) / t3gVar.n.getHeight());
                    t3gVar.n.setPivotX(nveVar.getWidth() / 2.0f);
                    t3gVar.n.setPivotY(nveVar2.getHeight() / 2.0f);
                    t3gVar.n.setScaleX(min2);
                    t3gVar.n.setScaleY(min2);
                    t3gVar.n.setTranslationY((((max5 / 2.0f) + max4) - nveVar3.getTop()) - (t3gVar.n.getHeight() / 2.0f));
                }
                return true;
        }
    }
}
