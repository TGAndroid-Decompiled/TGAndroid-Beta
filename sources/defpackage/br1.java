package defpackage;

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class br1 extends s65 {
    public boolean S;
    public final cv1 T;

    public br1(cv1 cv1Var, boolean z) {
        super(z);
        this.T = cv1Var;
    }

    @Override
    public final boolean A1(View view) {
        if (view instanceof ec2) {
            return !((ec2) view).getMessageObject().O3();
        }
        return false;
    }

    @Override
    public final int F() {
        if (this.S) {
            return (int) this.T.Q9;
        }
        return 0;
    }

    @Override
    public final int I() {
        if (this.S) {
            return (int) this.T.Q9;
        }
        return E();
    }

    @Override
    public final int J() {
        if (this.S) {
            return (int) ((this.n - this.T.Q9) - B());
        }
        return super.J();
    }

    @Override
    public final int W0() {
        return (int) this.T.Q9;
    }

    @Override
    public final void a0(wh2 wh2Var, ka9 ka9Var) {
        yq1 yq1Var;
        lt1 lt1Var;
        int i;
        cv1 cv1Var = this.T;
        int i2 = cv1Var.xb;
        if (i2 != 0 && cv1Var.yb != Integer.MIN_VALUE && (yq1Var = cv1Var.A0) != null && (lt1Var = cv1Var.D0) != null && !lt1Var.O && !yq1Var.W1) {
            y57 y57Var = (y57) cv1Var.G6[0].get(i2);
            if (y57Var != null) {
                i = cv1Var.M6.indexOf(y57Var);
            } else {
                i = -1;
            }
            if (i >= 0) {
                this.y = cv1Var.D0.K + i;
                this.A = cv1Var.yb - cv1Var.A0.getPaddingTop();
                this.z = false;
                z56 z56Var = this.B;
                if (z56Var != null) {
                    z56Var.a = -1;
                }
            }
        }
        boolean z = g11.a;
        try {
            super.a0(wh2Var, ka9Var);
        } catch (Exception e) {
            yc4.g(e, true);
            gl.d3(new io1(this, (byte) 5));
        }
    }

    @Override
    public final void h1(int i, int i2, boolean z) {
        if (!z) {
            i2 = (int) ((i2 - E()) + this.T.Q9);
        }
        super.h1(i, i2, z);
    }

    @Override
    public final int j(ka9 ka9Var) {
        this.S = true;
        int A0 = A0(ka9Var);
        this.S = false;
        return A0;
    }

    @Override
    public final int k(ka9 ka9Var) {
        this.S = true;
        int B0 = B0(ka9Var);
        this.S = false;
        return B0;
    }

    @Override
    public final int l(ka9 ka9Var) {
        this.S = true;
        int C0 = C0(ka9Var);
        this.S = false;
        return C0;
    }

    @Override
    public final int n0(int i, wh2 wh2Var, ka9 ka9Var) {
        int i2;
        boolean z;
        int i3;
        float f;
        int b;
        int i4;
        boolean z2 = false;
        cv1 cv1Var = this.T;
        if (i < 0) {
            float f2 = cv1Var.la;
            if (f2 != 0.0f) {
                float f3 = f2 + i;
                cv1Var.la = f3;
                if (f3 < 0.0f) {
                    i = (int) f3;
                    cv1Var.la = 0.0f;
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
                float f4 = cv1Var.Q9;
                cv1Var.A0.getClass();
                int S = RecyclerView.S(childAt);
                if (cv1Var.ob) {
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
                    i2 = super.n0(i4, wh2Var, ka9Var);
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
            i2 = super.n0(i, wh2Var, ka9Var);
        }
        if (!cv1Var.td.f) {
            SparseArray[] sparseArrayArr = cv1Var.o6;
            if (sparseArrayArr[0].size() <= 0 && sparseArrayArr[1].size() <= 0 && i > 0 && i2 == 0 && (((fd2.T(cv1Var.e) && !cv1Var.e.megagroup) || (cv1Var.x4 && !cec.w(cv1Var.f))) && (i3 = cv1Var.g4) != 3 && i3 != 9 && i3 != 1 && cv1Var.A0.getScrollState() == 1)) {
                yq1 yq1Var = cv1Var.A0;
                if (!yq1Var.W1 && !yq1Var.c2 && !cv1Var.b8()) {
                    if (cv1Var.la == 0.0f && cv1Var.na != null) {
                        ArrayList arrayList = cv1Var.Rb;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            cv1Var.na.g((TLRPC.Chat) cv1Var.Rb.get(0));
                        } else {
                            boolean z3 = cv1Var.x4;
                            id2 id2Var = cv1Var.na;
                            if (z3) {
                                id2Var.h();
                            } else {
                                id2Var.f();
                            }
                        }
                    }
                    Animator animator = cv1Var.oa;
                    if (animator != null) {
                        animator.removeAllListeners();
                        cv1Var.oa.cancel();
                    }
                    int i6 = (cv1Var.la > gl.M(110.0f) ? 1 : (cv1Var.la == gl.M(110.0f) ? 0 : -1));
                    float f5 = cv1Var.la;
                    if (i6 < 0) {
                        float M = f5 / gl.M(110.0f);
                        f = (M * 0.45f) + ((1.0f - M) * 0.65f);
                    } else {
                        int i7 = (f5 > gl.M(160.0f) ? 1 : (f5 == gl.M(160.0f) ? 0 : -1));
                        f = 0.05f;
                        if (i7 < 0) {
                            float M2 = (cv1Var.la - gl.M(110.0f)) / gl.M(50.0f);
                            f = (M2 * 0.05f) + ((1.0f - M2) * 0.45f);
                        }
                    }
                    float f6 = i * f;
                    cv1Var.la += f6;
                    int i8 = (int) f6;
                    a79 a79Var = a79.B;
                    if (a79Var != null) {
                        a79Var.r -= i8;
                        if (i8 != 0) {
                            a79Var.u = true;
                        }
                    }
                    cv1Var.A0.invalidate();
                }
            }
        }
        int i9 = (cv1Var.la > 0.0f ? 1 : (cv1Var.la == 0.0f ? 0 : -1));
        yq1 yq1Var2 = cv1Var.A0;
        if (i9 == 0) {
            yq1Var2.setOverScrollMode(0);
        } else {
            yq1Var2.setOverScrollMode(2);
        }
        if (cv1Var.na != null) {
            fm0 fm0Var = cv1Var.rd;
            if (cv1Var.la > 0.0f && cv1Var.A0.getScrollState() == 1) {
                z2 = true;
            }
            fm0Var.a(z2, true);
        }
        return i2;
    }

    @Override
    public final void u0(RecyclerView recyclerView, ka9 ka9Var, int i) {
        this.T.Qa = false;
        c66 c66Var = new c66(recyclerView.getContext(), 0);
        c66Var.a = i;
        v0(c66Var);
    }

    @Override
    public final boolean x0() {
        return true;
    }

    @Override
    public final boolean z1(int i) {
        int i2;
        y57 y57Var;
        t57 u7;
        byte b;
        cv1 cv1Var = this.T;
        lt1 lt1Var = cv1Var.D0;
        int i3 = lt1Var.K;
        if (i >= i3 && i < lt1Var.L && (i2 = i - i3) >= 0 && i2 < lt1Var.G().size() && (u7 = cv1Var.u7((y57Var = (y57) cv1Var.D0.G().get(i2)))) != null) {
            ArrayList arrayList = u7.e;
            q57 d = u7.d(y57Var);
            if (d.a != d.b && (b = d.c) == d.d && b != 0) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    q57 q57Var = (q57) arrayList.get(i4);
                    if (q57Var != d) {
                        byte b2 = q57Var.c;
                        byte b3 = d.c;
                        if (b2 <= b3 && q57Var.d >= b3) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
