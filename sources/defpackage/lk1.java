package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class lk1 extends si9 {
    public final byte a;
    public final Object b;
    public final Object c;

    public lk1(Object obj, Object obj2, byte b) {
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
                vi3 vi3Var = (vi3) obj2;
                ui3[] ui3VarArr = vi3Var.f;
                ((si9) obj).a(recyclerView, i);
                if (i != 1) {
                    int i2 = (int) (-vi3.e0(vi3Var).getTranslationY());
                    int currentActionBarHeight = a.getCurrentActionBarHeight();
                    if (i2 != 0 && i2 != currentActionBarHeight) {
                        if (i2 < currentActionBarHeight / 2) {
                            int i3 = -i2;
                            ui3VarArr[0].d.C0(0, i3, null);
                            r6a r6aVar = ui3VarArr[0].e;
                            if (r6aVar != null) {
                                r6aVar.C0(0, i3, null);
                                return;
                            }
                            return;
                        }
                        int i4 = currentActionBarHeight - i2;
                        ui3VarArr[0].d.C0(0, i4, null);
                        r6a r6aVar2 = ui3VarArr[0].e;
                        if (r6aVar2 != null) {
                            r6aVar2.C0(0, i4, null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((si9) obj).a(recyclerView, i);
                ((e87) obj2).D.getClass();
                return;
            case 6:
                zj8 zj8Var = (zj8) obj2;
                ((si9) obj).a(recyclerView, i);
                if (i != 1) {
                    int i5 = (int) (-zj8.c0(zj8Var).getTranslationY());
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight();
                    if (i5 != 0 && i5 != currentActionBarHeight2) {
                        int i6 = currentActionBarHeight2 / 2;
                        yj8[] yj8VarArr = zj8Var.n;
                        if (i5 < i6) {
                            yj8VarArr[0].d.C0(0, -i5, null);
                            return;
                        } else {
                            yj8VarArr[0].d.C0(0, currentActionBarHeight2 - i5, null);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 11:
                if (i == 0) {
                    ((ht9) obj2).v3.U();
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
                pmc pmcVar = ((mk1) obj2).a;
                if (pmcVar.canScrollVertically(1)) {
                    while (i6 < pmcVar.getChildCount()) {
                        if (!(pmcVar.getChildAt(i6) instanceof po4)) {
                            i6++;
                        }
                    }
                    return;
                }
                ((be) obj).run();
                return;
            case 1:
                zv1 zv1Var = (zv1) obj2;
                if (recyclerView.getScrollState() == 1) {
                    bm.x1(zv1Var.n1);
                }
                int M0 = ((cc6) obj).M0();
                if (M0 == -1) {
                    i3 = 0;
                } else {
                    i3 = M0;
                }
                if (i3 > 0 && M0 > zv1Var.c4.h - 5) {
                    if (zv1Var.h4 == 7) {
                        if (!zv1Var.Z6 && !zv1Var.V6[0]) {
                            zv1Var.Z6 = true;
                            zv1Var.A6.add(Integer.valueOf(zv1Var.o6));
                            i4 = ((e) zv1Var).currentAccount;
                            am5 a = am5.a(i4);
                            String str = zv1Var.K3;
                            i5 = ((e) zv1Var).classGuid;
                            int i7 = zv1Var.e4;
                            int i8 = zv1Var.o6;
                            zv1Var.o6 = i8 + 1;
                            a.e(i5, i7, i8, str);
                            return;
                        }
                        return;
                    }
                    zv1Var.getMediaDataController().S0();
                    return;
                }
                return;
            case 2:
                if (((qw2) obj2).X.J1) {
                    bm.x1((FrameLayout) obj);
                    return;
                }
                return;
            case 3:
                ((si9) obj).b(recyclerView, i, i2);
                vi3 vi3Var = (vi3) obj2;
                ui3 ui3Var = vi3Var.f[0];
                if (recyclerView == ui3Var.d || recyclerView == ui3Var.e) {
                    float translationY = vi3.f0(vi3Var).getTranslationY();
                    float f2 = translationY - i2;
                    if (f2 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f2 <= 0.0f) {
                        f = f2;
                    }
                    if (f != translationY) {
                        vi3Var.q0(f);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                or6 or6Var = (or6) obj2;
                if (or6Var.c0 && !or6Var.X) {
                    if (or6Var.Y - ((ys) obj).M0() < 10) {
                        or6Var.i0(true);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((si9) obj).b(recyclerView, i, i2);
                ((e87) obj2).D.b(recyclerView, i, i2);
                return;
            case 6:
                ((si9) obj).b(recyclerView, i, i2);
                zj8 zj8Var = (zj8) obj2;
                if (recyclerView == zj8Var.n[0].d) {
                    float translationY2 = zj8.d0(zj8Var).getTranslationY();
                    float f3 = translationY2 - i2;
                    if (f3 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f3 <= 0.0f) {
                        f = f3;
                    }
                    if (f != translationY2) {
                        zj8Var.n0(f);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                e eVar = (e) obj;
                zt8 zt8Var = (zt8) obj2;
                pmc pmcVar2 = zt8Var.c;
                if (TextUtils.isEmpty(zt8Var.x)) {
                    arrayList = zt8Var.e;
                } else {
                    arrayList = zt8Var.n;
                }
                if (!arrayList.isEmpty()) {
                    if (pmcVar2.canScrollVertically(1)) {
                        for (int i9 = 0; i9 < pmcVar2.getChildCount(); i9++) {
                            if (!(pmcVar2.getChildAt(i9) instanceof po4)) {
                            }
                        }
                    }
                    zt8Var.a(false);
                }
                if (pmcVar2.J1 && !zt8Var.R && eVar.getParentActivity() != null) {
                    bm.x1(eVar.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 8:
                x49 x49Var = (x49) obj2;
                za zaVar = x49Var.f;
                if (x49Var.isAttachedToWindow()) {
                    if (zaVar.canScrollVertically(1)) {
                        while (i6 < zaVar.getChildCount()) {
                            if (!(zaVar.getChildAt(i6) instanceof po4)) {
                                i6++;
                            }
                        }
                    }
                    x49Var.e.a();
                }
                ((mra) obj).s();
                return;
            case 9:
                da9 da9Var = (da9) obj;
                float translationY3 = da9Var.getTranslationY();
                float f4 = ((sa9) obj2).e0;
                if (translationY3 != f4) {
                    da9Var.setTranslationY(f4);
                    da9Var.invalidate();
                    return;
                }
                return;
            case 10:
                qg9 qg9Var = (qg9) obj2;
                pg9 pg9Var = (pg9) obj;
                if (!pg9Var.h && !pg9Var.i) {
                    if ((qg9Var.c.g3.E.size() - 1) - qg9Var.c.f3.L0() < 5) {
                        pg9Var.a();
                        return;
                    }
                    return;
                }
                return;
            default:
                ht9 ht9Var = (ht9) obj2;
                ((ft9) obj).G(i2);
                ht9Var.v3.F();
                wq9 wq9Var = ht9Var.T3;
                if (wq9Var != null && (I = ht9Var.I(wq9Var)) != null) {
                    if (I.getBottom() <= 0 || I.getTop() >= ht9Var.getHeight()) {
                        ht9Var.T3 = null;
                        wq9Var.clearFocus();
                        bm.x1(ht9Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
