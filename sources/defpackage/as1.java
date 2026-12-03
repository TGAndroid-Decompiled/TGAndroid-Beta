package defpackage;

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class as1 extends o95 {
    public boolean S;
    public final cw1 T;

    public as1(cw1 cw1Var, boolean z) {
        super(z);
        this.T = cw1Var;
    }

    @Override
    public final boolean A1(View view) {
        if (view instanceof md2) {
            return !((md2) view).getMessageObject().P3();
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
    public final void a0(ej2 ej2Var, md9 md9Var) {
        xr1 xr1Var;
        lu1 lu1Var;
        int i;
        cw1 cw1Var = this.T;
        int i2 = cw1Var.yb;
        if (i2 != 0 && cw1Var.zb != Integer.MIN_VALUE && (xr1Var = cw1Var.A0) != null && (lu1Var = cw1Var.D0) != null && !lu1Var.O && !xr1Var.W1) {
            u87 u87Var = (u87) cw1Var.G6[0].get(i2);
            if (u87Var != null) {
                i = cw1Var.M6.indexOf(u87Var);
            } else {
                i = -1;
            }
            if (i >= 0) {
                this.y = cw1Var.D0.K + i;
                this.A = cw1Var.zb - cw1Var.A0.getPaddingTop();
                this.z = false;
                v86 v86Var = this.B;
                if (v86Var != null) {
                    v86Var.a = -1;
                }
            }
        }
        boolean z = e21.a;
        try {
            super.a0(ej2Var, md9Var);
        } catch (Exception e) {
            ve4.g(e, true);
            pl.e3(new cp1(this, (byte) 7));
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
    public final int j(md9 md9Var) {
        this.S = true;
        int A0 = A0(md9Var);
        this.S = false;
        return A0;
    }

    @Override
    public final int k(md9 md9Var) {
        this.S = true;
        int B0 = B0(md9Var);
        this.S = false;
        return B0;
    }

    @Override
    public final int l(md9 md9Var) {
        this.S = true;
        int C0 = C0(md9Var);
        this.S = false;
        return C0;
    }

    @Override
    public final int n0(int i, ej2 ej2Var, md9 md9Var) {
        int i2;
        boolean z;
        int i3;
        float f;
        int b;
        int i4;
        boolean z2 = false;
        cw1 cw1Var = this.T;
        if (i < 0) {
            float f2 = cw1Var.ma;
            if (f2 != 0.0f) {
                float f3 = f2 + i;
                cw1Var.ma = f3;
                if (f3 < 0.0f) {
                    i = (int) f3;
                    cw1Var.ma = 0.0f;
                    cw1Var.A0.invalidate();
                } else {
                    i = 0;
                }
            }
        }
        int childCount = cw1Var.A0.getChildCount();
        int i5 = 0;
        while (true) {
            if (i5 < childCount) {
                View childAt = cw1Var.A0.getChildAt(i5);
                float f4 = cw1Var.R9;
                cw1Var.A0.getClass();
                int S = RecyclerView.S(childAt);
                if (cw1Var.pb) {
                    b = 0;
                } else {
                    b = cw1Var.D0.b() - 1;
                }
                if (S == b) {
                    if (childAt.getTop() - i > f4) {
                        i4 = (int) (childAt.getTop() - f4);
                    } else {
                        i4 = i;
                    }
                    i2 = super.n0(i4, ej2Var, md9Var);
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
            i2 = super.n0(i, ej2Var, md9Var);
        }
        if (!cw1Var.wd.f) {
            SparseArray[] sparseArrayArr = cw1Var.o6;
            if (sparseArrayArr[0].size() <= 0 && sparseArrayArr[1].size() <= 0 && i > 0 && i2 == 0 && (((oe2.T(cw1Var.e) && !cw1Var.e.megagroup) || (cw1Var.x4 && !mhc.w(cw1Var.f))) && (i3 = cw1Var.g4) != 3 && i3 != 9 && i3 != 1 && cw1Var.A0.getScrollState() == 1)) {
                xr1 xr1Var = cw1Var.A0;
                if (!xr1Var.W1 && !xr1Var.c2 && !cw1Var.b8()) {
                    if (cw1Var.ma == 0.0f && cw1Var.oa != null) {
                        ArrayList arrayList = cw1Var.Ub;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            cw1Var.oa.g((TLRPC.Chat) cw1Var.Ub.get(0));
                        } else {
                            boolean z3 = cw1Var.x4;
                            re2 re2Var = cw1Var.oa;
                            if (z3) {
                                re2Var.h();
                            } else {
                                re2Var.f();
                            }
                        }
                    }
                    Animator animator = cw1Var.pa;
                    if (animator != null) {
                        animator.removeAllListeners();
                        cw1Var.pa.cancel();
                    }
                    int i6 = (cw1Var.ma > pl.M(110.0f) ? 1 : (cw1Var.ma == pl.M(110.0f) ? 0 : -1));
                    float f5 = cw1Var.ma;
                    if (i6 < 0) {
                        float M = f5 / pl.M(110.0f);
                        f = (M * 0.45f) + ((1.0f - M) * 0.65f);
                    } else {
                        int i7 = (f5 > pl.M(160.0f) ? 1 : (f5 == pl.M(160.0f) ? 0 : -1));
                        f = 0.05f;
                        if (i7 < 0) {
                            float M2 = (cw1Var.ma - pl.M(110.0f)) / pl.M(50.0f);
                            f = (M2 * 0.05f) + ((1.0f - M2) * 0.45f);
                        }
                    }
                    float f6 = i * f;
                    cw1Var.ma += f6;
                    int i8 = (int) f6;
                    ca9 ca9Var = ca9.B;
                    if (ca9Var != null) {
                        ca9Var.r -= i8;
                        if (i8 != 0) {
                            ca9Var.u = true;
                        }
                    }
                    cw1Var.A0.invalidate();
                }
            }
        }
        int i9 = (cw1Var.ma > 0.0f ? 1 : (cw1Var.ma == 0.0f ? 0 : -1));
        xr1 xr1Var2 = cw1Var.A0;
        if (i9 == 0) {
            xr1Var2.setOverScrollMode(0);
        } else {
            xr1Var2.setOverScrollMode(2);
        }
        if (cw1Var.oa != null) {
            dn0 dn0Var = cw1Var.ud;
            if (cw1Var.ma > 0.0f && cw1Var.A0.getScrollState() == 1) {
                z2 = true;
            }
            dn0Var.a(z2, true);
        }
        return i2;
    }

    @Override
    public final void u0(RecyclerView recyclerView, md9 md9Var, int i) {
        this.T.Ra = false;
        y86 y86Var = new y86(recyclerView.getContext(), 0);
        y86Var.a = i;
        v0(y86Var);
    }

    @Override
    public final boolean x0() {
        return true;
    }

    @Override
    public final boolean z1(int i) {
        int i2;
        u87 u87Var;
        p87 u7;
        byte b;
        cw1 cw1Var = this.T;
        lu1 lu1Var = cw1Var.D0;
        int i3 = lu1Var.K;
        if (i >= i3 && i < lu1Var.L && (i2 = i - i3) >= 0 && i2 < lu1Var.G().size() && (u7 = cw1Var.u7((u87Var = (u87) cw1Var.D0.G().get(i2)))) != null) {
            ArrayList arrayList = u7.e;
            m87 d = u7.d(u87Var);
            if (d.a != d.b && (b = d.c) == d.d && b != 0) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    m87 m87Var = (m87) arrayList.get(i4);
                    if (m87Var != d) {
                        byte b2 = m87Var.c;
                        byte b3 = d.c;
                        if (b2 <= b3 && m87Var.d >= b3) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
