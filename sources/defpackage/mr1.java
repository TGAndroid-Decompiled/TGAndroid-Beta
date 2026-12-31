package defpackage;

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class mr1 extends wa5 {
    public boolean S;
    public final wu1 T;

    public mr1(wu1 wu1Var, boolean z) {
        super(z);
        this.T = wu1Var;
    }

    @Override
    public final int F() {
        if (this.S) {
            return (int) this.T.Y9;
        }
        return 0;
    }

    @Override
    public final int I() {
        if (this.S) {
            return (int) this.T.Y9;
        }
        return E();
    }

    @Override
    public final int J() {
        if (this.S) {
            return (int) ((this.n - this.T.Y9) - B());
        }
        return super.J();
    }

    @Override
    public final int W0() {
        return (int) this.T.Y9;
    }

    @Override
    public final void a0(xh2 xh2Var, oc9 oc9Var) {
        jr1 jr1Var;
        nt1 nt1Var;
        int i;
        wu1 wu1Var = this.T;
        int i2 = wu1Var.Nb;
        if (i2 != 0 && wu1Var.Ob != Integer.MIN_VALUE && (jr1Var = wu1Var.E0) != null && (nt1Var = wu1Var.H0) != null && !nt1Var.R && !jr1Var.Z1) {
            z77 z77Var = (z77) wu1Var.L6[0].get(i2);
            if (z77Var != null) {
                i = wu1Var.R6.indexOf(z77Var);
            } else {
                i = -1;
            }
            if (i >= 0) {
                int i3 = wu1Var.H0.N + i;
                int paddingTop = wu1Var.Ob - wu1Var.E0.getPaddingTop();
                hc2 V6 = wu1Var.V6();
                if (V6 != null && oia.B0) {
                    wu1Var.kd(V6, i);
                    paddingTop -= V6.getCompactMessageSpacing();
                }
                this.y = i3;
                this.A = paddingTop;
                this.z = false;
                k86 k86Var = this.B;
                if (k86Var != null) {
                    k86Var.a = -1;
                }
            }
        }
        boolean z = n21.a;
        try {
            super.a0(xh2Var, oc9Var);
        } catch (Exception e) {
            qe4.g(e, true);
            pm.h3(new ro1(this, (byte) 8));
        }
    }

    @Override
    public final void h1(int i, int i2, boolean z) {
        if (!z) {
            i2 = (int) ((i2 - E()) + this.T.Y9);
        }
        super.h1(i, i2, z);
    }

    @Override
    public final int j(oc9 oc9Var) {
        this.S = true;
        int A0 = A0(oc9Var);
        this.S = false;
        return A0;
    }

    @Override
    public final int k(oc9 oc9Var) {
        this.S = true;
        int B0 = B0(oc9Var);
        this.S = false;
        return B0;
    }

    @Override
    public final int l(oc9 oc9Var) {
        this.S = true;
        int C0 = C0(oc9Var);
        this.S = false;
        return C0;
    }

    @Override
    public final int n0(int i, xh2 xh2Var, oc9 oc9Var) {
        int i2;
        boolean z;
        int i3;
        float f;
        int b;
        int i4;
        boolean z2 = false;
        wu1 wu1Var = this.T;
        if (i < 0) {
            float f2 = wu1Var.wa;
            if (f2 != 0.0f) {
                float f3 = f2 + i;
                wu1Var.wa = f3;
                if (f3 < 0.0f) {
                    i = (int) f3;
                    wu1Var.wa = 0.0f;
                    wu1Var.E0.invalidate();
                } else {
                    i = 0;
                }
            }
        }
        int childCount = wu1Var.E0.getChildCount();
        int i5 = 0;
        while (true) {
            if (i5 < childCount) {
                View childAt = wu1Var.E0.getChildAt(i5);
                float f4 = wu1Var.Y9;
                wu1Var.E0.getClass();
                int U = RecyclerView.U(childAt);
                if (wu1Var.zb) {
                    b = 0;
                } else {
                    b = wu1Var.H0.b() - 1;
                }
                if (U == b) {
                    if (childAt.getTop() - i > f4) {
                        i4 = (int) (childAt.getTop() - f4);
                    } else {
                        i4 = i;
                    }
                    i2 = super.n0(i4, xh2Var, oc9Var);
                    z = true;
                } else {
                    i5++;
                }
            } else {
                i2 = 0;
                z = false;
                break;
            }
        }
        if (!z) {
            i2 = super.n0(i, xh2Var, oc9Var);
        }
        if (!wu1Var.Nd.f) {
            SparseArray[] sparseArrayArr = wu1Var.t6;
            if (sparseArrayArr[0].size() <= 0 && sparseArrayArr[1].size() <= 0 && i > 0 && i2 == 0 && (((gd2.T(wu1Var.e) && !wu1Var.e.megagroup) || (wu1Var.B4 && !iif.w(wu1Var.f))) && (i3 = wu1Var.k4) != 3 && i3 != 9 && i3 != 1 && wu1Var.E0.getScrollState() == 1)) {
                jr1 jr1Var = wu1Var.E0;
                if (!jr1Var.Z1 && !jr1Var.f2 && !wu1Var.m8()) {
                    if (wu1Var.wa == 0.0f && wu1Var.ya != null) {
                        ArrayList arrayList = wu1Var.jc;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            wu1Var.ya.f((iqb) wu1Var.jc.get(0));
                        } else {
                            boolean z3 = wu1Var.B4;
                            md2 md2Var = wu1Var.ya;
                            if (z3) {
                                md2Var.g();
                            } else {
                                md2Var.e();
                            }
                        }
                    }
                    Animator animator = wu1Var.za;
                    if (animator != null) {
                        animator.removeAllListeners();
                        wu1Var.za.cancel();
                    }
                    int i6 = (wu1Var.wa > pm.M(110.0f) ? 1 : (wu1Var.wa == pm.M(110.0f) ? 0 : -1));
                    float f5 = wu1Var.wa;
                    if (i6 < 0) {
                        float M = f5 / pm.M(110.0f);
                        f = (M * 0.45f) + ((1.0f - M) * 0.65f);
                    } else {
                        int i7 = (f5 > pm.M(160.0f) ? 1 : (f5 == pm.M(160.0f) ? 0 : -1));
                        f = 0.05f;
                        if (i7 < 0) {
                            float M2 = (wu1Var.wa - pm.M(110.0f)) / pm.M(50.0f);
                            f = (M2 * 0.05f) + ((1.0f - M2) * 0.45f);
                        }
                    }
                    float f6 = i * f;
                    wu1Var.wa += f6;
                    int i8 = (int) f6;
                    l99 l99Var = l99.B;
                    if (l99Var != null) {
                        l99Var.r -= i8;
                        if (i8 != 0) {
                            l99Var.u = true;
                        }
                    }
                    wu1Var.E0.invalidate();
                }
            }
        }
        int i9 = (wu1Var.wa > 0.0f ? 1 : (wu1Var.wa == 0.0f ? 0 : -1));
        jr1 jr1Var2 = wu1Var.E0;
        if (i9 == 0) {
            jr1Var2.setOverScrollMode(0);
        } else {
            jr1Var2.setOverScrollMode(2);
        }
        if (wu1Var.ya != null) {
            zn0 zn0Var = wu1Var.Ld;
            if (wu1Var.wa > 0.0f && wu1Var.E0.getScrollState() == 1) {
                z2 = true;
            }
            zn0Var.a(z2, true);
        }
        return i2;
    }

    @Override
    public final void u0(RecyclerView recyclerView, oc9 oc9Var, int i) {
        this.T.bb = false;
        n86 n86Var = new n86(recyclerView.getContext(), 0);
        n86Var.a = i;
        v0(n86Var);
    }

    @Override
    public final boolean x0() {
        return true;
    }

    @Override
    public final boolean z1(int i) {
        int i2;
        z77 z77Var;
        u77 D7;
        byte b;
        wu1 wu1Var = this.T;
        nt1 nt1Var = wu1Var.H0;
        int i3 = nt1Var.N;
        if (i >= i3 && i < nt1Var.O && (i2 = i - i3) >= 0 && i2 < nt1Var.G().size() && (D7 = wu1Var.D7((z77Var = (z77) wu1Var.H0.G().get(i2)))) != null) {
            ArrayList arrayList = D7.e;
            r77 e = D7.e(z77Var);
            if (e.a != e.b && (b = e.c) == e.d && b != 0) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    r77 r77Var = (r77) arrayList.get(i4);
                    if (r77Var != e) {
                        byte b2 = r77Var.c;
                        byte b3 = e.c;
                        if (b2 <= b3 && r77Var.d >= b3) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
