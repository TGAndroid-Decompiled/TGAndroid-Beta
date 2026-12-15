package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ok1 extends ug9 {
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
                ((ug9) obj).a(recyclerView, i);
                if (i != 1) {
                    int i2 = (int) (-xi3.f0(xi3Var).getTranslationY());
                    int currentActionBarHeight = a.getCurrentActionBarHeight();
                    if (i2 != 0 && i2 != currentActionBarHeight) {
                        if (i2 < currentActionBarHeight / 2) {
                            int i3 = -i2;
                            wi3VarArr[0].d.B0(0, i3, null);
                            wc9 wc9Var = wi3VarArr[0].e;
                            if (wc9Var != null) {
                                wc9Var.B0(0, i3, null);
                                return;
                            }
                            return;
                        }
                        int i4 = currentActionBarHeight - i2;
                        wi3VarArr[0].d.B0(0, i4, null);
                        wc9 wc9Var2 = wi3VarArr[0].e;
                        if (wc9Var2 != null) {
                            wc9Var2.B0(0, i4, null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((ug9) obj).a(recyclerView, i);
                ((y67) obj2).D.getClass();
                return;
            case 6:
                hi8 hi8Var = (hi8) obj2;
                ((ug9) obj).a(recyclerView, i);
                if (i != 1) {
                    int i5 = (int) (-hi8.d0(hi8Var).getTranslationY());
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight();
                    if (i5 != 0 && i5 != currentActionBarHeight2) {
                        int i6 = currentActionBarHeight2 / 2;
                        gi8[] gi8VarArr = hi8Var.n;
                        if (i5 < i6) {
                            gi8VarArr[0].d.B0(0, -i5, null);
                            return;
                        } else {
                            gi8VarArr[0].d.B0(0, currentActionBarHeight2 - i5, null);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 11:
                if (i == 0) {
                    ((jr9) obj2).w3.U();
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
                wjc wjcVar = ((pk1) obj2).a;
                if (wjcVar.canScrollVertically(1)) {
                    while (i6 < wjcVar.getChildCount()) {
                        if (!(wjcVar.getChildAt(i6) instanceof qo4)) {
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
                int M0 = ((nb6) obj).M0();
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
                            ml5 a = ml5.a(i4);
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
                ((ug9) obj).b(recyclerView, i, i2);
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
                vq6 vq6Var = (vq6) obj2;
                if (vq6Var.c0 && !vq6Var.X) {
                    if (vq6Var.Y - ((ys) obj).M0() < 10) {
                        vq6Var.j0(true);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((ug9) obj).b(recyclerView, i, i2);
                ((y67) obj2).D.b(recyclerView, i, i2);
                return;
            case 6:
                ((ug9) obj).b(recyclerView, i, i2);
                hi8 hi8Var = (hi8) obj2;
                if (recyclerView == hi8Var.n[0].d) {
                    float translationY2 = hi8.e0(hi8Var).getTranslationY();
                    float f3 = translationY2 - i2;
                    if (f3 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f3 <= 0.0f) {
                        f = f3;
                    }
                    if (f != translationY2) {
                        hi8Var.o0(f);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                e eVar = (e) obj;
                gs8 gs8Var = (gs8) obj2;
                wjc wjcVar2 = gs8Var.c;
                if (TextUtils.isEmpty(gs8Var.x)) {
                    arrayList = gs8Var.e;
                } else {
                    arrayList = gs8Var.n;
                }
                if (!arrayList.isEmpty()) {
                    if (wjcVar2.canScrollVertically(1)) {
                        for (int i9 = 0; i9 < wjcVar2.getChildCount(); i9++) {
                            if (!(wjcVar2.getChildAt(i9) instanceof qo4)) {
                            }
                        }
                    }
                    gs8Var.a(false);
                }
                if (wjcVar2.J1 && !gs8Var.R && eVar.getParentActivity() != null) {
                    bm.w1(eVar.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 8:
                f39 f39Var = (f39) obj2;
                za zaVar = f39Var.f;
                if (f39Var.isAttachedToWindow()) {
                    if (zaVar.canScrollVertically(1)) {
                        while (i6 < zaVar.getChildCount()) {
                            if (!(zaVar.getChildAt(i6) instanceof qo4)) {
                                i6++;
                            }
                        }
                    }
                    f39Var.e.a();
                }
                ((lpa) obj).s();
                return;
            case 9:
                f89 f89Var = (f89) obj;
                float translationY3 = f89Var.getTranslationY();
                float f4 = ((v89) obj2).e0;
                if (translationY3 != f4) {
                    f89Var.setTranslationY(f4);
                    f89Var.invalidate();
                    return;
                }
                return;
            case 10:
                se9 se9Var = (se9) obj2;
                re9 re9Var = (re9) obj;
                if (!re9Var.h && !re9Var.i) {
                    if ((se9Var.c.h3.E.size() - 1) - se9Var.c.g3.L0() < 5) {
                        re9Var.a();
                        return;
                    }
                    return;
                }
                return;
            default:
                jr9 jr9Var = (jr9) obj2;
                ((hr9) obj).y(i2);
                jr9Var.w3.F();
                yo9 yo9Var = jr9Var.U3;
                if (yo9Var != null && (H = jr9Var.H(yo9Var)) != null) {
                    if (H.getBottom() <= 0 || H.getTop() >= jr9Var.getHeight()) {
                        jr9Var.U3 = null;
                        yo9Var.clearFocus();
                        bm.w1(jr9Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
