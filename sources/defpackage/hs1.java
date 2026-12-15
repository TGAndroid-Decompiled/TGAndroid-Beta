package defpackage;

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class hs1 extends zb5 {
    public boolean S;
    public final gw1 T;

    public hs1(gw1 gw1Var, boolean z) {
        super(z);
        this.T = gw1Var;
    }

    @Override
    public final boolean A1(View view) {
        if (view instanceof yd2) {
            return !((yd2) view).getMessageObject().Q3();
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
    public final void a0(yj2 yj2Var, yg9 yg9Var) {
        es1 es1Var;
        pu1 pu1Var;
        int i;
        gw1 gw1Var = this.T;
        int i2 = gw1Var.Gb;
        if (i2 != 0 && gw1Var.Hb != Integer.MIN_VALUE && (es1Var = gw1Var.A0) != null && (pu1Var = gw1Var.D0) != null && !pu1Var.O && !es1Var.W1) {
            xa7 xa7Var = (xa7) gw1Var.G6[0].get(i2);
            if (xa7Var != null) {
                i = gw1Var.M6.indexOf(xa7Var);
            } else {
                i = -1;
            }
            if (i >= 0) {
                this.y = gw1Var.D0.K + i;
                this.A = gw1Var.Hb - gw1Var.A0.getPaddingTop();
                this.z = false;
                kb6 kb6Var = this.B;
                if (kb6Var != null) {
                    kb6Var.a = -1;
                }
            }
        }
        boolean z = o21.a;
        try {
            super.a0(yj2Var, yg9Var);
        } catch (Exception e) {
            zf4.g(e, true);
            bm.f3(new hp1(this, (byte) 7));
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
    public final int j(yg9 yg9Var) {
        this.S = true;
        int A0 = A0(yg9Var);
        this.S = false;
        return A0;
    }

    @Override
    public final int k(yg9 yg9Var) {
        this.S = true;
        int B0 = B0(yg9Var);
        this.S = false;
        return B0;
    }

    @Override
    public final int l(yg9 yg9Var) {
        this.S = true;
        int C0 = C0(yg9Var);
        this.S = false;
        return C0;
    }

    @Override
    public final int n0(int i, yj2 yj2Var, yg9 yg9Var) {
        int i2;
        boolean z;
        int i3;
        float f;
        int b;
        int i4;
        boolean z2 = false;
        gw1 gw1Var = this.T;
        if (i < 0) {
            float f2 = gw1Var.pa;
            if (f2 != 0.0f) {
                float f3 = f2 + i;
                gw1Var.pa = f3;
                if (f3 < 0.0f) {
                    i = (int) f3;
                    gw1Var.pa = 0.0f;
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
                int T = RecyclerView.T(childAt);
                if (gw1Var.sb) {
                    b = 0;
                } else {
                    b = gw1Var.D0.b() - 1;
                }
                if (T == b) {
                    if (childAt.getTop() - i > f4) {
                        i4 = (int) (childAt.getTop() - f4);
                    } else {
                        i4 = i;
                    }
                    i2 = super.n0(i4, yj2Var, yg9Var);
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
            i2 = super.n0(i, yj2Var, yg9Var);
        }
        if (!gw1Var.Ed.f) {
            SparseArray[] sparseArrayArr = gw1Var.o6;
            if (sparseArrayArr[0].size() <= 0 && sparseArrayArr[1].size() <= 0 && i > 0 && i2 == 0 && (((bf2.T(gw1Var.e) && !gw1Var.e.megagroup) || (gw1Var.x4 && !klc.w(gw1Var.f))) && (i3 = gw1Var.g4) != 3 && i3 != 9 && i3 != 1 && gw1Var.A0.getScrollState() == 1)) {
                es1 es1Var = gw1Var.A0;
                if (!es1Var.W1 && !es1Var.c2 && !gw1Var.Y7()) {
                    if (gw1Var.pa == 0.0f && gw1Var.ra != null) {
                        ArrayList arrayList = gw1Var.cc;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            gw1Var.ra.f((TLRPC.Chat) gw1Var.cc.get(0));
                        } else {
                            boolean z3 = gw1Var.x4;
                            hf2 hf2Var = gw1Var.ra;
                            if (z3) {
                                hf2Var.g();
                            } else {
                                hf2Var.e();
                            }
                        }
                    }
                    Animator animator = gw1Var.sa;
                    if (animator != null) {
                        animator.removeAllListeners();
                        gw1Var.sa.cancel();
                    }
                    int i6 = (gw1Var.pa > bm.M(110.0f) ? 1 : (gw1Var.pa == bm.M(110.0f) ? 0 : -1));
                    float f5 = gw1Var.pa;
                    if (i6 < 0) {
                        float M = f5 / bm.M(110.0f);
                        f = (M * 0.45f) + ((1.0f - M) * 0.65f);
                    } else {
                        int i7 = (f5 > bm.M(160.0f) ? 1 : (f5 == bm.M(160.0f) ? 0 : -1));
                        f = 0.05f;
                        if (i7 < 0) {
                            float M2 = (gw1Var.pa - bm.M(110.0f)) / bm.M(50.0f);
                            f = (M2 * 0.05f) + ((1.0f - M2) * 0.45f);
                        }
                    }
                    float f6 = i * f;
                    gw1Var.pa += f6;
                    int i8 = (int) f6;
                    qd9 qd9Var = qd9.B;
                    if (qd9Var != null) {
                        qd9Var.r -= i8;
                        if (i8 != 0) {
                            qd9Var.u = true;
                        }
                    }
                    gw1Var.A0.invalidate();
                }
            }
        }
        int i9 = (gw1Var.pa > 0.0f ? 1 : (gw1Var.pa == 0.0f ? 0 : -1));
        es1 es1Var2 = gw1Var.A0;
        if (i9 == 0) {
            es1Var2.setOverScrollMode(0);
        } else {
            es1Var2.setOverScrollMode(2);
        }
        if (gw1Var.ra != null) {
            on0 on0Var = gw1Var.Cd;
            if (gw1Var.pa > 0.0f && gw1Var.A0.getScrollState() == 1) {
                z2 = true;
            }
            on0Var.a(z2, true);
        }
        return i2;
    }

    @Override
    public final void u0(RecyclerView recyclerView, yg9 yg9Var, int i) {
        this.T.Ua = false;
        nb6 nb6Var = new nb6(recyclerView.getContext(), 0);
        nb6Var.a = i;
        v0(nb6Var);
    }

    @Override
    public final boolean x0() {
        return true;
    }

    @Override
    public final boolean z1(int i) {
        int i2;
        xa7 xa7Var;
        sa7 r7;
        byte b;
        gw1 gw1Var = this.T;
        pu1 pu1Var = gw1Var.D0;
        int i3 = pu1Var.K;
        if (i >= i3 && i < pu1Var.L && (i2 = i - i3) >= 0 && i2 < pu1Var.G().size() && (r7 = gw1Var.r7((xa7Var = (xa7) gw1Var.D0.G().get(i2)))) != null) {
            ArrayList arrayList = r7.e;
            pa7 d = r7.d(xa7Var);
            if (d.a != d.b && (b = d.c) == d.d && b != 0) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    pa7 pa7Var = (pa7) arrayList.get(i4);
                    if (pa7Var != d) {
                        byte b2 = pa7Var.c;
                        byte b3 = d.c;
                        if (b2 <= b3 && pa7Var.d >= b3) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
