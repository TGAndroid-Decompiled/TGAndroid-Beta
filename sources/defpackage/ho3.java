package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ho3 extends lo9 {
    public boolean a;
    public final dq3 b;
    public final eq3 c;

    public ho3(eq3 eq3Var, dq3 dq3Var) {
        this.c = eq3Var;
        this.b = dq3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        eq3 eq3Var = this.c;
        if (i == 1) {
            this.a = true;
            eq3Var.j3 = true;
            lr lrVar = eq3Var.i0[0].b;
            ValueAnimator valueAnimator = (ValueAnimator) lrVar.c;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ((ValueAnimator) lrVar.c).cancel();
                lrVar.c = null;
            }
            if (eq3Var.b0.r.getText().length() == 0 && eq3Var.b0.r.hasFocus()) {
                cn.x1(eq3Var.b0.r);
                eq3Var.b0.r.clearFocus();
            }
        } else {
            eq3Var.j3 = false;
        }
        if (i == 0) {
            this.a = false;
            eq3Var.j2 = false;
            boolean z2 = eq3Var.g1;
            dq3 dq3Var = this.b;
            if (z2) {
                eq3Var.g1 = false;
                if (eq3Var.i1) {
                    aq3 aq3Var = dq3Var.a;
                    int i2 = aq3.F3;
                    aq3Var.M1();
                    eq3Var.i1 = false;
                }
                dq3Var.d.f();
            }
            eq3Var.Q2(dq3Var);
        }
        z = ((e) eq3Var).isPaused;
        if (!z) {
            eq3Var.E4();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        ox3 ox3Var;
        aq3 aq3Var;
        a aVar;
        a aVar2;
        View childAt;
        int i4;
        boolean z;
        Object[] objArr;
        dq3 dq3Var = this.b;
        do3 do3Var = dq3Var.y;
        int i5 = -i2;
        ArrayList arrayList = do3Var.x;
        ArrayList arrayList2 = do3Var.o;
        boolean z2 = false;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i6 = 0; i6 < size; i6++) {
                View view = ((vo9) arrayList2.get(i6)).a;
                view.setTranslationY(view.getTranslationY() + i5);
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            for (int i7 = 0; i7 < size2; i7++) {
                View view2 = ((vo9) arrayList.get(i7)).a;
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
        eq3 eq3Var = this.c;
        eq3Var.T2(dq3Var);
        eq3Var.U = true;
        View view3 = eq3Var.fragmentView;
        if (view3 != null) {
            view3.invalidate();
        }
        if (eq3Var.W0 != 10 && this.a && recyclerView.getChildCount() > 0 && i9 != -1) {
            vo9 N = recyclerView.N(i9);
            if (!eq3Var.F3() || (N != null && N.b() >= 0)) {
                if (N != null) {
                    i4 = N.a.getTop();
                } else {
                    i4 = 0;
                }
                int i11 = eq3Var.d2;
                if (i11 == i9) {
                    int i12 = eq3Var.e2;
                    int i13 = i12 - i4;
                    if (i4 < i12) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (Math.abs(i13) <= 1) {
                        objArr = null;
                        if (objArr != null && eq3Var.f2 && (z || eq3Var.j3)) {
                            eq3Var.I3(z);
                        }
                        eq3Var.d2 = i9;
                        eq3Var.e2 = i4;
                        eq3Var.f2 = true;
                    }
                } else if (i9 > i11) {
                    z = true;
                } else {
                    z = false;
                }
                objArr = 1;
                if (objArr != null) {
                    eq3Var.I3(z);
                }
                eq3Var.d2 = i9;
                eq3Var.e2 = i4;
                eq3Var.f2 = true;
            }
        }
        if (!eq3Var.O && recyclerView == eq3Var.i0[0].a && !eq3Var.o2) {
            aVar = ((e) eq3Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) eq3Var).actionBar;
                if (!aVar2.E() && !eq3Var.j2 && !eq3Var.K3.c()) {
                    if (i2 > 0 && eq3Var.F3() && eq3Var.i0[0].s == 0 && (childAt = recyclerView.getChildAt(0)) != null && recyclerView.W(childAt).b() == 0) {
                        int top = (childAt.getTop() - recyclerView.getPaddingTop()) + childAt.getMeasuredHeight();
                        if (top + i2 > 0) {
                            if (top < 0) {
                                i2 = -top;
                            } else {
                                return;
                            }
                        }
                    }
                    eq3Var.U = true;
                    View view4 = eq3Var.fragmentView;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                }
            }
        }
        wo3 wo3Var = eq3Var.K3;
        if (wo3Var != null && wo3Var.c() && (aq3Var = dq3Var.a) != null) {
            aq3Var.invalidate();
        }
        to3 to3Var = eq3Var.I0;
        if (to3Var != null && to3Var.getPremiumHint() != null && eq3Var.I0.getPremiumHint().c0) {
            eq3Var.I0.getPremiumHint().f(true);
        }
        ?? F3 = eq3Var.F3();
        View childAt2 = dq3Var.a.getChildAt(F3 == true ? 1 : 0);
        if (childAt2 != null) {
            i3 = childAt2.getTop();
        } else {
            i3 = 0;
        }
        eq3Var.e.a((i9 > F3 || (i3 - eq3Var.R) + cn.M(5.0f) < dq3Var.a.getPaddingTop()) ? true : true, true);
        if (i2 != 0 && (ox3Var = eq3Var.u4) != null && Build.VERSION.SDK_INT >= 31) {
            ox3Var.f(i, i2);
        }
    }
}
