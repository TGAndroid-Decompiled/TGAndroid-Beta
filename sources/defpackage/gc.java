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
        un9 un9Var;
        za zaVar;
        boolean z2;
        h7 h7Var;
        h7 h7Var2;
        h7 h7Var3;
        r7c r7cVar;
        r7c r7cVar2;
        r7c r7cVar3;
        byte b = this.a;
        v82 v82Var = null;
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
                hc hcVar = (hc) obj;
                View view = hcVar.b;
                int[] iArr = hcVar.r;
                view.getLocationInWindow(iArr);
                int i2 = iArr[1];
                if (i2 != hcVar.s) {
                    hcVar.s = i2;
                    e4b e4bVar = hcVar.c;
                    if (e4bVar.d != null && (actionBarPopupWindow$ActionBarPopupWindowLayout = e4bVar.f) != null && actionBarPopupWindow$ActionBarPopupWindowLayout.getParent() == e4bVar && e4bVar.getWidth() != 0) {
                        e4bVar.onMeasure(View.MeasureSpec.makeMeasureSpec(e4bVar.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(e4bVar.getHeight(), 1073741824));
                        e4bVar.onLayout(false, e4bVar.getLeft(), e4bVar.getTop(), e4bVar.getRight(), e4bVar.getBottom());
                        e4bVar.invalidate();
                    }
                }
                return true;
            case 1:
                qe qeVar = (qe) obj;
                if (qeVar.w.H0 != null && qeVar.a()) {
                    qeVar.invalidate();
                }
                return true;
            case 2:
                df dfVar = (df) obj;
                if (dfVar.h != null) {
                    ViewTreeObserver viewTreeObserver = dfVar.g.getViewTreeObserver();
                    if (viewTreeObserver.isAlive()) {
                        viewTreeObserver.removeOnPreDrawListener(dfVar.h);
                    }
                    dfVar.h = null;
                    dfVar.g = null;
                }
                AnimatorSet d = dfVar.d(1.0f, 1.0f, null);
                dfVar.a = d;
                d.start();
                dfVar.q();
                return true;
            case 3:
                aVar = ((e) ((zu1) obj).d).actionBar;
                aVar.invalidate();
                return true;
            case 4:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                float f2 = ChatActivityEnterView.s9;
                vz1 vz1Var = chatActivityEnterView.j2;
                rz1 rz1Var = chatActivityEnterView.i1;
                if (rz1Var != null && rz1Var.getVisibility() == 0) {
                    objArr = 1;
                } else {
                    objArr = null;
                }
                if (objArr == null || chatActivityEnterView.x3) {
                    chatActivityEnterView.q7 = false;
                }
                st3 st3Var = chatActivityEnterView.m1;
                if ((st3Var == null || !st3Var.q()) && !chatActivityEnterView.q7 && (chatActivityEnterView.x3 || (chatActivityEnterView.n <= 0.0f && (objArr != null || chatActivityEnterView.p7)))) {
                    z = true;
                } else {
                    z = false;
                }
                if (chatActivityEnterView.p7 != z && chatActivityEnterView.j7 != null) {
                    chatActivityEnterView.p7 = z;
                    chatActivityEnterView.v2();
                    chatActivityEnterView.requestLayout();
                }
                if (chatActivityEnterView.W0()) {
                    float e = chatActivityEnterView.n7.e(!chatActivityEnterView.p7);
                    io ioVar = chatActivityEnterView.m7;
                    st3 st3Var2 = chatActivityEnterView.m1;
                    if (st3Var2 != null && st3Var2.q()) {
                        z3 = true;
                    }
                    float e2 = ioVar.e(z3);
                    float max = Math.max(Math.min(Math.min(1.0f, chatActivityEnterView.n), e), e2);
                    float max2 = Math.max(Math.min(chatActivityEnterView.h, e), e2);
                    yc ycVar = chatActivityEnterView.j7;
                    xc xcVar = ycVar.d;
                    xcVar.setScaleX(max2);
                    xcVar.setScaleY(max2);
                    ycVar.setAlpha(max);
                    if (vz1Var != null && (vz1Var.getAlpha() != max || vz1Var.getScaleX() != max2 || vz1Var.getScaleY() != max2)) {
                        vz1Var.animate().cancel();
                        chatActivityEnterView.n2 = max;
                        vz1Var.setAlpha(max);
                        vz1Var.setScaleX(max2);
                        vz1Var.setScaleY(max2);
                    }
                }
                return true;
            case 5:
                y42 y42Var = (y42) obj;
                p00 p00Var = y42Var.i3;
                y42Var.S();
                if (y42Var.K1 != null) {
                    if (p00Var.j != y42Var.c4) {
                        y42Var.t1();
                    }
                    y42Var.D(p00Var);
                }
                RectF rectF = y42Var.r4;
                RectF rectF2 = y42Var.s4;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = y42Var.s1;
                if (chatAttachAlertPhotoLayout != null) {
                    v82Var = chatAttachAlertPhotoLayout.T;
                }
                if (chatAttachAlertPhotoLayout != null && v82Var != null && !y42Var.o1 && p00Var.x && y42Var.K1 == chatAttachAlertPhotoLayout && y42Var.L1 == null && !p00Var.m && !chatAttachAlertPhotoLayout.k1 && chatAttachAlertPhotoLayout.getVisibility() == 0 && chatAttachAlertPhotoLayout.getAlpha() == 1.0f && chatAttachAlertPhotoLayout.getTranslationX() == 0.0f && chatAttachAlertPhotoLayout.getScaleX() == 1.0f && chatAttachAlertPhotoLayout.getScaleY() == 1.0f && v82Var.getVisibility() == 0 && v82Var.getAlpha() == 1.0f && v82Var.getTranslationX() == 0.0f && v82Var.getScaleX() == 1.0f && v82Var.getScaleY() == 1.0f && v82Var.getWidth() > 0 && v82Var.getHeight() > 0 && !v82Var.f1()) {
                    z4 = true;
                }
                if (z4) {
                    float x = v82Var.getX() + chatAttachAlertPhotoLayout.getX();
                    float y = chatAttachAlertPhotoLayout.getY() + v82Var.getY();
                    rectF2.set(x + 1.0f, p00Var.u + cn.M(24.0f) + 1.0f, (x + v82Var.getWidth()) - 1.0f, (v82Var.getHeight() + y) - 1.0f);
                    z4 = !rectF2.isEmpty();
                    f = y;
                }
                if (z4 != y42Var.t4 || (z4 && !rectF2.equals(rectF))) {
                    y42Var.t4 = z4;
                    if (z4) {
                        rectF.set(rectF2);
                        y42Var.u4 = ((rectF.top - 1.0f) - f) - 1.0f;
                    } else {
                        y42Var.u4 = Float.NaN;
                    }
                    y42Var.d.invalidate();
                    if (v82Var != null) {
                        v82Var.invalidate();
                    }
                }
                return true;
            case 6:
                f82 f82Var = (f82) obj;
                s72 s72Var = f82Var.d.l2;
                if (s72Var != null) {
                    f = s72Var.d;
                }
                if (f != f82Var.U0) {
                    f82Var.U0 = f;
                    f82Var.x0();
                }
                return true;
            case 7:
                Field field = EditTextBoldCursor.I1;
                wt4 wt4Var = ((EditTextBoldCursor) obj).c1;
                if (wt4Var != null) {
                    wt4Var.c();
                }
                return true;
            case 8:
                ((z66) obj).invalidate();
                return true;
            case 9:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF3 = ProfileActivity.o7;
                profileActivity.r4();
                profileActivity.s4();
                return true;
            case 10:
                s2b s2bVar = (s2b) obj;
                if (s2bVar.a && s2bVar.b > 0) {
                    s2bVar.f("PRE_DRAW_BEFORE", null, 0, 0, true);
                }
                s2bVar.s();
                if (s2bVar.k0 && (un9Var = s2bVar.I) != null && !un9Var.g0()) {
                    float p = s2bVar.p();
                    if (!Float.isInfinite(p)) {
                        s2bVar.k0 = false;
                        s2bVar.u(s2bVar.I, Math.round(p - s2bVar.b0));
                        s2bVar.C();
                    }
                }
                if (s2bVar.a && s2bVar.b > 0) {
                    s2bVar.f("PRE_DRAW_AFTER", null, 0, 0, true);
                    s2bVar.b--;
                    s2bVar.c++;
                }
                return true;
            case 11:
                ((mkb) obj).B0();
                return true;
            case 12:
                ycd ycdVar = (ycd) ((b9c) obj).b;
                if (ycdVar.J) {
                    ycdVar.l1();
                }
                return true;
            case 13:
                mcd mcdVar = (mcd) obj;
                ycd ycdVar2 = mcdVar.e;
                if (ycdVar2.i0 != null && (zaVar = ycdVar2.a) != null) {
                    if (ycdVar2.z0 && !zaVar.canScrollVertically(1)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (ycdVar2.k0 != z2) {
                        ycdVar2.k0 = z2;
                        ycdVar2.i0.animate().cancel();
                        tj6 tj6Var = ycdVar2.i0;
                        if (z2) {
                            tj6Var.setVisibility(0);
                            ycdVar2.i0.animate().alpha(1.0f).setDuration(180L).setInterpolator(k93.g).start();
                        } else {
                            tj6Var.setAlpha(0.0f);
                            ycdVar2.i0.setVisibility(4);
                        }
                    }
                }
                ycdVar2.t1();
                View m = ycdVar2.a.i3.m(ycdVar2.h);
                if (m != null) {
                    f = m.getY();
                    i = m.getHeight();
                }
                if (m != mcdVar.a || f != mcdVar.b || i != mcdVar.c) {
                    mcdVar.a = m;
                    mcdVar.b = f;
                    mcdVar.c = i;
                    ycdVar2.m1();
                }
                return true;
            case 14:
                dfd dfdVar = (dfd) obj;
                kdd kddVar = dfdVar.c;
                float cardRotationX = kddVar.getCardRotationX();
                float cardRotationY = kddVar.getCardRotationY();
                if (cardRotationX != dfdVar.e0 || cardRotationY != dfdVar.f0) {
                    dfdVar.e0 = cardRotationX;
                    dfdVar.f0 = cardRotationY;
                    dfdVar.P.invalidate();
                }
                return true;
            case 15:
                kgd kgdVar = (kgd) ((h7) obj).c;
                h7 h7Var4 = kgdVar.x;
                if (h7Var4 != null && kgdVar.d0 != null && h7Var4.getHeight() > 0 && kgdVar.d0.getHeight() > 0) {
                    float currentActionBarHeight = a.getCurrentActionBarHeight() + kgdVar.getSimpleGlassTopInset();
                    if (kgdVar.w.getVisibility() == 0) {
                        currentActionBarHeight = Math.max(currentActionBarHeight, (kgdVar.w.getScaleY() * (kgdVar.w.getContentBottom() - kgdVar.w.getPivotY())) + kgdVar.w.getPivotY() + kgdVar.w.getY());
                    }
                    float max3 = Math.max(0.0f, Math.min(kgdVar.fragmentView.getHeight() - kgdVar.fragmentView.getPaddingBottom(), kgdVar.d0.getY()) - currentActionBarHeight);
                    float min = Math.min(1.0f, Math.max(0.0f, max3 - (Math.min(cn.M(12.0f), max3 / 4.0f) * 2.0f)) / kgdVar.x.getHeight());
                    kgdVar.x.setPivotX(h7Var.getWidth() / 2.0f);
                    kgdVar.x.setPivotY(h7Var2.getHeight() / 2.0f);
                    kgdVar.x.setScaleX(min);
                    kgdVar.x.setScaleY(min);
                    kgdVar.x.setTranslationY((((max3 / 2.0f) + currentActionBarHeight) - h7Var3.getTop()) - (kgdVar.x.getHeight() / 2.0f));
                }
                if (kgdVar.e0 != null || kgdVar.f0 < 1.0f) {
                    kgdVar.O0();
                }
                return true;
            default:
                ahd ahdVar = (ahd) obj;
                r7c r7cVar4 = ahdVar.n;
                if (r7cVar4 != null && ahdVar.I != null && r7cVar4.getHeight() > 0 && ahdVar.I.getHeight() > 0) {
                    float max4 = Math.max(a.getCurrentActionBarHeight() + ahdVar.getSimpleGlassTopInset(), ahdVar.r.getY() + ahdVar.r.getHeight());
                    float max5 = Math.max(0.0f, Math.min(ahdVar.fragmentView.getHeight() - ahdVar.fragmentView.getPaddingBottom(), ahdVar.I.getY()) - max4);
                    float min2 = Math.min(1.0f, Math.max(0.0f, max5 - (Math.min(cn.M(12.0f), max5 / 4.0f) * 2.0f)) / ahdVar.n.getHeight());
                    ahdVar.n.setPivotX(r7cVar.getWidth() / 2.0f);
                    ahdVar.n.setPivotY(r7cVar2.getHeight() / 2.0f);
                    ahdVar.n.setScaleX(min2);
                    ahdVar.n.setScaleY(min2);
                    ahdVar.n.setTranslationY((((max5 / 2.0f) + max4) - r7cVar3.getTop()) - (ahdVar.n.getHeight() / 2.0f));
                }
                return true;
        }
    }
}
