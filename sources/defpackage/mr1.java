package defpackage;

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class mr1 extends s85 {
    public boolean S;
    public final ov1 T;

    public mr1(ov1 ov1Var, boolean z) {
        super(z);
        this.T = ov1Var;
    }

    @Override
    public final boolean A1(View view) {
        if (view instanceof yc2) {
            return !((yc2) view).getMessageObject().O3();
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
    public final void a0(qi2 qi2Var, wc9 wc9Var) {
        jr1 jr1Var;
        xt1 xt1Var;
        int i;
        ov1 ov1Var = this.T;
        int i2 = ov1Var.yb;
        if (i2 != 0 && ov1Var.zb != Integer.MIN_VALUE && (jr1Var = ov1Var.A0) != null && (xt1Var = ov1Var.D0) != null && !xt1Var.O && !jr1Var.W1) {
            z77 z77Var = (z77) ov1Var.G6[0].get(i2);
            if (z77Var != null) {
                i = ov1Var.M6.indexOf(z77Var);
            } else {
                i = -1;
            }
            if (i >= 0) {
                this.y = ov1Var.D0.K + i;
                this.A = ov1Var.zb - ov1Var.A0.getPaddingTop();
                this.z = false;
                z76 z76Var = this.B;
                if (z76Var != null) {
                    z76Var.a = -1;
                }
            }
        }
        boolean z = r11.a;
        try {
            super.a0(qi2Var, wc9Var);
        } catch (Exception e) {
            zd4.g(e, true);
            gl.d3(new no1(this, (byte) 7));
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
    public final int j(wc9 wc9Var) {
        this.S = true;
        int A0 = A0(wc9Var);
        this.S = false;
        return A0;
    }

    @Override
    public final int k(wc9 wc9Var) {
        this.S = true;
        int B0 = B0(wc9Var);
        this.S = false;
        return B0;
    }

    @Override
    public final int l(wc9 wc9Var) {
        this.S = true;
        int C0 = C0(wc9Var);
        this.S = false;
        return C0;
    }

    @Override
    public final int n0(int i, qi2 qi2Var, wc9 wc9Var) {
        int i2;
        boolean z;
        int i3;
        float f;
        int b;
        int i4;
        boolean z2 = false;
        ov1 ov1Var = this.T;
        if (i < 0) {
            float f2 = ov1Var.ma;
            if (f2 != 0.0f) {
                float f3 = f2 + i;
                ov1Var.ma = f3;
                if (f3 < 0.0f) {
                    i = (int) f3;
                    ov1Var.ma = 0.0f;
                    ov1Var.A0.invalidate();
                } else {
                    i = 0;
                }
            }
        }
        int childCount = ov1Var.A0.getChildCount();
        int i5 = 0;
        while (true) {
            if (i5 < childCount) {
                View childAt = ov1Var.A0.getChildAt(i5);
                float f4 = ov1Var.R9;
                ov1Var.A0.getClass();
                int S = RecyclerView.S(childAt);
                if (ov1Var.pb) {
                    b = 0;
                } else {
                    b = ov1Var.D0.b() - 1;
                }
                if (S == b) {
                    if (childAt.getTop() - i > f4) {
                        i4 = (int) (childAt.getTop() - f4);
                    } else {
                        i4 = i;
                    }
                    i2 = super.n0(i4, qi2Var, wc9Var);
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
            i2 = super.n0(i, qi2Var, wc9Var);
        }
        if (!ov1Var.wd.f) {
            SparseArray[] sparseArrayArr = ov1Var.o6;
            if (sparseArrayArr[0].size() <= 0 && sparseArrayArr[1].size() <= 0 && i > 0 && i2 == 0 && (((ae2.T(ov1Var.e) && !ov1Var.e.megagroup) || (ov1Var.x4 && !rgc.w(ov1Var.f))) && (i3 = ov1Var.g4) != 3 && i3 != 9 && i3 != 1 && ov1Var.A0.getScrollState() == 1)) {
                jr1 jr1Var = ov1Var.A0;
                if (!jr1Var.W1 && !jr1Var.c2 && !ov1Var.b8()) {
                    if (ov1Var.ma == 0.0f && ov1Var.oa != null) {
                        ArrayList arrayList = ov1Var.Ub;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            ov1Var.oa.g((TLRPC.Chat) ov1Var.Ub.get(0));
                        } else {
                            boolean z3 = ov1Var.x4;
                            de2 de2Var = ov1Var.oa;
                            if (z3) {
                                de2Var.h();
                            } else {
                                de2Var.f();
                            }
                        }
                    }
                    Animator animator = ov1Var.pa;
                    if (animator != null) {
                        animator.removeAllListeners();
                        ov1Var.pa.cancel();
                    }
                    int i6 = (ov1Var.ma > gl.M(110.0f) ? 1 : (ov1Var.ma == gl.M(110.0f) ? 0 : -1));
                    float f5 = ov1Var.ma;
                    if (i6 < 0) {
                        float M = f5 / gl.M(110.0f);
                        f = (M * 0.45f) + ((1.0f - M) * 0.65f);
                    } else {
                        int i7 = (f5 > gl.M(160.0f) ? 1 : (f5 == gl.M(160.0f) ? 0 : -1));
                        f = 0.05f;
                        if (i7 < 0) {
                            float M2 = (ov1Var.ma - gl.M(110.0f)) / gl.M(50.0f);
                            f = (M2 * 0.05f) + ((1.0f - M2) * 0.45f);
                        }
                    }
                    float f6 = i * f;
                    ov1Var.ma += f6;
                    int i8 = (int) f6;
                    k99 k99Var = k99.B;
                    if (k99Var != null) {
                        k99Var.r -= i8;
                        if (i8 != 0) {
                            k99Var.u = true;
                        }
                    }
                    ov1Var.A0.invalidate();
                }
            }
        }
        int i9 = (ov1Var.ma > 0.0f ? 1 : (ov1Var.ma == 0.0f ? 0 : -1));
        jr1 jr1Var2 = ov1Var.A0;
        if (i9 == 0) {
            jr1Var2.setOverScrollMode(0);
        } else {
            jr1Var2.setOverScrollMode(2);
        }
        if (ov1Var.oa != null) {
            qm0 qm0Var = ov1Var.ud;
            if (ov1Var.ma > 0.0f && ov1Var.A0.getScrollState() == 1) {
                z2 = true;
            }
            qm0Var.a(z2, true);
        }
        return i2;
    }

    @Override
    public final void u0(RecyclerView recyclerView, wc9 wc9Var, int i) {
        this.T.Ra = false;
        c86 c86Var = new c86(recyclerView.getContext(), 0);
        c86Var.a = i;
        v0(c86Var);
    }

    @Override
    public final boolean x0() {
        return true;
    }

    @Override
    public final boolean z1(int i) {
        int i2;
        z77 z77Var;
        u77 u7;
        byte b;
        ov1 ov1Var = this.T;
        xt1 xt1Var = ov1Var.D0;
        int i3 = xt1Var.K;
        if (i >= i3 && i < xt1Var.L && (i2 = i - i3) >= 0 && i2 < xt1Var.G().size() && (u7 = ov1Var.u7((z77Var = (z77) ov1Var.D0.G().get(i2)))) != null) {
            ArrayList arrayList = u7.e;
            r77 d = u7.d(z77Var);
            if (d.a != d.b && (b = d.c) == d.d && b != 0) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    r77 r77Var = (r77) arrayList.get(i4);
                    if (r77Var != d) {
                        byte b2 = r77Var.c;
                        byte b3 = d.c;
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
