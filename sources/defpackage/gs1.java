package defpackage;

import android.graphics.RectF;
import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.reflect.Field;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ProfileActivity;
public final class gs1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final Object b;

    public gs1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean onPreDraw() {
        a aVar;
        ra9 ra9Var;
        wa waVar;
        boolean z;
        f7 f7Var;
        f7 f7Var2;
        f7 f7Var3;
        lsb lsbVar;
        lsb lsbVar2;
        lsb lsbVar3;
        byte b = this.a;
        int i = 0;
        float f = 0.0f;
        Object obj = this.b;
        switch (b) {
            case 0:
                aVar = ((e) ((hs1) obj).d).actionBar;
                aVar.invalidate();
                return true;
            case 1:
                x42 x42Var = (x42) obj;
                x10 x10Var = x42Var.b.U2;
                if (x10Var != null) {
                    f = x10Var.getAlpha();
                }
                if (f != x42Var.A0) {
                    x42Var.A0 = f;
                    x42Var.h0();
                }
                return true;
            case 2:
                Field field = EditTextBoldCursor.F1;
                dm4 dm4Var = ((EditTextBoldCursor) obj).Z0;
                if (dm4Var != null) {
                    dm4Var.c();
                }
                return true;
            case 3:
                ((fw5) obj).invalidate();
                return true;
            case 4:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.Z6;
                profileActivity.T3();
                profileActivity.U3();
                return true;
            case 5:
                poa poaVar = (poa) obj;
                if (poaVar.a && poaVar.b > 0) {
                    poaVar.f("PRE_DRAW_BEFORE", null, 0, 0, true);
                }
                poaVar.s();
                if (poaVar.h0 && (ra9Var = poaVar.F) != null && !ra9Var.e0()) {
                    float p = poaVar.p();
                    if (!Float.isInfinite(p)) {
                        poaVar.h0 = false;
                        poaVar.u(poaVar.F, Math.round(p - poaVar.V));
                        poaVar.C();
                    }
                }
                if (poaVar.a && poaVar.b > 0) {
                    poaVar.f("PRE_DRAW_AFTER", null, 0, 0, true);
                    poaVar.b--;
                    poaVar.c++;
                }
                return true;
            case 6:
                ((q5b) obj).s0();
                return true;
            case 7:
                zuc zucVar = (zuc) ((qtb) obj).b;
                if (zucVar.G) {
                    zucVar.Z0();
                }
                return true;
            case 8:
                ouc oucVar = (ouc) obj;
                zuc zucVar2 = oucVar.e;
                if (zucVar2.f0 != null && (waVar = zucVar2.a) != null) {
                    if (zucVar2.w0 && !waVar.canScrollVertically(1)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (zucVar2.h0 != z) {
                        zucVar2.h0 = z;
                        zucVar2.f0.animate().cancel();
                        v86 v86Var = zucVar2.f0;
                        if (z) {
                            v86Var.setVisibility(0);
                            zucVar2.f0.animate().alpha(1.0f).setDuration(180L).setInterpolator(v43.g).start();
                        } else {
                            v86Var.setAlpha(0.0f);
                            zucVar2.f0.setVisibility(4);
                        }
                    }
                }
                zucVar2.h1();
                View m = zucVar2.a.f3.m(zucVar2.h);
                if (m != null) {
                    f = m.getY();
                    i = m.getHeight();
                }
                if (m != oucVar.a || f != oucVar.b || i != oucVar.c) {
                    oucVar.a = m;
                    oucVar.b = f;
                    oucVar.c = i;
                    zucVar2.a1();
                }
                return true;
            case 9:
                dxc dxcVar = (dxc) obj;
                lvc lvcVar = dxcVar.c;
                float cardRotationX = lvcVar.getCardRotationX();
                float cardRotationY = lvcVar.getCardRotationY();
                if (cardRotationX != dxcVar.b0 || cardRotationY != dxcVar.c0) {
                    dxcVar.b0 = cardRotationX;
                    dxcVar.c0 = cardRotationY;
                    dxcVar.M.invalidate();
                }
                return true;
            case 10:
                kyc kycVar = (kyc) ((f7) obj).c;
                f7 f7Var4 = kycVar.x;
                if (f7Var4 != null && kycVar.a0 != null && f7Var4.getHeight() > 0 && kycVar.a0.getHeight() > 0) {
                    float paddingTop = kycVar.fragmentView.getPaddingTop();
                    if (kycVar.w.getVisibility() == 0) {
                        paddingTop = Math.max(paddingTop, (kycVar.w.getScaleY() * (kycVar.w.getContentBottom() - kycVar.w.getPivotY())) + kycVar.w.getPivotY() + kycVar.w.getY());
                    }
                    float max = Math.max(0.0f, Math.min(kycVar.fragmentView.getHeight() - kycVar.fragmentView.getPaddingBottom(), kycVar.a0.getY()) - paddingTop);
                    float min = Math.min(1.0f, Math.max(0.0f, max - (Math.min(hl.M(12.0f), max / 4.0f) * 2.0f)) / kycVar.x.getHeight());
                    kycVar.x.setPivotX(f7Var.getWidth() / 2.0f);
                    kycVar.x.setPivotY(f7Var2.getHeight() / 2.0f);
                    kycVar.x.setScaleX(min);
                    kycVar.x.setScaleY(min);
                    kycVar.x.setTranslationY((((max / 2.0f) + paddingTop) - f7Var3.getTop()) - (kycVar.x.getHeight() / 2.0f));
                }
                if (kycVar.b0 != null || kycVar.c0 < 1.0f) {
                    kycVar.F0();
                }
                return true;
            default:
                azc azcVar = (azc) obj;
                lsb lsbVar4 = azcVar.n;
                if (lsbVar4 != null && azcVar.F != null && lsbVar4.getHeight() > 0 && azcVar.F.getHeight() > 0) {
                    float max2 = Math.max(azcVar.fragmentView.getPaddingTop(), azcVar.r.getY() + azcVar.r.getHeight());
                    float max3 = Math.max(0.0f, Math.min(azcVar.fragmentView.getHeight() - azcVar.fragmentView.getPaddingBottom(), azcVar.F.getY()) - max2);
                    float min2 = Math.min(1.0f, Math.max(0.0f, max3 - (Math.min(hl.M(12.0f), max3 / 4.0f) * 2.0f)) / azcVar.n.getHeight());
                    azcVar.n.setPivotX(lsbVar.getWidth() / 2.0f);
                    azcVar.n.setPivotY(lsbVar2.getHeight() / 2.0f);
                    azcVar.n.setScaleX(min2);
                    azcVar.n.setScaleY(min2);
                    azcVar.n.setTranslationY((((max3 / 2.0f) + max2) - lsbVar3.getTop()) - (azcVar.n.getHeight() / 2.0f));
                }
                return true;
        }
    }
}
