package defpackage;

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class bs1 extends kc5 {
    public boolean S;
    public final zv1 T;

    public bs1(zv1 zv1Var, boolean z) {
        super(z);
        this.T = zv1Var;
    }

    @Override
    public final boolean A1(View view) {
        if (view instanceof yd2) {
            return !((yd2) view).getMessageObject().Y3();
        }
        return false;
    }

    @Override
    public final int F() {
        if (this.S) {
            return (int) this.T.T9;
        }
        return 0;
    }

    @Override
    public final int I() {
        if (this.S) {
            return (int) this.T.T9;
        }
        return E();
    }

    @Override
    public final int J() {
        if (this.S) {
            return (int) ((this.n - this.T.T9) - B());
        }
        return super.J();
    }

    @Override
    public final int W0() {
        return (int) this.T.T9;
    }

    @Override
    public final void a0(yj2 yj2Var, zi9 zi9Var) {
        yr1 yr1Var;
        iu1 iu1Var;
        int i;
        zv1 zv1Var = this.T;
        int i2 = zv1Var.Ib;
        if (i2 != 0 && zv1Var.Jb != Integer.MIN_VALUE && (yr1Var = zv1Var.B0) != null && (iu1Var = zv1Var.E0) != null && !iu1Var.O && !yr1Var.W1) {
            fc7 fc7Var = (fc7) zv1Var.H6[0].get(i2);
            if (fc7Var != null) {
                i = zv1Var.N6.indexOf(fc7Var);
            } else {
                i = -1;
            }
            if (i >= 0) {
                this.y = zv1Var.E0.K + i;
                this.A = zv1Var.Jb - zv1Var.B0.getPaddingTop();
                this.z = false;
                bc6 bc6Var = this.B;
                if (bc6Var != null) {
                    bc6Var.a = -1;
                }
            }
        }
        boolean z = l21.a;
        try {
            super.a0(yj2Var, zi9Var);
        } catch (Exception e) {
            zf4.g(e, true);
            bm.g3(new ep1(this, (byte) 7));
        }
    }

    @Override
    public final void h1(int i, int i2, boolean z) {
        if (!z) {
            i2 = (int) ((i2 - E()) + this.T.T9);
        }
        super.h1(i, i2, z);
    }

    @Override
    public final int j(zi9 zi9Var) {
        this.S = true;
        int A0 = A0(zi9Var);
        this.S = false;
        return A0;
    }

    @Override
    public final int k(zi9 zi9Var) {
        this.S = true;
        int B0 = B0(zi9Var);
        this.S = false;
        return B0;
    }

    @Override
    public final int l(zi9 zi9Var) {
        this.S = true;
        int C0 = C0(zi9Var);
        this.S = false;
        return C0;
    }

    @Override
    public final int n0(int i, yj2 yj2Var, zi9 zi9Var) {
        int i2;
        boolean z;
        int i3;
        float f;
        int b;
        int i4;
        boolean z2 = false;
        zv1 zv1Var = this.T;
        if (i < 0) {
            float f2 = zv1Var.ra;
            if (f2 != 0.0f) {
                float f3 = f2 + i;
                zv1Var.ra = f3;
                if (f3 < 0.0f) {
                    i = (int) f3;
                    zv1Var.ra = 0.0f;
                    zv1Var.B0.invalidate();
                } else {
                    i = 0;
                }
            }
        }
        int childCount = zv1Var.B0.getChildCount();
        int i5 = 0;
        while (true) {
            if (i5 < childCount) {
                View childAt = zv1Var.B0.getChildAt(i5);
                float f4 = zv1Var.T9;
                zv1Var.B0.getClass();
                int U = RecyclerView.U(childAt);
                if (zv1Var.ub) {
                    b = 0;
                } else {
                    b = zv1Var.E0.b() - 1;
                }
                if (U == b) {
                    if (childAt.getTop() - i > f4) {
                        i4 = (int) (childAt.getTop() - f4);
                    } else {
                        i4 = i;
                    }
                    i2 = super.n0(i4, yj2Var, zi9Var);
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
            i2 = super.n0(i, yj2Var, zi9Var);
        }
        if (!zv1Var.Hd.f) {
            SparseArray[] sparseArrayArr = zv1Var.p6;
            if (sparseArrayArr[0].size() <= 0 && sparseArrayArr[1].size() <= 0 && i > 0 && i2 == 0 && (((bf2.T(zv1Var.e) && !zv1Var.e.megagroup) || (zv1Var.y4 && !moc.w(zv1Var.f))) && (i3 = zv1Var.h4) != 3 && i3 != 9 && i3 != 1 && zv1Var.B0.getScrollState() == 1)) {
                yr1 yr1Var = zv1Var.B0;
                if (!yr1Var.W1 && !yr1Var.c2 && !zv1Var.a8()) {
                    if (zv1Var.ra == 0.0f && zv1Var.ta != null) {
                        ArrayList arrayList = zv1Var.fc;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            zv1Var.ta.g((TLRPC.Chat) zv1Var.fc.get(0));
                        } else {
                            boolean z3 = zv1Var.y4;
                            hf2 hf2Var = zv1Var.ta;
                            if (z3) {
                                hf2Var.h();
                            } else {
                                hf2Var.f();
                            }
                        }
                    }
                    Animator animator = zv1Var.ua;
                    if (animator != null) {
                        animator.removeAllListeners();
                        zv1Var.ua.cancel();
                    }
                    int i6 = (zv1Var.ra > bm.M(110.0f) ? 1 : (zv1Var.ra == bm.M(110.0f) ? 0 : -1));
                    float f5 = zv1Var.ra;
                    if (i6 < 0) {
                        float M = f5 / bm.M(110.0f);
                        f = (M * 0.45f) + ((1.0f - M) * 0.65f);
                    } else {
                        int i7 = (f5 > bm.M(160.0f) ? 1 : (f5 == bm.M(160.0f) ? 0 : -1));
                        f = 0.05f;
                        if (i7 < 0) {
                            float M2 = (zv1Var.ra - bm.M(110.0f)) / bm.M(50.0f);
                            f = (M2 * 0.05f) + ((1.0f - M2) * 0.45f);
                        }
                    }
                    float f6 = i * f;
                    zv1Var.ra += f6;
                    int i8 = (int) f6;
                    rf9 rf9Var = rf9.B;
                    if (rf9Var != null) {
                        rf9Var.r -= i8;
                        if (i8 != 0) {
                            rf9Var.u = true;
                        }
                    }
                    zv1Var.B0.invalidate();
                }
            }
        }
        int i9 = (zv1Var.ra > 0.0f ? 1 : (zv1Var.ra == 0.0f ? 0 : -1));
        yr1 yr1Var2 = zv1Var.B0;
        if (i9 == 0) {
            yr1Var2.setOverScrollMode(0);
        } else {
            yr1Var2.setOverScrollMode(2);
        }
        if (zv1Var.ta != null) {
            mn0 mn0Var = zv1Var.Fd;
            if (zv1Var.ra > 0.0f && zv1Var.B0.getScrollState() == 1) {
                z2 = true;
            }
            mn0Var.a(z2, true);
        }
        return i2;
    }

    @Override
    public final void u0(RecyclerView recyclerView, zi9 zi9Var, int i) {
        this.T.Wa = false;
        ec6 ec6Var = new ec6(recyclerView.getContext(), 0);
        ec6Var.a = i;
        v0(ec6Var);
    }

    @Override
    public final boolean x0() {
        return true;
    }

    @Override
    public final boolean z1(int i) {
        int i2;
        fc7 fc7Var;
        ac7 s7;
        byte b;
        zv1 zv1Var = this.T;
        iu1 iu1Var = zv1Var.E0;
        int i3 = iu1Var.K;
        if (i >= i3 && i < iu1Var.L && (i2 = i - i3) >= 0 && i2 < iu1Var.G().size() && (s7 = zv1Var.s7((fc7Var = (fc7) zv1Var.E0.G().get(i2)))) != null) {
            ArrayList arrayList = s7.e;
            xb7 e = s7.e(fc7Var);
            if (e.a != e.b && (b = e.c) == e.d && b != 0) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    xb7 xb7Var = (xb7) arrayList.get(i4);
                    if (xb7Var != e) {
                        byte b2 = xb7Var.c;
                        byte b3 = e.c;
                        if (b2 <= b3 && xb7Var.d >= b3) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
