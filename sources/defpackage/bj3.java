package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class bj3 extends oc9 {
    public boolean a;
    public final xk3 b;
    public final rk3 c;
    public final yk3 d;

    public bj3(yk3 yk3Var, xk3 xk3Var, rk3 rk3Var) {
        this.d = yk3Var;
        this.b = xk3Var;
        this.c = rk3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        yk3 yk3Var = this.d;
        if (i == 1) {
            this.a = true;
            yk3Var.g3 = true;
            jp jpVar = yk3Var.f0[0].b;
            ValueAnimator valueAnimator = (ValueAnimator) jpVar.c;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ((ValueAnimator) jpVar.c).cancel();
                jpVar.c = null;
            }
            if (yk3Var.Y.r.getText().length() == 0 && yk3Var.Y.r.hasFocus()) {
                gl.u1(yk3Var.Y.r);
                yk3Var.Y.r.clearFocus();
            }
        } else {
            yk3Var.g3 = false;
        }
        if (i == 0) {
            this.a = false;
            yk3Var.g2 = false;
            boolean z2 = yk3Var.d1;
            xk3 xk3Var = this.b;
            if (z2) {
                yk3Var.d1 = false;
                if (yk3Var.f1) {
                    uk3 uk3Var = xk3Var.a;
                    int i2 = uk3.C3;
                    uk3Var.J1();
                    yk3Var.f1 = false;
                }
                xk3Var.d.f();
            }
            yk3Var.I2(xk3Var);
        }
        z = ((e) yk3Var).isPaused;
        if (!z) {
            yk3Var.v4();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        bs3 bs3Var;
        uk3 uk3Var;
        a aVar;
        a aVar2;
        View childAt;
        int i4;
        boolean z;
        Object[] objArr;
        this.c.V();
        xk3 xk3Var = this.b;
        xi3 xi3Var = xk3Var.y;
        int i5 = -i2;
        ArrayList arrayList = xi3Var.x;
        ArrayList arrayList2 = xi3Var.o;
        boolean z2 = false;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i6 = 0; i6 < size; i6++) {
                View view = ((yc9) arrayList2.get(i6)).a;
                view.setTranslationY(view.getTranslationY() + i5);
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            for (int i7 = 0; i7 < size2; i7++) {
                View view2 = ((yc9) arrayList.get(i7)).a;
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
        yk3 yk3Var = this.d;
        yk3Var.L2(xk3Var);
        yk3Var.R = true;
        View view3 = yk3Var.fragmentView;
        if (view3 != null) {
            view3.invalidate();
        }
        if (yk3Var.T0 != 10 && this.a && recyclerView.getChildCount() > 0 && i9 != -1) {
            yc9 L = recyclerView.L(i9);
            if (!yk3Var.x3() || (L != null && L.b() >= 0)) {
                if (L != null) {
                    i4 = L.a.getTop();
                } else {
                    i4 = 0;
                }
                int i11 = yk3Var.a2;
                if (i11 == i9) {
                    int i12 = yk3Var.b2;
                    int i13 = i12 - i4;
                    if (i4 < i12) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (Math.abs(i13) <= 1) {
                        objArr = null;
                        if (objArr != null && yk3Var.c2 && (z || yk3Var.g3)) {
                            yk3Var.A3(z);
                        }
                        yk3Var.a2 = i9;
                        yk3Var.b2 = i4;
                        yk3Var.c2 = true;
                    }
                } else if (i9 > i11) {
                    z = true;
                } else {
                    z = false;
                }
                objArr = 1;
                if (objArr != null) {
                    yk3Var.A3(z);
                }
                yk3Var.a2 = i9;
                yk3Var.b2 = i4;
                yk3Var.c2 = true;
            }
        }
        if (!yk3Var.L && recyclerView == yk3Var.f0[0].a && !yk3Var.l2) {
            aVar = ((e) yk3Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) yk3Var).actionBar;
                if (!aVar2.C() && !yk3Var.g2 && !yk3Var.H3.c()) {
                    if (i2 > 0 && yk3Var.x3() && yk3Var.f0[0].s == 0 && (childAt = recyclerView.getChildAt(0)) != null && recyclerView.U(childAt).b() == 0) {
                        int top = (childAt.getTop() - recyclerView.getPaddingTop()) + childAt.getMeasuredHeight();
                        if (top + i2 > 0) {
                            if (top < 0) {
                                i2 = -top;
                            } else {
                                return;
                            }
                        }
                    }
                    yk3Var.R = true;
                    View view4 = yk3Var.fragmentView;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                }
            }
        }
        qj3 qj3Var = yk3Var.H3;
        if (qj3Var != null && qj3Var.c() && (uk3Var = xk3Var.a) != null) {
            uk3Var.invalidate();
        }
        nj3 nj3Var = yk3Var.F0;
        if (nj3Var != null && nj3Var.getPremiumHint() != null && yk3Var.F0.getPremiumHint().W) {
            yk3Var.F0.getPremiumHint().f(true);
        }
        ?? x3 = yk3Var.x3();
        View childAt2 = xk3Var.a.getChildAt(x3 == true ? 1 : 0);
        if (childAt2 != null) {
            i3 = childAt2.getTop();
        } else {
            i3 = 0;
        }
        yk3Var.e.a((i9 > x3 || (i3 - yk3Var.O) + gl.M(5.0f) < xk3Var.a.getPaddingTop()) ? true : true, true);
        if (i2 != 0 && (bs3Var = yk3Var.q4) != null && Build.VERSION.SDK_INT >= 31) {
            bs3Var.f(i, i2);
        }
    }
}
