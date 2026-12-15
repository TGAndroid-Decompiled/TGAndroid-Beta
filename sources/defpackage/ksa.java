package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public class ksa extends lf9 {
    public final Context c;
    public boolean d;
    public it2 e;
    public final qsa f;

    public ksa(qsa qsaVar, Context context) {
        this.f = qsaVar;
        this.c = context;
    }

    @Override
    public boolean D(eh9 eh9Var) {
        return false;
    }

    @Override
    public final boolean E(dg9 dg9Var) {
        int i;
        qsa qsaVar = this.f;
        if (!qsaVar.u0()) {
            if (this != qsaVar.K && qsaVar.C1(this) == -1) {
                i = qsaVar.t1;
            } else {
                i = qsaVar.p1[0];
            }
            int ceil = (int) Math.ceil(e() / i);
            if (dg9Var.getChildCount() != 0 && dg9Var.getChildAt(0).getMeasuredHeight() * ceil > dg9Var.getMeasuredHeight()) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String F(int i) {
        ArrayList arrayList = this.f.w1[0].e;
        if (!arrayList.isEmpty()) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (i <= ((qra) arrayList.get(i2)).b) {
                    return ((qra) arrayList.get(i2)).a;
                }
            }
            return ((qra) o40.h(1, arrayList)).a;
        }
        return "";
    }

    @Override
    public final void G(dg9 dg9Var, float f, int[] iArr) {
        int i;
        int measuredHeight = dg9Var.getChildAt(0).getMeasuredHeight();
        qsa qsaVar = this.f;
        if (qsaVar.D1(this) == -1 && this != qsaVar.L) {
            int C1 = qsaVar.C1(this);
            int[] iArr2 = qsaVar.p1;
            if (C1 != -1) {
                i = iArr2[1];
            } else {
                i = iArr2[0];
            }
        } else {
            i = qsaVar.t1;
        }
        int ceil = (int) (Math.ceil(e() / i) * measuredHeight);
        int measuredHeight2 = dg9Var.getMeasuredHeight() - dg9Var.getPaddingTop();
        if (measuredHeight == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
            return;
        }
        float f2 = f * (ceil - measuredHeight2);
        iArr[0] = ((int) (f2 / measuredHeight)) * i;
        iArr[1] = ((int) f2) % measuredHeight;
    }

    @Override
    public final float H(dg9 dg9Var) {
        int i;
        qsa qsaVar = this.f;
        if (this != qsaVar.L && qsaVar.D1(this) == -1) {
            int C1 = qsaVar.C1(this);
            int[] iArr = qsaVar.p1;
            if (C1 != -1) {
                i = iArr[1];
            } else {
                i = iArr[0];
            }
        } else {
            i = qsaVar.t1;
        }
        int ceil = (int) Math.ceil(e() / i);
        if (dg9Var.getChildCount() != 0) {
            int measuredHeight = dg9Var.getChildAt(0).getMeasuredHeight();
            View childAt = dg9Var.getChildAt(0);
            int T = RecyclerView.T(childAt);
            if (T < 0) {
                return 0.0f;
            }
            return (((T / i) * measuredHeight) - (childAt.getTop() - dg9Var.getPaddingTop())) / ((ceil * measuredHeight) - (dg9Var.getMeasuredHeight() - dg9Var.getPaddingTop()));
        }
        return 0.0f;
    }

    @Override
    public void I() {
        this.f.r1(0, true);
    }

    @Override
    public final void J(dg9 dg9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < dg9Var.getChildCount(); i2++) {
                View childAt = dg9Var.getChildAt(i2);
                if (childAt instanceof tsa) {
                    i = ((tsa) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.N(0, dg9Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.d = true;
        kra R = this.f.R(0);
        if (R != null) {
            qsa.q1(R, null, false);
        }
    }

    public int L(int i) {
        return this.f.w1[0].m + i;
    }

    @Override
    public int b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ksa.b():int");
    }

    @Override
    public int d(int i) {
        fsa[] fsaVarArr = this.f.w1;
        if (!this.d && fsaVarArr[0].c().size() == 0) {
            fsa fsaVar = fsaVarArr[0];
            if (!fsaVar.g && fsaVar.l) {
                return 2;
            }
        }
        fsaVarArr[0].getClass();
        fsaVarArr[0].c().size();
        fsaVarArr[0].getClass();
        return 0;
    }

    @Override
    public int e() {
        return this.f.w1[0].e();
    }

    @Override
    public void t(eh9 eh9Var, int i) {
        int i2;
        boolean z;
        char c;
        qsa qsaVar = this.f;
        int[] iArr = qsaVar.p1;
        fsa[] fsaVarArr = qsaVar.w1;
        if (eh9Var.f == 0) {
            ArrayList c2 = fsaVarArr[0].c();
            int d = i - fsaVarArr[0].d();
            View view = eh9Var.a;
            if (view instanceof tsa) {
                tsa tsaVar = (tsa) view;
                int messageId = tsaVar.getMessageId();
                boolean z2 = true;
                if (this == qsaVar.K) {
                    i2 = iArr[0];
                } else if (qsaVar.C1(this) != -1) {
                    i2 = iArr[1];
                } else {
                    i2 = qsaVar.t1;
                }
                if (d >= 0 && d < c2.size()) {
                    ab7 ab7Var = (ab7) c2.get(d);
                    if (ab7Var.f1() == messageId) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (qsaVar.F1) {
                        SparseArray[] sparseArrayArr = qsaVar.c1;
                        if (ab7.B0(ab7Var.k) == qsaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(ab7Var.f1()) < 0) {
                            z2 = false;
                        }
                        tsaVar.i(z2, z);
                    } else {
                        tsaVar.i(false, z);
                    }
                    tsaVar.k(i2, ab7Var, false);
                    return;
                }
                tsaVar.k(i2, null, false);
                tsaVar.i(false, false);
            }
        }
    }

    @Override
    public eh9 x(ViewGroup viewGroup, int i) {
        qsa qsaVar = this.f;
        yxb yxbVar = qsaVar.I1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            wi H = qsa.H(0, qsaVar.m1, yxbVar, context);
            H.setLayoutParams(new qg9(-1, -1));
            return new eh9(H);
        }
        if (this.e == null) {
            this.e = new it2(viewGroup.getContext(), yxbVar);
        }
        tsa tsaVar = new tsa(context, this.e, qsaVar.y1.getCurrentAccount());
        if (i == 19) {
            tsaVar.x0 = true;
        }
        tsaVar.setGradientView(qsaVar.E);
        if (qsaVar.C1(this) != -1) {
            tsaVar.e0 = true;
        }
        tsaVar.setLayoutParams(new qg9(-1, -2));
        return new eh9(tsaVar);
    }
}
