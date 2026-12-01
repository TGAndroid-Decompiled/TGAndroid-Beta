package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class pj1 extends pc9 {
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
                ((pc9) obj).a(recyclerView, i);
                if (i != 1) {
                    int i2 = (int) (-gh3.e0(gh3Var).getTranslationY());
                    int currentActionBarHeight = a.getCurrentActionBarHeight();
                    if (i2 != 0 && i2 != currentActionBarHeight) {
                        if (i2 < currentActionBarHeight / 2) {
                            int i3 = -i2;
                            fh3VarArr[0].d.A0(0, i3, null);
                            c1a c1aVar = fh3VarArr[0].e;
                            if (c1aVar != null) {
                                c1aVar.A0(0, i3, null);
                                return;
                            }
                            return;
                        }
                        int i4 = currentActionBarHeight - i2;
                        fh3VarArr[0].d.A0(0, i4, null);
                        c1a c1aVar2 = fh3VarArr[0].e;
                        if (c1aVar2 != null) {
                            c1aVar2.A0(0, i4, null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((pc9) obj).a(recyclerView, i);
                ((x37) obj2).D.getClass();
                return;
            case 6:
                ce8 ce8Var = (ce8) obj2;
                ((pc9) obj).a(recyclerView, i);
                if (i != 1) {
                    int i5 = (int) (-ce8.c0(ce8Var).getTranslationY());
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight();
                    if (i5 != 0 && i5 != currentActionBarHeight2) {
                        int i6 = currentActionBarHeight2 / 2;
                        be8[] be8VarArr = ce8Var.n;
                        if (i5 < i6) {
                            be8VarArr[0].d.A0(0, -i5, null);
                            return;
                        } else {
                            be8VarArr[0].d.A0(0, currentActionBarHeight2 - i5, null);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 11:
                if (i == 0) {
                    ((in9) obj2).v3.U();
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
                vec vecVar = ((qj1) obj2).a;
                if (vecVar.canScrollVertically(1)) {
                    while (i6 < vecVar.getChildCount()) {
                        if (!(vecVar.getChildAt(i6) instanceof rm4)) {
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
                int M0 = ((a86) obj).M0();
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
                            ci5 a = ci5.a(i4);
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
                ((pc9) obj).b(recyclerView, i, i2);
                gh3 gh3Var = (gh3) obj2;
                fh3 fh3Var = gh3Var.f[0];
                if (recyclerView == fh3Var.d || recyclerView == fh3Var.e) {
                    float translationY = gh3.f0(gh3Var).getTranslationY();
                    float f2 = translationY - i2;
                    if (f2 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f2 <= 0.0f) {
                        f = f2;
                    }
                    if (f != translationY) {
                        gh3Var.p0(f);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                in6 in6Var = (in6) obj2;
                if (in6Var.c0 && !in6Var.X) {
                    if (in6Var.Y - ((yr) obj).M0() < 10) {
                        in6Var.i0(true);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((pc9) obj).b(recyclerView, i, i2);
                ((x37) obj2).D.b(recyclerView, i, i2);
                return;
            case 6:
                ((pc9) obj).b(recyclerView, i, i2);
                ce8 ce8Var = (ce8) obj2;
                if (recyclerView == ce8Var.n[0].d) {
                    float translationY2 = ce8.d0(ce8Var).getTranslationY();
                    float f3 = translationY2 - i2;
                    if (f3 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f3 <= 0.0f) {
                        f = f3;
                    }
                    if (f != translationY2) {
                        ce8Var.n0(f);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                e eVar = (e) obj;
                do8 do8Var = (do8) obj2;
                vec vecVar2 = do8Var.c;
                if (TextUtils.isEmpty(do8Var.x)) {
                    arrayList = do8Var.e;
                } else {
                    arrayList = do8Var.n;
                }
                if (!arrayList.isEmpty()) {
                    if (vecVar2.canScrollVertically(1)) {
                        for (int i9 = 0; i9 < vecVar2.getChildCount(); i9++) {
                            if (!(vecVar2.getChildAt(i9) instanceof rm4)) {
                            }
                        }
                    }
                    do8Var.a(false);
                }
                if (vecVar2.J1 && !do8Var.R && eVar.getParentActivity() != null) {
                    gl.u1(eVar.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 8:
                ty8 ty8Var = (ty8) obj2;
                va vaVar = ty8Var.f;
                if (ty8Var.isAttachedToWindow()) {
                    if (vaVar.canScrollVertically(1)) {
                        while (i6 < vaVar.getChildCount()) {
                            if (!(vaVar.getChildAt(i6) instanceof rm4)) {
                                i6++;
                            }
                        }
                    }
                    ty8Var.e.a();
                }
                ((cla) obj).p();
                return;
            case 9:
                u39 u39Var = (u39) obj;
                float translationY3 = u39Var.getTranslationY();
                float f4 = ((l49) obj2).e0;
                if (translationY3 != f4) {
                    u39Var.setTranslationY(f4);
                    u39Var.invalidate();
                    return;
                }
                return;
            case 10:
                ja9 ja9Var = (ja9) obj2;
                ia9 ia9Var = (ia9) obj;
                if (!ia9Var.h && !ia9Var.i) {
                    if ((ja9Var.c.g3.E.size() - 1) - ja9Var.c.f3.L0() < 5) {
                        ia9Var.a();
                        return;
                    }
                    return;
                }
                return;
            default:
                in9 in9Var = (in9) obj2;
                ((gn9) obj).q(i2);
                in9Var.v3.F();
                xk9 xk9Var = in9Var.T3;
                if (xk9Var != null && (G = in9Var.G(xk9Var)) != null) {
                    if (G.getBottom() <= 0 || G.getTop() >= in9Var.getHeight()) {
                        in9Var.T3 = null;
                        xk9Var.clearFocus();
                        gl.u1(in9Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
