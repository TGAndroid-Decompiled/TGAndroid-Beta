package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class en3 extends sn9 {
    public boolean a;
    public final ap3 b;
    public final bp3 c;

    public en3(bp3 bp3Var, ap3 ap3Var) {
        this.c = bp3Var;
        this.b = ap3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        bp3 bp3Var = this.c;
        if (i == 1) {
            this.a = true;
            bp3Var.j3 = true;
            lq lqVar = bp3Var.i0[0].b;
            ValueAnimator valueAnimator = (ValueAnimator) lqVar.c;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ((ValueAnimator) lqVar.c).cancel();
                lqVar.c = null;
            }
            if (bp3Var.b0.r.getText().length() == 0 && bp3Var.b0.r.hasFocus()) {
                cm.w1(bp3Var.b0.r);
                bp3Var.b0.r.clearFocus();
            }
        } else {
            bp3Var.j3 = false;
        }
        if (i == 0) {
            this.a = false;
            bp3Var.j2 = false;
            boolean z2 = bp3Var.g1;
            ap3 ap3Var = this.b;
            if (z2) {
                bp3Var.g1 = false;
                if (bp3Var.i1) {
                    xo3 xo3Var = ap3Var.a;
                    int i2 = xo3.G3;
                    xo3Var.K1();
                    bp3Var.i1 = false;
                }
                ap3Var.d.f();
            }
            bp3Var.Q2(ap3Var);
        }
        z = ((e) bp3Var).isPaused;
        if (!z) {
            bp3Var.E4();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        jw3 jw3Var;
        xo3 xo3Var;
        a aVar;
        a aVar2;
        View childAt;
        int i4;
        boolean z;
        Object[] objArr;
        ap3 ap3Var = this.b;
        an3 an3Var = ap3Var.y;
        int i5 = -i2;
        ArrayList arrayList = an3Var.x;
        ArrayList arrayList2 = an3Var.o;
        boolean z2 = false;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i6 = 0; i6 < size; i6++) {
                View view = ((co9) arrayList2.get(i6)).a;
                view.setTranslationY(view.getTranslationY() + i5);
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            for (int i7 = 0; i7 < size2; i7++) {
                View view2 = ((co9) arrayList.get(i7)).a;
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
        bp3 bp3Var = this.c;
        bp3Var.T2(ap3Var);
        bp3Var.U = true;
        View view3 = bp3Var.fragmentView;
        if (view3 != null) {
            view3.invalidate();
        }
        if (bp3Var.W0 != 10 && this.a && recyclerView.getChildCount() > 0 && i9 != -1) {
            co9 N = recyclerView.N(i9);
            if (!bp3Var.F3() || (N != null && N.b() >= 0)) {
                if (N != null) {
                    i4 = N.a.getTop();
                } else {
                    i4 = 0;
                }
                int i11 = bp3Var.d2;
                if (i11 == i9) {
                    int i12 = bp3Var.e2;
                    int i13 = i12 - i4;
                    if (i4 < i12) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (Math.abs(i13) <= 1) {
                        objArr = null;
                        if (objArr != null && bp3Var.f2 && (z || bp3Var.j3)) {
                            bp3Var.I3(z);
                        }
                        bp3Var.d2 = i9;
                        bp3Var.e2 = i4;
                        bp3Var.f2 = true;
                    }
                } else if (i9 > i11) {
                    z = true;
                } else {
                    z = false;
                }
                objArr = 1;
                if (objArr != null) {
                    bp3Var.I3(z);
                }
                bp3Var.d2 = i9;
                bp3Var.e2 = i4;
                bp3Var.f2 = true;
            }
        }
        if (!bp3Var.O && recyclerView == bp3Var.i0[0].a && !bp3Var.o2) {
            aVar = ((e) bp3Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) bp3Var).actionBar;
                if (!aVar2.B() && !bp3Var.j2 && !bp3Var.K3.c()) {
                    if (i2 > 0 && bp3Var.F3() && bp3Var.i0[0].s == 0 && (childAt = recyclerView.getChildAt(0)) != null && recyclerView.W(childAt).b() == 0) {
                        int top = (childAt.getTop() - recyclerView.getPaddingTop()) + childAt.getMeasuredHeight();
                        if (top + i2 > 0) {
                            if (top < 0) {
                                i2 = -top;
                            } else {
                                return;
                            }
                        }
                    }
                    bp3Var.U = true;
                    View view4 = bp3Var.fragmentView;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                }
            }
        }
        tn3 tn3Var = bp3Var.K3;
        if (tn3Var != null && tn3Var.c() && (xo3Var = ap3Var.a) != null) {
            xo3Var.invalidate();
        }
        qn3 qn3Var = bp3Var.I0;
        if (qn3Var != null && qn3Var.getPremiumHint() != null && bp3Var.I0.getPremiumHint().c0) {
            bp3Var.I0.getPremiumHint().f(true);
        }
        ?? F3 = bp3Var.F3();
        View childAt2 = ap3Var.a.getChildAt(F3 == true ? 1 : 0);
        if (childAt2 != null) {
            i3 = childAt2.getTop();
        } else {
            i3 = 0;
        }
        bp3Var.e.a((i9 > F3 || (i3 - bp3Var.R) + cm.M(5.0f) < ap3Var.a.getPaddingTop()) ? true : true, true);
        if (i2 != 0 && (jw3Var = bp3Var.u4) != null && Build.VERSION.SDK_INT >= 31) {
            jw3Var.f(i, i2);
        }
    }
}
