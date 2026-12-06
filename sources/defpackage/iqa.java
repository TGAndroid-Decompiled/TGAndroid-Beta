package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public class iqa extends kd9 {
    public final Context c;
    public boolean d;
    public ss2 e;
    public final oqa f;

    public iqa(oqa oqaVar, Context context) {
        this.f = oqaVar;
        this.c = context;
    }

    @Override
    public boolean D(ef9 ef9Var) {
        return false;
    }

    @Override
    public final boolean E(ce9 ce9Var) {
        int i;
        oqa oqaVar = this.f;
        if (!oqaVar.u0()) {
            if (this != oqaVar.K && oqaVar.C1(this) == -1) {
                i = oqaVar.t1;
            } else {
                i = oqaVar.p1[0];
            }
            int ceil = (int) Math.ceil(e() / i);
            if (ce9Var.getChildCount() != 0 && ce9Var.getChildAt(0).getMeasuredHeight() * ceil > ce9Var.getMeasuredHeight()) {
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
                if (i <= ((opa) arrayList.get(i2)).b) {
                    return ((opa) arrayList.get(i2)).a;
                }
            }
            return ((opa) f10.g(1, arrayList)).a;
        }
        return "";
    }

    @Override
    public final void G(ce9 ce9Var, float f, int[] iArr) {
        int i;
        int measuredHeight = ce9Var.getChildAt(0).getMeasuredHeight();
        oqa oqaVar = this.f;
        if (oqaVar.D1(this) == -1 && this != oqaVar.L) {
            int C1 = oqaVar.C1(this);
            int[] iArr2 = oqaVar.p1;
            if (C1 != -1) {
                i = iArr2[1];
            } else {
                i = iArr2[0];
            }
        } else {
            i = oqaVar.t1;
        }
        int ceil = (int) (Math.ceil(e() / i) * measuredHeight);
        int measuredHeight2 = ce9Var.getMeasuredHeight() - ce9Var.getPaddingTop();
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
    public final float H(ce9 ce9Var) {
        int i;
        oqa oqaVar = this.f;
        if (this != oqaVar.L && oqaVar.D1(this) == -1) {
            int C1 = oqaVar.C1(this);
            int[] iArr = oqaVar.p1;
            if (C1 != -1) {
                i = iArr[1];
            } else {
                i = iArr[0];
            }
        } else {
            i = oqaVar.t1;
        }
        int ceil = (int) Math.ceil(e() / i);
        if (ce9Var.getChildCount() != 0) {
            int measuredHeight = ce9Var.getChildAt(0).getMeasuredHeight();
            View childAt = ce9Var.getChildAt(0);
            int S = RecyclerView.S(childAt);
            if (S < 0) {
                return 0.0f;
            }
            return (((S / i) * measuredHeight) - (childAt.getTop() - ce9Var.getPaddingTop())) / ((ceil * measuredHeight) - (ce9Var.getMeasuredHeight() - ce9Var.getPaddingTop()));
        }
        return 0.0f;
    }

    @Override
    public void I() {
        this.f.r1(0, true);
    }

    @Override
    public final void J(ce9 ce9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < ce9Var.getChildCount(); i2++) {
                View childAt = ce9Var.getChildAt(i2);
                if (childAt instanceof sqa) {
                    i = ((sqa) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.N(0, ce9Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.d = true;
        jpa R = this.f.R(0);
        if (R != null) {
            oqa.q1(R, null, false);
        }
    }

    public int L(int i) {
        return this.f.w1[0].m + i;
    }

    @Override
    public int b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iqa.b():int");
    }

    @Override
    public int d(int i) {
        dqa[] dqaVarArr = this.f.w1;
        if (!this.d && dqaVarArr[0].c().size() == 0) {
            dqa dqaVar = dqaVarArr[0];
            if (!dqaVar.g && dqaVar.l) {
                return 2;
            }
        }
        dqaVarArr[0].getClass();
        dqaVarArr[0].c().size();
        dqaVarArr[0].getClass();
        return 0;
    }

    @Override
    public int e() {
        return this.f.w1[0].e();
    }

    @Override
    public void t(ef9 ef9Var, int i) {
        int i2;
        boolean z;
        char c;
        oqa oqaVar = this.f;
        int[] iArr = oqaVar.p1;
        dqa[] dqaVarArr = oqaVar.w1;
        if (ef9Var.f == 0) {
            ArrayList c2 = dqaVarArr[0].c();
            int d = i - dqaVarArr[0].d();
            View view = ef9Var.a;
            if (view instanceof sqa) {
                sqa sqaVar = (sqa) view;
                int messageId = sqaVar.getMessageId();
                boolean z2 = true;
                if (this == oqaVar.K) {
                    i2 = iArr[0];
                } else if (oqaVar.C1(this) != -1) {
                    i2 = iArr[1];
                } else {
                    i2 = oqaVar.t1;
                }
                if (d >= 0 && d < c2.size()) {
                    k97 k97Var = (k97) c2.get(d);
                    if (k97Var.f1() == messageId) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (oqaVar.F1) {
                        SparseArray[] sparseArrayArr = oqaVar.c1;
                        if (k97.B0(k97Var.k) == oqaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(k97Var.f1()) < 0) {
                            z2 = false;
                        }
                        sqaVar.i(z2, z);
                    } else {
                        sqaVar.i(false, z);
                    }
                    sqaVar.k(i2, k97Var, false);
                    return;
                }
                sqaVar.k(i2, null, false);
                sqaVar.i(false, false);
            }
        }
    }

    @Override
    public ef9 x(ViewGroup viewGroup, int i) {
        oqa oqaVar = this.f;
        nvb nvbVar = oqaVar.I1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            qi H = oqa.H(0, oqaVar.m1, nvbVar, context);
            H.setLayoutParams(new qe9(-1, -1));
            return new ef9(H);
        }
        if (this.e == null) {
            this.e = new ss2(viewGroup.getContext(), nvbVar);
        }
        sqa sqaVar = new sqa(context, this.e, oqaVar.y1.getCurrentAccount());
        if (i == 19) {
            sqaVar.x0 = true;
        }
        sqaVar.setGradientView(oqaVar.E);
        if (oqaVar.C1(this) != -1) {
            sqaVar.e0 = true;
        }
        sqaVar.setLayoutParams(new qe9(-1, -2));
        return new ef9(sqaVar);
    }
}
