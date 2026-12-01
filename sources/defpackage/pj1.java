package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class pj1 extends oc9 {
    public final byte a;
    public final Object b;
    public final Object c;

    public pj1(Object obj, Object obj2, byte b) {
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
                gh3 gh3Var = (gh3) obj2;
                fh3[] fh3VarArr = gh3Var.f;
                ((oc9) obj).a(recyclerView, i);
                if (i != 1) {
                    int i2 = (int) (-gh3.d0(gh3Var).getTranslationY());
                    int currentActionBarHeight = a.getCurrentActionBarHeight();
                    if (i2 != 0 && i2 != currentActionBarHeight) {
                        if (i2 < currentActionBarHeight / 2) {
                            int i3 = -i2;
                            fh3VarArr[0].d.A0(0, i3, null);
                            b1a b1aVar = fh3VarArr[0].e;
                            if (b1aVar != null) {
                                b1aVar.A0(0, i3, null);
                                return;
                            }
                            return;
                        }
                        int i4 = currentActionBarHeight - i2;
                        fh3VarArr[0].d.A0(0, i4, null);
                        b1a b1aVar2 = fh3VarArr[0].e;
                        if (b1aVar2 != null) {
                            b1aVar2.A0(0, i4, null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((oc9) obj).a(recyclerView, i);
                ((y37) obj2).D.getClass();
                return;
            case 6:
                be8 be8Var = (be8) obj2;
                ((oc9) obj).a(recyclerView, i);
                if (i != 1) {
                    int i5 = (int) (-be8.b0(be8Var).getTranslationY());
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight();
                    if (i5 != 0 && i5 != currentActionBarHeight2) {
                        int i6 = currentActionBarHeight2 / 2;
                        ae8[] ae8VarArr = be8Var.n;
                        if (i5 < i6) {
                            ae8VarArr[0].d.A0(0, -i5, null);
                            return;
                        } else {
                            ae8VarArr[0].d.A0(0, currentActionBarHeight2 - i5, null);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 11:
                if (i == 0) {
                    ((hn9) obj2).v3.U();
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
                tec tecVar = ((qj1) obj2).a;
                if (tecVar.canScrollVertically(1)) {
                    while (i6 < tecVar.getChildCount()) {
                        if (!(tecVar.getChildAt(i6) instanceof sm4)) {
                            i6++;
                        }
                    }
                    return;
                }
                ((yd) obj).run();
                return;
            case 1:
                ov1 ov1Var = (ov1) obj2;
                if (recyclerView.getScrollState() == 1) {
                    gl.u1(ov1Var.m1);
                }
                int M0 = ((b86) obj).M0();
                if (M0 == -1) {
                    i3 = 0;
                } else {
                    i3 = M0;
                }
                if (i3 > 0 && M0 > ov1Var.b4.h - 5) {
                    if (ov1Var.g4 == 7) {
                        if (!ov1Var.Y6 && !ov1Var.U6[0]) {
                            ov1Var.Y6 = true;
                            ov1Var.z6.add(Integer.valueOf(ov1Var.n6));
                            i4 = ((e) ov1Var).currentAccount;
                            di5 a = di5.a(i4);
                            String str = ov1Var.J3;
                            i5 = ((e) ov1Var).classGuid;
                            int i7 = ov1Var.d4;
                            int i8 = ov1Var.n6;
                            ov1Var.n6 = i8 + 1;
                            a.e(i5, i7, i8, str);
                            return;
                        }
                        return;
                    }
                    ov1Var.getMediaDataController().R0();
                    return;
                }
                return;
            case 2:
                if (((fv2) obj2).X.J1) {
                    gl.u1((FrameLayout) obj);
                    return;
                }
                return;
            case 3:
                ((oc9) obj).b(recyclerView, i, i2);
                gh3 gh3Var = (gh3) obj2;
                fh3 fh3Var = gh3Var.f[0];
                if (recyclerView == fh3Var.d || recyclerView == fh3Var.e) {
                    float translationY = gh3.e0(gh3Var).getTranslationY();
                    float f2 = translationY - i2;
                    if (f2 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f2 <= 0.0f) {
                        f = f2;
                    }
                    if (f != translationY) {
                        gh3Var.o0(f);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                jn6 jn6Var = (jn6) obj2;
                if (jn6Var.c0 && !jn6Var.X) {
                    if (jn6Var.Y - ((yr) obj).M0() < 10) {
                        jn6Var.h0(true);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((oc9) obj).b(recyclerView, i, i2);
                ((y37) obj2).D.b(recyclerView, i, i2);
                return;
            case 6:
                ((oc9) obj).b(recyclerView, i, i2);
                be8 be8Var = (be8) obj2;
                if (recyclerView == be8Var.n[0].d) {
                    float translationY2 = be8.c0(be8Var).getTranslationY();
                    float f3 = translationY2 - i2;
                    if (f3 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f3 <= 0.0f) {
                        f = f3;
                    }
                    if (f != translationY2) {
                        be8Var.m0(f);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                e eVar = (e) obj;
                co8 co8Var = (co8) obj2;
                tec tecVar2 = co8Var.c;
                if (TextUtils.isEmpty(co8Var.x)) {
                    arrayList = co8Var.e;
                } else {
                    arrayList = co8Var.n;
                }
                if (!arrayList.isEmpty()) {
                    if (tecVar2.canScrollVertically(1)) {
                        for (int i9 = 0; i9 < tecVar2.getChildCount(); i9++) {
                            if (!(tecVar2.getChildAt(i9) instanceof sm4)) {
                            }
                        }
                    }
                    co8Var.a(false);
                }
                if (tecVar2.J1 && !co8Var.R && eVar.getParentActivity() != null) {
                    gl.u1(eVar.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 8:
                sy8 sy8Var = (sy8) obj2;
                va vaVar = sy8Var.f;
                if (sy8Var.isAttachedToWindow()) {
                    if (vaVar.canScrollVertically(1)) {
                        while (i6 < vaVar.getChildCount()) {
                            if (!(vaVar.getChildAt(i6) instanceof sm4)) {
                                i6++;
                            }
                        }
                    }
                    sy8Var.e.a();
                }
                ((bla) obj).p();
                return;
            case 9:
                t39 t39Var = (t39) obj;
                float translationY3 = t39Var.getTranslationY();
                float f4 = ((j49) obj2).e0;
                if (translationY3 != f4) {
                    t39Var.setTranslationY(f4);
                    t39Var.invalidate();
                    return;
                }
                return;
            case 10:
                ia9 ia9Var = (ia9) obj2;
                ha9 ha9Var = (ha9) obj;
                if (!ha9Var.h && !ha9Var.i) {
                    if ((ia9Var.c.g3.E.size() - 1) - ia9Var.c.f3.L0() < 5) {
                        ha9Var.a();
                        return;
                    }
                    return;
                }
                return;
            default:
                hn9 hn9Var = (hn9) obj2;
                ((fn9) obj).q(i2);
                hn9Var.v3.F();
                wk9 wk9Var = hn9Var.T3;
                if (wk9Var != null && (G = hn9Var.G(wk9Var)) != null) {
                    if (G.getBottom() <= 0 || G.getTop() >= hn9Var.getHeight()) {
                        hn9Var.T3 = null;
                        wk9Var.clearFocus();
                        gl.u1(hn9Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
