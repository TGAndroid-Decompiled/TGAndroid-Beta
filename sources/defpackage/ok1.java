package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ok1 extends yf9 {
    public final byte a;
    public final Object b;
    public final Object c;

    public ok1(Object obj, Object obj2, byte b) {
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
                li3 li3Var = (li3) obj2;
                ki3[] ki3VarArr = li3Var.f;
                ((yf9) obj).a(recyclerView, i);
                if (i != 1) {
                    int i2 = (int) (-li3.e0(li3Var).getTranslationY());
                    int currentActionBarHeight = a.getCurrentActionBarHeight();
                    if (i2 != 0 && i2 != currentActionBarHeight) {
                        if (i2 < currentActionBarHeight / 2) {
                            int i3 = -i2;
                            ki3VarArr[0].d.A0(0, i3, null);
                            t3a t3aVar = ki3VarArr[0].e;
                            if (t3aVar != null) {
                                t3aVar.A0(0, i3, null);
                                return;
                            }
                            return;
                        }
                        int i4 = currentActionBarHeight - i2;
                        ki3VarArr[0].d.A0(0, i4, null);
                        t3a t3aVar2 = ki3VarArr[0].e;
                        if (t3aVar2 != null) {
                            t3aVar2.A0(0, i4, null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((yf9) obj).a(recyclerView, i);
                ((m67) obj2).D.getClass();
                return;
            case 6:
                mh8 mh8Var = (mh8) obj2;
                ((yf9) obj).a(recyclerView, i);
                if (i != 1) {
                    int i5 = (int) (-mh8.c0(mh8Var).getTranslationY());
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight();
                    if (i5 != 0 && i5 != currentActionBarHeight2) {
                        int i6 = currentActionBarHeight2 / 2;
                        lh8[] lh8VarArr = mh8Var.n;
                        if (i5 < i6) {
                            lh8VarArr[0].d.A0(0, -i5, null);
                            return;
                        } else {
                            lh8VarArr[0].d.A0(0, currentActionBarHeight2 - i5, null);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 11:
                if (i == 0) {
                    ((jq9) obj2).w3.U();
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
                gic gicVar = ((pk1) obj2).a;
                if (gicVar.canScrollVertically(1)) {
                    while (i6 < gicVar.getChildCount()) {
                        if (!(gicVar.getChildAt(i6) instanceof bo4)) {
                            i6++;
                        }
                    }
                    return;
                }
                ((be) obj).run();
                return;
            case 1:
                kw1 kw1Var = (kw1) obj2;
                if (recyclerView.getScrollState() == 1) {
                    bm.w1(kw1Var.m1);
                }
                int M0 = ((ra6) obj).M0();
                if (M0 == -1) {
                    i3 = 0;
                } else {
                    i3 = M0;
                }
                if (i3 > 0 && M0 > kw1Var.b4.h - 5) {
                    if (kw1Var.g4 == 7) {
                        if (!kw1Var.Y6 && !kw1Var.U6[0]) {
                            kw1Var.Y6 = true;
                            kw1Var.z6.add(Integer.valueOf(kw1Var.n6));
                            i4 = ((e) kw1Var).currentAccount;
                            qk5 a = qk5.a(i4);
                            String str = kw1Var.J3;
                            i5 = ((e) kw1Var).classGuid;
                            int i7 = kw1Var.d4;
                            int i8 = kw1Var.n6;
                            kw1Var.n6 = i8 + 1;
                            a.e(i5, i7, i8, str);
                            return;
                        }
                        return;
                    }
                    kw1Var.getMediaDataController().R0();
                    return;
                }
                return;
            case 2:
                if (((iw2) obj2).X.J1) {
                    bm.w1((FrameLayout) obj);
                    return;
                }
                return;
            case 3:
                ((yf9) obj).b(recyclerView, i, i2);
                li3 li3Var = (li3) obj2;
                ki3 ki3Var = li3Var.f[0];
                if (recyclerView == ki3Var.d || recyclerView == ki3Var.e) {
                    float translationY = li3.f0(li3Var).getTranslationY();
                    float f2 = translationY - i2;
                    if (f2 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f2 <= 0.0f) {
                        f = f2;
                    }
                    if (f != translationY) {
                        li3Var.p0(f);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                aq6 aq6Var = (aq6) obj2;
                if (aq6Var.c0 && !aq6Var.X) {
                    if (aq6Var.Y - ((xs) obj).M0() < 10) {
                        aq6Var.i0(true);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((yf9) obj).b(recyclerView, i, i2);
                ((m67) obj2).D.b(recyclerView, i, i2);
                return;
            case 6:
                ((yf9) obj).b(recyclerView, i, i2);
                mh8 mh8Var = (mh8) obj2;
                if (recyclerView == mh8Var.n[0].d) {
                    float translationY2 = mh8.d0(mh8Var).getTranslationY();
                    float f3 = translationY2 - i2;
                    if (f3 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f3 <= 0.0f) {
                        f = f3;
                    }
                    if (f != translationY2) {
                        mh8Var.n0(f);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                e eVar = (e) obj;
                nr8 nr8Var = (nr8) obj2;
                gic gicVar2 = nr8Var.c;
                if (TextUtils.isEmpty(nr8Var.x)) {
                    arrayList = nr8Var.e;
                } else {
                    arrayList = nr8Var.n;
                }
                if (!arrayList.isEmpty()) {
                    if (gicVar2.canScrollVertically(1)) {
                        for (int i9 = 0; i9 < gicVar2.getChildCount(); i9++) {
                            if (!(gicVar2.getChildAt(i9) instanceof bo4)) {
                            }
                        }
                    }
                    nr8Var.a(false);
                }
                if (gicVar2.J1 && !nr8Var.R && eVar.getParentActivity() != null) {
                    bm.w1(eVar.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 8:
                k29 k29Var = (k29) obj2;
                za zaVar = k29Var.f;
                if (k29Var.isAttachedToWindow()) {
                    if (zaVar.canScrollVertically(1)) {
                        while (i6 < zaVar.getChildCount()) {
                            if (!(zaVar.getChildAt(i6) instanceof bo4)) {
                                i6++;
                            }
                        }
                    }
                    k29Var.e.a();
                }
                ((goa) obj).s();
                return;
            case 9:
                l79 l79Var = (l79) obj;
                float translationY3 = l79Var.getTranslationY();
                float f4 = ((a89) obj2).e0;
                if (translationY3 != f4) {
                    l79Var.setTranslationY(f4);
                    l79Var.invalidate();
                    return;
                }
                return;
            case 10:
                wd9 wd9Var = (wd9) obj2;
                vd9 vd9Var = (vd9) obj;
                if (!vd9Var.h && !vd9Var.i) {
                    if ((wd9Var.c.h3.E.size() - 1) - wd9Var.c.g3.L0() < 5) {
                        vd9Var.a();
                        return;
                    }
                    return;
                }
                return;
            default:
                jq9 jq9Var = (jq9) obj2;
                ((hq9) obj).u(i2);
                jq9Var.w3.F();
                yn9 yn9Var = jq9Var.U3;
                if (yn9Var != null && (G = jq9Var.G(yn9Var)) != null) {
                    if (G.getBottom() <= 0 || G.getTop() >= jq9Var.getHeight()) {
                        jq9Var.U3 = null;
                        yn9Var.clearFocus();
                        bm.w1(jq9Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
