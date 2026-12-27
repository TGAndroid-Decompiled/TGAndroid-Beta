package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class cm1 extends fp9 {
    public final byte a;
    public final Object b;
    public final Object c;

    public cm1(Object obj, Object obj2, byte b) {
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
                im3 im3Var = (im3) obj2;
                hm3[] hm3VarArr = im3Var.f;
                ((fp9) obj).a(recyclerView, i);
                if (i != 1) {
                    int i2 = (int) (-im3.m0(im3Var).getTranslationY());
                    int currentActionBarHeight = a.getCurrentActionBarHeight();
                    if (i2 != 0 && i2 != currentActionBarHeight) {
                        if (i2 < currentActionBarHeight / 2) {
                            int i3 = -i2;
                            hm3VarArr[0].d.C0(0, i3, null);
                            tda tdaVar = hm3VarArr[0].e;
                            if (tdaVar != null) {
                                tdaVar.C0(0, i3, null);
                                return;
                            }
                            return;
                        }
                        int i4 = currentActionBarHeight - i2;
                        hm3VarArr[0].d.C0(0, i4, null);
                        tda tdaVar2 = hm3VarArr[0].e;
                        if (tdaVar2 != null) {
                            tdaVar2.C0(0, i4, null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((fp9) obj).a(recyclerView, i);
                ((wd7) obj2).D.getClass();
                return;
            case 6:
                jq8 jq8Var = (jq8) obj2;
                ((fp9) obj).a(recyclerView, i);
                if (i != 1) {
                    int i5 = (int) (-jq8.k0(jq8Var).getTranslationY());
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight();
                    if (i5 != 0 && i5 != currentActionBarHeight2) {
                        int i6 = currentActionBarHeight2 / 2;
                        iq8[] iq8VarArr = jq8Var.n;
                        if (i5 < i6) {
                            iq8VarArr[0].d.C0(0, -i5, null);
                            return;
                        } else {
                            iq8VarArr[0].d.C0(0, currentActionBarHeight2 - i5, null);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 11:
                if (i == 0) {
                    ((uz9) obj2).y3.U();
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
                cee ceeVar = ((dm1) obj2).a;
                if (ceeVar.canScrollVertically(1)) {
                    while (i6 < ceeVar.getChildCount()) {
                        if (!(ceeVar.getChildAt(i6) instanceof it4)) {
                            i6++;
                        }
                    }
                    return;
                }
                ((bf) obj).run();
                return;
            case 1:
                rx1 rx1Var = (rx1) obj2;
                if (recyclerView.getScrollState() == 1) {
                    an.x1(rx1Var.q1);
                }
                int M0 = ((xh6) obj).M0();
                if (M0 == -1) {
                    i3 = 0;
                } else {
                    i3 = M0;
                }
                if (i3 > 0 && M0 > rx1Var.f4.h - 5) {
                    if (rx1Var.k4 == 7) {
                        if (!rx1Var.d7 && !rx1Var.Z6[0]) {
                            rx1Var.d7 = true;
                            rx1Var.E6.add(Integer.valueOf(rx1Var.s6));
                            i4 = ((e) rx1Var).currentAccount;
                            fr5 a = fr5.a(i4);
                            String str = rx1Var.N3;
                            i5 = ((e) rx1Var).classGuid;
                            int i7 = rx1Var.h4;
                            int i8 = rx1Var.s6;
                            rx1Var.s6 = i8 + 1;
                            a.e(i5, i7, i8, str);
                            return;
                        }
                        return;
                    }
                    rx1Var.getMediaDataController().S0();
                    return;
                }
                return;
            case 2:
                if (((ty2) obj2).a0.M1) {
                    an.x1((FrameLayout) obj);
                    return;
                }
                return;
            case 3:
                ((fp9) obj).b(recyclerView, i, i2);
                im3 im3Var = (im3) obj2;
                hm3 hm3Var = im3Var.f[0];
                if (recyclerView == hm3Var.d || recyclerView == hm3Var.e) {
                    float translationY = im3.n0(im3Var).getTranslationY();
                    float f2 = translationY - i2;
                    if (f2 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f2 <= 0.0f) {
                        f = f2;
                    }
                    if (f != translationY) {
                        im3Var.x0(f);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                jx6 jx6Var = (jx6) obj2;
                if (jx6Var.f0 && !jx6Var.a0) {
                    if (jx6Var.b0 - ((yt) obj).M0() < 10) {
                        jx6Var.q0(true);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((fp9) obj).b(recyclerView, i, i2);
                ((wd7) obj2).D.b(recyclerView, i, i2);
                return;
            case 6:
                ((fp9) obj).b(recyclerView, i, i2);
                jq8 jq8Var = (jq8) obj2;
                if (recyclerView == jq8Var.n[0].d) {
                    float translationY2 = jq8.l0(jq8Var).getTranslationY();
                    float f3 = translationY2 - i2;
                    if (f3 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f3 <= 0.0f) {
                        f = f3;
                    }
                    if (f != translationY2) {
                        jq8Var.v0(f);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                e eVar = (e) obj;
                k09 k09Var = (k09) obj2;
                cee ceeVar2 = k09Var.c;
                if (TextUtils.isEmpty(k09Var.x)) {
                    arrayList = k09Var.e;
                } else {
                    arrayList = k09Var.n;
                }
                if (!arrayList.isEmpty()) {
                    if (ceeVar2.canScrollVertically(1)) {
                        for (int i9 = 0; i9 < ceeVar2.getChildCount(); i9++) {
                            if (!(ceeVar2.getChildAt(i9) instanceof it4)) {
                            }
                        }
                    }
                    k09Var.a(false);
                }
                if (ceeVar2.M1 && !k09Var.U && eVar.getParentActivity() != null) {
                    an.x1(eVar.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 8:
                kb9 kb9Var = (kb9) obj2;
                za zaVar = kb9Var.f;
                if (kb9Var.isAttachedToWindow()) {
                    if (zaVar.canScrollVertically(1)) {
                        while (i6 < zaVar.getChildCount()) {
                            if (!(zaVar.getChildAt(i6) instanceof it4)) {
                                i6++;
                            }
                        }
                    }
                    kb9Var.e.a();
                }
                ((uya) obj).s();
                return;
            case 9:
                rg9 rg9Var = (rg9) obj;
                float translationY3 = rg9Var.getTranslationY();
                float f4 = ((hh9) obj2).h0;
                if (translationY3 != f4) {
                    rg9Var.setTranslationY(f4);
                    rg9Var.invalidate();
                    return;
                }
                return;
            case 10:
                en9 en9Var = (en9) obj2;
                dn9 dn9Var = (dn9) obj;
                if (!dn9Var.h && !dn9Var.i) {
                    if ((en9Var.c.j3.H.size() - 1) - en9Var.c.i3.L0() < 5) {
                        dn9Var.a();
                        return;
                    }
                    return;
                }
                return;
            default:
                uz9 uz9Var = (uz9) obj2;
                ((sz9) obj).g0(i2);
                uz9Var.y3.F();
                ix9 ix9Var = uz9Var.W3;
                if (ix9Var != null && (I = uz9Var.I(ix9Var)) != null) {
                    if (I.getBottom() <= 0 || I.getTop() >= uz9Var.getHeight()) {
                        uz9Var.W3 = null;
                        ix9Var.clearFocus();
                        an.x1(uz9Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
