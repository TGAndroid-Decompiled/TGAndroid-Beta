package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public class isa extends kg9 {
    public final Context c;
    public boolean d;
    public us2 e;
    public final nsa f;

    public isa(nsa nsaVar, Context context) {
        this.f = nsaVar;
        this.c = context;
    }

    @Override
    public boolean D(ci9 ci9Var) {
        return false;
    }

    @Override
    public final boolean E(ch9 ch9Var) {
        int i;
        nsa nsaVar = this.f;
        if (!nsaVar.x0()) {
            int D1 = nsaVar.D1(this);
            int[] iArr = nsaVar.f1;
            if (D1 != -1) {
                i = iArr[1];
            } else {
                i = iArr[0];
            }
            int ceil = (int) Math.ceil(e() / i);
            if (ch9Var.getChildCount() != 0 && nsa.l1(ch9Var) * ceil > ch9Var.getMeasuredHeight()) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String F(int i) {
        ArrayList arrayList = this.f.i1[0].e;
        if (!arrayList.isEmpty()) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (i <= ((pra) arrayList.get(i2)).b) {
                    return ((pra) arrayList.get(i2)).a;
                }
            }
            return ((pra) h50.g(1, arrayList)).a;
        }
        return "";
    }

    @Override
    public final void G(ch9 ch9Var, float f, int[] iArr) {
        int i;
        int l1 = nsa.l1(ch9Var);
        nsa nsaVar = this.f;
        int D1 = nsaVar.D1(this);
        int[] iArr2 = nsaVar.f1;
        if (D1 != -1) {
            i = iArr2[1];
        } else {
            i = iArr2[0];
        }
        int ceil = (int) (Math.ceil(e() / i) * l1);
        int measuredHeight = ch9Var.getMeasuredHeight() - ch9Var.getPaddingTop();
        if (l1 == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
            return;
        }
        float f2 = f * (ceil - measuredHeight);
        iArr[0] = ((int) (f2 / l1)) * i;
        iArr[1] = ((int) f2) % l1;
    }

    @Override
    public final float H(ch9 ch9Var) {
        int i;
        nsa nsaVar = this.f;
        int D1 = nsaVar.D1(this);
        int[] iArr = nsaVar.f1;
        if (D1 != -1) {
            i = iArr[1];
        } else {
            i = iArr[0];
        }
        int ceil = (int) Math.ceil(e() / i);
        if (ch9Var.getChildCount() != 0) {
            int l1 = nsa.l1(ch9Var);
            View childAt = ch9Var.getChildAt(0);
            int U = RecyclerView.U(childAt);
            if (U < 0) {
                return 0.0f;
            }
            return (((U / i) * l1) - (childAt.getTop() - ch9Var.getPaddingTop())) / ((ceil * l1) - (ch9Var.getMeasuredHeight() - ch9Var.getPaddingTop()));
        }
        return 0.0f;
    }

    @Override
    public void I() {
        this.f.u1(0, true);
    }

    @Override
    public final void J(ch9 ch9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < ch9Var.getChildCount(); i2++) {
                View childAt = ch9Var.getChildAt(i2);
                if (childAt instanceof qsa) {
                    i = ((qsa) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.N(0, ch9Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.d = true;
        lra R = this.f.R(0);
        if (R != null) {
            nsa.t1(R, null, false);
        }
    }

    public int L(int i) {
        return this.f.i1[0].m + i;
    }

    @Override
    public int b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.isa.b():int");
    }

    @Override
    public int d(int i) {
        dsa[] dsaVarArr = this.f.i1;
        if (!this.d && dsaVarArr[0].a.size() == 0) {
            dsa dsaVar = dsaVarArr[0];
            if (!dsaVar.g && dsaVar.l) {
                return 2;
            }
        }
        dsa dsaVar2 = dsaVarArr[0];
        int i2 = dsaVar2.m;
        dsaVar2.a.size();
        int i3 = dsaVarArr[0].m;
        return 0;
    }

    @Override
    public int e() {
        return this.f.i1[0].c();
    }

    @Override
    public void t(ci9 ci9Var, int i) {
        int i2;
        boolean z;
        char c;
        if (ci9Var.f == 0) {
            nsa nsaVar = this.f;
            dsa dsaVar = nsaVar.i1[0];
            ArrayList arrayList = dsaVar.a;
            int i3 = i - dsaVar.m;
            View view = ci9Var.a;
            if (view instanceof qsa) {
                qsa qsaVar = (qsa) view;
                int messageId = qsaVar.getMessageId();
                int D1 = nsaVar.D1(this);
                int[] iArr = nsaVar.f1;
                boolean z2 = true;
                if (D1 != -1) {
                    i2 = iArr[1];
                } else {
                    i2 = iArr[0];
                }
                if (i3 >= 0 && i3 < arrayList.size()) {
                    dc7 dc7Var = (dc7) arrayList.get(i3);
                    if (dc7Var.j1() == messageId) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (nsaVar.r1) {
                        SparseArray[] sparseArrayArr = nsaVar.S0;
                        if (dc7.E0(dc7Var.k) == nsaVar.c1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(dc7Var.j1()) < 0) {
                            z2 = false;
                        }
                        qsaVar.j(z2, z);
                    } else {
                        qsaVar.j(false, z);
                    }
                    qsaVar.k(i2, dc7Var, false);
                    return;
                }
                qsaVar.k(i2, null, false);
                qsaVar.j(false, false);
            }
        }
    }

    @Override
    public ci9 x(ViewGroup viewGroup, int i) {
        nsa nsaVar = this.f;
        ule uleVar = nsaVar.u1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            nj G = nsa.G(0, nsaVar.c1, uleVar, context);
            G.setLayoutParams(new oh9(-1, -1));
            return new ci9(G);
        }
        if (this.e == null) {
            this.e = new us2(viewGroup.getContext(), uleVar);
        }
        qsa qsaVar = new qsa(context, this.e, nsaVar.k1.getCurrentAccount());
        qsaVar.setSpaced(true);
        if (i == 19) {
            qsaVar.A0 = true;
        }
        qsaVar.setGradientView(nsaVar.b);
        if (nsaVar.D1(this) != -1) {
            qsaVar.h0 = true;
        }
        qsaVar.setLayoutParams(new oh9(-1, -2));
        return new ci9(qsaVar);
    }
}
