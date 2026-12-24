package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class im1 extends lp9 {
    public final byte a;
    public final Object b;
    public final Object c;

    public im1(Object obj, Object obj2, byte b) {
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
                pm3 pm3Var = (pm3) obj2;
                om3[] om3VarArr = pm3Var.f;
                ((lp9) obj).a(recyclerView, i);
                if (i != 1) {
                    int i2 = (int) (-pm3.l0(pm3Var).getTranslationY());
                    int currentActionBarHeight = a.getCurrentActionBarHeight();
                    if (i2 != 0 && i2 != currentActionBarHeight) {
                        if (i2 < currentActionBarHeight / 2) {
                            int i3 = -i2;
                            om3VarArr[0].d.C0(0, i3, null);
                            bea beaVar = om3VarArr[0].e;
                            if (beaVar != null) {
                                beaVar.C0(0, i3, null);
                                return;
                            }
                            return;
                        }
                        int i4 = currentActionBarHeight - i2;
                        om3VarArr[0].d.C0(0, i4, null);
                        bea beaVar2 = om3VarArr[0].e;
                        if (beaVar2 != null) {
                            beaVar2.C0(0, i4, null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((lp9) obj).a(recyclerView, i);
                ((ee7) obj2).D.getClass();
                return;
            case 6:
                oq8 oq8Var = (oq8) obj2;
                ((lp9) obj).a(recyclerView, i);
                if (i != 1) {
                    int i5 = (int) (-oq8.j0(oq8Var).getTranslationY());
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight();
                    if (i5 != 0 && i5 != currentActionBarHeight2) {
                        int i6 = currentActionBarHeight2 / 2;
                        nq8[] nq8VarArr = oq8Var.n;
                        if (i5 < i6) {
                            nq8VarArr[0].d.C0(0, -i5, null);
                            return;
                        } else {
                            nq8VarArr[0].d.C0(0, currentActionBarHeight2 - i5, null);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 11:
                if (i == 0) {
                    ((b0a) obj2).y3.U();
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
                yuc yucVar = ((jm1) obj2).a;
                if (yucVar.canScrollVertically(1)) {
                    while (i6 < yucVar.getChildCount()) {
                        if (!(yucVar.getChildAt(i6) instanceof pt4)) {
                            i6++;
                        }
                    }
                    return;
                }
                ((cf) obj).run();
                return;
            case 1:
                yx1 yx1Var = (yx1) obj2;
                if (recyclerView.getScrollState() == 1) {
                    cn.x1(yx1Var.q1);
                }
                int M0 = ((di6) obj).M0();
                if (M0 == -1) {
                    i3 = 0;
                } else {
                    i3 = M0;
                }
                if (i3 > 0 && M0 > yx1Var.f4.h - 5) {
                    if (yx1Var.k4 == 7) {
                        if (!yx1Var.c7 && !yx1Var.Y6[0]) {
                            yx1Var.c7 = true;
                            yx1Var.D6.add(Integer.valueOf(yx1Var.r6));
                            i4 = ((e) yx1Var).currentAccount;
                            or5 a = or5.a(i4);
                            String str = yx1Var.N3;
                            i5 = ((e) yx1Var).classGuid;
                            int i7 = yx1Var.h4;
                            int i8 = yx1Var.r6;
                            yx1Var.r6 = i8 + 1;
                            a.e(i5, i7, i8, str);
                            return;
                        }
                        return;
                    }
                    yx1Var.getMediaDataController().S0();
                    return;
                }
                return;
            case 2:
                if (((bz2) obj2).a0.M1) {
                    cn.x1((FrameLayout) obj);
                    return;
                }
                return;
            case 3:
                ((lp9) obj).b(recyclerView, i, i2);
                pm3 pm3Var = (pm3) obj2;
                om3 om3Var = pm3Var.f[0];
                if (recyclerView == om3Var.d || recyclerView == om3Var.e) {
                    float translationY = pm3.m0(pm3Var).getTranslationY();
                    float f2 = translationY - i2;
                    if (f2 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f2 <= 0.0f) {
                        f = f2;
                    }
                    if (f != translationY) {
                        pm3Var.x0(f);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                qx6 qx6Var = (qx6) obj2;
                if (qx6Var.f0 && !qx6Var.a0) {
                    if (qx6Var.b0 - ((au) obj).M0() < 10) {
                        qx6Var.p0(true);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((lp9) obj).b(recyclerView, i, i2);
                ((ee7) obj2).D.b(recyclerView, i, i2);
                return;
            case 6:
                ((lp9) obj).b(recyclerView, i, i2);
                oq8 oq8Var = (oq8) obj2;
                if (recyclerView == oq8Var.n[0].d) {
                    float translationY2 = oq8.k0(oq8Var).getTranslationY();
                    float f3 = translationY2 - i2;
                    if (f3 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f3 <= 0.0f) {
                        f = f3;
                    }
                    if (f != translationY2) {
                        oq8Var.u0(f);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                e eVar = (e) obj;
                n09 n09Var = (n09) obj2;
                yuc yucVar2 = n09Var.c;
                if (TextUtils.isEmpty(n09Var.x)) {
                    arrayList = n09Var.e;
                } else {
                    arrayList = n09Var.n;
                }
                if (!arrayList.isEmpty()) {
                    if (yucVar2.canScrollVertically(1)) {
                        for (int i9 = 0; i9 < yucVar2.getChildCount(); i9++) {
                            if (!(yucVar2.getChildAt(i9) instanceof pt4)) {
                            }
                        }
                    }
                    n09Var.a(false);
                }
                if (yucVar2.M1 && !n09Var.U && eVar.getParentActivity() != null) {
                    cn.x1(eVar.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 8:
                ob9 ob9Var = (ob9) obj2;
                za zaVar = ob9Var.f;
                if (ob9Var.isAttachedToWindow()) {
                    if (zaVar.canScrollVertically(1)) {
                        while (i6 < zaVar.getChildCount()) {
                            if (!(zaVar.getChildAt(i6) instanceof pt4)) {
                                i6++;
                            }
                        }
                    }
                    ob9Var.e.a();
                }
                ((dza) obj).s();
                return;
            case 9:
                wg9 wg9Var = (wg9) obj;
                float translationY3 = wg9Var.getTranslationY();
                float f4 = ((mh9) obj2).h0;
                if (translationY3 != f4) {
                    wg9Var.setTranslationY(f4);
                    wg9Var.invalidate();
                    return;
                }
                return;
            case 10:
                kn9 kn9Var = (kn9) obj2;
                jn9 jn9Var = (jn9) obj;
                if (!jn9Var.h && !jn9Var.i) {
                    if ((kn9Var.c.j3.H.size() - 1) - kn9Var.c.i3.L0() < 5) {
                        jn9Var.a();
                        return;
                    }
                    return;
                }
                return;
            default:
                b0a b0aVar = (b0a) obj2;
                ((zz9) obj).H(i2);
                b0aVar.y3.F();
                px9 px9Var = b0aVar.W3;
                if (px9Var != null && (I = b0aVar.I(px9Var)) != null) {
                    if (I.getBottom() <= 0 || I.getTop() >= b0aVar.getHeight()) {
                        b0aVar.W3 = null;
                        px9Var.clearFocus();
                        cn.x1(b0aVar);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
