package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class fi3 extends da9 {
    public boolean a;
    public final ck3 b;
    public final wj3 c;
    public final dk3 d;

    public fi3(dk3 dk3Var, ck3 ck3Var, wj3 wj3Var) {
        this.d = dk3Var;
        this.b = ck3Var;
        this.c = wj3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        dk3 dk3Var = this.d;
        if (i == 1) {
            this.a = true;
            dk3Var.g3 = true;
            kp kpVar = dk3Var.f0[0].b;
            ValueAnimator valueAnimator = (ValueAnimator) kpVar.c;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ((ValueAnimator) kpVar.c).cancel();
                kpVar.c = null;
            }
            if (dk3Var.Y.r.getText().length() == 0 && dk3Var.Y.r.hasFocus()) {
                gl.u1(dk3Var.Y.r);
                dk3Var.Y.r.clearFocus();
            }
        } else {
            dk3Var.g3 = false;
        }
        if (i == 0) {
            this.a = false;
            dk3Var.g2 = false;
            boolean z2 = dk3Var.d1;
            ck3 ck3Var = this.b;
            if (z2) {
                dk3Var.d1 = false;
                if (dk3Var.f1) {
                    zj3 zj3Var = ck3Var.a;
                    int i2 = zj3.C3;
                    zj3Var.G1();
                    dk3Var.f1 = false;
                }
                ck3Var.d.f();
            }
            dk3Var.I2(ck3Var);
        }
        z = ((e) dk3Var).isPaused;
        if (!z) {
            dk3Var.v4();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        dr3 dr3Var;
        zj3 zj3Var;
        a aVar;
        a aVar2;
        View childAt;
        int i4;
        boolean z;
        Object[] objArr;
        this.c.V();
        ck3 ck3Var = this.b;
        bi3 bi3Var = ck3Var.y;
        int i5 = -i2;
        ArrayList arrayList = bi3Var.x;
        ArrayList arrayList2 = bi3Var.o;
        boolean z2 = false;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i6 = 0; i6 < size; i6++) {
                View view = ((na9) arrayList2.get(i6)).a;
                view.setTranslationY(view.getTranslationY() + i5);
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            for (int i7 = 0; i7 < size2; i7++) {
                View view2 = ((na9) arrayList.get(i7)).a;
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
        dk3 dk3Var = this.d;
        dk3Var.L2(ck3Var);
        dk3Var.R = true;
        View view3 = dk3Var.fragmentView;
        if (view3 != null) {
            view3.invalidate();
        }
        if (dk3Var.T0 != 10 && this.a && recyclerView.getChildCount() > 0 && i9 != -1) {
            na9 L = recyclerView.L(i9);
            if (!dk3Var.x3() || (L != null && L.b() >= 0)) {
                if (L != null) {
                    i4 = L.a.getTop();
                } else {
                    i4 = 0;
                }
                int i11 = dk3Var.a2;
                if (i11 == i9) {
                    int i12 = dk3Var.b2;
                    int i13 = i12 - i4;
                    if (i4 < i12) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (Math.abs(i13) <= 1) {
                        objArr = null;
                        if (objArr != null && dk3Var.c2 && (z || dk3Var.g3)) {
                            dk3Var.A3(z);
                        }
                        dk3Var.a2 = i9;
                        dk3Var.b2 = i4;
                        dk3Var.c2 = true;
                    }
                } else if (i9 > i11) {
                    z = true;
                } else {
                    z = false;
                }
                objArr = 1;
                if (objArr != null) {
                    dk3Var.A3(z);
                }
                dk3Var.a2 = i9;
                dk3Var.b2 = i4;
                dk3Var.c2 = true;
            }
        }
        if (!dk3Var.L && recyclerView == dk3Var.f0[0].a && !dk3Var.l2) {
            aVar = ((e) dk3Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) dk3Var).actionBar;
                if (!aVar2.z() && !dk3Var.g2 && !dk3Var.H3.c()) {
                    if (i2 > 0 && dk3Var.x3() && dk3Var.f0[0].s == 0 && (childAt = recyclerView.getChildAt(0)) != null && recyclerView.U(childAt).b() == 0) {
                        int top = (childAt.getTop() - recyclerView.getPaddingTop()) + childAt.getMeasuredHeight();
                        if (top + i2 > 0) {
                            if (top < 0) {
                                i2 = -top;
                            } else {
                                return;
                            }
                        }
                    }
                    dk3Var.R = true;
                    View view4 = dk3Var.fragmentView;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                }
            }
        }
        ui3 ui3Var = dk3Var.H3;
        if (ui3Var != null && ui3Var.c() && (zj3Var = ck3Var.a) != null) {
            zj3Var.invalidate();
        }
        ri3 ri3Var = dk3Var.F0;
        if (ri3Var != null && ri3Var.getPremiumHint() != null && dk3Var.F0.getPremiumHint().W) {
            dk3Var.F0.getPremiumHint().f(true);
        }
        ?? x3 = dk3Var.x3();
        View childAt2 = ck3Var.a.getChildAt(x3 == true ? 1 : 0);
        if (childAt2 != null) {
            i3 = childAt2.getTop();
        } else {
            i3 = 0;
        }
        dk3Var.e.a((i9 > x3 || (i3 - dk3Var.O) + gl.M(5.0f) < ck3Var.a.getPaddingTop()) ? true : true, true);
        if (i2 != 0 && (dr3Var = dk3Var.q4) != null && Build.VERSION.SDK_INT >= 31) {
            dr3Var.f(i, i2);
        }
    }
}
