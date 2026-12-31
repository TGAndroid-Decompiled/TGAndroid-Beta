package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class pj3 extends hc9 {
    public boolean a;
    public final il3 b;
    public final jl3 c;

    public pj3(jl3 jl3Var, il3 il3Var) {
        this.c = jl3Var;
        this.b = il3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        jl3 jl3Var = this.c;
        if (i == 1) {
            this.a = true;
            jl3Var.j3 = true;
            yq yqVar = jl3Var.i0[0].b;
            ValueAnimator valueAnimator = (ValueAnimator) yqVar.c;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ((ValueAnimator) yqVar.c).cancel();
                yqVar.c = null;
            }
            if (jl3Var.b0.r.getText().length() == 0 && jl3Var.b0.r.hasFocus()) {
                pm.x1(jl3Var.b0.r);
                jl3Var.b0.r.clearFocus();
            }
        } else {
            jl3Var.j3 = false;
        }
        if (i == 0) {
            this.a = false;
            jl3Var.j2 = false;
            boolean z2 = jl3Var.g1;
            il3 il3Var = this.b;
            if (z2) {
                jl3Var.g1 = false;
                if (jl3Var.i1) {
                    fl3 fl3Var = il3Var.a;
                    int i2 = fl3.F3;
                    fl3Var.M1();
                    jl3Var.i1 = false;
                }
                il3Var.d.f();
            }
            jl3Var.Q2(il3Var);
        }
        z = ((e) jl3Var).isPaused;
        if (!z) {
            jl3Var.E4();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        ts3 ts3Var;
        fl3 fl3Var;
        a aVar;
        a aVar2;
        View childAt;
        int i4;
        boolean z;
        Object[] objArr;
        il3 il3Var = this.b;
        kj3 kj3Var = il3Var.y;
        int i5 = -i2;
        ArrayList arrayList = kj3Var.x;
        ArrayList arrayList2 = kj3Var.o;
        boolean z2 = false;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i6 = 0; i6 < size; i6++) {
                View view = ((rc9) arrayList2.get(i6)).a;
                view.setTranslationY(view.getTranslationY() + i5);
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            for (int i7 = 0; i7 < size2; i7++) {
                View view2 = ((rc9) arrayList.get(i7)).a;
                view2.setTranslationY(view2.getTranslationY() + i5);
            }
        }
        int i8 = -1;
        int i9 = -1;
        for (int i10 = 0; i10 < recyclerView.getChildCount(); i10++) {
            int U = RecyclerView.U(recyclerView.getChildAt(i10));
            if (U >= 0) {
                if (i8 == -1 || U > i8) {
                    i8 = U;
                }
                if (i9 == -1 || U < i9) {
                    i9 = U;
                }
            }
        }
        jl3 jl3Var = this.c;
        jl3Var.T2(il3Var);
        jl3Var.U = true;
        View view3 = jl3Var.fragmentView;
        if (view3 != null) {
            view3.invalidate();
        }
        if (jl3Var.W0 != 10 && this.a && recyclerView.getChildCount() > 0 && i9 != -1) {
            rc9 N = recyclerView.N(i9);
            if (!jl3Var.F3() || (N != null && N.b() >= 0)) {
                if (N != null) {
                    i4 = N.a.getTop();
                } else {
                    i4 = 0;
                }
                int i11 = jl3Var.d2;
                if (i11 == i9) {
                    int i12 = jl3Var.e2;
                    int i13 = i12 - i4;
                    if (i4 < i12) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (Math.abs(i13) <= 1) {
                        objArr = null;
                        if (objArr != null && jl3Var.f2 && (z || jl3Var.j3)) {
                            jl3Var.I3(z);
                        }
                        jl3Var.d2 = i9;
                        jl3Var.e2 = i4;
                        jl3Var.f2 = true;
                    }
                } else if (i9 > i11) {
                    z = true;
                } else {
                    z = false;
                }
                objArr = 1;
                if (objArr != null) {
                    jl3Var.I3(z);
                }
                jl3Var.d2 = i9;
                jl3Var.e2 = i4;
                jl3Var.f2 = true;
            }
        }
        if (!jl3Var.O && recyclerView == jl3Var.i0[0].a && !jl3Var.o2) {
            aVar = ((e) jl3Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) jl3Var).actionBar;
                if (!aVar2.D() && !jl3Var.j2 && !jl3Var.K3.c()) {
                    if (i2 > 0 && jl3Var.F3() && jl3Var.i0[0].s == 0 && (childAt = recyclerView.getChildAt(0)) != null && recyclerView.W(childAt).b() == 0) {
                        int top = (childAt.getTop() - recyclerView.getPaddingTop()) + childAt.getMeasuredHeight();
                        if (top + i2 > 0) {
                            if (top < 0) {
                                i2 = -top;
                            } else {
                                return;
                            }
                        }
                    }
                    jl3Var.U = true;
                    View view4 = jl3Var.fragmentView;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                }
            }
        }
        ek3 ek3Var = jl3Var.K3;
        if (ek3Var != null && ek3Var.c() && (fl3Var = il3Var.a) != null) {
            fl3Var.invalidate();
        }
        bk3 bk3Var = jl3Var.I0;
        if (bk3Var != null && bk3Var.getPremiumHint() != null && jl3Var.I0.getPremiumHint().c0) {
            jl3Var.I0.getPremiumHint().f(true);
        }
        ?? F3 = jl3Var.F3();
        View childAt2 = il3Var.a.getChildAt(F3 == true ? 1 : 0);
        if (childAt2 != null) {
            i3 = childAt2.getTop();
        } else {
            i3 = 0;
        }
        jl3Var.e.a((i9 > F3 || (i3 - jl3Var.R) + pm.M(5.0f) < il3Var.a.getPaddingTop()) ? true : true, true);
        if (i2 != 0 && (ts3Var = jl3Var.u4) != null && Build.VERSION.SDK_INT >= 31) {
            ts3Var.f(i, i2);
        }
    }
}
