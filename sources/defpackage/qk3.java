package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class qk3 extends rg9 {
    public boolean a;
    public final mm3 b;
    public final nm3 c;

    public qk3(nm3 nm3Var, mm3 mm3Var) {
        this.c = nm3Var;
        this.b = mm3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        nm3 nm3Var = this.c;
        if (i == 1) {
            this.a = true;
            nm3Var.g3 = true;
            kq kqVar = nm3Var.f0[0].b;
            ValueAnimator valueAnimator = (ValueAnimator) kqVar.c;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ((ValueAnimator) kqVar.c).cancel();
                kqVar.c = null;
            }
            if (nm3Var.Y.r.getText().length() == 0 && nm3Var.Y.r.hasFocus()) {
                bm.w1(nm3Var.Y.r);
                nm3Var.Y.r.clearFocus();
            }
        } else {
            nm3Var.g3 = false;
        }
        if (i == 0) {
            this.a = false;
            nm3Var.g2 = false;
            boolean z2 = nm3Var.d1;
            mm3 mm3Var = this.b;
            if (z2) {
                nm3Var.d1 = false;
                if (nm3Var.f1) {
                    jm3 jm3Var = mm3Var.a;
                    int i2 = jm3.D3;
                    jm3Var.K1();
                    nm3Var.f1 = false;
                }
                mm3Var.d.f();
            }
            nm3Var.J2(mm3Var);
        }
        z = ((e) nm3Var).isPaused;
        if (!z) {
            nm3Var.x4();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        qt3 qt3Var;
        jm3 jm3Var;
        a aVar;
        a aVar2;
        View childAt;
        int i4;
        boolean z;
        Object[] objArr;
        mm3 mm3Var = this.b;
        mk3 mk3Var = mm3Var.y;
        int i5 = -i2;
        ArrayList arrayList = mk3Var.x;
        ArrayList arrayList2 = mk3Var.o;
        boolean z2 = false;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i6 = 0; i6 < size; i6++) {
                View view = ((bh9) arrayList2.get(i6)).a;
                view.setTranslationY(view.getTranslationY() + i5);
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            for (int i7 = 0; i7 < size2; i7++) {
                View view2 = ((bh9) arrayList.get(i7)).a;
                view2.setTranslationY(view2.getTranslationY() + i5);
            }
        }
        int i8 = -1;
        int i9 = -1;
        for (int i10 = 0; i10 < recyclerView.getChildCount(); i10++) {
            int T = RecyclerView.T(recyclerView.getChildAt(i10));
            if (T >= 0) {
                if (i8 == -1 || T > i8) {
                    i8 = T;
                }
                if (i9 == -1 || T < i9) {
                    i9 = T;
                }
            }
        }
        nm3 nm3Var = this.c;
        nm3Var.M2(mm3Var);
        nm3Var.R = true;
        View view3 = nm3Var.fragmentView;
        if (view3 != null) {
            view3.invalidate();
        }
        if (nm3Var.T0 != 10 && this.a && recyclerView.getChildCount() > 0 && i9 != -1) {
            bh9 M = recyclerView.M(i9);
            if (!nm3Var.y3() || (M != null && M.b() >= 0)) {
                if (M != null) {
                    i4 = M.a.getTop();
                } else {
                    i4 = 0;
                }
                int i11 = nm3Var.a2;
                if (i11 == i9) {
                    int i12 = nm3Var.b2;
                    int i13 = i12 - i4;
                    if (i4 < i12) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (Math.abs(i13) <= 1) {
                        objArr = null;
                        if (objArr != null && nm3Var.c2 && (z || nm3Var.g3)) {
                            nm3Var.B3(z);
                        }
                        nm3Var.a2 = i9;
                        nm3Var.b2 = i4;
                        nm3Var.c2 = true;
                    }
                } else if (i9 > i11) {
                    z = true;
                } else {
                    z = false;
                }
                objArr = 1;
                if (objArr != null) {
                    nm3Var.B3(z);
                }
                nm3Var.a2 = i9;
                nm3Var.b2 = i4;
                nm3Var.c2 = true;
            }
        }
        if (!nm3Var.L && recyclerView == nm3Var.f0[0].a && !nm3Var.l2) {
            aVar = ((e) nm3Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) nm3Var).actionBar;
                if (!aVar2.C() && !nm3Var.g2 && !nm3Var.H3.c()) {
                    if (i2 > 0 && nm3Var.y3() && nm3Var.f0[0].s == 0 && (childAt = recyclerView.getChildAt(0)) != null && recyclerView.V(childAt).b() == 0) {
                        int top = (childAt.getTop() - recyclerView.getPaddingTop()) + childAt.getMeasuredHeight();
                        if (top + i2 > 0) {
                            if (top < 0) {
                                i2 = -top;
                            } else {
                                return;
                            }
                        }
                    }
                    nm3Var.R = true;
                    View view4 = nm3Var.fragmentView;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                }
            }
        }
        fl3 fl3Var = nm3Var.H3;
        if (fl3Var != null && fl3Var.c() && (jm3Var = mm3Var.a) != null) {
            jm3Var.invalidate();
        }
        cl3 cl3Var = nm3Var.F0;
        if (cl3Var != null && cl3Var.getPremiumHint() != null && nm3Var.F0.getPremiumHint().W) {
            nm3Var.F0.getPremiumHint().f(true);
        }
        ?? y3 = nm3Var.y3();
        View childAt2 = mm3Var.a.getChildAt(y3 == true ? 1 : 0);
        if (childAt2 != null) {
            i3 = childAt2.getTop();
        } else {
            i3 = 0;
        }
        nm3Var.e.a((i9 > y3 || (i3 - nm3Var.O) + bm.M(5.0f) < mm3Var.a.getPaddingTop()) ? true : true, true);
        if (i2 != 0 && (qt3Var = nm3Var.r4) != null && Build.VERSION.SDK_INT >= 31) {
            qt3Var.f(i, i2);
        }
    }
}
