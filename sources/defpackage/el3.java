package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class el3 extends ag9 {
    public boolean a;
    public final ym3 b;
    public final zm3 c;

    public el3(zm3 zm3Var, ym3 ym3Var) {
        this.c = zm3Var;
        this.b = ym3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        zm3 zm3Var = this.c;
        if (i == 1) {
            this.a = true;
            zm3Var.j3 = true;
            wq wqVar = zm3Var.i0[0].b;
            ValueAnimator valueAnimator = (ValueAnimator) wqVar.c;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ((ValueAnimator) wqVar.c).cancel();
                wqVar.c = null;
            }
            if (zm3Var.b0.r.getText().length() == 0 && zm3Var.b0.r.hasFocus()) {
                nm.x1(zm3Var.b0.r);
                zm3Var.b0.r.clearFocus();
            }
        } else {
            zm3Var.j3 = false;
        }
        if (i == 0) {
            this.a = false;
            zm3Var.j2 = false;
            boolean z2 = zm3Var.g1;
            ym3 ym3Var = this.b;
            if (z2) {
                zm3Var.g1 = false;
                if (zm3Var.i1) {
                    vm3 vm3Var = ym3Var.a;
                    int i2 = vm3.F3;
                    vm3Var.M1();
                    zm3Var.i1 = false;
                }
                ym3Var.d.f();
            }
            zm3Var.Q2(ym3Var);
        }
        z = ((e) zm3Var).isPaused;
        if (!z) {
            zm3Var.E4();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        iu3 iu3Var;
        vm3 vm3Var;
        a aVar;
        a aVar2;
        View childAt;
        int i4;
        boolean z;
        Object[] objArr;
        ym3 ym3Var = this.b;
        al3 al3Var = ym3Var.y;
        int i5 = -i2;
        ArrayList arrayList = al3Var.x;
        ArrayList arrayList2 = al3Var.o;
        boolean z2 = false;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i6 = 0; i6 < size; i6++) {
                View view = ((kg9) arrayList2.get(i6)).a;
                view.setTranslationY(view.getTranslationY() + i5);
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            for (int i7 = 0; i7 < size2; i7++) {
                View view2 = ((kg9) arrayList.get(i7)).a;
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
        zm3 zm3Var = this.c;
        zm3Var.T2(ym3Var);
        zm3Var.U = true;
        View view3 = zm3Var.fragmentView;
        if (view3 != null) {
            view3.invalidate();
        }
        if (zm3Var.W0 != 10 && this.a && recyclerView.getChildCount() > 0 && i9 != -1) {
            kg9 N = recyclerView.N(i9);
            if (!zm3Var.F3() || (N != null && N.b() >= 0)) {
                if (N != null) {
                    i4 = N.a.getTop();
                } else {
                    i4 = 0;
                }
                int i11 = zm3Var.d2;
                if (i11 == i9) {
                    int i12 = zm3Var.e2;
                    int i13 = i12 - i4;
                    if (i4 < i12) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (Math.abs(i13) <= 1) {
                        objArr = null;
                        if (objArr != null && zm3Var.f2 && (z || zm3Var.j3)) {
                            zm3Var.I3(z);
                        }
                        zm3Var.d2 = i9;
                        zm3Var.e2 = i4;
                        zm3Var.f2 = true;
                    }
                } else if (i9 > i11) {
                    z = true;
                } else {
                    z = false;
                }
                objArr = 1;
                if (objArr != null) {
                    zm3Var.I3(z);
                }
                zm3Var.d2 = i9;
                zm3Var.e2 = i4;
                zm3Var.f2 = true;
            }
        }
        if (!zm3Var.O && recyclerView == zm3Var.i0[0].a && !zm3Var.o2) {
            aVar = ((e) zm3Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) zm3Var).actionBar;
                if (!aVar2.D() && !zm3Var.j2 && !zm3Var.K3.c()) {
                    if (i2 > 0 && zm3Var.F3() && zm3Var.i0[0].s == 0 && (childAt = recyclerView.getChildAt(0)) != null && recyclerView.W(childAt).b() == 0) {
                        int top = (childAt.getTop() - recyclerView.getPaddingTop()) + childAt.getMeasuredHeight();
                        if (top + i2 > 0) {
                            if (top < 0) {
                                i2 = -top;
                            } else {
                                return;
                            }
                        }
                    }
                    zm3Var.U = true;
                    View view4 = zm3Var.fragmentView;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                }
            }
        }
        tl3 tl3Var = zm3Var.K3;
        if (tl3Var != null && tl3Var.c() && (vm3Var = ym3Var.a) != null) {
            vm3Var.invalidate();
        }
        ql3 ql3Var = zm3Var.I0;
        if (ql3Var != null && ql3Var.getPremiumHint() != null && zm3Var.I0.getPremiumHint().c0) {
            zm3Var.I0.getPremiumHint().f(true);
        }
        ?? F3 = zm3Var.F3();
        View childAt2 = ym3Var.a.getChildAt(F3 == true ? 1 : 0);
        if (childAt2 != null) {
            i3 = childAt2.getTop();
        } else {
            i3 = 0;
        }
        zm3Var.e.a((i9 > F3 || (i3 - zm3Var.R) + nm.M(5.0f) < ym3Var.a.getPaddingTop()) ? true : true, true);
        if (i2 != 0 && (iu3Var = zm3Var.u4) != null && Build.VERSION.SDK_INT >= 31) {
            iu3Var.f(i, i2);
        }
    }
}
