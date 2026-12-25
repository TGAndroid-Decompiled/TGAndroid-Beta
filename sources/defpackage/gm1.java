package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class gm1 extends lo9 {
    public final byte a;
    public final Object b;
    public final Object c;

    public gm1(Object obj, Object obj2, byte b) {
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
                nm3 nm3Var = (nm3) obj2;
                mm3[] mm3VarArr = nm3Var.f;
                ((lo9) obj).a(recyclerView, i);
                if (i != 1) {
                    int i2 = (int) (-nm3.l0(nm3Var).getTranslationY());
                    int currentActionBarHeight = a.getCurrentActionBarHeight();
                    if (i2 != 0 && i2 != currentActionBarHeight) {
                        if (i2 < currentActionBarHeight / 2) {
                            int i3 = -i2;
                            mm3VarArr[0].d.C0(0, i3, null);
                            bda bdaVar = mm3VarArr[0].e;
                            if (bdaVar != null) {
                                bdaVar.C0(0, i3, null);
                                return;
                            }
                            return;
                        }
                        int i4 = currentActionBarHeight - i2;
                        mm3VarArr[0].d.C0(0, i4, null);
                        bda bdaVar2 = mm3VarArr[0].e;
                        if (bdaVar2 != null) {
                            bdaVar2.C0(0, i4, null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((lo9) obj).a(recyclerView, i);
                ((pd7) obj2).D.getClass();
                return;
            case 6:
                op8 op8Var = (op8) obj2;
                ((lo9) obj).a(recyclerView, i);
                if (i != 1) {
                    int i5 = (int) (-op8.j0(op8Var).getTranslationY());
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight();
                    if (i5 != 0 && i5 != currentActionBarHeight2) {
                        int i6 = currentActionBarHeight2 / 2;
                        np8[] np8VarArr = op8Var.n;
                        if (i5 < i6) {
                            np8VarArr[0].d.C0(0, -i5, null);
                            return;
                        } else {
                            np8VarArr[0].d.C0(0, currentActionBarHeight2 - i5, null);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 11:
                if (i == 0) {
                    ((az9) obj2).y3.U();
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
                ptc ptcVar = ((hm1) obj2).a;
                if (ptcVar.canScrollVertically(1)) {
                    while (i6 < ptcVar.getChildCount()) {
                        if (!(ptcVar.getChildAt(i6) instanceof nt4)) {
                            i6++;
                        }
                    }
                    return;
                }
                ((cf) obj).run();
                return;
            case 1:
                wx1 wx1Var = (wx1) obj2;
                if (recyclerView.getScrollState() == 1) {
                    cn.x1(wx1Var.q1);
                }
                int M0 = ((bi6) obj).M0();
                if (M0 == -1) {
                    i3 = 0;
                } else {
                    i3 = M0;
                }
                if (i3 > 0 && M0 > wx1Var.f4.h - 5) {
                    if (wx1Var.k4 == 7) {
                        if (!wx1Var.c7 && !wx1Var.Y6[0]) {
                            wx1Var.c7 = true;
                            wx1Var.D6.add(Integer.valueOf(wx1Var.r6));
                            i4 = ((e) wx1Var).currentAccount;
                            kr5 a = kr5.a(i4);
                            String str = wx1Var.N3;
                            i5 = ((e) wx1Var).classGuid;
                            int i7 = wx1Var.h4;
                            int i8 = wx1Var.r6;
                            wx1Var.r6 = i8 + 1;
                            a.e(i5, i7, i8, str);
                            return;
                        }
                        return;
                    }
                    wx1Var.getMediaDataController().S0();
                    return;
                }
                return;
            case 2:
                if (((zy2) obj2).a0.M1) {
                    cn.x1((FrameLayout) obj);
                    return;
                }
                return;
            case 3:
                ((lo9) obj).b(recyclerView, i, i2);
                nm3 nm3Var = (nm3) obj2;
                mm3 mm3Var = nm3Var.f[0];
                if (recyclerView == mm3Var.d || recyclerView == mm3Var.e) {
                    float translationY = nm3.m0(nm3Var).getTranslationY();
                    float f2 = translationY - i2;
                    if (f2 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f2 <= 0.0f) {
                        f = f2;
                    }
                    if (f != translationY) {
                        nm3Var.x0(f);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                nx6 nx6Var = (nx6) obj2;
                if (nx6Var.f0 && !nx6Var.a0) {
                    if (nx6Var.b0 - ((au) obj).M0() < 10) {
                        nx6Var.p0(true);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((lo9) obj).b(recyclerView, i, i2);
                ((pd7) obj2).D.b(recyclerView, i, i2);
                return;
            case 6:
                ((lo9) obj).b(recyclerView, i, i2);
                op8 op8Var = (op8) obj2;
                if (recyclerView == op8Var.n[0].d) {
                    float translationY2 = op8.k0(op8Var).getTranslationY();
                    float f3 = translationY2 - i2;
                    if (f3 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f3 <= 0.0f) {
                        f = f3;
                    }
                    if (f != translationY2) {
                        op8Var.v0(f);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                e eVar = (e) obj;
                oz8 oz8Var = (oz8) obj2;
                ptc ptcVar2 = oz8Var.c;
                if (TextUtils.isEmpty(oz8Var.x)) {
                    arrayList = oz8Var.e;
                } else {
                    arrayList = oz8Var.n;
                }
                if (!arrayList.isEmpty()) {
                    if (ptcVar2.canScrollVertically(1)) {
                        for (int i9 = 0; i9 < ptcVar2.getChildCount(); i9++) {
                            if (!(ptcVar2.getChildAt(i9) instanceof nt4)) {
                            }
                        }
                    }
                    oz8Var.a(false);
                }
                if (ptcVar2.M1 && !oz8Var.U && eVar.getParentActivity() != null) {
                    cn.x1(eVar.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 8:
                pa9 pa9Var = (pa9) obj2;
                za zaVar = pa9Var.f;
                if (pa9Var.isAttachedToWindow()) {
                    if (zaVar.canScrollVertically(1)) {
                        while (i6 < zaVar.getChildCount()) {
                            if (!(zaVar.getChildAt(i6) instanceof nt4)) {
                                i6++;
                            }
                        }
                    }
                    pa9Var.e.a();
                }
                ((dya) obj).s();
                return;
            case 9:
                wf9 wf9Var = (wf9) obj;
                float translationY3 = wf9Var.getTranslationY();
                float f4 = ((ng9) obj2).h0;
                if (translationY3 != f4) {
                    wf9Var.setTranslationY(f4);
                    wf9Var.invalidate();
                    return;
                }
                return;
            case 10:
                km9 km9Var = (km9) obj2;
                jm9 jm9Var = (jm9) obj;
                if (!jm9Var.h && !jm9Var.i) {
                    if ((km9Var.c.j3.H.size() - 1) - km9Var.c.i3.L0() < 5) {
                        jm9Var.a();
                        return;
                    }
                    return;
                }
                return;
            default:
                az9 az9Var = (az9) obj2;
                ((yy9) obj).H(i2);
                az9Var.y3.F();
                pw9 pw9Var = az9Var.W3;
                if (pw9Var != null && (I = az9Var.I(pw9Var)) != null) {
                    if (I.getBottom() <= 0 || I.getTop() >= az9Var.getHeight()) {
                        az9Var.W3 = null;
                        pw9Var.clearFocus();
                        cn.x1(az9Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
