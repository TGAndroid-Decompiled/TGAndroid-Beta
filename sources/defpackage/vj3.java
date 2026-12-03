package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class vj3 extends fd9 {
    public boolean a;
    public final rl3 b;
    public final ll3 c;
    public final sl3 d;

    public vj3(sl3 sl3Var, rl3 rl3Var, ll3 ll3Var) {
        this.d = sl3Var;
        this.b = rl3Var;
        this.c = ll3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        sl3 sl3Var = this.d;
        if (i == 1) {
            this.a = true;
            sl3Var.g3 = true;
            xp xpVar = sl3Var.f0[0].b;
            ValueAnimator valueAnimator = (ValueAnimator) xpVar.c;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ((ValueAnimator) xpVar.c).cancel();
                xpVar.c = null;
            }
            if (sl3Var.Y.r.getText().length() == 0 && sl3Var.Y.r.hasFocus()) {
                pl.v1(sl3Var.Y.r);
                sl3Var.Y.r.clearFocus();
            }
        } else {
            sl3Var.g3 = false;
        }
        if (i == 0) {
            this.a = false;
            sl3Var.g2 = false;
            boolean z2 = sl3Var.d1;
            rl3 rl3Var = this.b;
            if (z2) {
                sl3Var.d1 = false;
                if (sl3Var.f1) {
                    ol3 ol3Var = rl3Var.a;
                    int i2 = ol3.C3;
                    ol3Var.K1();
                    sl3Var.f1 = false;
                }
                rl3Var.d.f();
            }
            sl3Var.J2(rl3Var);
        }
        z = ((e) sl3Var).isPaused;
        if (!z) {
            sl3Var.w4();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        vs3 vs3Var;
        ol3 ol3Var;
        a aVar;
        a aVar2;
        View childAt;
        int i4;
        boolean z;
        Object[] objArr;
        this.c.X();
        rl3 rl3Var = this.b;
        rj3 rj3Var = rl3Var.y;
        int i5 = -i2;
        ArrayList arrayList = rj3Var.x;
        ArrayList arrayList2 = rj3Var.o;
        boolean z2 = false;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i6 = 0; i6 < size; i6++) {
                View view = ((pd9) arrayList2.get(i6)).a;
                view.setTranslationY(view.getTranslationY() + i5);
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            for (int i7 = 0; i7 < size2; i7++) {
                View view2 = ((pd9) arrayList.get(i7)).a;
                view2.setTranslationY(view2.getTranslationY() + i5);
            }
        }
        int i8 = -1;
        int i9 = -1;
        for (int i10 = 0; i10 < recyclerView.getChildCount(); i10++) {
            int S = RecyclerView.S(recyclerView.getChildAt(i10));
            if (S >= 0) {
                if (i8 == -1 || S > i8) {
                    i8 = S;
                }
                if (i9 == -1 || S < i9) {
                    i9 = S;
                }
            }
        }
        sl3 sl3Var = this.d;
        sl3Var.M2(rl3Var);
        sl3Var.R = true;
        View view3 = sl3Var.fragmentView;
        if (view3 != null) {
            view3.invalidate();
        }
        if (sl3Var.T0 != 10 && this.a && recyclerView.getChildCount() > 0 && i9 != -1) {
            pd9 L = recyclerView.L(i9);
            if (!sl3Var.y3() || (L != null && L.b() >= 0)) {
                if (L != null) {
                    i4 = L.a.getTop();
                } else {
                    i4 = 0;
                }
                int i11 = sl3Var.a2;
                if (i11 == i9) {
                    int i12 = sl3Var.b2;
                    int i13 = i12 - i4;
                    if (i4 < i12) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (Math.abs(i13) <= 1) {
                        objArr = null;
                        if (objArr != null && sl3Var.c2 && (z || sl3Var.g3)) {
                            sl3Var.B3(z);
                        }
                        sl3Var.a2 = i9;
                        sl3Var.b2 = i4;
                        sl3Var.c2 = true;
                    }
                } else if (i9 > i11) {
                    z = true;
                } else {
                    z = false;
                }
                objArr = 1;
                if (objArr != null) {
                    sl3Var.B3(z);
                }
                sl3Var.a2 = i9;
                sl3Var.b2 = i4;
                sl3Var.c2 = true;
            }
        }
        if (!sl3Var.L && recyclerView == sl3Var.f0[0].a && !sl3Var.l2) {
            aVar = ((e) sl3Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) sl3Var).actionBar;
                if (!aVar2.B() && !sl3Var.g2 && !sl3Var.H3.c()) {
                    if (i2 > 0 && sl3Var.y3() && sl3Var.f0[0].s == 0 && (childAt = recyclerView.getChildAt(0)) != null && recyclerView.U(childAt).b() == 0) {
                        int top = (childAt.getTop() - recyclerView.getPaddingTop()) + childAt.getMeasuredHeight();
                        if (top + i2 > 0) {
                            if (top < 0) {
                                i2 = -top;
                            } else {
                                return;
                            }
                        }
                    }
                    sl3Var.R = true;
                    View view4 = sl3Var.fragmentView;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                }
            }
        }
        kk3 kk3Var = sl3Var.H3;
        if (kk3Var != null && kk3Var.c() && (ol3Var = rl3Var.a) != null) {
            ol3Var.invalidate();
        }
        hk3 hk3Var = sl3Var.F0;
        if (hk3Var != null && hk3Var.getPremiumHint() != null && sl3Var.F0.getPremiumHint().W) {
            sl3Var.F0.getPremiumHint().f(true);
        }
        ?? y3 = sl3Var.y3();
        View childAt2 = rl3Var.a.getChildAt(y3 == true ? 1 : 0);
        if (childAt2 != null) {
            i3 = childAt2.getTop();
        } else {
            i3 = 0;
        }
        sl3Var.e.a((i9 > y3 || (i3 - sl3Var.O) + pl.M(5.0f) < rl3Var.a.getPaddingTop()) ? true : true, true);
        if (i2 != 0 && (vs3Var = sl3Var.q4) != null && Build.VERSION.SDK_INT >= 31) {
            vs3Var.f(i, i2);
        }
    }
}
