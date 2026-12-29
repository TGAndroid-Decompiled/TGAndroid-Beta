package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class fl3 extends sh9 {
    public boolean a;
    public final zm3 b;
    public final an3 c;

    public fl3(an3 an3Var, zm3 zm3Var) {
        this.c = an3Var;
        this.b = zm3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        an3 an3Var = this.c;
        if (i == 1) {
            this.a = true;
            an3Var.j3 = true;
            wq wqVar = an3Var.i0[0].b;
            ValueAnimator valueAnimator = (ValueAnimator) wqVar.c;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ((ValueAnimator) wqVar.c).cancel();
                wqVar.c = null;
            }
            if (an3Var.b0.r.getText().length() == 0 && an3Var.b0.r.hasFocus()) {
                nm.x1(an3Var.b0.r);
                an3Var.b0.r.clearFocus();
            }
        } else {
            an3Var.j3 = false;
        }
        if (i == 0) {
            this.a = false;
            an3Var.j2 = false;
            boolean z2 = an3Var.g1;
            zm3 zm3Var = this.b;
            if (z2) {
                an3Var.g1 = false;
                if (an3Var.i1) {
                    wm3 wm3Var = zm3Var.a;
                    int i2 = wm3.F3;
                    wm3Var.M1();
                    an3Var.i1 = false;
                }
                zm3Var.d.f();
            }
            an3Var.Q2(zm3Var);
        }
        z = ((e) an3Var).isPaused;
        if (!z) {
            an3Var.E4();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        ju3 ju3Var;
        wm3 wm3Var;
        a aVar;
        a aVar2;
        View childAt;
        int i4;
        boolean z;
        Object[] objArr;
        zm3 zm3Var = this.b;
        bl3 bl3Var = zm3Var.y;
        int i5 = -i2;
        ArrayList arrayList = bl3Var.x;
        ArrayList arrayList2 = bl3Var.o;
        boolean z2 = false;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i6 = 0; i6 < size; i6++) {
                View view = ((ci9) arrayList2.get(i6)).a;
                view.setTranslationY(view.getTranslationY() + i5);
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            for (int i7 = 0; i7 < size2; i7++) {
                View view2 = ((ci9) arrayList.get(i7)).a;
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
        an3 an3Var = this.c;
        an3Var.T2(zm3Var);
        an3Var.U = true;
        View view3 = an3Var.fragmentView;
        if (view3 != null) {
            view3.invalidate();
        }
        if (an3Var.W0 != 10 && this.a && recyclerView.getChildCount() > 0 && i9 != -1) {
            ci9 N = recyclerView.N(i9);
            if (!an3Var.F3() || (N != null && N.b() >= 0)) {
                if (N != null) {
                    i4 = N.a.getTop();
                } else {
                    i4 = 0;
                }
                int i11 = an3Var.d2;
                if (i11 == i9) {
                    int i12 = an3Var.e2;
                    int i13 = i12 - i4;
                    if (i4 < i12) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (Math.abs(i13) <= 1) {
                        objArr = null;
                        if (objArr != null && an3Var.f2 && (z || an3Var.j3)) {
                            an3Var.I3(z);
                        }
                        an3Var.d2 = i9;
                        an3Var.e2 = i4;
                        an3Var.f2 = true;
                    }
                } else if (i9 > i11) {
                    z = true;
                } else {
                    z = false;
                }
                objArr = 1;
                if (objArr != null) {
                    an3Var.I3(z);
                }
                an3Var.d2 = i9;
                an3Var.e2 = i4;
                an3Var.f2 = true;
            }
        }
        if (!an3Var.O && recyclerView == an3Var.i0[0].a && !an3Var.o2) {
            aVar = ((e) an3Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) an3Var).actionBar;
                if (!aVar2.D() && !an3Var.j2 && !an3Var.K3.c()) {
                    if (i2 > 0 && an3Var.F3() && an3Var.i0[0].s == 0 && (childAt = recyclerView.getChildAt(0)) != null && recyclerView.W(childAt).b() == 0) {
                        int top = (childAt.getTop() - recyclerView.getPaddingTop()) + childAt.getMeasuredHeight();
                        if (top + i2 > 0) {
                            if (top < 0) {
                                i2 = -top;
                            } else {
                                return;
                            }
                        }
                    }
                    an3Var.U = true;
                    View view4 = an3Var.fragmentView;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                }
            }
        }
        ul3 ul3Var = an3Var.K3;
        if (ul3Var != null && ul3Var.c() && (wm3Var = zm3Var.a) != null) {
            wm3Var.invalidate();
        }
        rl3 rl3Var = an3Var.I0;
        if (rl3Var != null && rl3Var.getPremiumHint() != null && an3Var.I0.getPremiumHint().c0) {
            an3Var.I0.getPremiumHint().f(true);
        }
        ?? F3 = an3Var.F3();
        View childAt2 = zm3Var.a.getChildAt(F3 == true ? 1 : 0);
        if (childAt2 != null) {
            i3 = childAt2.getTop();
        } else {
            i3 = 0;
        }
        an3Var.e.a((i9 > F3 || (i3 - an3Var.R) + nm.M(5.0f) < zm3Var.a.getPaddingTop()) ? true : true, true);
        if (i2 != 0 && (ju3Var = an3Var.u4) != null && Build.VERSION.SDK_INT >= 31) {
            ju3Var.f(i, i2);
        }
    }
}
