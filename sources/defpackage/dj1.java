package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class dj1 extends da9 {
    public final byte a;
    public final Object b;
    public final Object c;

    public dj1(Object obj, Object obj2, byte b) {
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
                kg3 kg3Var = (kg3) obj2;
                jg3[] jg3VarArr = kg3Var.f;
                ((da9) obj).a(recyclerView, i);
                if (i != 1) {
                    int i2 = (int) (-kg3.c0(kg3Var).getTranslationY());
                    int currentActionBarHeight = a.getCurrentActionBarHeight();
                    if (i2 != 0 && i2 != currentActionBarHeight) {
                        if (i2 < currentActionBarHeight / 2) {
                            int i3 = -i2;
                            jg3VarArr[0].d.z0(0, i3, null);
                            ry9 ry9Var = jg3VarArr[0].e;
                            if (ry9Var != null) {
                                ry9Var.z0(0, i3, null);
                                return;
                            }
                            return;
                        }
                        int i4 = currentActionBarHeight - i2;
                        jg3VarArr[0].d.z0(0, i4, null);
                        ry9 ry9Var2 = jg3VarArr[0].e;
                        if (ry9Var2 != null) {
                            ry9Var2.z0(0, i4, null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((da9) obj).a(recyclerView, i);
                ((x17) obj2).D.getClass();
                return;
            case 6:
                rb8 rb8Var = (rb8) obj2;
                ((da9) obj).a(recyclerView, i);
                if (i != 1) {
                    int i5 = (int) (-rb8.a0(rb8Var).getTranslationY());
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight();
                    if (i5 != 0 && i5 != currentActionBarHeight2) {
                        int i6 = currentActionBarHeight2 / 2;
                        qb8[] qb8VarArr = rb8Var.n;
                        if (i5 < i6) {
                            ((l99) qb8VarArr[0].f).z0(0, -i5, null);
                            return;
                        } else {
                            ((l99) qb8VarArr[0].f).z0(0, currentActionBarHeight2 - i5, null);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 11:
                if (i == 0) {
                    ((xk9) obj2).v3.U();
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
                hcc hccVar = ((ej1) obj2).a;
                if (hccVar.canScrollVertically(1)) {
                    while (i6 < hccVar.getChildCount()) {
                        if (!(hccVar.getChildAt(i6) instanceof pl4)) {
                            i6++;
                        }
                    }
                    return;
                }
                ((yd) obj).run();
                return;
            case 1:
                cv1 cv1Var = (cv1) obj2;
                if (recyclerView.getScrollState() == 1) {
                    gl.u1(cv1Var.m1);
                }
                int M0 = ((a66) obj).M0();
                if (M0 == -1) {
                    i3 = 0;
                } else {
                    i3 = M0;
                }
                if (i3 > 0 && M0 > cv1Var.b4.h - 5) {
                    if (cv1Var.g4 == 7) {
                        if (!cv1Var.Y6 && !cv1Var.U6[0]) {
                            cv1Var.Y6 = true;
                            cv1Var.z6.add(Integer.valueOf(cv1Var.n6));
                            i4 = ((e) cv1Var).currentAccount;
                            bg5 a = bg5.a(i4);
                            String str = cv1Var.J3;
                            i5 = ((e) cv1Var).classGuid;
                            int i7 = cv1Var.d4;
                            int i8 = cv1Var.n6;
                            cv1Var.n6 = i8 + 1;
                            a.e(i5, i7, i8, str);
                            return;
                        }
                        return;
                    }
                    cv1Var.getMediaDataController().R0();
                    return;
                }
                return;
            case 2:
                if (((lu2) obj2).X.J1) {
                    gl.u1((FrameLayout) obj);
                    return;
                }
                return;
            case 3:
                ((da9) obj).b(recyclerView, i, i2);
                kg3 kg3Var = (kg3) obj2;
                jg3 jg3Var = kg3Var.f[0];
                if (recyclerView == jg3Var.d || recyclerView == jg3Var.e) {
                    float translationY = kg3.d0(kg3Var).getTranslationY();
                    float f2 = translationY - i2;
                    if (f2 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f2 <= 0.0f) {
                        f = f2;
                    }
                    if (f != translationY) {
                        kg3Var.n0(f);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                hl6 hl6Var = (hl6) obj2;
                if (hl6Var.c0 && !hl6Var.X) {
                    if (hl6Var.Y - ((zr) obj).M0() < 10) {
                        hl6Var.g0(true);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((da9) obj).b(recyclerView, i, i2);
                ((x17) obj2).D.b(recyclerView, i, i2);
                return;
            case 6:
                ((da9) obj).b(recyclerView, i, i2);
                rb8 rb8Var = (rb8) obj2;
                if (recyclerView == ((l99) rb8Var.n[0].f)) {
                    float translationY2 = rb8.b0(rb8Var).getTranslationY();
                    float f3 = translationY2 - i2;
                    if (f3 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f3 <= 0.0f) {
                        f = f3;
                    }
                    if (f != translationY2) {
                        rb8Var.l0(f);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                e eVar = (e) obj;
                ol8 ol8Var = (ol8) obj2;
                hcc hccVar2 = ol8Var.c;
                if (TextUtils.isEmpty(ol8Var.x)) {
                    arrayList = ol8Var.e;
                } else {
                    arrayList = ol8Var.n;
                }
                if (!arrayList.isEmpty()) {
                    if (hccVar2.canScrollVertically(1)) {
                        for (int i9 = 0; i9 < hccVar2.getChildCount(); i9++) {
                            if (!(hccVar2.getChildAt(i9) instanceof pl4)) {
                            }
                        }
                    }
                    ol8Var.a(false);
                }
                if (hccVar2.J1 && !ol8Var.R && eVar.getParentActivity() != null) {
                    gl.u1(eVar.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 8:
                gw8 gw8Var = (gw8) obj2;
                va vaVar = gw8Var.f;
                if (gw8Var.isAttachedToWindow()) {
                    if (vaVar.canScrollVertically(1)) {
                        while (i6 < vaVar.getChildCount()) {
                            if (!(vaVar.getChildAt(i6) instanceof pl4)) {
                                i6++;
                            }
                        }
                    }
                    gw8Var.e.a();
                }
                ((pia) obj).p();
                return;
            case 9:
                j19 j19Var = (j19) obj;
                float translationY3 = j19Var.getTranslationY();
                float f4 = ((z19) obj2).e0;
                if (translationY3 != f4) {
                    j19Var.setTranslationY(f4);
                    j19Var.invalidate();
                    return;
                }
                return;
            case 10:
                z79 z79Var = (z79) obj2;
                y79 y79Var = (y79) obj;
                if (!y79Var.h && !y79Var.i) {
                    if ((z79Var.c.g3.E.size() - 1) - z79Var.c.f3.L0() < 5) {
                        y79Var.a();
                        return;
                    }
                    return;
                }
                return;
            default:
                xk9 xk9Var = (xk9) obj2;
                ((vk9) obj).E(i2);
                xk9Var.v3.F();
                mi9 mi9Var = xk9Var.T3;
                if (mi9Var != null && (G = xk9Var.G(mi9Var)) != null) {
                    if (G.getBottom() <= 0 || G.getTop() >= xk9Var.getHeight()) {
                        xk9Var.T3 = null;
                        mi9Var.clearFocus();
                        gl.u1(xk9Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
