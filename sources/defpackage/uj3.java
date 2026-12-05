package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class uj3 extends ke9 {
    public boolean a;
    public final ql3 b;
    public final kl3 c;
    public final rl3 d;

    public uj3(rl3 rl3Var, ql3 ql3Var, kl3 kl3Var) {
        this.d = rl3Var;
        this.b = ql3Var;
        this.c = kl3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        rl3 rl3Var = this.d;
        if (i == 1) {
            this.a = true;
            rl3Var.g3 = true;
            xp xpVar = rl3Var.f0[0].b;
            ValueAnimator valueAnimator = (ValueAnimator) xpVar.c;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ((ValueAnimator) xpVar.c).cancel();
                xpVar.c = null;
            }
            if (rl3Var.Y.r.getText().length() == 0 && rl3Var.Y.r.hasFocus()) {
                pl.v1(rl3Var.Y.r);
                rl3Var.Y.r.clearFocus();
            }
        } else {
            rl3Var.g3 = false;
        }
        if (i == 0) {
            this.a = false;
            rl3Var.g2 = false;
            boolean z2 = rl3Var.d1;
            ql3 ql3Var = this.b;
            if (z2) {
                rl3Var.d1 = false;
                if (rl3Var.f1) {
                    nl3 nl3Var = ql3Var.a;
                    int i2 = nl3.C3;
                    nl3Var.J1();
                    rl3Var.f1 = false;
                }
                ql3Var.d.f();
            }
            rl3Var.J2(ql3Var);
        }
        z = ((e) rl3Var).isPaused;
        if (!z) {
            rl3Var.w4();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        ws3 ws3Var;
        nl3 nl3Var;
        a aVar;
        a aVar2;
        View childAt;
        int i4;
        boolean z;
        Object[] objArr;
        this.c.X();
        ql3 ql3Var = this.b;
        qj3 qj3Var = ql3Var.y;
        int i5 = -i2;
        ArrayList arrayList = qj3Var.x;
        ArrayList arrayList2 = qj3Var.o;
        boolean z2 = false;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i6 = 0; i6 < size; i6++) {
                View view = ((ue9) arrayList2.get(i6)).a;
                view.setTranslationY(view.getTranslationY() + i5);
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            for (int i7 = 0; i7 < size2; i7++) {
                View view2 = ((ue9) arrayList.get(i7)).a;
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
        rl3 rl3Var = this.d;
        rl3Var.M2(ql3Var);
        rl3Var.R = true;
        View view3 = rl3Var.fragmentView;
        if (view3 != null) {
            view3.invalidate();
        }
        if (rl3Var.T0 != 10 && this.a && recyclerView.getChildCount() > 0 && i9 != -1) {
            ue9 L = recyclerView.L(i9);
            if (!rl3Var.y3() || (L != null && L.b() >= 0)) {
                if (L != null) {
                    i4 = L.a.getTop();
                } else {
                    i4 = 0;
                }
                int i11 = rl3Var.a2;
                if (i11 == i9) {
                    int i12 = rl3Var.b2;
                    int i13 = i12 - i4;
                    if (i4 < i12) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (Math.abs(i13) <= 1) {
                        objArr = null;
                        if (objArr != null && rl3Var.c2 && (z || rl3Var.g3)) {
                            rl3Var.B3(z);
                        }
                        rl3Var.a2 = i9;
                        rl3Var.b2 = i4;
                        rl3Var.c2 = true;
                    }
                } else if (i9 > i11) {
                    z = true;
                } else {
                    z = false;
                }
                objArr = 1;
                if (objArr != null) {
                    rl3Var.B3(z);
                }
                rl3Var.a2 = i9;
                rl3Var.b2 = i4;
                rl3Var.c2 = true;
            }
        }
        if (!rl3Var.L && recyclerView == rl3Var.f0[0].a && !rl3Var.l2) {
            aVar = ((e) rl3Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) rl3Var).actionBar;
                if (!aVar2.C() && !rl3Var.g2 && !rl3Var.H3.c()) {
                    if (i2 > 0 && rl3Var.y3() && rl3Var.f0[0].s == 0 && (childAt = recyclerView.getChildAt(0)) != null && recyclerView.U(childAt).b() == 0) {
                        int top = (childAt.getTop() - recyclerView.getPaddingTop()) + childAt.getMeasuredHeight();
                        if (top + i2 > 0) {
                            if (top < 0) {
                                i2 = -top;
                            } else {
                                return;
                            }
                        }
                    }
                    rl3Var.R = true;
                    View view4 = rl3Var.fragmentView;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                }
            }
        }
        jk3 jk3Var = rl3Var.H3;
        if (jk3Var != null && jk3Var.c() && (nl3Var = ql3Var.a) != null) {
            nl3Var.invalidate();
        }
        gk3 gk3Var = rl3Var.F0;
        if (gk3Var != null && gk3Var.getPremiumHint() != null && rl3Var.F0.getPremiumHint().W) {
            rl3Var.F0.getPremiumHint().f(true);
        }
        ?? y3 = rl3Var.y3();
        View childAt2 = ql3Var.a.getChildAt(y3 == true ? 1 : 0);
        if (childAt2 != null) {
            i3 = childAt2.getTop();
        } else {
            i3 = 0;
        }
        rl3Var.e.a((i9 > y3 || (i3 - rl3Var.O) + pl.M(5.0f) < ql3Var.a.getPaddingTop()) ? true : true, true);
        if (i2 != 0 && (ws3Var = rl3Var.r4) != null && Build.VERSION.SDK_INT >= 31) {
            ws3Var.f(i, i2);
        }
    }
}
