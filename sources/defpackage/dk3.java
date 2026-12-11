package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class dk3 extends pf9 {
    public boolean a;
    public final zl3 b;
    public final am3 c;

    public dk3(am3 am3Var, zl3 zl3Var) {
        this.c = am3Var;
        this.b = zl3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        am3 am3Var = this.c;
        if (i == 1) {
            this.a = true;
            am3Var.g3 = true;
            jq jqVar = am3Var.f0[0].b;
            ValueAnimator valueAnimator = (ValueAnimator) jqVar.c;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ((ValueAnimator) jqVar.c).cancel();
                jqVar.c = null;
            }
            if (am3Var.Y.r.getText().length() == 0 && am3Var.Y.r.hasFocus()) {
                am.w1(am3Var.Y.r);
                am3Var.Y.r.clearFocus();
            }
        } else {
            am3Var.g3 = false;
        }
        if (i == 0) {
            this.a = false;
            am3Var.g2 = false;
            boolean z2 = am3Var.d1;
            zl3 zl3Var = this.b;
            if (z2) {
                am3Var.d1 = false;
                if (am3Var.f1) {
                    wl3 wl3Var = zl3Var.a;
                    int i2 = wl3.D3;
                    wl3Var.K1();
                    am3Var.f1 = false;
                }
                zl3Var.d.f();
            }
            am3Var.J2(zl3Var);
        }
        z = ((e) am3Var).isPaused;
        if (!z) {
            am3Var.x4();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        ct3 ct3Var;
        wl3 wl3Var;
        a aVar;
        a aVar2;
        View childAt;
        int i4;
        boolean z;
        Object[] objArr;
        zl3 zl3Var = this.b;
        zj3 zj3Var = zl3Var.y;
        int i5 = -i2;
        ArrayList arrayList = zj3Var.x;
        ArrayList arrayList2 = zj3Var.o;
        boolean z2 = false;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i6 = 0; i6 < size; i6++) {
                View view = ((zf9) arrayList2.get(i6)).a;
                view.setTranslationY(view.getTranslationY() + i5);
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            for (int i7 = 0; i7 < size2; i7++) {
                View view2 = ((zf9) arrayList.get(i7)).a;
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
        am3 am3Var = this.c;
        am3Var.M2(zl3Var);
        am3Var.R = true;
        View view3 = am3Var.fragmentView;
        if (view3 != null) {
            view3.invalidate();
        }
        if (am3Var.T0 != 10 && this.a && recyclerView.getChildCount() > 0 && i9 != -1) {
            zf9 L = recyclerView.L(i9);
            if (!am3Var.y3() || (L != null && L.b() >= 0)) {
                if (L != null) {
                    i4 = L.a.getTop();
                } else {
                    i4 = 0;
                }
                int i11 = am3Var.a2;
                if (i11 == i9) {
                    int i12 = am3Var.b2;
                    int i13 = i12 - i4;
                    if (i4 < i12) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (Math.abs(i13) <= 1) {
                        objArr = null;
                        if (objArr != null && am3Var.c2 && (z || am3Var.g3)) {
                            am3Var.B3(z);
                        }
                        am3Var.a2 = i9;
                        am3Var.b2 = i4;
                        am3Var.c2 = true;
                    }
                } else if (i9 > i11) {
                    z = true;
                } else {
                    z = false;
                }
                objArr = 1;
                if (objArr != null) {
                    am3Var.B3(z);
                }
                am3Var.a2 = i9;
                am3Var.b2 = i4;
                am3Var.c2 = true;
            }
        }
        if (!am3Var.L && recyclerView == am3Var.f0[0].a && !am3Var.l2) {
            aVar = ((e) am3Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) am3Var).actionBar;
                if (!aVar2.C() && !am3Var.g2 && !am3Var.H3.c()) {
                    if (i2 > 0 && am3Var.y3() && am3Var.f0[0].s == 0 && (childAt = recyclerView.getChildAt(0)) != null && recyclerView.U(childAt).b() == 0) {
                        int top = (childAt.getTop() - recyclerView.getPaddingTop()) + childAt.getMeasuredHeight();
                        if (top + i2 > 0) {
                            if (top < 0) {
                                i2 = -top;
                            } else {
                                return;
                            }
                        }
                    }
                    am3Var.R = true;
                    View view4 = am3Var.fragmentView;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                }
            }
        }
        sk3 sk3Var = am3Var.H3;
        if (sk3Var != null && sk3Var.c() && (wl3Var = zl3Var.a) != null) {
            wl3Var.invalidate();
        }
        pk3 pk3Var = am3Var.F0;
        if (pk3Var != null && pk3Var.getPremiumHint() != null && am3Var.F0.getPremiumHint().W) {
            am3Var.F0.getPremiumHint().f(true);
        }
        ?? y3 = am3Var.y3();
        View childAt2 = zl3Var.a.getChildAt(y3 == true ? 1 : 0);
        if (childAt2 != null) {
            i3 = childAt2.getTop();
        } else {
            i3 = 0;
        }
        am3Var.e.a((i9 > y3 || (i3 - am3Var.O) + am.M(5.0f) < zl3Var.a.getPaddingTop()) ? true : true, true);
        if (i2 != 0 && (ct3Var = am3Var.r4) != null && Build.VERSION.SDK_INT >= 31) {
            ct3Var.f(i, i2);
        }
    }
}
