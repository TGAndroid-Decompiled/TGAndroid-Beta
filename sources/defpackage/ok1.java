package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ok1 extends xg9 {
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
                xi3 xi3Var = (xi3) obj2;
                wi3[] wi3VarArr = xi3Var.f;
                ((xg9) obj).a(recyclerView, i);
                if (i != 1) {
                    int i2 = (int) (-xi3.f0(xi3Var).getTranslationY());
                    int currentActionBarHeight = a.getCurrentActionBarHeight();
                    if (i2 != 0 && i2 != currentActionBarHeight) {
                        if (i2 < currentActionBarHeight / 2) {
                            int i3 = -i2;
                            wi3VarArr[0].d.B0(0, i3, null);
                            zc9 zc9Var = wi3VarArr[0].e;
                            if (zc9Var != null) {
                                zc9Var.B0(0, i3, null);
                                return;
                            }
                            return;
                        }
                        int i4 = currentActionBarHeight - i2;
                        wi3VarArr[0].d.B0(0, i4, null);
                        zc9 zc9Var2 = wi3VarArr[0].e;
                        if (zc9Var2 != null) {
                            zc9Var2.B0(0, i4, null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((xg9) obj).a(recyclerView, i);
                ((b77) obj2).D.getClass();
                return;
            case 6:
                ki8 ki8Var = (ki8) obj2;
                ((xg9) obj).a(recyclerView, i);
                if (i != 1) {
                    int i5 = (int) (-ki8.d0(ki8Var).getTranslationY());
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight();
                    if (i5 != 0 && i5 != currentActionBarHeight2) {
                        int i6 = currentActionBarHeight2 / 2;
                        ji8[] ji8VarArr = ki8Var.n;
                        if (i5 < i6) {
                            ji8VarArr[0].d.B0(0, -i5, null);
                            return;
                        } else {
                            ji8VarArr[0].d.B0(0, currentActionBarHeight2 - i5, null);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 11:
                if (i == 0) {
                    ((mr9) obj2).w3.U();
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
        View H;
        byte b = this.a;
        float f = 0.0f;
        int i6 = 0;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                akc akcVar = ((pk1) obj2).a;
                if (akcVar.canScrollVertically(1)) {
                    while (i6 < akcVar.getChildCount()) {
                        if (!(akcVar.getChildAt(i6) instanceof ro4)) {
                            i6++;
                        }
                    }
                    return;
                }
                ((be) obj).run();
                return;
            case 1:
                gw1 gw1Var = (gw1) obj2;
                if (recyclerView.getScrollState() == 1) {
                    bm.w1(gw1Var.m1);
                }
                int M0 = ((qb6) obj).M0();
                if (M0 == -1) {
                    i3 = 0;
                } else {
                    i3 = M0;
                }
                if (i3 > 0 && M0 > gw1Var.b4.h - 5) {
                    if (gw1Var.g4 == 7) {
                        if (!gw1Var.Y6 && !gw1Var.U6[0]) {
                            gw1Var.Y6 = true;
                            gw1Var.z6.add(Integer.valueOf(gw1Var.n6));
                            i4 = ((e) gw1Var).currentAccount;
                            pl5 a = pl5.a(i4);
                            String str = gw1Var.J3;
                            i5 = ((e) gw1Var).classGuid;
                            int i7 = gw1Var.d4;
                            int i8 = gw1Var.n6;
                            gw1Var.n6 = i8 + 1;
                            a.e(i5, i7, i8, str);
                            return;
                        }
                        return;
                    }
                    gw1Var.getMediaDataController().R0();
                    return;
                }
                return;
            case 2:
                if (((tw2) obj2).X.J1) {
                    bm.w1((FrameLayout) obj);
                    return;
                }
                return;
            case 3:
                ((xg9) obj).b(recyclerView, i, i2);
                xi3 xi3Var = (xi3) obj2;
                wi3 wi3Var = xi3Var.f[0];
                if (recyclerView == wi3Var.d || recyclerView == wi3Var.e) {
                    float translationY = xi3.g0(xi3Var).getTranslationY();
                    float f2 = translationY - i2;
                    if (f2 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f2 <= 0.0f) {
                        f = f2;
                    }
                    if (f != translationY) {
                        xi3Var.q0(f);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                yq6 yq6Var = (yq6) obj2;
                if (yq6Var.c0 && !yq6Var.X) {
                    if (yq6Var.Y - ((ys) obj).M0() < 10) {
                        yq6Var.j0(true);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((xg9) obj).b(recyclerView, i, i2);
                ((b77) obj2).D.b(recyclerView, i, i2);
                return;
            case 6:
                ((xg9) obj).b(recyclerView, i, i2);
                ki8 ki8Var = (ki8) obj2;
                if (recyclerView == ki8Var.n[0].d) {
                    float translationY2 = ki8.e0(ki8Var).getTranslationY();
                    float f3 = translationY2 - i2;
                    if (f3 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f3 <= 0.0f) {
                        f = f3;
                    }
                    if (f != translationY2) {
                        ki8Var.o0(f);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                e eVar = (e) obj;
                js8 js8Var = (js8) obj2;
                akc akcVar2 = js8Var.c;
                if (TextUtils.isEmpty(js8Var.x)) {
                    arrayList = js8Var.e;
                } else {
                    arrayList = js8Var.n;
                }
                if (!arrayList.isEmpty()) {
                    if (akcVar2.canScrollVertically(1)) {
                        for (int i9 = 0; i9 < akcVar2.getChildCount(); i9++) {
                            if (!(akcVar2.getChildAt(i9) instanceof ro4)) {
                            }
                        }
                    }
                    js8Var.a(false);
                }
                if (akcVar2.J1 && !js8Var.R && eVar.getParentActivity() != null) {
                    bm.w1(eVar.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 8:
                i39 i39Var = (i39) obj2;
                za zaVar = i39Var.f;
                if (i39Var.isAttachedToWindow()) {
                    if (zaVar.canScrollVertically(1)) {
                        while (i6 < zaVar.getChildCount()) {
                            if (!(zaVar.getChildAt(i6) instanceof ro4)) {
                                i6++;
                            }
                        }
                    }
                    i39Var.e.a();
                }
                ((opa) obj).s();
                return;
            case 9:
                i89 i89Var = (i89) obj;
                float translationY3 = i89Var.getTranslationY();
                float f4 = ((y89) obj2).e0;
                if (translationY3 != f4) {
                    i89Var.setTranslationY(f4);
                    i89Var.invalidate();
                    return;
                }
                return;
            case 10:
                ve9 ve9Var = (ve9) obj2;
                ue9 ue9Var = (ue9) obj;
                if (!ue9Var.h && !ue9Var.i) {
                    if ((ve9Var.c.h3.E.size() - 1) - ve9Var.c.g3.L0() < 5) {
                        ue9Var.a();
                        return;
                    }
                    return;
                }
                return;
            default:
                mr9 mr9Var = (mr9) obj2;
                ((kr9) obj).y(i2);
                mr9Var.w3.F();
                bp9 bp9Var = mr9Var.U3;
                if (bp9Var != null && (H = mr9Var.H(bp9Var)) != null) {
                    if (H.getBottom() <= 0 || H.getTop() >= mr9Var.getHeight()) {
                        mr9Var.U3 = null;
                        bp9Var.clearFocus();
                        bm.w1(mr9Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
