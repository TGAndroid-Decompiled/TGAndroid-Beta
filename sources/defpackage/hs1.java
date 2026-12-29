package defpackage;

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class hs1 extends qd5 {
    public boolean S;
    public final yv1 T;

    public hs1(yv1 yv1Var, boolean z) {
        super(z);
        this.T = yv1Var;
    }

    @Override
    public final boolean A1(View view) {
        if (view instanceof pd2) {
            return !((pd2) view).getMessageObject().c4();
        }
        return false;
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
    public final void a0(jj2 jj2Var, zh9 zh9Var) {
        es1 es1Var;
        lu1 lu1Var;
        int i;
        yv1 yv1Var = this.T;
        int i2 = yv1Var.Nb;
        if (i2 != 0 && yv1Var.Ob != Integer.MIN_VALUE && (es1Var = yv1Var.E0) != null && (lu1Var = yv1Var.H0) != null && !lu1Var.R && !es1Var.Z1) {
            dc7 dc7Var = (dc7) yv1Var.L6[0].get(i2);
            if (dc7Var != null) {
                i = yv1Var.R6.indexOf(dc7Var);
            } else {
                i = -1;
            }
            if (i >= 0) {
                int i3 = yv1Var.H0.N + i;
                int paddingTop = yv1Var.Ob - yv1Var.E0.getPaddingTop();
                pd2 V6 = yv1Var.V6();
                if (V6 != null && apa.B0) {
                    yv1Var.kd(V6, i);
                    paddingTop -= V6.getCompactMessageSpacing();
                }
                this.y = i3;
                this.A = paddingTop;
                this.z = false;
                wb6 wb6Var = this.B;
                if (wb6Var != null) {
                    wb6Var.a = -1;
                }
            }
        }
        boolean z = z21.a;
        try {
            super.a0(jj2Var, zh9Var);
        } catch (Exception e) {
            ug4.g(e, true);
            nm.h3(new jp1(this, (byte) 8));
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
    public final int j(zh9 zh9Var) {
        this.S = true;
        int A0 = A0(zh9Var);
        this.S = false;
        return A0;
    }

    @Override
    public final int k(zh9 zh9Var) {
        this.S = true;
        int B0 = B0(zh9Var);
        this.S = false;
        return B0;
    }

    @Override
    public final int l(zh9 zh9Var) {
        this.S = true;
        int C0 = C0(zh9Var);
        this.S = false;
        return C0;
    }

    @Override
    public final int n0(int i, jj2 jj2Var, zh9 zh9Var) {
        int i2;
        boolean z;
        int i3;
        float f;
        int b;
        int i4;
        boolean z2 = false;
        yv1 yv1Var = this.T;
        if (i < 0) {
            float f2 = yv1Var.wa;
            if (f2 != 0.0f) {
                float f3 = f2 + i;
                yv1Var.wa = f3;
                if (f3 < 0.0f) {
                    i = (int) f3;
                    yv1Var.wa = 0.0f;
                    yv1Var.E0.invalidate();
                } else {
                    i = 0;
                }
            }
        }
        int childCount = yv1Var.E0.getChildCount();
        int i5 = 0;
        while (true) {
            if (i5 < childCount) {
                View childAt = yv1Var.E0.getChildAt(i5);
                float f4 = yv1Var.Y9;
                yv1Var.E0.getClass();
                int U = RecyclerView.U(childAt);
                if (yv1Var.zb) {
                    b = 0;
                } else {
                    b = yv1Var.H0.b() - 1;
                }
                if (U == b) {
                    if (childAt.getTop() - i > f4) {
                        i4 = (int) (childAt.getTop() - f4);
                    } else {
                        i4 = i;
                    }
                    i2 = super.n0(i4, jj2Var, zh9Var);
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
            i2 = super.n0(i, jj2Var, zh9Var);
        }
        if (!yv1Var.Nd.f) {
            SparseArray[] sparseArrayArr = yv1Var.t6;
            if (sparseArrayArr[0].size() <= 0 && sparseArrayArr[1].size() <= 0 && i > 0 && i2 == 0 && (((qe2.T(yv1Var.e) && !yv1Var.e.megagroup) || (yv1Var.B4 && !faf.w(yv1Var.f))) && (i3 = yv1Var.k4) != 3 && i3 != 9 && i3 != 1 && yv1Var.E0.getScrollState() == 1)) {
                es1 es1Var = yv1Var.E0;
                if (!es1Var.Z1 && !es1Var.f2 && !yv1Var.m8()) {
                    if (yv1Var.wa == 0.0f && yv1Var.ya != null) {
                        ArrayList arrayList = yv1Var.jc;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            yv1Var.ya.f((bxb) yv1Var.jc.get(0));
                        } else {
                            boolean z3 = yv1Var.B4;
                            we2 we2Var = yv1Var.ya;
                            if (z3) {
                                we2Var.g();
                            } else {
                                we2Var.e();
                            }
                        }
                    }
                    Animator animator = yv1Var.za;
                    if (animator != null) {
                        animator.removeAllListeners();
                        yv1Var.za.cancel();
                    }
                    int i6 = (yv1Var.wa > nm.M(110.0f) ? 1 : (yv1Var.wa == nm.M(110.0f) ? 0 : -1));
                    float f5 = yv1Var.wa;
                    if (i6 < 0) {
                        float M = f5 / nm.M(110.0f);
                        f = (M * 0.45f) + ((1.0f - M) * 0.65f);
                    } else {
                        int i7 = (f5 > nm.M(160.0f) ? 1 : (f5 == nm.M(160.0f) ? 0 : -1));
                        f = 0.05f;
                        if (i7 < 0) {
                            float M2 = (yv1Var.wa - nm.M(110.0f)) / nm.M(50.0f);
                            f = (M2 * 0.05f) + ((1.0f - M2) * 0.45f);
                        }
                    }
                    float f6 = i * f;
                    yv1Var.wa += f6;
                    int i8 = (int) f6;
                    we9 we9Var = we9.B;
                    if (we9Var != null) {
                        we9Var.r -= i8;
                        if (i8 != 0) {
                            we9Var.u = true;
                        }
                    }
                    yv1Var.E0.invalidate();
                }
            }
        }
        int i9 = (yv1Var.wa > 0.0f ? 1 : (yv1Var.wa == 0.0f ? 0 : -1));
        es1 es1Var2 = yv1Var.E0;
        if (i9 == 0) {
            es1Var2.setOverScrollMode(0);
        } else {
            es1Var2.setOverScrollMode(2);
        }
        if (yv1Var.ya != null) {
            fo0 fo0Var = yv1Var.Ld;
            if (yv1Var.wa > 0.0f && yv1Var.E0.getScrollState() == 1) {
                z2 = true;
            }
            fo0Var.a(z2, true);
        }
        return i2;
    }

    @Override
    public final void u0(RecyclerView recyclerView, zh9 zh9Var, int i) {
        this.T.bb = false;
        zb6 zb6Var = new zb6(recyclerView.getContext(), 0);
        zb6Var.a = i;
        v0(zb6Var);
    }

    @Override
    public final boolean x0() {
        return true;
    }

    @Override
    public final boolean z1(int i) {
        int i2;
        dc7 dc7Var;
        xb7 D7;
        byte b;
        yv1 yv1Var = this.T;
        lu1 lu1Var = yv1Var.H0;
        int i3 = lu1Var.N;
        if (i >= i3 && i < lu1Var.O && (i2 = i - i3) >= 0 && i2 < lu1Var.G().size() && (D7 = yv1Var.D7((dc7Var = (dc7) yv1Var.H0.G().get(i2)))) != null) {
            ArrayList arrayList = D7.e;
            ub7 e = D7.e(dc7Var);
            if (e.a != e.b && (b = e.c) == e.d && b != 0) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    ub7 ub7Var = (ub7) arrayList.get(i4);
                    if (ub7Var != e) {
                        byte b2 = ub7Var.c;
                        byte b3 = e.c;
                        if (b2 <= b3 && ub7Var.d >= b3) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
