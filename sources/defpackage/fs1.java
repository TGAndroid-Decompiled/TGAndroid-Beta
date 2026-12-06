package defpackage;

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class fs1 extends ca5 {
    public boolean S;
    public final gw1 T;

    public fs1(gw1 gw1Var, boolean z) {
        super(z);
        this.T = gw1Var;
    }

    @Override
    public final boolean A1(View view) {
        if (view instanceof qd2) {
            return !((qd2) view).getMessageObject().P3();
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
    public final void a0(ij2 ij2Var, bf9 bf9Var) {
        cs1 cs1Var;
        pu1 pu1Var;
        int i;
        gw1 gw1Var = this.T;
        int i2 = gw1Var.Db;
        if (i2 != 0 && gw1Var.Eb != Integer.MIN_VALUE && (cs1Var = gw1Var.A0) != null && (pu1Var = gw1Var.D0) != null && !pu1Var.O && !cs1Var.W1) {
            k97 k97Var = (k97) gw1Var.G6[0].get(i2);
            if (k97Var != null) {
                i = gw1Var.M6.indexOf(k97Var);
            } else {
                i = -1;
            }
            if (i >= 0) {
                this.y = gw1Var.D0.K + i;
                this.A = gw1Var.Eb - gw1Var.A0.getPaddingTop();
                this.z = false;
                k96 k96Var = this.B;
                if (k96Var != null) {
                    k96Var.a = -1;
                }
            }
        }
        boolean z = j21.a;
        try {
            super.a0(ij2Var, bf9Var);
        } catch (Exception e) {
            if4.g(e, true);
            ul.e3(new hp1(this, (byte) 7));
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
    public final int j(bf9 bf9Var) {
        this.S = true;
        int A0 = A0(bf9Var);
        this.S = false;
        return A0;
    }

    @Override
    public final int k(bf9 bf9Var) {
        this.S = true;
        int B0 = B0(bf9Var);
        this.S = false;
        return B0;
    }

    @Override
    public final int l(bf9 bf9Var) {
        this.S = true;
        int C0 = C0(bf9Var);
        this.S = false;
        return C0;
    }

    @Override
    public final int n0(int i, ij2 ij2Var, bf9 bf9Var) {
        int i2;
        boolean z;
        int i3;
        float f;
        int b;
        int i4;
        boolean z2 = false;
        gw1 gw1Var = this.T;
        if (i < 0) {
            float f2 = gw1Var.ma;
            if (f2 != 0.0f) {
                float f3 = f2 + i;
                gw1Var.ma = f3;
                if (f3 < 0.0f) {
                    i = (int) f3;
                    gw1Var.ma = 0.0f;
                    gw1Var.A0.invalidate();
                } else {
                    i = 0;
                }
            }
        }
        int childCount = gw1Var.A0.getChildCount();
        int i5 = 0;
        while (true) {
            if (i5 < childCount) {
                View childAt = gw1Var.A0.getChildAt(i5);
                float f4 = gw1Var.R9;
                gw1Var.A0.getClass();
                int S = RecyclerView.S(childAt);
                if (gw1Var.pb) {
                    b = 0;
                } else {
                    b = gw1Var.D0.b() - 1;
                }
                if (S == b) {
                    if (childAt.getTop() - i > f4) {
                        i4 = (int) (childAt.getTop() - f4);
                    } else {
                        i4 = i;
                    }
                    i2 = super.n0(i4, ij2Var, bf9Var);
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
            i2 = super.n0(i, ij2Var, bf9Var);
        }
        if (!gw1Var.Bd.f) {
            SparseArray[] sparseArrayArr = gw1Var.o6;
            if (sparseArrayArr[0].size() <= 0 && sparseArrayArr[1].size() <= 0 && i > 0 && i2 == 0 && (((se2.T(gw1Var.e) && !gw1Var.e.megagroup) || (gw1Var.x4 && !ijc.w(gw1Var.f))) && (i3 = gw1Var.g4) != 3 && i3 != 9 && i3 != 1 && gw1Var.A0.getScrollState() == 1)) {
                cs1 cs1Var = gw1Var.A0;
                if (!cs1Var.W1 && !cs1Var.c2 && !gw1Var.b8()) {
                    if (gw1Var.ma == 0.0f && gw1Var.oa != null) {
                        ArrayList arrayList = gw1Var.Zb;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            gw1Var.oa.g((TLRPC.Chat) gw1Var.Zb.get(0));
                        } else {
                            boolean z3 = gw1Var.x4;
                            ve2 ve2Var = gw1Var.oa;
                            if (z3) {
                                ve2Var.h();
                            } else {
                                ve2Var.f();
                            }
                        }
                    }
                    Animator animator = gw1Var.pa;
                    if (animator != null) {
                        animator.removeAllListeners();
                        gw1Var.pa.cancel();
                    }
                    int i6 = (gw1Var.ma > ul.M(110.0f) ? 1 : (gw1Var.ma == ul.M(110.0f) ? 0 : -1));
                    float f5 = gw1Var.ma;
                    if (i6 < 0) {
                        float M = f5 / ul.M(110.0f);
                        f = (M * 0.45f) + ((1.0f - M) * 0.65f);
                    } else {
                        int i7 = (f5 > ul.M(160.0f) ? 1 : (f5 == ul.M(160.0f) ? 0 : -1));
                        f = 0.05f;
                        if (i7 < 0) {
                            float M2 = (gw1Var.ma - ul.M(110.0f)) / ul.M(50.0f);
                            f = (M2 * 0.05f) + ((1.0f - M2) * 0.45f);
                        }
                    }
                    float f6 = i * f;
                    gw1Var.ma += f6;
                    int i8 = (int) f6;
                    sb9 sb9Var = sb9.B;
                    if (sb9Var != null) {
                        sb9Var.r -= i8;
                        if (i8 != 0) {
                            sb9Var.u = true;
                        }
                    }
                    gw1Var.A0.invalidate();
                }
            }
        }
        int i9 = (gw1Var.ma > 0.0f ? 1 : (gw1Var.ma == 0.0f ? 0 : -1));
        cs1 cs1Var2 = gw1Var.A0;
        if (i9 == 0) {
            cs1Var2.setOverScrollMode(0);
        } else {
            cs1Var2.setOverScrollMode(2);
        }
        if (gw1Var.oa != null) {
            in0 in0Var = gw1Var.zd;
            if (gw1Var.ma > 0.0f && gw1Var.A0.getScrollState() == 1) {
                z2 = true;
            }
            in0Var.a(z2, true);
        }
        return i2;
    }

    @Override
    public final void u0(RecyclerView recyclerView, bf9 bf9Var, int i) {
        this.T.Ra = false;
        n96 n96Var = new n96(recyclerView.getContext(), 0);
        n96Var.a = i;
        v0(n96Var);
    }

    @Override
    public final boolean x0() {
        return true;
    }

    @Override
    public final boolean z1(int i) {
        int i2;
        k97 k97Var;
        f97 u7;
        byte b;
        gw1 gw1Var = this.T;
        pu1 pu1Var = gw1Var.D0;
        int i3 = pu1Var.K;
        if (i >= i3 && i < pu1Var.L && (i2 = i - i3) >= 0 && i2 < pu1Var.G().size() && (u7 = gw1Var.u7((k97Var = (k97) gw1Var.D0.G().get(i2)))) != null) {
            ArrayList arrayList = u7.e;
            c97 d = u7.d(k97Var);
            if (d.a != d.b && (b = d.c) == d.d && b != 0) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    c97 c97Var = (c97) arrayList.get(i4);
                    if (c97Var != d) {
                        byte b2 = c97Var.c;
                        byte b3 = d.c;
                        if (b2 <= b3 && c97Var.d >= b3) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
