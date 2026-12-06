package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ak3 extends ue9 {
    public boolean a;
    public final wl3 b;
    public final xl3 c;

    public ak3(xl3 xl3Var, wl3 wl3Var) {
        this.c = xl3Var;
        this.b = wl3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        xl3 xl3Var = this.c;
        if (i == 1) {
            this.a = true;
            xl3Var.g3 = true;
            cq cqVar = xl3Var.f0[0].b;
            ValueAnimator valueAnimator = (ValueAnimator) cqVar.c;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ((ValueAnimator) cqVar.c).cancel();
                cqVar.c = null;
            }
            if (xl3Var.Y.r.getText().length() == 0 && xl3Var.Y.r.hasFocus()) {
                ul.v1(xl3Var.Y.r);
                xl3Var.Y.r.clearFocus();
            }
        } else {
            xl3Var.g3 = false;
        }
        if (i == 0) {
            this.a = false;
            xl3Var.g2 = false;
            boolean z2 = xl3Var.d1;
            wl3 wl3Var = this.b;
            if (z2) {
                xl3Var.d1 = false;
                if (xl3Var.f1) {
                    tl3 tl3Var = wl3Var.a;
                    int i2 = tl3.D3;
                    tl3Var.K1();
                    xl3Var.f1 = false;
                }
                wl3Var.d.f();
            }
            xl3Var.I2(wl3Var);
        }
        z = ((e) xl3Var).isPaused;
        if (!z) {
            xl3Var.w4();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        at3 at3Var;
        tl3 tl3Var;
        a aVar;
        a aVar2;
        View childAt;
        int i4;
        boolean z;
        Object[] objArr;
        wl3 wl3Var = this.b;
        wj3 wj3Var = wl3Var.y;
        int i5 = -i2;
        ArrayList arrayList = wj3Var.x;
        ArrayList arrayList2 = wj3Var.o;
        boolean z2 = false;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i6 = 0; i6 < size; i6++) {
                View view = ((ef9) arrayList2.get(i6)).a;
                view.setTranslationY(view.getTranslationY() + i5);
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            for (int i7 = 0; i7 < size2; i7++) {
                View view2 = ((ef9) arrayList.get(i7)).a;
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
        xl3 xl3Var = this.c;
        xl3Var.L2(wl3Var);
        xl3Var.R = true;
        View view3 = xl3Var.fragmentView;
        if (view3 != null) {
            view3.invalidate();
        }
        if (xl3Var.T0 != 10 && this.a && recyclerView.getChildCount() > 0 && i9 != -1) {
            ef9 L = recyclerView.L(i9);
            if (!xl3Var.x3() || (L != null && L.b() >= 0)) {
                if (L != null) {
                    i4 = L.a.getTop();
                } else {
                    i4 = 0;
                }
                int i11 = xl3Var.a2;
                if (i11 == i9) {
                    int i12 = xl3Var.b2;
                    int i13 = i12 - i4;
                    if (i4 < i12) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (Math.abs(i13) <= 1) {
                        objArr = null;
                        if (objArr != null && xl3Var.c2 && (z || xl3Var.g3)) {
                            xl3Var.A3(z);
                        }
                        xl3Var.a2 = i9;
                        xl3Var.b2 = i4;
                        xl3Var.c2 = true;
                    }
                } else if (i9 > i11) {
                    z = true;
                } else {
                    z = false;
                }
                objArr = 1;
                if (objArr != null) {
                    xl3Var.A3(z);
                }
                xl3Var.a2 = i9;
                xl3Var.b2 = i4;
                xl3Var.c2 = true;
            }
        }
        if (!xl3Var.L && recyclerView == xl3Var.f0[0].a && !xl3Var.l2) {
            aVar = ((e) xl3Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) xl3Var).actionBar;
                if (!aVar2.C() && !xl3Var.g2 && !xl3Var.H3.c()) {
                    if (i2 > 0 && xl3Var.x3() && xl3Var.f0[0].s == 0 && (childAt = recyclerView.getChildAt(0)) != null && recyclerView.U(childAt).b() == 0) {
                        int top = (childAt.getTop() - recyclerView.getPaddingTop()) + childAt.getMeasuredHeight();
                        if (top + i2 > 0) {
                            if (top < 0) {
                                i2 = -top;
                            } else {
                                return;
                            }
                        }
                    }
                    xl3Var.R = true;
                    View view4 = xl3Var.fragmentView;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                }
            }
        }
        pk3 pk3Var = xl3Var.H3;
        if (pk3Var != null && pk3Var.c() && (tl3Var = wl3Var.a) != null) {
            tl3Var.invalidate();
        }
        mk3 mk3Var = xl3Var.F0;
        if (mk3Var != null && mk3Var.getPremiumHint() != null && xl3Var.F0.getPremiumHint().W) {
            xl3Var.F0.getPremiumHint().f(true);
        }
        ?? x3 = xl3Var.x3();
        View childAt2 = wl3Var.a.getChildAt(x3 == true ? 1 : 0);
        if (childAt2 != null) {
            i3 = childAt2.getTop();
        } else {
            i3 = 0;
        }
        xl3Var.e.a((i9 > x3 || (i3 - xl3Var.O) + ul.M(5.0f) < wl3Var.a.getPaddingTop()) ? true : true, true);
        if (i2 != 0 && (at3Var = xl3Var.r4) != null && Build.VERSION.SDK_INT >= 31) {
            at3Var.f(i, i2);
        }
    }
}
