package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class qk3 extends si9 {
    public boolean a;
    public final nm3 b;
    public final om3 c;

    public qk3(om3 om3Var, nm3 nm3Var) {
        this.c = om3Var;
        this.b = nm3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        om3 om3Var = this.c;
        if (i == 1) {
            this.a = true;
            om3Var.g3 = true;
            kq kqVar = om3Var.f0[0].b;
            ValueAnimator valueAnimator = (ValueAnimator) kqVar.c;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ((ValueAnimator) kqVar.c).cancel();
                kqVar.c = null;
            }
            if (om3Var.Y.r.getText().length() == 0 && om3Var.Y.r.hasFocus()) {
                bm.x1(om3Var.Y.r);
                om3Var.Y.r.clearFocus();
            }
        } else {
            om3Var.g3 = false;
        }
        if (i == 0) {
            this.a = false;
            om3Var.g2 = false;
            boolean z2 = om3Var.d1;
            nm3 nm3Var = this.b;
            if (z2) {
                om3Var.d1 = false;
                if (om3Var.f1) {
                    km3 km3Var = nm3Var.a;
                    int i2 = km3.C3;
                    km3Var.L1();
                    om3Var.f1 = false;
                }
                nm3Var.d.f();
            }
            om3Var.J2(nm3Var);
        }
        z = ((e) om3Var).isPaused;
        if (!z) {
            om3Var.x4();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        wt3 wt3Var;
        km3 km3Var;
        a aVar;
        a aVar2;
        View childAt;
        int i4;
        boolean z;
        Object[] objArr;
        nm3 nm3Var = this.b;
        mk3 mk3Var = nm3Var.y;
        int i5 = -i2;
        ArrayList arrayList = mk3Var.x;
        ArrayList arrayList2 = mk3Var.o;
        boolean z2 = false;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i6 = 0; i6 < size; i6++) {
                View view = ((cj9) arrayList2.get(i6)).a;
                view.setTranslationY(view.getTranslationY() + i5);
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            for (int i7 = 0; i7 < size2; i7++) {
                View view2 = ((cj9) arrayList.get(i7)).a;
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
        om3 om3Var = this.c;
        om3Var.M2(nm3Var);
        om3Var.R = true;
        View view3 = om3Var.fragmentView;
        if (view3 != null) {
            view3.invalidate();
        }
        if (om3Var.T0 != 10 && this.a && recyclerView.getChildCount() > 0 && i9 != -1) {
            cj9 N = recyclerView.N(i9);
            if (!om3Var.y3() || (N != null && N.b() >= 0)) {
                if (N != null) {
                    i4 = N.a.getTop();
                } else {
                    i4 = 0;
                }
                int i11 = om3Var.a2;
                if (i11 == i9) {
                    int i12 = om3Var.b2;
                    int i13 = i12 - i4;
                    if (i4 < i12) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (Math.abs(i13) <= 1) {
                        objArr = null;
                        if (objArr != null && om3Var.c2 && (z || om3Var.g3)) {
                            om3Var.B3(z);
                        }
                        om3Var.a2 = i9;
                        om3Var.b2 = i4;
                        om3Var.c2 = true;
                    }
                } else if (i9 > i11) {
                    z = true;
                } else {
                    z = false;
                }
                objArr = 1;
                if (objArr != null) {
                    om3Var.B3(z);
                }
                om3Var.a2 = i9;
                om3Var.b2 = i4;
                om3Var.c2 = true;
            }
        }
        if (!om3Var.L && recyclerView == om3Var.f0[0].a && !om3Var.l2) {
            aVar = ((e) om3Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) om3Var).actionBar;
                if (!aVar2.C() && !om3Var.g2 && !om3Var.H3.c()) {
                    if (i2 > 0 && om3Var.y3() && om3Var.f0[0].s == 0 && (childAt = recyclerView.getChildAt(0)) != null && recyclerView.W(childAt).b() == 0) {
                        int top = (childAt.getTop() - recyclerView.getPaddingTop()) + childAt.getMeasuredHeight();
                        if (top + i2 > 0) {
                            if (top < 0) {
                                i2 = -top;
                            } else {
                                return;
                            }
                        }
                    }
                    om3Var.R = true;
                    View view4 = om3Var.fragmentView;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                }
            }
        }
        fl3 fl3Var = om3Var.H3;
        if (fl3Var != null && fl3Var.c() && (km3Var = nm3Var.a) != null) {
            km3Var.invalidate();
        }
        cl3 cl3Var = om3Var.F0;
        if (cl3Var != null && cl3Var.getPremiumHint() != null && om3Var.F0.getPremiumHint().W) {
            om3Var.F0.getPremiumHint().f(true);
        }
        ?? y3 = om3Var.y3();
        View childAt2 = nm3Var.a.getChildAt(y3 == true ? 1 : 0);
        if (childAt2 != null) {
            i3 = childAt2.getTop();
        } else {
            i3 = 0;
        }
        om3Var.e.a((i9 > y3 || (i3 - om3Var.O) + bm.M(5.0f) < nm3Var.a.getPaddingTop()) ? true : true, true);
        if (i2 != 0 && (wt3Var = om3Var.r4) != null && Build.VERSION.SDK_INT >= 31) {
            wt3Var.f(i, i2);
        }
    }
}
