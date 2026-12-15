package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ok1 extends vg9 {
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
                ((vg9) obj).a(recyclerView, i);
                if (i != 1) {
                    int i2 = (int) (-xi3.f0(xi3Var).getTranslationY());
                    int currentActionBarHeight = a.getCurrentActionBarHeight();
                    if (i2 != 0 && i2 != currentActionBarHeight) {
                        if (i2 < currentActionBarHeight / 2) {
                            int i3 = -i2;
                            wi3VarArr[0].d.B0(0, i3, null);
                            xc9 xc9Var = wi3VarArr[0].e;
                            if (xc9Var != null) {
                                xc9Var.B0(0, i3, null);
                                return;
                            }
                            return;
                        }
                        int i4 = currentActionBarHeight - i2;
                        wi3VarArr[0].d.B0(0, i4, null);
                        xc9 xc9Var2 = wi3VarArr[0].e;
                        if (xc9Var2 != null) {
                            xc9Var2.B0(0, i4, null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((vg9) obj).a(recyclerView, i);
                ((z67) obj2).D.getClass();
                return;
            case 6:
                ii8 ii8Var = (ii8) obj2;
                ((vg9) obj).a(recyclerView, i);
                if (i != 1) {
                    int i5 = (int) (-ii8.d0(ii8Var).getTranslationY());
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight();
                    if (i5 != 0 && i5 != currentActionBarHeight2) {
                        int i6 = currentActionBarHeight2 / 2;
                        hi8[] hi8VarArr = ii8Var.n;
                        if (i5 < i6) {
                            hi8VarArr[0].d.B0(0, -i5, null);
                            return;
                        } else {
                            hi8VarArr[0].d.B0(0, currentActionBarHeight2 - i5, null);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 11:
                if (i == 0) {
                    ((kr9) obj2).w3.U();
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
                yjc yjcVar = ((pk1) obj2).a;
                if (yjcVar.canScrollVertically(1)) {
                    while (i6 < yjcVar.getChildCount()) {
                        if (!(yjcVar.getChildAt(i6) instanceof ro4)) {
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
                int M0 = ((ob6) obj).M0();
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
                            nl5 a = nl5.a(i4);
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
                ((vg9) obj).b(recyclerView, i, i2);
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
                wq6 wq6Var = (wq6) obj2;
                if (wq6Var.c0 && !wq6Var.X) {
                    if (wq6Var.Y - ((ys) obj).M0() < 10) {
                        wq6Var.j0(true);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((vg9) obj).b(recyclerView, i, i2);
                ((z67) obj2).D.b(recyclerView, i, i2);
                return;
            case 6:
                ((vg9) obj).b(recyclerView, i, i2);
                ii8 ii8Var = (ii8) obj2;
                if (recyclerView == ii8Var.n[0].d) {
                    float translationY2 = ii8.e0(ii8Var).getTranslationY();
                    float f3 = translationY2 - i2;
                    if (f3 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f3 <= 0.0f) {
                        f = f3;
                    }
                    if (f != translationY2) {
                        ii8Var.o0(f);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                e eVar = (e) obj;
                hs8 hs8Var = (hs8) obj2;
                yjc yjcVar2 = hs8Var.c;
                if (TextUtils.isEmpty(hs8Var.x)) {
                    arrayList = hs8Var.e;
                } else {
                    arrayList = hs8Var.n;
                }
                if (!arrayList.isEmpty()) {
                    if (yjcVar2.canScrollVertically(1)) {
                        for (int i9 = 0; i9 < yjcVar2.getChildCount(); i9++) {
                            if (!(yjcVar2.getChildAt(i9) instanceof ro4)) {
                            }
                        }
                    }
                    hs8Var.a(false);
                }
                if (yjcVar2.J1 && !hs8Var.R && eVar.getParentActivity() != null) {
                    bm.w1(eVar.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 8:
                g39 g39Var = (g39) obj2;
                za zaVar = g39Var.f;
                if (g39Var.isAttachedToWindow()) {
                    if (zaVar.canScrollVertically(1)) {
                        while (i6 < zaVar.getChildCount()) {
                            if (!(zaVar.getChildAt(i6) instanceof ro4)) {
                                i6++;
                            }
                        }
                    }
                    g39Var.e.a();
                }
                ((mpa) obj).s();
                return;
            case 9:
                g89 g89Var = (g89) obj;
                float translationY3 = g89Var.getTranslationY();
                float f4 = ((w89) obj2).e0;
                if (translationY3 != f4) {
                    g89Var.setTranslationY(f4);
                    g89Var.invalidate();
                    return;
                }
                return;
            case 10:
                te9 te9Var = (te9) obj2;
                se9 se9Var = (se9) obj;
                if (!se9Var.h && !se9Var.i) {
                    if ((te9Var.c.h3.E.size() - 1) - te9Var.c.g3.L0() < 5) {
                        se9Var.a();
                        return;
                    }
                    return;
                }
                return;
            default:
                kr9 kr9Var = (kr9) obj2;
                ((ir9) obj).y(i2);
                kr9Var.w3.F();
                zo9 zo9Var = kr9Var.U3;
                if (zo9Var != null && (H = kr9Var.H(zo9Var)) != null) {
                    if (H.getBottom() <= 0 || H.getTop() >= kr9Var.getHeight()) {
                        kr9Var.U3 = null;
                        zo9Var.clearFocus();
                        bm.w1(kr9Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
