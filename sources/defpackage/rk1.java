package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class rk1 extends ag9 {
    public final byte a;
    public final Object b;
    public final Object c;

    public rk1(Object obj, Object obj2, byte b) {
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
                kj3 kj3Var = (kj3) obj2;
                jj3[] jj3VarArr = kj3Var.f;
                ((ag9) obj).a(recyclerView, i);
                if (i != 1) {
                    int i2 = (int) (-kj3.m0(kj3Var).getTranslationY());
                    int currentActionBarHeight = a.getCurrentActionBarHeight();
                    if (i2 != 0 && i2 != currentActionBarHeight) {
                        if (i2 < currentActionBarHeight / 2) {
                            int i3 = -i2;
                            jj3VarArr[0].d.C0(0, i3, null);
                            sc8 sc8Var = jj3VarArr[0].e;
                            if (sc8Var != null) {
                                sc8Var.C0(0, i3, null);
                                return;
                            }
                            return;
                        }
                        int i4 = currentActionBarHeight - i2;
                        jj3VarArr[0].d.C0(0, i4, null);
                        sc8 sc8Var2 = jj3VarArr[0].e;
                        if (sc8Var2 != null) {
                            sc8Var2.C0(0, i4, null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 6:
                ((ag9) obj).a(recyclerView, i);
                ((z67) obj2).D.getClass();
                return;
            case 7:
                ai8 ai8Var = (ai8) obj2;
                ((ag9) obj).a(recyclerView, i);
                if (i != 1) {
                    int i5 = (int) (-ai8.k0(ai8Var).getTranslationY());
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight();
                    if (i5 != 0 && i5 != currentActionBarHeight2) {
                        int i6 = currentActionBarHeight2 / 2;
                        zh8[] zh8VarArr = ai8Var.n;
                        if (i5 < i6) {
                            zh8VarArr[0].d.C0(0, -i5, null);
                            return;
                        } else {
                            zh8VarArr[0].d.C0(0, currentActionBarHeight2 - i5, null);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 12:
                if (i == 0) {
                    ((mq9) obj2).y3.U();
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
                t4f t4fVar = ((sk1) obj2).a;
                if (t4fVar.canScrollVertically(1)) {
                    while (i6 < t4fVar.getChildCount()) {
                        if (!(t4fVar.getChildAt(i6) instanceof kp4)) {
                            i6++;
                        }
                    }
                    return;
                }
                ((xe) obj).run();
                return;
            case 1:
                yv1 yv1Var = (yv1) obj2;
                if (recyclerView.getScrollState() == 1) {
                    nm.x1(yv1Var.q1);
                }
                int M0 = ((tb6) obj).M0();
                if (M0 == -1) {
                    i3 = 0;
                } else {
                    i3 = M0;
                }
                if (i3 > 0 && M0 > yv1Var.f4.h - 5) {
                    if (yv1Var.k4 == 7) {
                        if (!yv1Var.d7 && !yv1Var.Z6[0]) {
                            yv1Var.d7 = true;
                            yv1Var.E6.add(Integer.valueOf(yv1Var.s6));
                            i4 = ((e) yv1Var).currentAccount;
                            rl5 a = rl5.a(i4);
                            String str = yv1Var.N3;
                            i5 = ((e) yv1Var).classGuid;
                            int i7 = yv1Var.h4;
                            int i8 = yv1Var.s6;
                            yv1Var.s6 = i8 + 1;
                            a.e(i5, i7, i8, str);
                            return;
                        }
                        return;
                    }
                    yv1Var.getMediaDataController().S0();
                    return;
                }
                return;
            case 2:
                if (((bw2) obj2).a0.M1) {
                    nm.x1((FrameLayout) obj);
                    return;
                }
                return;
            case 3:
                ((ag9) obj).b(recyclerView, i, i2);
                kj3 kj3Var = (kj3) obj2;
                jj3 jj3Var = kj3Var.f[0];
                if (recyclerView == jj3Var.d || recyclerView == jj3Var.e) {
                    float translationY = kj3.n0(kj3Var).getTranslationY();
                    float f2 = translationY - i2;
                    if (f2 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f2 <= 0.0f) {
                        f = f2;
                    }
                    if (f != translationY) {
                        kj3Var.x0(f);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                b06 b06Var = (b06) obj2;
                b06Var.E0();
                if (b06Var.K1 && !b06Var.J1) {
                    if (b06Var.L1 - ((tb6) obj).M0() < 10) {
                        b06Var.A0();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                xq6 xq6Var = (xq6) obj2;
                if (xq6Var.f0 && !xq6Var.a0) {
                    if (xq6Var.b0 - ((lt) obj).M0() < 10) {
                        xq6Var.q0(true);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                ((ag9) obj).b(recyclerView, i, i2);
                ((z67) obj2).D.b(recyclerView, i, i2);
                return;
            case 7:
                ((ag9) obj).b(recyclerView, i, i2);
                ai8 ai8Var = (ai8) obj2;
                if (recyclerView == ai8Var.n[0].d) {
                    float translationY2 = ai8.l0(ai8Var).getTranslationY();
                    float f3 = translationY2 - i2;
                    if (f3 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f3 <= 0.0f) {
                        f = f3;
                    }
                    if (f != translationY2) {
                        ai8Var.v0(f);
                        return;
                    }
                    return;
                }
                return;
            case 8:
                e eVar = (e) obj;
                zr8 zr8Var = (zr8) obj2;
                t4f t4fVar2 = zr8Var.c;
                if (TextUtils.isEmpty(zr8Var.x)) {
                    arrayList = zr8Var.e;
                } else {
                    arrayList = zr8Var.n;
                }
                if (!arrayList.isEmpty()) {
                    if (t4fVar2.canScrollVertically(1)) {
                        for (int i9 = 0; i9 < t4fVar2.getChildCount(); i9++) {
                            if (!(t4fVar2.getChildAt(i9) instanceof kp4)) {
                            }
                        }
                    }
                    zr8Var.a(false);
                }
                if (t4fVar2.M1 && !zr8Var.U && eVar.getParentActivity() != null) {
                    nm.x1(eVar.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 9:
                q29 q29Var = (q29) obj2;
                xa xaVar = q29Var.f;
                if (q29Var.isAttachedToWindow()) {
                    if (xaVar.canScrollVertically(1)) {
                        while (i6 < xaVar.getChildCount()) {
                            if (!(xaVar.getChildAt(i6) instanceof kp4)) {
                                i6++;
                            }
                        }
                    }
                    q29Var.e.a();
                }
                ((loa) obj).s();
                return;
            case 10:
                r79 r79Var = (r79) obj;
                float translationY3 = r79Var.getTranslationY();
                float f4 = ((i89) obj2).h0;
                if (translationY3 != f4) {
                    r79Var.setTranslationY(f4);
                    r79Var.invalidate();
                    return;
                }
                return;
            case 11:
                ae9 ae9Var = (ae9) obj2;
                zd9 zd9Var = (zd9) obj;
                if (!zd9Var.h && !zd9Var.i) {
                    if ((ae9Var.c.j3.H.size() - 1) - ae9Var.c.i3.L0() < 5) {
                        zd9Var.a();
                        return;
                    }
                    return;
                }
                return;
            default:
                mq9 mq9Var = (mq9) obj2;
                ((kq9) obj).Q(i2);
                mq9Var.y3.F();
                do9 do9Var = mq9Var.W3;
                if (do9Var != null && (I = mq9Var.I(do9Var)) != null) {
                    if (I.getBottom() <= 0 || I.getTop() >= mq9Var.getHeight()) {
                        mq9Var.W3 = null;
                        do9Var.clearFocus();
                        nm.x1(mq9Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
