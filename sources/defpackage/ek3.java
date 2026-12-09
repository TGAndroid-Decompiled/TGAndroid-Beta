package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ek3 extends yf9 {
    public boolean a;
    public final am3 b;
    public final bm3 c;

    public ek3(bm3 bm3Var, am3 am3Var) {
        this.c = bm3Var;
        this.b = am3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        bm3 bm3Var = this.c;
        if (i == 1) {
            this.a = true;
            bm3Var.g3 = true;
            jq jqVar = bm3Var.f0[0].b;
            ValueAnimator valueAnimator = (ValueAnimator) jqVar.c;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ((ValueAnimator) jqVar.c).cancel();
                jqVar.c = null;
            }
            if (bm3Var.Y.r.getText().length() == 0 && bm3Var.Y.r.hasFocus()) {
                bm.w1(bm3Var.Y.r);
                bm3Var.Y.r.clearFocus();
            }
        } else {
            bm3Var.g3 = false;
        }
        if (i == 0) {
            this.a = false;
            bm3Var.g2 = false;
            boolean z2 = bm3Var.d1;
            am3 am3Var = this.b;
            if (z2) {
                bm3Var.d1 = false;
                if (bm3Var.f1) {
                    xl3 xl3Var = am3Var.a;
                    int i2 = xl3.D3;
                    xl3Var.K1();
                    bm3Var.f1 = false;
                }
                am3Var.d.f();
            }
            bm3Var.I2(am3Var);
        }
        z = ((e) bm3Var).isPaused;
        if (!z) {
            bm3Var.w4();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        et3 et3Var;
        xl3 xl3Var;
        a aVar;
        a aVar2;
        View childAt;
        int i4;
        boolean z;
        Object[] objArr;
        am3 am3Var = this.b;
        ak3 ak3Var = am3Var.y;
        int i5 = -i2;
        ArrayList arrayList = ak3Var.x;
        ArrayList arrayList2 = ak3Var.o;
        boolean z2 = false;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i6 = 0; i6 < size; i6++) {
                View view = ((ig9) arrayList2.get(i6)).a;
                view.setTranslationY(view.getTranslationY() + i5);
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            for (int i7 = 0; i7 < size2; i7++) {
                View view2 = ((ig9) arrayList.get(i7)).a;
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
        bm3 bm3Var = this.c;
        bm3Var.L2(am3Var);
        bm3Var.R = true;
        View view3 = bm3Var.fragmentView;
        if (view3 != null) {
            view3.invalidate();
        }
        if (bm3Var.T0 != 10 && this.a && recyclerView.getChildCount() > 0 && i9 != -1) {
            ig9 L = recyclerView.L(i9);
            if (!bm3Var.x3() || (L != null && L.b() >= 0)) {
                if (L != null) {
                    i4 = L.a.getTop();
                } else {
                    i4 = 0;
                }
                int i11 = bm3Var.a2;
                if (i11 == i9) {
                    int i12 = bm3Var.b2;
                    int i13 = i12 - i4;
                    if (i4 < i12) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (Math.abs(i13) <= 1) {
                        objArr = null;
                        if (objArr != null && bm3Var.c2 && (z || bm3Var.g3)) {
                            bm3Var.A3(z);
                        }
                        bm3Var.a2 = i9;
                        bm3Var.b2 = i4;
                        bm3Var.c2 = true;
                    }
                } else if (i9 > i11) {
                    z = true;
                } else {
                    z = false;
                }
                objArr = 1;
                if (objArr != null) {
                    bm3Var.A3(z);
                }
                bm3Var.a2 = i9;
                bm3Var.b2 = i4;
                bm3Var.c2 = true;
            }
        }
        if (!bm3Var.L && recyclerView == bm3Var.f0[0].a && !bm3Var.l2) {
            aVar = ((e) bm3Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) bm3Var).actionBar;
                if (!aVar2.C() && !bm3Var.g2 && !bm3Var.H3.c()) {
                    if (i2 > 0 && bm3Var.x3() && bm3Var.f0[0].s == 0 && (childAt = recyclerView.getChildAt(0)) != null && recyclerView.U(childAt).b() == 0) {
                        int top = (childAt.getTop() - recyclerView.getPaddingTop()) + childAt.getMeasuredHeight();
                        if (top + i2 > 0) {
                            if (top < 0) {
                                i2 = -top;
                            } else {
                                return;
                            }
                        }
                    }
                    bm3Var.R = true;
                    View view4 = bm3Var.fragmentView;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                }
            }
        }
        tk3 tk3Var = bm3Var.H3;
        if (tk3Var != null && tk3Var.c() && (xl3Var = am3Var.a) != null) {
            xl3Var.invalidate();
        }
        qk3 qk3Var = bm3Var.F0;
        if (qk3Var != null && qk3Var.getPremiumHint() != null && bm3Var.F0.getPremiumHint().W) {
            bm3Var.F0.getPremiumHint().f(true);
        }
        ?? x3 = bm3Var.x3();
        View childAt2 = am3Var.a.getChildAt(x3 == true ? 1 : 0);
        if (childAt2 != null) {
            i3 = childAt2.getTop();
        } else {
            i3 = 0;
        }
        bm3Var.e.a((i9 > x3 || (i3 - bm3Var.O) + bm.M(5.0f) < am3Var.a.getPaddingTop()) ? true : true, true);
        if (i2 != 0 && (et3Var = bm3Var.r4) != null && Build.VERSION.SDK_INT >= 31) {
            et3Var.f(i, i2);
        }
    }
}
