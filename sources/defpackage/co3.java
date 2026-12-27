package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class co3 extends fp9 {
    public boolean a;
    public final yp3 b;
    public final zp3 c;

    public co3(zp3 zp3Var, yp3 yp3Var) {
        this.c = zp3Var;
        this.b = yp3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        zp3 zp3Var = this.c;
        if (i == 1) {
            this.a = true;
            zp3Var.j3 = true;
            jr jrVar = zp3Var.i0[0].b;
            ValueAnimator valueAnimator = (ValueAnimator) jrVar.c;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ((ValueAnimator) jrVar.c).cancel();
                jrVar.c = null;
            }
            if (zp3Var.b0.r.getText().length() == 0 && zp3Var.b0.r.hasFocus()) {
                an.x1(zp3Var.b0.r);
                zp3Var.b0.r.clearFocus();
            }
        } else {
            zp3Var.j3 = false;
        }
        if (i == 0) {
            this.a = false;
            zp3Var.j2 = false;
            boolean z2 = zp3Var.g1;
            yp3 yp3Var = this.b;
            if (z2) {
                zp3Var.g1 = false;
                if (zp3Var.i1) {
                    vp3 vp3Var = yp3Var.a;
                    int i2 = vp3.F3;
                    vp3Var.M1();
                    zp3Var.i1 = false;
                }
                yp3Var.d.f();
            }
            zp3Var.Q2(yp3Var);
        }
        z = ((e) zp3Var).isPaused;
        if (!z) {
            zp3Var.E4();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        kx3 kx3Var;
        vp3 vp3Var;
        a aVar;
        a aVar2;
        View childAt;
        int i4;
        boolean z;
        Object[] objArr;
        yp3 yp3Var = this.b;
        yn3 yn3Var = yp3Var.y;
        int i5 = -i2;
        ArrayList arrayList = yn3Var.x;
        ArrayList arrayList2 = yn3Var.o;
        boolean z2 = false;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i6 = 0; i6 < size; i6++) {
                View view = ((pp9) arrayList2.get(i6)).a;
                view.setTranslationY(view.getTranslationY() + i5);
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            for (int i7 = 0; i7 < size2; i7++) {
                View view2 = ((pp9) arrayList.get(i7)).a;
                view2.setTranslationY(view2.getTranslationY() + i5);
            }
        }
        int i8 = -1;
        int i9 = -1;
        for (int i10 = 0; i10 < recyclerView.getChildCount(); i10++) {
            int U = RecyclerView.U(recyclerView.getChildAt(i10));
            if (U >= 0) {
                if (i8 == -1 || U > i8) {
                    i8 = U;
                }
                if (i9 == -1 || U < i9) {
                    i9 = U;
                }
            }
        }
        zp3 zp3Var = this.c;
        zp3Var.T2(yp3Var);
        zp3Var.U = true;
        View view3 = zp3Var.fragmentView;
        if (view3 != null) {
            view3.invalidate();
        }
        if (zp3Var.W0 != 10 && this.a && recyclerView.getChildCount() > 0 && i9 != -1) {
            pp9 N = recyclerView.N(i9);
            if (!zp3Var.F3() || (N != null && N.b() >= 0)) {
                if (N != null) {
                    i4 = N.a.getTop();
                } else {
                    i4 = 0;
                }
                int i11 = zp3Var.d2;
                if (i11 == i9) {
                    int i12 = zp3Var.e2;
                    int i13 = i12 - i4;
                    if (i4 < i12) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (Math.abs(i13) <= 1) {
                        objArr = null;
                        if (objArr != null && zp3Var.f2 && (z || zp3Var.j3)) {
                            zp3Var.I3(z);
                        }
                        zp3Var.d2 = i9;
                        zp3Var.e2 = i4;
                        zp3Var.f2 = true;
                    }
                } else if (i9 > i11) {
                    z = true;
                } else {
                    z = false;
                }
                objArr = 1;
                if (objArr != null) {
                    zp3Var.I3(z);
                }
                zp3Var.d2 = i9;
                zp3Var.e2 = i4;
                zp3Var.f2 = true;
            }
        }
        if (!zp3Var.O && recyclerView == zp3Var.i0[0].a && !zp3Var.o2) {
            aVar = ((e) zp3Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) zp3Var).actionBar;
                if (!aVar2.D() && !zp3Var.j2 && !zp3Var.K3.c()) {
                    if (i2 > 0 && zp3Var.F3() && zp3Var.i0[0].s == 0 && (childAt = recyclerView.getChildAt(0)) != null && recyclerView.W(childAt).b() == 0) {
                        int top = (childAt.getTop() - recyclerView.getPaddingTop()) + childAt.getMeasuredHeight();
                        if (top + i2 > 0) {
                            if (top < 0) {
                                i2 = -top;
                            } else {
                                return;
                            }
                        }
                    }
                    zp3Var.U = true;
                    View view4 = zp3Var.fragmentView;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                }
            }
        }
        ro3 ro3Var = zp3Var.K3;
        if (ro3Var != null && ro3Var.c() && (vp3Var = yp3Var.a) != null) {
            vp3Var.invalidate();
        }
        oo3 oo3Var = zp3Var.I0;
        if (oo3Var != null && oo3Var.getPremiumHint() != null && zp3Var.I0.getPremiumHint().c0) {
            zp3Var.I0.getPremiumHint().f(true);
        }
        ?? F3 = zp3Var.F3();
        View childAt2 = yp3Var.a.getChildAt(F3 == true ? 1 : 0);
        if (childAt2 != null) {
            i3 = childAt2.getTop();
        } else {
            i3 = 0;
        }
        zp3Var.e.a((i9 > F3 || (i3 - zp3Var.R) + an.M(5.0f) < yp3Var.a.getPaddingTop()) ? true : true, true);
        if (i2 != 0 && (kx3Var = zp3Var.u4) != null && Build.VERSION.SDK_INT >= 31) {
            kx3Var.f(i, i2);
        }
    }
}
