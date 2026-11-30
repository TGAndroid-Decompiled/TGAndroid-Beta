package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ii3 extends kb9 {
    public boolean a;
    public final fk3 b;
    public final zj3 c;
    public final gk3 d;

    public ii3(gk3 gk3Var, fk3 fk3Var, zj3 zj3Var) {
        this.d = gk3Var;
        this.b = fk3Var;
        this.c = zj3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        gk3 gk3Var = this.d;
        if (i == 1) {
            this.a = true;
            gk3Var.g3 = true;
            kp kpVar = gk3Var.f0[0].b;
            ValueAnimator valueAnimator = (ValueAnimator) kpVar.c;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ((ValueAnimator) kpVar.c).cancel();
                kpVar.c = null;
            }
            if (gk3Var.Y.r.getText().length() == 0 && gk3Var.Y.r.hasFocus()) {
                hl.u1(gk3Var.Y.r);
                gk3Var.Y.r.clearFocus();
            }
        } else {
            gk3Var.g3 = false;
        }
        if (i == 0) {
            this.a = false;
            gk3Var.g2 = false;
            boolean z2 = gk3Var.d1;
            fk3 fk3Var = this.b;
            if (z2) {
                gk3Var.d1 = false;
                if (gk3Var.f1) {
                    ck3 ck3Var = fk3Var.a;
                    int i2 = ck3.C3;
                    ck3Var.G1();
                    gk3Var.f1 = false;
                }
                fk3Var.d.f();
            }
            gk3Var.I2(fk3Var);
        }
        z = ((e) gk3Var).isPaused;
        if (!z) {
            gk3Var.v4();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        gr3 gr3Var;
        ck3 ck3Var;
        a aVar;
        a aVar2;
        View childAt;
        int i4;
        boolean z;
        Object[] objArr;
        this.c.V();
        fk3 fk3Var = this.b;
        ei3 ei3Var = fk3Var.y;
        int i5 = -i2;
        ArrayList arrayList = ei3Var.x;
        ArrayList arrayList2 = ei3Var.o;
        boolean z2 = false;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i6 = 0; i6 < size; i6++) {
                View view = ((ub9) arrayList2.get(i6)).a;
                view.setTranslationY(view.getTranslationY() + i5);
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            for (int i7 = 0; i7 < size2; i7++) {
                View view2 = ((ub9) arrayList.get(i7)).a;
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
        gk3 gk3Var = this.d;
        gk3Var.L2(fk3Var);
        gk3Var.R = true;
        View view3 = gk3Var.fragmentView;
        if (view3 != null) {
            view3.invalidate();
        }
        if (gk3Var.T0 != 10 && this.a && recyclerView.getChildCount() > 0 && i9 != -1) {
            ub9 L = recyclerView.L(i9);
            if (!gk3Var.x3() || (L != null && L.b() >= 0)) {
                if (L != null) {
                    i4 = L.a.getTop();
                } else {
                    i4 = 0;
                }
                int i11 = gk3Var.a2;
                if (i11 == i9) {
                    int i12 = gk3Var.b2;
                    int i13 = i12 - i4;
                    if (i4 < i12) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (Math.abs(i13) <= 1) {
                        objArr = null;
                        if (objArr != null && gk3Var.c2 && (z || gk3Var.g3)) {
                            gk3Var.A3(z);
                        }
                        gk3Var.a2 = i9;
                        gk3Var.b2 = i4;
                        gk3Var.c2 = true;
                    }
                } else if (i9 > i11) {
                    z = true;
                } else {
                    z = false;
                }
                objArr = 1;
                if (objArr != null) {
                    gk3Var.A3(z);
                }
                gk3Var.a2 = i9;
                gk3Var.b2 = i4;
                gk3Var.c2 = true;
            }
        }
        if (!gk3Var.L && recyclerView == gk3Var.f0[0].a && !gk3Var.l2) {
            aVar = ((e) gk3Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) gk3Var).actionBar;
                if (!aVar2.y() && !gk3Var.g2 && !gk3Var.H3.c()) {
                    if (i2 > 0 && gk3Var.x3() && gk3Var.f0[0].s == 0 && (childAt = recyclerView.getChildAt(0)) != null && recyclerView.U(childAt).b() == 0) {
                        int top = (childAt.getTop() - recyclerView.getPaddingTop()) + childAt.getMeasuredHeight();
                        if (top + i2 > 0) {
                            if (top < 0) {
                                i2 = -top;
                            } else {
                                return;
                            }
                        }
                    }
                    gk3Var.R = true;
                    View view4 = gk3Var.fragmentView;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                }
            }
        }
        xi3 xi3Var = gk3Var.H3;
        if (xi3Var != null && xi3Var.c() && (ck3Var = fk3Var.a) != null) {
            ck3Var.invalidate();
        }
        ui3 ui3Var = gk3Var.F0;
        if (ui3Var != null && ui3Var.getPremiumHint() != null && gk3Var.F0.getPremiumHint().W) {
            gk3Var.F0.getPremiumHint().f(true);
        }
        ?? x3 = gk3Var.x3();
        View childAt2 = fk3Var.a.getChildAt(x3 == true ? 1 : 0);
        if (childAt2 != null) {
            i3 = childAt2.getTop();
        } else {
            i3 = 0;
        }
        gk3Var.e.a((i9 > x3 || (i3 - gk3Var.O) + hl.M(5.0f) < fk3Var.a.getPaddingTop()) ? true : true, true);
        if (i2 != 0 && (gr3Var = gk3Var.q4) != null && Build.VERSION.SDK_INT >= 31) {
            gr3Var.f(i, i2);
        }
    }
}
