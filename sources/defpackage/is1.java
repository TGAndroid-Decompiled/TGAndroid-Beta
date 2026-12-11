package defpackage;

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class is1 extends hb5 {
    public boolean S;
    public final hw1 T;

    public is1(hw1 hw1Var, boolean z) {
        super(z);
        this.T = hw1Var;
    }

    @Override
    public final boolean A1(View view) {
        if (view instanceof td2) {
            return !((td2) view).getMessageObject().P3();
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
    public final void a0(mj2 mj2Var, wf9 wf9Var) {
        fs1 fs1Var;
        qu1 qu1Var;
        int i;
        hw1 hw1Var = this.T;
        int i2 = hw1Var.Hb;
        if (i2 != 0 && hw1Var.Ib != Integer.MIN_VALUE && (fs1Var = hw1Var.A0) != null && (qu1Var = hw1Var.D0) != null && !qu1Var.O && !fs1Var.W1) {
            ca7 ca7Var = (ca7) hw1Var.G6[0].get(i2);
            if (ca7Var != null) {
                i = hw1Var.M6.indexOf(ca7Var);
            } else {
                i = -1;
            }
            if (i >= 0) {
                this.y = hw1Var.D0.K + i;
                this.A = hw1Var.Ib - hw1Var.A0.getPaddingTop();
                this.z = false;
                oa6 oa6Var = this.B;
                if (oa6Var != null) {
                    oa6Var.a = -1;
                }
            }
        }
        boolean z = o21.a;
        try {
            super.a0(mj2Var, wf9Var);
        } catch (Exception e) {
            lf4.g(e, true);
            am.f3(new jp1(this, (byte) 7));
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
    public final int j(wf9 wf9Var) {
        this.S = true;
        int A0 = A0(wf9Var);
        this.S = false;
        return A0;
    }

    @Override
    public final int k(wf9 wf9Var) {
        this.S = true;
        int B0 = B0(wf9Var);
        this.S = false;
        return B0;
    }

    @Override
    public final int l(wf9 wf9Var) {
        this.S = true;
        int C0 = C0(wf9Var);
        this.S = false;
        return C0;
    }

    @Override
    public final int n0(int i, mj2 mj2Var, wf9 wf9Var) {
        int i2;
        boolean z;
        int i3;
        float f;
        int b;
        int i4;
        boolean z2 = false;
        hw1 hw1Var = this.T;
        if (i < 0) {
            float f2 = hw1Var.qa;
            if (f2 != 0.0f) {
                float f3 = f2 + i;
                hw1Var.qa = f3;
                if (f3 < 0.0f) {
                    i = (int) f3;
                    hw1Var.qa = 0.0f;
                    hw1Var.A0.invalidate();
                } else {
                    i = 0;
                }
            }
        }
        int childCount = hw1Var.A0.getChildCount();
        int i5 = 0;
        while (true) {
            if (i5 < childCount) {
                View childAt = hw1Var.A0.getChildAt(i5);
                float f4 = hw1Var.R9;
                hw1Var.A0.getClass();
                int S = RecyclerView.S(childAt);
                if (hw1Var.tb) {
                    b = 0;
                } else {
                    b = hw1Var.D0.b() - 1;
                }
                if (S == b) {
                    if (childAt.getTop() - i > f4) {
                        i4 = (int) (childAt.getTop() - f4);
                    } else {
                        i4 = i;
                    }
                    i2 = super.n0(i4, mj2Var, wf9Var);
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
            i2 = super.n0(i, mj2Var, wf9Var);
        }
        if (!hw1Var.Fd.f) {
            SparseArray[] sparseArrayArr = hw1Var.o6;
            if (sparseArrayArr[0].size() <= 0 && sparseArrayArr[1].size() <= 0 && i > 0 && i2 == 0 && (((ve2.T(hw1Var.e) && !hw1Var.e.megagroup) || (hw1Var.x4 && !rjc.w(hw1Var.f))) && (i3 = hw1Var.g4) != 3 && i3 != 9 && i3 != 1 && hw1Var.A0.getScrollState() == 1)) {
                fs1 fs1Var = hw1Var.A0;
                if (!fs1Var.W1 && !fs1Var.c2 && !hw1Var.c8()) {
                    if (hw1Var.qa == 0.0f && hw1Var.sa != null) {
                        ArrayList arrayList = hw1Var.dc;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            hw1Var.sa.g((TLRPC.Chat) hw1Var.dc.get(0));
                        } else {
                            boolean z3 = hw1Var.x4;
                            ye2 ye2Var = hw1Var.sa;
                            if (z3) {
                                ye2Var.h();
                            } else {
                                ye2Var.f();
                            }
                        }
                    }
                    Animator animator = hw1Var.ta;
                    if (animator != null) {
                        animator.removeAllListeners();
                        hw1Var.ta.cancel();
                    }
                    int i6 = (hw1Var.qa > am.M(110.0f) ? 1 : (hw1Var.qa == am.M(110.0f) ? 0 : -1));
                    float f5 = hw1Var.qa;
                    if (i6 < 0) {
                        float M = f5 / am.M(110.0f);
                        f = (M * 0.45f) + ((1.0f - M) * 0.65f);
                    } else {
                        int i7 = (f5 > am.M(160.0f) ? 1 : (f5 == am.M(160.0f) ? 0 : -1));
                        f = 0.05f;
                        if (i7 < 0) {
                            float M2 = (hw1Var.qa - am.M(110.0f)) / am.M(50.0f);
                            f = (M2 * 0.05f) + ((1.0f - M2) * 0.45f);
                        }
                    }
                    float f6 = i * f;
                    hw1Var.qa += f6;
                    int i8 = (int) f6;
                    oc9 oc9Var = oc9.B;
                    if (oc9Var != null) {
                        oc9Var.r -= i8;
                        if (i8 != 0) {
                            oc9Var.u = true;
                        }
                    }
                    hw1Var.A0.invalidate();
                }
            }
        }
        int i9 = (hw1Var.qa > 0.0f ? 1 : (hw1Var.qa == 0.0f ? 0 : -1));
        fs1 fs1Var2 = hw1Var.A0;
        if (i9 == 0) {
            fs1Var2.setOverScrollMode(0);
        } else {
            fs1Var2.setOverScrollMode(2);
        }
        if (hw1Var.sa != null) {
            on0 on0Var = hw1Var.Dd;
            if (hw1Var.qa > 0.0f && hw1Var.A0.getScrollState() == 1) {
                z2 = true;
            }
            on0Var.a(z2, true);
        }
        return i2;
    }

    @Override
    public final void u0(RecyclerView recyclerView, wf9 wf9Var, int i) {
        this.T.Va = false;
        ra6 ra6Var = new ra6(recyclerView.getContext(), 0);
        ra6Var.a = i;
        v0(ra6Var);
    }

    @Override
    public final boolean x0() {
        return true;
    }

    @Override
    public final boolean z1(int i) {
        int i2;
        ca7 ca7Var;
        x97 v7;
        byte b;
        hw1 hw1Var = this.T;
        qu1 qu1Var = hw1Var.D0;
        int i3 = qu1Var.K;
        if (i >= i3 && i < qu1Var.L && (i2 = i - i3) >= 0 && i2 < qu1Var.G().size() && (v7 = hw1Var.v7((ca7Var = (ca7) hw1Var.D0.G().get(i2)))) != null) {
            ArrayList arrayList = v7.e;
            u97 d = v7.d(ca7Var);
            if (d.a != d.b && (b = d.c) == d.d && b != 0) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    u97 u97Var = (u97) arrayList.get(i4);
                    if (u97Var != d) {
                        byte b2 = u97Var.c;
                        byte b3 = d.c;
                        if (b2 <= b3 && u97Var.d >= b3) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
