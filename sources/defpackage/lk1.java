package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class lk1 extends pf9 {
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
                ki3 ki3Var = (ki3) obj2;
                ji3[] ji3VarArr = ki3Var.f;
                ((pf9) obj).a(recyclerView, i);
                if (i != 1) {
                    int i2 = (int) (-ki3.f0(ki3Var).getTranslationY());
                    int currentActionBarHeight = a.getCurrentActionBarHeight();
                    if (i2 != 0 && i2 != currentActionBarHeight) {
                        if (i2 < currentActionBarHeight / 2) {
                            int i3 = -i2;
                            ji3VarArr[0].d.A0(0, i3, null);
                            k3a k3aVar = ji3VarArr[0].e;
                            if (k3aVar != null) {
                                k3aVar.A0(0, i3, null);
                                return;
                            }
                            return;
                        }
                        int i4 = currentActionBarHeight - i2;
                        ji3VarArr[0].d.A0(0, i4, null);
                        k3a k3aVar2 = ji3VarArr[0].e;
                        if (k3aVar2 != null) {
                            k3aVar2.A0(0, i4, null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((pf9) obj).a(recyclerView, i);
                ((a67) obj2).D.getClass();
                return;
            case 6:
                dh8 dh8Var = (dh8) obj2;
                ((pf9) obj).a(recyclerView, i);
                if (i != 1) {
                    int i5 = (int) (-dh8.d0(dh8Var).getTranslationY());
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight();
                    if (i5 != 0 && i5 != currentActionBarHeight2) {
                        int i6 = currentActionBarHeight2 / 2;
                        ch8[] ch8VarArr = dh8Var.n;
                        if (i5 < i6) {
                            ch8VarArr[0].d.A0(0, -i5, null);
                            return;
                        } else {
                            ch8VarArr[0].d.A0(0, currentActionBarHeight2 - i5, null);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 11:
                if (i == 0) {
                    ((cq9) obj2).w3.U();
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
        View G;
        byte b = this.a;
        float f = 0.0f;
        int i6 = 0;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                whc whcVar = ((mk1) obj2).a;
                if (whcVar.canScrollVertically(1)) {
                    while (i6 < whcVar.getChildCount()) {
                        if (!(whcVar.getChildAt(i6) instanceof ao4)) {
                            i6++;
                        }
                    }
                    return;
                }
                ((ae) obj).run();
                return;
            case 1:
                hw1 hw1Var = (hw1) obj2;
                if (recyclerView.getScrollState() == 1) {
                    am.w1(hw1Var.m1);
                }
                int M0 = ((pa6) obj).M0();
                if (M0 == -1) {
                    i3 = 0;
                } else {
                    i3 = M0;
                }
                if (i3 > 0 && M0 > hw1Var.b4.h - 5) {
                    if (hw1Var.g4 == 7) {
                        if (!hw1Var.Y6 && !hw1Var.U6[0]) {
                            hw1Var.Y6 = true;
                            hw1Var.z6.add(Integer.valueOf(hw1Var.n6));
                            i4 = ((e) hw1Var).currentAccount;
                            pk5 a = pk5.a(i4);
                            String str = hw1Var.J3;
                            i5 = ((e) hw1Var).classGuid;
                            int i7 = hw1Var.d4;
                            int i8 = hw1Var.n6;
                            hw1Var.n6 = i8 + 1;
                            a.e(i5, i7, i8, str);
                            return;
                        }
                        return;
                    }
                    hw1Var.getMediaDataController().R0();
                    return;
                }
                return;
            case 2:
                if (((gw2) obj2).X.J1) {
                    am.w1((FrameLayout) obj);
                    return;
                }
                return;
            case 3:
                ((pf9) obj).b(recyclerView, i, i2);
                ki3 ki3Var = (ki3) obj2;
                ji3 ji3Var = ki3Var.f[0];
                if (recyclerView == ji3Var.d || recyclerView == ji3Var.e) {
                    float translationY = ki3.g0(ki3Var).getTranslationY();
                    float f2 = translationY - i2;
                    if (f2 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f2 <= 0.0f) {
                        f = f2;
                    }
                    if (f != translationY) {
                        ki3Var.q0(f);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                zp6 zp6Var = (zp6) obj2;
                if (zp6Var.c0 && !zp6Var.X) {
                    if (zp6Var.Y - ((xs) obj).M0() < 10) {
                        zp6Var.j0(true);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((pf9) obj).b(recyclerView, i, i2);
                ((a67) obj2).D.b(recyclerView, i, i2);
                return;
            case 6:
                ((pf9) obj).b(recyclerView, i, i2);
                dh8 dh8Var = (dh8) obj2;
                if (recyclerView == dh8Var.n[0].d) {
                    float translationY2 = dh8.e0(dh8Var).getTranslationY();
                    float f3 = translationY2 - i2;
                    if (f3 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f3 <= 0.0f) {
                        f = f3;
                    }
                    if (f != translationY2) {
                        dh8Var.o0(f);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                e eVar = (e) obj;
                dr8 dr8Var = (dr8) obj2;
                whc whcVar2 = dr8Var.c;
                if (TextUtils.isEmpty(dr8Var.x)) {
                    arrayList = dr8Var.e;
                } else {
                    arrayList = dr8Var.n;
                }
                if (!arrayList.isEmpty()) {
                    if (whcVar2.canScrollVertically(1)) {
                        for (int i9 = 0; i9 < whcVar2.getChildCount(); i9++) {
                            if (!(whcVar2.getChildAt(i9) instanceof ao4)) {
                            }
                        }
                    }
                    dr8Var.a(false);
                }
                if (whcVar2.J1 && !dr8Var.R && eVar.getParentActivity() != null) {
                    am.w1(eVar.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 8:
                z19 z19Var = (z19) obj2;
                ya yaVar = z19Var.f;
                if (z19Var.isAttachedToWindow()) {
                    if (yaVar.canScrollVertically(1)) {
                        while (i6 < yaVar.getChildCount()) {
                            if (!(yaVar.getChildAt(i6) instanceof ao4)) {
                                i6++;
                            }
                        }
                    }
                    z19Var.e.a();
                }
                ((aoa) obj).s();
                return;
            case 9:
                b79 b79Var = (b79) obj;
                float translationY3 = b79Var.getTranslationY();
                float f4 = ((r79) obj2).e0;
                if (translationY3 != f4) {
                    b79Var.setTranslationY(f4);
                    b79Var.invalidate();
                    return;
                }
                return;
            case 10:
                nd9 nd9Var = (nd9) obj2;
                md9 md9Var = (md9) obj;
                if (!md9Var.h && !md9Var.i) {
                    if ((nd9Var.c.h3.E.size() - 1) - nd9Var.c.g3.L0() < 5) {
                        md9Var.a();
                        return;
                    }
                    return;
                }
                return;
            default:
                cq9 cq9Var = (cq9) obj2;
                ((aq9) obj).y(i2);
                cq9Var.w3.F();
                pn9 pn9Var = cq9Var.U3;
                if (pn9Var != null && (G = cq9Var.G(pn9Var)) != null) {
                    if (G.getBottom() <= 0 || G.getTop() >= cq9Var.getHeight()) {
                        cq9Var.U3 = null;
                        pn9Var.clearFocus();
                        am.w1(cq9Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
