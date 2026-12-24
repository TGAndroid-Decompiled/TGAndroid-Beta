package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class jo3 extends lp9 {
    public boolean a;
    public final fq3 b;
    public final gq3 c;

    public jo3(gq3 gq3Var, fq3 fq3Var) {
        this.c = gq3Var;
        this.b = fq3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        gq3 gq3Var = this.c;
        if (i == 1) {
            this.a = true;
            gq3Var.j3 = true;
            lr lrVar = gq3Var.i0[0].b;
            ValueAnimator valueAnimator = (ValueAnimator) lrVar.c;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ((ValueAnimator) lrVar.c).cancel();
                lrVar.c = null;
            }
            if (gq3Var.b0.r.getText().length() == 0 && gq3Var.b0.r.hasFocus()) {
                cn.x1(gq3Var.b0.r);
                gq3Var.b0.r.clearFocus();
            }
        } else {
            gq3Var.j3 = false;
        }
        if (i == 0) {
            this.a = false;
            gq3Var.j2 = false;
            boolean z2 = gq3Var.g1;
            fq3 fq3Var = this.b;
            if (z2) {
                gq3Var.g1 = false;
                if (gq3Var.i1) {
                    cq3 cq3Var = fq3Var.a;
                    int i2 = cq3.F3;
                    cq3Var.L1();
                    gq3Var.i1 = false;
                }
                fq3Var.d.f();
            }
            gq3Var.Q2(fq3Var);
        }
        z = ((e) gq3Var).isPaused;
        if (!z) {
            gq3Var.E4();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        qx3 qx3Var;
        cq3 cq3Var;
        a aVar;
        a aVar2;
        View childAt;
        int i4;
        boolean z;
        Object[] objArr;
        fq3 fq3Var = this.b;
        fo3 fo3Var = fq3Var.y;
        int i5 = -i2;
        ArrayList arrayList = fo3Var.x;
        ArrayList arrayList2 = fo3Var.o;
        boolean z2 = false;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i6 = 0; i6 < size; i6++) {
                View view = ((vp9) arrayList2.get(i6)).a;
                view.setTranslationY(view.getTranslationY() + i5);
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            for (int i7 = 0; i7 < size2; i7++) {
                View view2 = ((vp9) arrayList.get(i7)).a;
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
        gq3 gq3Var = this.c;
        gq3Var.T2(fq3Var);
        gq3Var.U = true;
        View view3 = gq3Var.fragmentView;
        if (view3 != null) {
            view3.invalidate();
        }
        if (gq3Var.W0 != 10 && this.a && recyclerView.getChildCount() > 0 && i9 != -1) {
            vp9 N = recyclerView.N(i9);
            if (!gq3Var.F3() || (N != null && N.b() >= 0)) {
                if (N != null) {
                    i4 = N.a.getTop();
                } else {
                    i4 = 0;
                }
                int i11 = gq3Var.d2;
                if (i11 == i9) {
                    int i12 = gq3Var.e2;
                    int i13 = i12 - i4;
                    if (i4 < i12) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (Math.abs(i13) <= 1) {
                        objArr = null;
                        if (objArr != null && gq3Var.f2 && (z || gq3Var.j3)) {
                            gq3Var.I3(z);
                        }
                        gq3Var.d2 = i9;
                        gq3Var.e2 = i4;
                        gq3Var.f2 = true;
                    }
                } else if (i9 > i11) {
                    z = true;
                } else {
                    z = false;
                }
                objArr = 1;
                if (objArr != null) {
                    gq3Var.I3(z);
                }
                gq3Var.d2 = i9;
                gq3Var.e2 = i4;
                gq3Var.f2 = true;
            }
        }
        if (!gq3Var.O && recyclerView == gq3Var.i0[0].a && !gq3Var.o2) {
            aVar = ((e) gq3Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) gq3Var).actionBar;
                if (!aVar2.D() && !gq3Var.j2 && !gq3Var.K3.c()) {
                    if (i2 > 0 && gq3Var.F3() && gq3Var.i0[0].s == 0 && (childAt = recyclerView.getChildAt(0)) != null && recyclerView.W(childAt).b() == 0) {
                        int top = (childAt.getTop() - recyclerView.getPaddingTop()) + childAt.getMeasuredHeight();
                        if (top + i2 > 0) {
                            if (top < 0) {
                                i2 = -top;
                            } else {
                                return;
                            }
                        }
                    }
                    gq3Var.U = true;
                    View view4 = gq3Var.fragmentView;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                }
            }
        }
        yo3 yo3Var = gq3Var.K3;
        if (yo3Var != null && yo3Var.c() && (cq3Var = fq3Var.a) != null) {
            cq3Var.invalidate();
        }
        vo3 vo3Var = gq3Var.I0;
        if (vo3Var != null && vo3Var.getPremiumHint() != null && gq3Var.I0.getPremiumHint().c0) {
            gq3Var.I0.getPremiumHint().f(true);
        }
        ?? F3 = gq3Var.F3();
        View childAt2 = fq3Var.a.getChildAt(F3 == true ? 1 : 0);
        if (childAt2 != null) {
            i3 = childAt2.getTop();
        } else {
            i3 = 0;
        }
        gq3Var.e.a((i9 > F3 || (i3 - gq3Var.R) + cn.M(5.0f) < fq3Var.a.getPaddingTop()) ? true : true, true);
        if (i2 != 0 && (qx3Var = gq3Var.u4) != null && Build.VERSION.SDK_INT >= 31) {
            qx3Var.f(i, i2);
        }
    }
}
