package defpackage;

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class at1 extends ug5 {
    public boolean S;
    public final zw1 T;

    public at1(zw1 zw1Var, boolean z) {
        super(z);
        this.T = zw1Var;
    }

    @Override
    public final boolean A1(View view) {
        if (view instanceof bf2) {
            return !((bf2) view).getMessageObject().T3();
        }
        return false;
    }

    @Override
    public final int F() {
        if (this.S) {
            return (int) this.T.V9;
        }
        return 0;
    }

    @Override
    public final int I() {
        if (this.S) {
            return (int) this.T.V9;
        }
        return E();
    }

    @Override
    public final int J() {
        if (this.S) {
            return (int) ((this.n - this.T.V9) - B());
        }
        return super.J();
    }

    @Override
    public final int W0() {
        return (int) this.T.V9;
    }

    @Override
    public final void a0(bl2 bl2Var, zn9 zn9Var) {
        xs1 xs1Var;
        iv1 iv1Var;
        int i;
        zw1 zw1Var = this.T;
        int i2 = zw1Var.Kb;
        if (i2 != 0 && zw1Var.Lb != Integer.MIN_VALUE && (xs1Var = zw1Var.D0) != null && (iv1Var = zw1Var.G0) != null && !iv1Var.R && !xs1Var.Z1) {
            ug7 ug7Var = (ug7) zw1Var.J6[0].get(i2);
            if (ug7Var != null) {
                i = zw1Var.P6.indexOf(ug7Var);
            } else {
                i = -1;
            }
            if (i >= 0) {
                this.y = zw1Var.G0.N + i;
                this.A = zw1Var.Lb - zw1Var.D0.getPaddingTop();
                this.z = false;
                tg6 tg6Var = this.B;
                if (tg6Var != null) {
                    tg6Var.a = -1;
                }
            }
        }
        boolean z = g31.a;
        try {
            super.a0(bl2Var, zn9Var);
        } catch (Exception e) {
            pj4.g(e, true);
            cm.f3(new fq1(this, (byte) 6));
        }
    }

    @Override
    public final void h1(int i, int i2, boolean z) {
        if (!z) {
            i2 = (int) ((i2 - E()) + this.T.V9);
        }
        super.h1(i, i2, z);
    }

    @Override
    public final int j(zn9 zn9Var) {
        this.S = true;
        int A0 = A0(zn9Var);
        this.S = false;
        return A0;
    }

    @Override
    public final int k(zn9 zn9Var) {
        this.S = true;
        int B0 = B0(zn9Var);
        this.S = false;
        return B0;
    }

    @Override
    public final int l(zn9 zn9Var) {
        this.S = true;
        int C0 = C0(zn9Var);
        this.S = false;
        return C0;
    }

    @Override
    public final int n0(int i, bl2 bl2Var, zn9 zn9Var) {
        int i2;
        boolean z;
        int i3;
        float f;
        int b;
        int i4;
        boolean z2 = false;
        zw1 zw1Var = this.T;
        if (i < 0) {
            float f2 = zw1Var.ta;
            if (f2 != 0.0f) {
                float f3 = f2 + i;
                zw1Var.ta = f3;
                if (f3 < 0.0f) {
                    i = (int) f3;
                    zw1Var.ta = 0.0f;
                    zw1Var.D0.invalidate();
                } else {
                    i = 0;
                }
            }
        }
        int childCount = zw1Var.D0.getChildCount();
        int i5 = 0;
        while (true) {
            if (i5 < childCount) {
                View childAt = zw1Var.D0.getChildAt(i5);
                float f4 = zw1Var.V9;
                zw1Var.D0.getClass();
                int U = RecyclerView.U(childAt);
                if (zw1Var.wb) {
                    b = 0;
                } else {
                    b = zw1Var.G0.b() - 1;
                }
                if (U == b) {
                    if (childAt.getTop() - i > f4) {
                        i4 = (int) (childAt.getTop() - f4);
                    } else {
                        i4 = i;
                    }
                    i2 = super.n0(i4, bl2Var, zn9Var);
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
            i2 = super.n0(i, bl2Var, zn9Var);
        }
        if (!zw1Var.Id.f) {
            SparseArray[] sparseArrayArr = zw1Var.r6;
            if (sparseArrayArr[0].size() <= 0 && sparseArrayArr[1].size() <= 0 && i > 0 && i2 == 0 && (((dg2.T(zw1Var.e) && !zw1Var.e.megagroup) || (zw1Var.A4 && !muc.w(zw1Var.f))) && (i3 = zw1Var.j4) != 3 && i3 != 9 && i3 != 1 && zw1Var.D0.getScrollState() == 1)) {
                xs1 xs1Var = zw1Var.D0;
                if (!xs1Var.Z1 && !xs1Var.f2 && !zw1Var.f8()) {
                    if (zw1Var.ta == 0.0f && zw1Var.va != null) {
                        ArrayList arrayList = zw1Var.gc;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            zw1Var.va.f((TLRPC.Chat) zw1Var.gc.get(0));
                        } else {
                            boolean z3 = zw1Var.A4;
                            jg2 jg2Var = zw1Var.va;
                            if (z3) {
                                jg2Var.g();
                            } else {
                                jg2Var.e();
                            }
                        }
                    }
                    Animator animator = zw1Var.wa;
                    if (animator != null) {
                        animator.removeAllListeners();
                        zw1Var.wa.cancel();
                    }
                    int i6 = (zw1Var.ta > cm.M(110.0f) ? 1 : (zw1Var.ta == cm.M(110.0f) ? 0 : -1));
                    float f5 = zw1Var.ta;
                    if (i6 < 0) {
                        float M = f5 / cm.M(110.0f);
                        f = (M * 0.45f) + ((1.0f - M) * 0.65f);
                    } else {
                        int i7 = (f5 > cm.M(160.0f) ? 1 : (f5 == cm.M(160.0f) ? 0 : -1));
                        f = 0.05f;
                        if (i7 < 0) {
                            float M2 = (zw1Var.ta - cm.M(110.0f)) / cm.M(50.0f);
                            f = (M2 * 0.05f) + ((1.0f - M2) * 0.45f);
                        }
                    }
                    float f6 = i * f;
                    zw1Var.ta += f6;
                    int i8 = (int) f6;
                    rk9 rk9Var = rk9.B;
                    if (rk9Var != null) {
                        rk9Var.r -= i8;
                        if (i8 != 0) {
                            rk9Var.u = true;
                        }
                    }
                    zw1Var.D0.invalidate();
                }
            }
        }
        int i9 = (zw1Var.ta > 0.0f ? 1 : (zw1Var.ta == 0.0f ? 0 : -1));
        xs1 xs1Var2 = zw1Var.D0;
        if (i9 == 0) {
            xs1Var2.setOverScrollMode(0);
        } else {
            xs1Var2.setOverScrollMode(2);
        }
        if (zw1Var.va != null) {
            fo0 fo0Var = zw1Var.Gd;
            if (zw1Var.ta > 0.0f && zw1Var.D0.getScrollState() == 1) {
                z2 = true;
            }
            fo0Var.a(z2, true);
        }
        return i2;
    }

    @Override
    public final void u0(RecyclerView recyclerView, zn9 zn9Var, int i) {
        this.T.Ya = false;
        wg6 wg6Var = new wg6(recyclerView.getContext(), 0);
        wg6Var.a = i;
        v0(wg6Var);
    }

    @Override
    public final boolean x0() {
        return true;
    }

    @Override
    public final boolean z1(int i) {
        int i2;
        ug7 ug7Var;
        pg7 y7;
        byte b;
        zw1 zw1Var = this.T;
        iv1 iv1Var = zw1Var.G0;
        int i3 = iv1Var.N;
        if (i >= i3 && i < iv1Var.O && (i2 = i - i3) >= 0 && i2 < iv1Var.G().size() && (y7 = zw1Var.y7((ug7Var = (ug7) zw1Var.G0.G().get(i2)))) != null) {
            ArrayList arrayList = y7.e;
            mg7 d = y7.d(ug7Var);
            if (d.a != d.b && (b = d.c) == d.d && b != 0) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    mg7 mg7Var = (mg7) arrayList.get(i4);
                    if (mg7Var != d) {
                        byte b2 = mg7Var.c;
                        byte b3 = d.c;
                        if (b2 <= b3 && mg7Var.d >= b3) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
