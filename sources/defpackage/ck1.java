package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ck1 extends fd9 {
    public final byte a;
    public final Object b;
    public final Object c;

    public ck1(Object obj, Object obj2, byte b) {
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
                zh3 zh3Var = (zh3) obj2;
                yh3[] yh3VarArr = zh3Var.f;
                ((fd9) obj).a(recyclerView, i);
                if (i != 1) {
                    int i2 = (int) (-zh3.e0(zh3Var).getTranslationY());
                    int currentActionBarHeight = a.getCurrentActionBarHeight();
                    if (i2 != 0 && i2 != currentActionBarHeight) {
                        if (i2 < currentActionBarHeight / 2) {
                            int i3 = -i2;
                            yh3VarArr[0].d.A0(0, i3, null);
                            s1a s1aVar = yh3VarArr[0].e;
                            if (s1aVar != null) {
                                s1aVar.A0(0, i3, null);
                                return;
                            }
                            return;
                        }
                        int i4 = currentActionBarHeight - i2;
                        yh3VarArr[0].d.A0(0, i4, null);
                        s1a s1aVar2 = yh3VarArr[0].e;
                        if (s1aVar2 != null) {
                            s1aVar2.A0(0, i4, null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((fd9) obj).a(recyclerView, i);
                ((r47) obj2).D.getClass();
                return;
            case 6:
                se8 se8Var = (se8) obj2;
                ((fd9) obj).a(recyclerView, i);
                if (i != 1) {
                    int i5 = (int) (-se8.c0(se8Var).getTranslationY());
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight();
                    if (i5 != 0 && i5 != currentActionBarHeight2) {
                        int i6 = currentActionBarHeight2 / 2;
                        re8[] re8VarArr = se8Var.n;
                        if (i5 < i6) {
                            re8VarArr[0].d.A0(0, -i5, null);
                            return;
                        } else {
                            re8VarArr[0].d.A0(0, currentActionBarHeight2 - i5, null);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 11:
                if (i == 0) {
                    ((yn9) obj2).v3.U();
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
                qfc qfcVar = ((dk1) obj2).a;
                if (qfcVar.canScrollVertically(1)) {
                    while (i6 < qfcVar.getChildCount()) {
                        if (!(qfcVar.getChildAt(i6) instanceof ln4)) {
                            i6++;
                        }
                    }
                    return;
                }
                ((ge) obj).run();
                return;
            case 1:
                bw1 bw1Var = (bw1) obj2;
                if (recyclerView.getScrollState() == 1) {
                    ol.u1(bw1Var.m1);
                }
                int M0 = ((v86) obj).M0();
                if (M0 == -1) {
                    i3 = 0;
                } else {
                    i3 = M0;
                }
                if (i3 > 0 && M0 > bw1Var.b4.h - 5) {
                    if (bw1Var.g4 == 7) {
                        if (!bw1Var.Y6 && !bw1Var.U6[0]) {
                            bw1Var.Y6 = true;
                            bw1Var.z6.add(Integer.valueOf(bw1Var.n6));
                            i4 = ((e) bw1Var).currentAccount;
                            xi5 a = xi5.a(i4);
                            String str = bw1Var.J3;
                            i5 = ((e) bw1Var).classGuid;
                            int i7 = bw1Var.d4;
                            int i8 = bw1Var.n6;
                            bw1Var.n6 = i8 + 1;
                            a.e(i5, i7, i8, str);
                            return;
                        }
                        return;
                    }
                    bw1Var.getMediaDataController().R0();
                    return;
                }
                return;
            case 2:
                if (((yv2) obj2).X.J1) {
                    ol.u1((FrameLayout) obj);
                    return;
                }
                return;
            case 3:
                ((fd9) obj).b(recyclerView, i, i2);
                zh3 zh3Var = (zh3) obj2;
                yh3 yh3Var = zh3Var.f[0];
                if (recyclerView == yh3Var.d || recyclerView == yh3Var.e) {
                    float translationY = zh3.f0(zh3Var).getTranslationY();
                    float f2 = translationY - i2;
                    if (f2 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f2 <= 0.0f) {
                        f = f2;
                    }
                    if (f != translationY) {
                        zh3Var.p0(f);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                co6 co6Var = (co6) obj2;
                if (co6Var.c0 && !co6Var.X) {
                    if (co6Var.Y - ((ls) obj).M0() < 10) {
                        co6Var.i0(true);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((fd9) obj).b(recyclerView, i, i2);
                ((r47) obj2).D.b(recyclerView, i, i2);
                return;
            case 6:
                ((fd9) obj).b(recyclerView, i, i2);
                se8 se8Var = (se8) obj2;
                if (recyclerView == se8Var.n[0].d) {
                    float translationY2 = se8.d0(se8Var).getTranslationY();
                    float f3 = translationY2 - i2;
                    if (f3 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f3 <= 0.0f) {
                        f = f3;
                    }
                    if (f != translationY2) {
                        se8Var.n0(f);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                e eVar = (e) obj;
                so8 so8Var = (so8) obj2;
                qfc qfcVar2 = so8Var.c;
                if (TextUtils.isEmpty(so8Var.x)) {
                    arrayList = so8Var.e;
                } else {
                    arrayList = so8Var.n;
                }
                if (!arrayList.isEmpty()) {
                    if (qfcVar2.canScrollVertically(1)) {
                        for (int i9 = 0; i9 < qfcVar2.getChildCount(); i9++) {
                            if (!(qfcVar2.getChildAt(i9) instanceof ln4)) {
                            }
                        }
                    }
                    so8Var.a(false);
                }
                if (qfcVar2.J1 && !so8Var.R && eVar.getParentActivity() != null) {
                    ol.u1(eVar.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 8:
                kz8 kz8Var = (kz8) obj2;
                wa waVar = kz8Var.f;
                if (kz8Var.isAttachedToWindow()) {
                    if (waVar.canScrollVertically(1)) {
                        while (i6 < waVar.getChildCount()) {
                            if (!(waVar.getChildAt(i6) instanceof ln4)) {
                                i6++;
                            }
                        }
                    }
                    kz8Var.e.a();
                }
                ((rla) obj).p();
                return;
            case 9:
                l49 l49Var = (l49) obj;
                float translationY3 = l49Var.getTranslationY();
                float f4 = ((c59) obj2).e0;
                if (translationY3 != f4) {
                    l49Var.setTranslationY(f4);
                    l49Var.invalidate();
                    return;
                }
                return;
            case 10:
                bb9 bb9Var = (bb9) obj2;
                ab9 ab9Var = (ab9) obj;
                if (!ab9Var.h && !ab9Var.i) {
                    if ((bb9Var.c.g3.E.size() - 1) - bb9Var.c.f3.L0() < 5) {
                        ab9Var.a();
                        return;
                    }
                    return;
                }
                return;
            default:
                yn9 yn9Var = (yn9) obj2;
                ((wn9) obj).u(i2);
                yn9Var.v3.F();
                nl9 nl9Var = yn9Var.T3;
                if (nl9Var != null && (G = yn9Var.G(nl9Var)) != null) {
                    if (G.getBottom() <= 0 || G.getTop() >= yn9Var.getHeight()) {
                        yn9Var.T3 = null;
                        nl9Var.clearFocus();
                        ol.u1(yn9Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
