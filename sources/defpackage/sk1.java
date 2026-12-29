package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class sk1 extends sh9 {
    public final byte a;
    public final Object b;
    public final Object c;

    public sk1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 3:
                lj3 lj3Var = (lj3) obj2;
                kj3[] kj3VarArr = lj3Var.f;
                ((sh9) obj).a(recyclerView, i);
                if (i != 1) {
                    int i2 = (int) (-lj3.m0(lj3Var).getTranslationY());
                    int currentActionBarHeight = a.getCurrentActionBarHeight();
                    if (i2 != 0 && i2 != currentActionBarHeight) {
                        if (i2 < currentActionBarHeight / 2) {
                            int i3 = -i2;
                            kj3VarArr[0].d.C0(0, i3, null);
                            le8 le8Var = kj3VarArr[0].e;
                            if (le8Var != null) {
                                le8Var.C0(0, i3, null);
                                return;
                            }
                            return;
                        }
                        int i4 = currentActionBarHeight - i2;
                        kj3VarArr[0].d.C0(0, i4, null);
                        le8 le8Var2 = kj3VarArr[0].e;
                        if (le8Var2 != null) {
                            le8Var2.C0(0, i4, null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 6:
                ((sh9) obj).a(recyclerView, i);
                ((g87) obj2).D.getClass();
                return;
            case 7:
                sj8 sj8Var = (sj8) obj2;
                ((sh9) obj).a(recyclerView, i);
                if (i != 1) {
                    int i5 = (int) (-sj8.k0(sj8Var).getTranslationY());
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight();
                    if (i5 != 0 && i5 != currentActionBarHeight2) {
                        int i6 = currentActionBarHeight2 / 2;
                        rj8[] rj8VarArr = sj8Var.n;
                        if (i5 < i6) {
                            rj8VarArr[0].d.C0(0, -i5, null);
                            return;
                        } else {
                            rj8VarArr[0].d.C0(0, currentActionBarHeight2 - i5, null);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 12:
                if (i == 0) {
                    ((fs9) obj2).y3.U();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        int i4;
        int i5;
        ArrayList arrayList;
        View I;
        byte b = this.a;
        float f = 0.0f;
        int i6 = 0;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                l8f l8fVar = ((tk1) obj2).a;
                if (l8fVar.canScrollVertically(1)) {
                    while (i6 < l8fVar.getChildCount()) {
                        if (!(l8fVar.getChildAt(i6) instanceof lp4)) {
                            i6++;
                        }
                    }
                    return;
                }
                ((xe) obj).run();
                return;
            case 1:
                yv1 yv1Var = (yv1) obj2;
                if (recyclerView.getScrollState() == 1) {
                    nm.x1(yv1Var.q1);
                }
                int M0 = ((xb6) obj).M0();
                if (M0 == -1) {
                    i3 = 0;
                } else {
                    i3 = M0;
                }
                if (i3 > 0 && M0 > yv1Var.f4.h - 5) {
                    if (yv1Var.k4 == 7) {
                        if (!yv1Var.d7 && !yv1Var.Z6[0]) {
                            yv1Var.d7 = true;
                            yv1Var.E6.add(Integer.valueOf(yv1Var.s6));
                            i4 = ((e) yv1Var).currentAccount;
                            tl5 a = tl5.a(i4);
                            String str = yv1Var.N3;
                            i5 = ((e) yv1Var).classGuid;
                            int i7 = yv1Var.h4;
                            int i8 = yv1Var.s6;
                            yv1Var.s6 = i8 + 1;
                            a.e(i5, i7, i8, str);
                            return;
                        }
                        return;
                    }
                    yv1Var.getMediaDataController().S0();
                    return;
                }
                return;
            case 2:
                if (((cw2) obj2).a0.M1) {
                    nm.x1((FrameLayout) obj);
                    return;
                }
                return;
            case 3:
                ((sh9) obj).b(recyclerView, i, i2);
                lj3 lj3Var = (lj3) obj2;
                kj3 kj3Var = lj3Var.f[0];
                if (recyclerView == kj3Var.d || recyclerView == kj3Var.e) {
                    float translationY = lj3.n0(lj3Var).getTranslationY();
                    float f2 = translationY - i2;
                    if (f2 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f2 <= 0.0f) {
                        f = f2;
                    }
                    if (f != translationY) {
                        lj3Var.x0(f);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                c06 c06Var = (c06) obj2;
                c06Var.E0();
                if (c06Var.K1 && !c06Var.J1) {
                    if (c06Var.L1 - ((xb6) obj).M0() < 10) {
                        c06Var.A0();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                sr6 sr6Var = (sr6) obj2;
                if (sr6Var.f0 && !sr6Var.a0) {
                    if (sr6Var.b0 - ((lt) obj).M0() < 10) {
                        sr6Var.q0(true);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                ((sh9) obj).b(recyclerView, i, i2);
                ((g87) obj2).D.b(recyclerView, i, i2);
                return;
            case 7:
                ((sh9) obj).b(recyclerView, i, i2);
                sj8 sj8Var = (sj8) obj2;
                if (recyclerView == sj8Var.n[0].d) {
                    float translationY2 = sj8.l0(sj8Var).getTranslationY();
                    float f3 = translationY2 - i2;
                    if (f3 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f3 <= 0.0f) {
                        f = f3;
                    }
                    if (f != translationY2) {
                        sj8Var.v0(f);
                        return;
                    }
                    return;
                }
                return;
            case 8:
                e eVar = (e) obj;
                rt8 rt8Var = (rt8) obj2;
                l8f l8fVar2 = rt8Var.c;
                if (TextUtils.isEmpty(rt8Var.x)) {
                    arrayList = rt8Var.e;
                } else {
                    arrayList = rt8Var.n;
                }
                if (!arrayList.isEmpty()) {
                    if (l8fVar2.canScrollVertically(1)) {
                        for (int i9 = 0; i9 < l8fVar2.getChildCount(); i9++) {
                            if (!(l8fVar2.getChildAt(i9) instanceof lp4)) {
                            }
                        }
                    }
                    rt8Var.a(false);
                }
                if (l8fVar2.M1 && !rt8Var.U && eVar.getParentActivity() != null) {
                    nm.x1(eVar.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 9:
                i49 i49Var = (i49) obj2;
                xa xaVar = i49Var.f;
                if (i49Var.isAttachedToWindow()) {
                    if (xaVar.canScrollVertically(1)) {
                        while (i6 < xaVar.getChildCount()) {
                            if (!(xaVar.getChildAt(i6) instanceof lp4)) {
                                i6++;
                            }
                        }
                    }
                    i49Var.e.a();
                }
                ((eqa) obj).s();
                return;
            case 10:
                l99 l99Var = (l99) obj;
                float translationY3 = l99Var.getTranslationY();
                float f4 = ((ba9) obj2).h0;
                if (translationY3 != f4) {
                    l99Var.setTranslationY(f4);
                    l99Var.invalidate();
                    return;
                }
                return;
            case 11:
                sf9 sf9Var = (sf9) obj2;
                rf9 rf9Var = (rf9) obj;
                if (!rf9Var.h && !rf9Var.i) {
                    if ((sf9Var.c.j3.H.size() - 1) - sf9Var.c.i3.L0() < 5) {
                        rf9Var.a();
                        return;
                    }
                    return;
                }
                return;
            default:
                fs9 fs9Var = (fs9) obj2;
                ((ds9) obj).Q(i2);
                fs9Var.y3.F();
                wp9 wp9Var = fs9Var.W3;
                if (wp9Var != null && (I = fs9Var.I(wp9Var)) != null) {
                    if (I.getBottom() <= 0 || I.getTop() >= fs9Var.getHeight()) {
                        fs9Var.W3 = null;
                        wp9Var.clearFocus();
                        nm.x1(fs9Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
