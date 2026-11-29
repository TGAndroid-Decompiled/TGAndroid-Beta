package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class dj3 extends na9 {
    public boolean a;
    public final al3 b;
    public final uk3 c;
    public final bl3 d;

    public dj3(bl3 bl3Var, al3 al3Var, uk3 uk3Var) {
        this.d = bl3Var;
        this.b = al3Var;
        this.c = uk3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        bl3 bl3Var = this.d;
        if (i == 1) {
            this.a = true;
            bl3Var.g3 = true;
            kq kqVar = bl3Var.f0[0].b;
            ValueAnimator valueAnimator = (ValueAnimator) kqVar.c;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ((ValueAnimator) kqVar.c).cancel();
                kqVar.c = null;
            }
            if (bl3Var.Y.r.getText().length() == 0 && bl3Var.Y.r.hasFocus()) {
                hm.t1(bl3Var.Y.r);
                bl3Var.Y.r.clearFocus();
            }
        } else {
            bl3Var.g3 = false;
        }
        if (i == 0) {
            this.a = false;
            bl3Var.g2 = false;
            boolean z2 = bl3Var.d1;
            al3 al3Var = this.b;
            if (z2) {
                bl3Var.d1 = false;
                if (bl3Var.f1) {
                    xk3 xk3Var = al3Var.a;
                    int i2 = xk3.C3;
                    xk3Var.F1();
                    bl3Var.f1 = false;
                }
                al3Var.d.f();
            }
            bl3Var.J2(al3Var);
        }
        z = ((e) bl3Var).isPaused;
        if (!z) {
            bl3Var.w4();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        as3 as3Var;
        xk3 xk3Var;
        a aVar;
        a aVar2;
        View childAt;
        int i4;
        boolean z;
        Object[] objArr;
        this.c.V();
        al3 al3Var = this.b;
        zi3 zi3Var = al3Var.y;
        int i5 = -i2;
        ArrayList arrayList = zi3Var.x;
        ArrayList arrayList2 = zi3Var.o;
        boolean z2 = false;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i6 = 0; i6 < size; i6++) {
                View view = ((xa9) arrayList2.get(i6)).a;
                view.setTranslationY(view.getTranslationY() + i5);
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            for (int i7 = 0; i7 < size2; i7++) {
                View view2 = ((xa9) arrayList.get(i7)).a;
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
        bl3 bl3Var = this.d;
        bl3Var.M2(al3Var);
        bl3Var.R = true;
        View view3 = bl3Var.fragmentView;
        if (view3 != null) {
            view3.invalidate();
        }
        if (bl3Var.T0 != 10 && this.a && recyclerView.getChildCount() > 0 && i9 != -1) {
            xa9 L = recyclerView.L(i9);
            if (!bl3Var.y3() || (L != null && L.b() >= 0)) {
                if (L != null) {
                    i4 = L.a.getTop();
                } else {
                    i4 = 0;
                }
                int i11 = bl3Var.a2;
                if (i11 == i9) {
                    int i12 = bl3Var.b2;
                    int i13 = i12 - i4;
                    if (i4 < i12) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (Math.abs(i13) <= 1) {
                        objArr = null;
                        if (objArr != null && bl3Var.c2 && (z || bl3Var.g3)) {
                            bl3Var.B3(z);
                        }
                        bl3Var.a2 = i9;
                        bl3Var.b2 = i4;
                        bl3Var.c2 = true;
                    }
                } else if (i9 > i11) {
                    z = true;
                } else {
                    z = false;
                }
                objArr = 1;
                if (objArr != null) {
                    bl3Var.B3(z);
                }
                bl3Var.a2 = i9;
                bl3Var.b2 = i4;
                bl3Var.c2 = true;
            }
        }
        if (!bl3Var.L && recyclerView == bl3Var.f0[0].a && !bl3Var.l2) {
            aVar = ((e) bl3Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) bl3Var).actionBar;
                if (!aVar2.z() && !bl3Var.g2 && !bl3Var.H3.c()) {
                    if (i2 > 0 && bl3Var.y3() && bl3Var.f0[0].s == 0 && (childAt = recyclerView.getChildAt(0)) != null && recyclerView.U(childAt).b() == 0) {
                        int top = (childAt.getTop() - recyclerView.getPaddingTop()) + childAt.getMeasuredHeight();
                        if (top + i2 > 0) {
                            if (top < 0) {
                                i2 = -top;
                            } else {
                                return;
                            }
                        }
                    }
                    bl3Var.R = true;
                    View view4 = bl3Var.fragmentView;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                }
            }
        }
        sj3 sj3Var = bl3Var.H3;
        if (sj3Var != null && sj3Var.c() && (xk3Var = al3Var.a) != null) {
            xk3Var.invalidate();
        }
        pj3 pj3Var = bl3Var.F0;
        if (pj3Var != null && pj3Var.getPremiumHint() != null && bl3Var.F0.getPremiumHint().W) {
            bl3Var.F0.getPremiumHint().f(true);
        }
        ?? y3 = bl3Var.y3();
        View childAt2 = al3Var.a.getChildAt(y3 == true ? 1 : 0);
        if (childAt2 != null) {
            i3 = childAt2.getTop();
        } else {
            i3 = 0;
        }
        bl3Var.e.a((i9 > y3 || (i3 - bl3Var.O) + hm.L(5.0f) < al3Var.a.getPaddingTop()) ? true : true, true);
        if (i2 != 0 && (as3Var = bl3Var.q4) != null && Build.VERSION.SDK_INT >= 31) {
            as3Var.f(i, i2);
        }
    }
}
