package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ak1 extends hc9 {
    public final byte a;
    public final Object b;
    public final Object c;

    public ak1(Object obj, Object obj2, byte b) {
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
                uh3 uh3Var = (uh3) obj2;
                th3[] th3VarArr = uh3Var.f;
                ((hc9) obj).a(recyclerView, i);
                if (i != 1) {
                    int i2 = (int) (-uh3.l0(uh3Var).getTranslationY());
                    int currentActionBarHeight = a.getCurrentActionBarHeight();
                    if (i2 != 0 && i2 != currentActionBarHeight) {
                        if (i2 < currentActionBarHeight / 2) {
                            int i3 = -i2;
                            th3VarArr[0].d.C0(0, i3, null);
                            u98 u98Var = th3VarArr[0].e;
                            if (u98Var != null) {
                                u98Var.C0(0, i3, null);
                                return;
                            }
                            return;
                        }
                        int i4 = currentActionBarHeight - i2;
                        th3VarArr[0].d.C0(0, i4, null);
                        u98 u98Var2 = th3VarArr[0].e;
                        if (u98Var2 != null) {
                            u98Var2.C0(0, i4, null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 6:
                ((hc9) obj).a(recyclerView, i);
                ((i47) obj2).D.getClass();
                return;
            case 7:
                xe8 xe8Var = (xe8) obj2;
                ((hc9) obj).a(recyclerView, i);
                if (i != 1) {
                    int i5 = (int) (-xe8.j0(xe8Var).getTranslationY());
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight();
                    if (i5 != 0 && i5 != currentActionBarHeight2) {
                        int i6 = currentActionBarHeight2 / 2;
                        we8[] we8VarArr = xe8Var.n;
                        if (i5 < i6) {
                            we8VarArr[0].d.C0(0, -i5, null);
                            return;
                        } else {
                            we8VarArr[0].d.C0(0, currentActionBarHeight2 - i5, null);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 13:
                if (i == 0) {
                    ((om9) obj2).y3.U();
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
                pgf pgfVar = ((bk1) obj2).a;
                if (pgfVar.canScrollVertically(1)) {
                    while (i6 < pgfVar.getChildCount()) {
                        if (!(pgfVar.getChildAt(i6) instanceof zm4)) {
                            i6++;
                        }
                    }
                    return;
                }
                ((ze) obj).run();
                return;
            case 1:
                wu1 wu1Var = (wu1) obj2;
                if (recyclerView.getScrollState() == 1) {
                    pm.x1(wu1Var.q1);
                }
                int M0 = ((l86) obj).M0();
                if (M0 == -1) {
                    i3 = 0;
                } else {
                    i3 = M0;
                }
                if (i3 > 0 && M0 > wu1Var.f4.h - 5) {
                    if (wu1Var.k4 == 7) {
                        if (!wu1Var.d7 && !wu1Var.Z6[0]) {
                            wu1Var.d7 = true;
                            wu1Var.E6.add(Integer.valueOf(wu1Var.s6));
                            i4 = ((e) wu1Var).currentAccount;
                            qi5 a = qi5.a(i4);
                            String str = wu1Var.N3;
                            i5 = ((e) wu1Var).classGuid;
                            int i7 = wu1Var.h4;
                            int i8 = wu1Var.s6;
                            wu1Var.s6 = i8 + 1;
                            a.e(i5, i7, i8, str);
                            return;
                        }
                        return;
                    }
                    wu1Var.getMediaDataController().S0();
                    return;
                }
                return;
            case 2:
                if (((nu2) obj2).a0.M1) {
                    pm.x1((FrameLayout) obj);
                    return;
                }
                return;
            case 3:
                ((hc9) obj).b(recyclerView, i, i2);
                uh3 uh3Var = (uh3) obj2;
                th3 th3Var = uh3Var.f[0];
                if (recyclerView == th3Var.d || recyclerView == th3Var.e) {
                    float translationY = uh3.m0(uh3Var).getTranslationY();
                    float f2 = translationY - i2;
                    if (f2 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f2 <= 0.0f) {
                        f = f2;
                    }
                    if (f != translationY) {
                        uh3Var.w0(f);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                qw5 qw5Var = (qw5) obj2;
                qw5Var.D0();
                if (qw5Var.K1 && !qw5Var.J1) {
                    if (qw5Var.L1 - ((l86) obj).M0() < 10) {
                        qw5Var.z0();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                zn6 zn6Var = (zn6) obj2;
                if (zn6Var.f0 && !zn6Var.a0) {
                    if (zn6Var.b0 - ((nt) obj).M0() < 10) {
                        zn6Var.p0(true);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                ((hc9) obj).b(recyclerView, i, i2);
                ((i47) obj2).D.b(recyclerView, i, i2);
                return;
            case 7:
                ((hc9) obj).b(recyclerView, i, i2);
                xe8 xe8Var = (xe8) obj2;
                if (recyclerView == xe8Var.n[0].d) {
                    float translationY2 = xe8.k0(xe8Var).getTranslationY();
                    float f3 = translationY2 - i2;
                    if (f3 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f3 <= 0.0f) {
                        f = f3;
                    }
                    if (f != translationY2) {
                        xe8Var.u0(f);
                        return;
                    }
                    return;
                }
                return;
            case 8:
                e eVar = (e) obj;
                uo8 uo8Var = (uo8) obj2;
                pgf pgfVar2 = uo8Var.c;
                if (TextUtils.isEmpty(uo8Var.x)) {
                    arrayList = uo8Var.e;
                } else {
                    arrayList = uo8Var.n;
                }
                if (!arrayList.isEmpty()) {
                    if (pgfVar2.canScrollVertically(1)) {
                        for (int i9 = 0; i9 < pgfVar2.getChildCount(); i9++) {
                            if (!(pgfVar2.getChildAt(i9) instanceof zm4)) {
                            }
                        }
                    }
                    uo8Var.a(false);
                }
                if (pgfVar2.M1 && !uo8Var.U && eVar.getParentActivity() != null) {
                    pm.x1(eVar.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 9:
                cz8 cz8Var = (cz8) obj2;
                za zaVar = cz8Var.f;
                if (cz8Var.isAttachedToWindow()) {
                    if (zaVar.canScrollVertically(1)) {
                        while (i6 < zaVar.getChildCount()) {
                            if (!(zaVar.getChildAt(i6) instanceof zm4)) {
                                i6++;
                            }
                        }
                    }
                    cz8Var.e.a();
                }
                ((sja) obj).s();
                return;
            case 10:
                c49 c49Var = (c49) obj;
                float translationY3 = c49Var.getTranslationY();
                float f4 = ((t49) obj2).h0;
                if (translationY3 != f4) {
                    c49Var.setTranslationY(f4);
                    c49Var.invalidate();
                    return;
                }
                return;
            case 11:
                k89 k89Var = (k89) obj2;
                if (k89Var.x && k89Var.y && !k89Var.w && ((l86) obj).M0() >= (k89Var.f.b() - 1) - k89.a(k89Var)) {
                    k89Var.c();
                    return;
                }
                return;
            case 12:
                ha9 ha9Var = (ha9) obj2;
                ga9 ga9Var = (ga9) obj;
                if (!ga9Var.h && !ga9Var.i) {
                    if ((ha9Var.c.j3.H.size() - 1) - ha9Var.c.i3.L0() < 5) {
                        ga9Var.a();
                        return;
                    }
                    return;
                }
                return;
            default:
                om9 om9Var = (om9) obj2;
                ((mm9) obj).P(i2);
                om9Var.y3.F();
                gk9 gk9Var = om9Var.W3;
                if (gk9Var != null && (I = om9Var.I(gk9Var)) != null) {
                    if (I.getBottom() <= 0 || I.getTop() >= om9Var.getHeight()) {
                        om9Var.W3 = null;
                        gk9Var.clearFocus();
                        pm.x1(om9Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
