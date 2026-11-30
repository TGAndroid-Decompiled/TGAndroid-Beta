package defpackage;

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class br1 extends v75 {
    public boolean S;
    public final cv1 T;

    public br1(cv1 cv1Var, boolean z) {
        super(z);
        this.T = cv1Var;
    }

    @Override
    public final boolean A1(View view) {
        if (view instanceof fc2) {
            return !((fc2) view).getMessageObject().O3();
        }
        return false;
    }

    @Override
    public final int F() {
        if (this.S) {
            return (int) this.T.R9;
        }
        return 0;
    }

    @Override
    public final int I() {
        if (this.S) {
            return (int) this.T.R9;
        }
        return E();
    }

    @Override
    public final int J() {
        if (this.S) {
            return (int) ((this.n - this.T.R9) - B());
        }
        return super.J();
    }

    @Override
    public final int W0() {
        return (int) this.T.R9;
    }

    @Override
    public final void a0(xh2 xh2Var, rb9 rb9Var) {
        yq1 yq1Var;
        lt1 lt1Var;
        int i;
        cv1 cv1Var = this.T;
        int i2 = cv1Var.yb;
        if (i2 != 0 && cv1Var.zb != Integer.MIN_VALUE && (yq1Var = cv1Var.A0) != null && (lt1Var = cv1Var.D0) != null && !lt1Var.O && !yq1Var.W1) {
            a77 a77Var = (a77) cv1Var.G6[0].get(i2);
            if (a77Var != null) {
                i = cv1Var.M6.indexOf(a77Var);
            } else {
                i = -1;
            }
            if (i >= 0) {
                this.y = cv1Var.D0.K + i;
                this.A = cv1Var.zb - cv1Var.A0.getPaddingTop();
                this.z = false;
                d76 d76Var = this.B;
                if (d76Var != null) {
                    d76Var.a = -1;
                }
            }
        }
        boolean z = g11.a;
        try {
            super.a0(xh2Var, rb9Var);
        } catch (Exception e) {
            ed4.g(e, true);
            hl.d3(new io1(this, (byte) 5));
        }
    }

    @Override
    public final void h1(int i, int i2, boolean z) {
        if (!z) {
            i2 = (int) ((i2 - E()) + this.T.R9);
        }
        super.h1(i, i2, z);
    }

    @Override
    public final int j(rb9 rb9Var) {
        this.S = true;
        int A0 = A0(rb9Var);
        this.S = false;
        return A0;
    }

    @Override
    public final int k(rb9 rb9Var) {
        this.S = true;
        int B0 = B0(rb9Var);
        this.S = false;
        return B0;
    }

    @Override
    public final int l(rb9 rb9Var) {
        this.S = true;
        int C0 = C0(rb9Var);
        this.S = false;
        return C0;
    }

    @Override
    public final int n0(int i, xh2 xh2Var, rb9 rb9Var) {
        int i2;
        boolean z;
        int i3;
        float f;
        int b;
        int i4;
        boolean z2 = false;
        cv1 cv1Var = this.T;
        if (i < 0) {
            float f2 = cv1Var.ma;
            if (f2 != 0.0f) {
                float f3 = f2 + i;
                cv1Var.ma = f3;
                if (f3 < 0.0f) {
                    i = (int) f3;
                    cv1Var.ma = 0.0f;
                    cv1Var.A0.invalidate();
                } else {
                    i = 0;
                }
            }
        }
        int childCount = cv1Var.A0.getChildCount();
        int i5 = 0;
        while (true) {
            if (i5 < childCount) {
                View childAt = cv1Var.A0.getChildAt(i5);
                float f4 = cv1Var.R9;
                cv1Var.A0.getClass();
                int S = RecyclerView.S(childAt);
                if (cv1Var.pb) {
                    b = 0;
                } else {
                    b = cv1Var.D0.b() - 1;
                }
                if (S == b) {
                    if (childAt.getTop() - i > f4) {
                        i4 = (int) (childAt.getTop() - f4);
                    } else {
                        i4 = i;
                    }
                    i2 = super.n0(i4, xh2Var, rb9Var);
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
            i2 = super.n0(i, xh2Var, rb9Var);
        }
        if (!cv1Var.wd.f) {
            SparseArray[] sparseArrayArr = cv1Var.o6;
            if (sparseArrayArr[0].size() <= 0 && sparseArrayArr[1].size() <= 0 && i > 0 && i2 == 0 && (((gd2.T(cv1Var.e) && !cv1Var.e.megagroup) || (cv1Var.x4 && !jfc.w(cv1Var.f))) && (i3 = cv1Var.g4) != 3 && i3 != 9 && i3 != 1 && cv1Var.A0.getScrollState() == 1)) {
                yq1 yq1Var = cv1Var.A0;
                if (!yq1Var.W1 && !yq1Var.c2 && !cv1Var.a8()) {
                    if (cv1Var.ma == 0.0f && cv1Var.oa != null) {
                        ArrayList arrayList = cv1Var.Ub;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            cv1Var.oa.g((TLRPC.Chat) cv1Var.Ub.get(0));
                        } else {
                            boolean z3 = cv1Var.x4;
                            jd2 jd2Var = cv1Var.oa;
                            if (z3) {
                                jd2Var.h();
                            } else {
                                jd2Var.f();
                            }
                        }
                    }
                    Animator animator = cv1Var.pa;
                    if (animator != null) {
                        animator.removeAllListeners();
                        cv1Var.pa.cancel();
                    }
                    int i6 = (cv1Var.ma > hl.M(110.0f) ? 1 : (cv1Var.ma == hl.M(110.0f) ? 0 : -1));
                    float f5 = cv1Var.ma;
                    if (i6 < 0) {
                        float M = f5 / hl.M(110.0f);
                        f = (M * 0.45f) + ((1.0f - M) * 0.65f);
                    } else {
                        int i7 = (f5 > hl.M(160.0f) ? 1 : (f5 == hl.M(160.0f) ? 0 : -1));
                        f = 0.05f;
                        if (i7 < 0) {
                            float M2 = (cv1Var.ma - hl.M(110.0f)) / hl.M(50.0f);
                            f = (M2 * 0.05f) + ((1.0f - M2) * 0.45f);
                        }
                    }
                    float f6 = i * f;
                    cv1Var.ma += f6;
                    int i8 = (int) f6;
                    g89 g89Var = g89.B;
                    if (g89Var != null) {
                        g89Var.r -= i8;
                        if (i8 != 0) {
                            g89Var.u = true;
                        }
                    }
                    cv1Var.A0.invalidate();
                }
            }
        }
        int i9 = (cv1Var.ma > 0.0f ? 1 : (cv1Var.ma == 0.0f ? 0 : -1));
        yq1 yq1Var2 = cv1Var.A0;
        if (i9 == 0) {
            yq1Var2.setOverScrollMode(0);
        } else {
            yq1Var2.setOverScrollMode(2);
        }
        if (cv1Var.oa != null) {
            fm0 fm0Var = cv1Var.ud;
            if (cv1Var.ma > 0.0f && cv1Var.A0.getScrollState() == 1) {
                z2 = true;
            }
            fm0Var.a(z2, true);
        }
        return i2;
    }

    @Override
    public final void u0(RecyclerView recyclerView, rb9 rb9Var, int i) {
        this.T.Ra = false;
        g76 g76Var = new g76(recyclerView.getContext(), 0);
        g76Var.a = i;
        v0(g76Var);
    }

    @Override
    public final boolean x0() {
        return true;
    }

    @Override
    public final boolean z1(int i) {
        int i2;
        a77 a77Var;
        v67 t7;
        byte b;
        cv1 cv1Var = this.T;
        lt1 lt1Var = cv1Var.D0;
        int i3 = lt1Var.K;
        if (i >= i3 && i < lt1Var.L && (i2 = i - i3) >= 0 && i2 < lt1Var.G().size() && (t7 = cv1Var.t7((a77Var = (a77) cv1Var.D0.G().get(i2)))) != null) {
            ArrayList arrayList = t7.e;
            s67 d = t7.d(a77Var);
            if (d.a != d.b && (b = d.c) == d.d && b != 0) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    s67 s67Var = (s67) arrayList.get(i4);
                    if (s67Var != d) {
                        byte b2 = s67Var.c;
                        byte b3 = d.c;
                        if (b2 <= b3 && s67Var.d >= b3) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
