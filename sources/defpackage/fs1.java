package defpackage;

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class fs1 extends od5 {
    public boolean S;
    public final yv1 T;

    public fs1(yv1 yv1Var, boolean z) {
        super(z);
        this.T = yv1Var;
    }

    @Override
    public final boolean A1(View view) {
        if (view instanceof od2) {
            return !((od2) view).getMessageObject().b4();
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
    public final void a0(ij2 ij2Var, hg9 hg9Var) {
        cs1 cs1Var;
        ku1 ku1Var;
        int i;
        yv1 yv1Var = this.T;
        int i2 = yv1Var.Nb;
        if (i2 != 0 && yv1Var.Ob != Integer.MIN_VALUE && (cs1Var = yv1Var.E0) != null && (ku1Var = yv1Var.H0) != null && !ku1Var.R && !cs1Var.Z1) {
            xa7 xa7Var = (xa7) yv1Var.L6[0].get(i2);
            if (xa7Var != null) {
                i = yv1Var.R6.indexOf(xa7Var);
            } else {
                i = -1;
            }
            if (i >= 0) {
                int i3 = yv1Var.H0.N + i;
                int paddingTop = yv1Var.Ob - yv1Var.E0.getPaddingTop();
                od2 V6 = yv1Var.V6();
                if (V6 != null && fna.B0) {
                    yv1Var.id(V6, i);
                    paddingTop -= V6.getCompactMessageSpacing();
                }
                this.y = i3;
                this.A = paddingTop;
                this.z = false;
                sb6 sb6Var = this.B;
                if (sb6Var != null) {
                    sb6Var.a = -1;
                }
            }
        }
        boolean z = y21.a;
        try {
            super.a0(ij2Var, hg9Var);
        } catch (Exception e) {
            tg4.g(e, true);
            nm.h3(new ep1(this, (byte) 8));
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
    public final int j(hg9 hg9Var) {
        this.S = true;
        int A0 = A0(hg9Var);
        this.S = false;
        return A0;
    }

    @Override
    public final int k(hg9 hg9Var) {
        this.S = true;
        int B0 = B0(hg9Var);
        this.S = false;
        return B0;
    }

    @Override
    public final int l(hg9 hg9Var) {
        this.S = true;
        int C0 = C0(hg9Var);
        this.S = false;
        return C0;
    }

    @Override
    public final int n0(int i, ij2 ij2Var, hg9 hg9Var) {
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
                    i2 = super.n0(i4, ij2Var, hg9Var);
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
            i2 = super.n0(i, ij2Var, hg9Var);
        }
        if (!yv1Var.Nd.f) {
            SparseArray[] sparseArrayArr = yv1Var.t6;
            if (sparseArrayArr[0].size() <= 0 && sparseArrayArr[1].size() <= 0 && i > 0 && i2 == 0 && (((pe2.T(yv1Var.e) && !yv1Var.e.megagroup) || (yv1Var.B4 && !n6f.w(yv1Var.f))) && (i3 = yv1Var.k4) != 3 && i3 != 9 && i3 != 1 && yv1Var.E0.getScrollState() == 1)) {
                cs1 cs1Var = yv1Var.E0;
                if (!cs1Var.Z1 && !cs1Var.f2 && !yv1Var.m8()) {
                    if (yv1Var.wa == 0.0f && yv1Var.ya != null) {
                        ArrayList arrayList = yv1Var.jc;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            yv1Var.ya.f((tub) yv1Var.jc.get(0));
                        } else {
                            boolean z3 = yv1Var.B4;
                            ve2 ve2Var = yv1Var.ya;
                            if (z3) {
                                ve2Var.g();
                            } else {
                                ve2Var.e();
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
                    ed9 ed9Var = ed9.B;
                    if (ed9Var != null) {
                        ed9Var.r -= i8;
                        if (i8 != 0) {
                            ed9Var.u = true;
                        }
                    }
                    yv1Var.E0.invalidate();
                }
            }
        }
        int i9 = (yv1Var.wa > 0.0f ? 1 : (yv1Var.wa == 0.0f ? 0 : -1));
        cs1 cs1Var2 = yv1Var.E0;
        if (i9 == 0) {
            cs1Var2.setOverScrollMode(0);
        } else {
            cs1Var2.setOverScrollMode(2);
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
    public final void u0(RecyclerView recyclerView, hg9 hg9Var, int i) {
        this.T.bb = false;
        vb6 vb6Var = new vb6(recyclerView.getContext(), 0);
        vb6Var.a = i;
        v0(vb6Var);
    }

    @Override
    public final boolean x0() {
        return true;
    }

    @Override
    public final boolean z1(int i) {
        int i2;
        xa7 xa7Var;
        ra7 D7;
        byte b;
        yv1 yv1Var = this.T;
        ku1 ku1Var = yv1Var.H0;
        int i3 = ku1Var.N;
        if (i >= i3 && i < ku1Var.O && (i2 = i - i3) >= 0 && i2 < ku1Var.G().size() && (D7 = yv1Var.D7((xa7Var = (xa7) yv1Var.H0.G().get(i2)))) != null) {
            ArrayList arrayList = D7.e;
            oa7 e = D7.e(xa7Var);
            if (e.a != e.b && (b = e.c) == e.d && b != 0) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    oa7 oa7Var = (oa7) arrayList.get(i4);
                    if (oa7Var != e) {
                        byte b2 = oa7Var.c;
                        byte b3 = e.c;
                        if (b2 <= b3 && oa7Var.d >= b3) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
