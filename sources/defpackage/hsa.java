package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public class hsa extends if9 {
    public final Context c;
    public boolean d;
    public it2 e;
    public final nsa f;

    public hsa(nsa nsaVar, Context context) {
        this.f = nsaVar;
        this.c = context;
    }

    @Override
    public boolean D(bh9 bh9Var) {
        return false;
    }

    @Override
    public final boolean E(ag9 ag9Var) {
        int i;
        nsa nsaVar = this.f;
        if (!nsaVar.u0()) {
            if (this != nsaVar.K && nsaVar.C1(this) == -1) {
                i = nsaVar.t1;
            } else {
                i = nsaVar.p1[0];
            }
            int ceil = (int) Math.ceil(e() / i);
            if (ag9Var.getChildCount() != 0 && ag9Var.getChildAt(0).getMeasuredHeight() * ceil > ag9Var.getMeasuredHeight()) {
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
                if (i <= ((nra) arrayList.get(i2)).b) {
                    return ((nra) arrayList.get(i2)).a;
                }
            }
            return ((nra) o40.h(1, arrayList)).a;
        }
        return "";
    }

    @Override
    public final void G(ag9 ag9Var, float f, int[] iArr) {
        int i;
        int measuredHeight = ag9Var.getChildAt(0).getMeasuredHeight();
        nsa nsaVar = this.f;
        if (nsaVar.D1(this) == -1 && this != nsaVar.L) {
            int C1 = nsaVar.C1(this);
            int[] iArr2 = nsaVar.p1;
            if (C1 != -1) {
                i = iArr2[1];
            } else {
                i = iArr2[0];
            }
        } else {
            i = nsaVar.t1;
        }
        int ceil = (int) (Math.ceil(e() / i) * measuredHeight);
        int measuredHeight2 = ag9Var.getMeasuredHeight() - ag9Var.getPaddingTop();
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
    public final float H(ag9 ag9Var) {
        int i;
        nsa nsaVar = this.f;
        if (this != nsaVar.L && nsaVar.D1(this) == -1) {
            int C1 = nsaVar.C1(this);
            int[] iArr = nsaVar.p1;
            if (C1 != -1) {
                i = iArr[1];
            } else {
                i = iArr[0];
            }
        } else {
            i = nsaVar.t1;
        }
        int ceil = (int) Math.ceil(e() / i);
        if (ag9Var.getChildCount() != 0) {
            int measuredHeight = ag9Var.getChildAt(0).getMeasuredHeight();
            View childAt = ag9Var.getChildAt(0);
            int T = RecyclerView.T(childAt);
            if (T < 0) {
                return 0.0f;
            }
            return (((T / i) * measuredHeight) - (childAt.getTop() - ag9Var.getPaddingTop())) / ((ceil * measuredHeight) - (ag9Var.getMeasuredHeight() - ag9Var.getPaddingTop()));
        }
        return 0.0f;
    }

    @Override
    public void I() {
        this.f.r1(0, true);
    }

    @Override
    public final void J(ag9 ag9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < ag9Var.getChildCount(); i2++) {
                View childAt = ag9Var.getChildAt(i2);
                if (childAt instanceof qsa) {
                    i = ((qsa) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.N(0, ag9Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.d = true;
        gra R = this.f.R(0);
        if (R != null) {
            nsa.q1(R, null, false);
        }
    }

    public int L(int i) {
        return this.f.w1[0].m + i;
    }

    @Override
    public int b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hsa.b():int");
    }

    @Override
    public int d(int i) {
        csa[] csaVarArr = this.f.w1;
        if (!this.d && csaVarArr[0].c().size() == 0) {
            csa csaVar = csaVarArr[0];
            if (!csaVar.g && csaVar.l) {
                return 2;
            }
        }
        csaVarArr[0].getClass();
        csaVarArr[0].c().size();
        csaVarArr[0].getClass();
        return 0;
    }

    @Override
    public int e() {
        return this.f.w1[0].e();
    }

    @Override
    public void t(bh9 bh9Var, int i) {
        int i2;
        boolean z;
        char c;
        nsa nsaVar = this.f;
        int[] iArr = nsaVar.p1;
        csa[] csaVarArr = nsaVar.w1;
        if (bh9Var.f == 0) {
            ArrayList c2 = csaVarArr[0].c();
            int d = i - csaVarArr[0].d();
            View view = bh9Var.a;
            if (view instanceof qsa) {
                qsa qsaVar = (qsa) view;
                int messageId = qsaVar.getMessageId();
                boolean z2 = true;
                if (this == nsaVar.K) {
                    i2 = iArr[0];
                } else if (nsaVar.C1(this) != -1) {
                    i2 = iArr[1];
                } else {
                    i2 = nsaVar.t1;
                }
                if (d >= 0 && d < c2.size()) {
                    xa7 xa7Var = (xa7) c2.get(d);
                    if (xa7Var.f1() == messageId) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (nsaVar.F1) {
                        SparseArray[] sparseArrayArr = nsaVar.c1;
                        if (xa7.B0(xa7Var.k) == nsaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(xa7Var.f1()) < 0) {
                            z2 = false;
                        }
                        qsaVar.i(z2, z);
                    } else {
                        qsaVar.i(false, z);
                    }
                    qsaVar.k(i2, xa7Var, false);
                    return;
                }
                qsaVar.k(i2, null, false);
                qsaVar.i(false, false);
            }
        }
    }

    @Override
    public bh9 x(ViewGroup viewGroup, int i) {
        nsa nsaVar = this.f;
        rxb rxbVar = nsaVar.I1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            wi H = nsa.H(0, nsaVar.m1, rxbVar, context);
            H.setLayoutParams(new ng9(-1, -1));
            return new bh9(H);
        }
        if (this.e == null) {
            this.e = new it2(viewGroup.getContext(), rxbVar);
        }
        qsa qsaVar = new qsa(context, this.e, nsaVar.y1.getCurrentAccount());
        if (i == 19) {
            qsaVar.x0 = true;
        }
        qsaVar.setGradientView(nsaVar.E);
        if (nsaVar.C1(this) != -1) {
            qsaVar.e0 = true;
        }
        qsaVar.setLayoutParams(new ng9(-1, -2));
        return new bh9(qsaVar);
    }
}
