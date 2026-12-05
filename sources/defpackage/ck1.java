package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ck1 extends ke9 {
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
                ((ke9) obj).a(recyclerView, i);
                if (i != 1) {
                    int i2 = (int) (-zh3.e0(zh3Var).getTranslationY());
                    int currentActionBarHeight = a.getCurrentActionBarHeight();
                    if (i2 != 0 && i2 != currentActionBarHeight) {
                        if (i2 < currentActionBarHeight / 2) {
                            int i3 = -i2;
                            yh3VarArr[0].d.A0(0, i3, null);
                            y2a y2aVar = yh3VarArr[0].e;
                            if (y2aVar != null) {
                                y2aVar.A0(0, i3, null);
                                return;
                            }
                            return;
                        }
                        int i4 = currentActionBarHeight - i2;
                        yh3VarArr[0].d.A0(0, i4, null);
                        y2a y2aVar2 = yh3VarArr[0].e;
                        if (y2aVar2 != null) {
                            y2aVar2.A0(0, i4, null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((ke9) obj).a(recyclerView, i);
                ((c57) obj2).D.getClass();
                return;
            case 6:
                ag8 ag8Var = (ag8) obj2;
                ((ke9) obj).a(recyclerView, i);
                if (i != 1) {
                    int i5 = (int) (-ag8.c0(ag8Var).getTranslationY());
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight();
                    if (i5 != 0 && i5 != currentActionBarHeight2) {
                        int i6 = currentActionBarHeight2 / 2;
                        zf8[] zf8VarArr = ag8Var.n;
                        if (i5 < i6) {
                            zf8VarArr[0].d.A0(0, -i5, null);
                            return;
                        } else {
                            zf8VarArr[0].d.A0(0, currentActionBarHeight2 - i5, null);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 11:
                if (i == 0) {
                    ((dp9) obj2).v3.U();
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
                fhc fhcVar = ((dk1) obj2).a;
                if (fhcVar.canScrollVertically(1)) {
                    while (i6 < fhcVar.getChildCount()) {
                        if (!(fhcVar.getChildAt(i6) instanceof vn4)) {
                            i6++;
                        }
                    }
                    return;
                }
                ((he) obj).run();
                return;
            case 1:
                bw1 bw1Var = (bw1) obj2;
                if (recyclerView.getScrollState() == 1) {
                    pl.v1(bw1Var.m1);
                }
                int M0 = ((g96) obj).M0();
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
                            gj5 a = gj5.a(i4);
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
                    pl.v1((FrameLayout) obj);
                    return;
                }
                return;
            case 3:
                ((ke9) obj).b(recyclerView, i, i2);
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
                no6 no6Var = (no6) obj2;
                if (no6Var.c0 && !no6Var.X) {
                    if (no6Var.Y - ((ms) obj).M0() < 10) {
                        no6Var.i0(true);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((ke9) obj).b(recyclerView, i, i2);
                ((c57) obj2).D.b(recyclerView, i, i2);
                return;
            case 6:
                ((ke9) obj).b(recyclerView, i, i2);
                ag8 ag8Var = (ag8) obj2;
                if (recyclerView == ag8Var.n[0].d) {
                    float translationY2 = ag8.d0(ag8Var).getTranslationY();
                    float f3 = translationY2 - i2;
                    if (f3 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f3 <= 0.0f) {
                        f = f3;
                    }
                    if (f != translationY2) {
                        ag8Var.n0(f);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                e eVar = (e) obj;
                bq8 bq8Var = (bq8) obj2;
                fhc fhcVar2 = bq8Var.c;
                if (TextUtils.isEmpty(bq8Var.x)) {
                    arrayList = bq8Var.e;
                } else {
                    arrayList = bq8Var.n;
                }
                if (!arrayList.isEmpty()) {
                    if (fhcVar2.canScrollVertically(1)) {
                        for (int i9 = 0; i9 < fhcVar2.getChildCount(); i9++) {
                            if (!(fhcVar2.getChildAt(i9) instanceof vn4)) {
                            }
                        }
                    }
                    bq8Var.a(false);
                }
                if (fhcVar2.J1 && !bq8Var.R && eVar.getParentActivity() != null) {
                    pl.v1(eVar.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 8:
                s09 s09Var = (s09) obj2;
                wa waVar = s09Var.f;
                if (s09Var.isAttachedToWindow()) {
                    if (waVar.canScrollVertically(1)) {
                        while (i6 < waVar.getChildCount()) {
                            if (!(waVar.getChildAt(i6) instanceof vn4)) {
                                i6++;
                            }
                        }
                    }
                    s09Var.e.a();
                }
                ((ana) obj).r();
                return;
            case 9:
                v59 v59Var = (v59) obj;
                float translationY3 = v59Var.getTranslationY();
                float f4 = ((l69) obj2).e0;
                if (translationY3 != f4) {
                    v59Var.setTranslationY(f4);
                    v59Var.invalidate();
                    return;
                }
                return;
            case 10:
                ic9 ic9Var = (ic9) obj2;
                hc9 hc9Var = (hc9) obj;
                if (!hc9Var.h && !hc9Var.i) {
                    if ((ic9Var.c.g3.E.size() - 1) - ic9Var.c.f3.L0() < 5) {
                        hc9Var.a();
                        return;
                    }
                    return;
                }
                return;
            default:
                dp9 dp9Var = (dp9) obj2;
                ((bp9) obj).t(i2);
                dp9Var.v3.F();
                tm9 tm9Var = dp9Var.T3;
                if (tm9Var != null && (G = dp9Var.G(tm9Var)) != null) {
                    if (G.getBottom() <= 0 || G.getTop() >= dp9Var.getHeight()) {
                        dp9Var.T3 = null;
                        tm9Var.clearFocus();
                        pl.v1(dp9Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
