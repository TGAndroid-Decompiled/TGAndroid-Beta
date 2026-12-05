package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public class vpa extends bd9 {
    public final Context c;
    public boolean d;
    public os2 e;
    public final bqa f;

    public vpa(bqa bqaVar, Context context) {
        this.f = bqaVar;
        this.c = context;
    }

    @Override
    public boolean D(ue9 ue9Var) {
        return false;
    }

    @Override
    public final boolean E(td9 td9Var) {
        int i;
        bqa bqaVar = this.f;
        if (!bqaVar.u0()) {
            if (this != bqaVar.K && bqaVar.C1(this) == -1) {
                i = bqaVar.t1;
            } else {
                i = bqaVar.p1[0];
            }
            int ceil = (int) Math.ceil(e() / i);
            if (td9Var.getChildCount() != 0 && td9Var.getChildAt(0).getMeasuredHeight() * ceil > td9Var.getMeasuredHeight()) {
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
                if (i <= ((bpa) arrayList.get(i2)).b) {
                    return ((bpa) arrayList.get(i2)).a;
                }
            }
            return ((bpa) a10.g(1, arrayList)).a;
        }
        return "";
    }

    @Override
    public final void G(td9 td9Var, float f, int[] iArr) {
        int i;
        int measuredHeight = td9Var.getChildAt(0).getMeasuredHeight();
        bqa bqaVar = this.f;
        if (bqaVar.D1(this) == -1 && this != bqaVar.L) {
            int C1 = bqaVar.C1(this);
            int[] iArr2 = bqaVar.p1;
            if (C1 != -1) {
                i = iArr2[1];
            } else {
                i = iArr2[0];
            }
        } else {
            i = bqaVar.t1;
        }
        int ceil = (int) (Math.ceil(e() / i) * measuredHeight);
        int measuredHeight2 = td9Var.getMeasuredHeight() - td9Var.getPaddingTop();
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
    public final float H(td9 td9Var) {
        int i;
        bqa bqaVar = this.f;
        if (this != bqaVar.L && bqaVar.D1(this) == -1) {
            int C1 = bqaVar.C1(this);
            int[] iArr = bqaVar.p1;
            if (C1 != -1) {
                i = iArr[1];
            } else {
                i = iArr[0];
            }
        } else {
            i = bqaVar.t1;
        }
        int ceil = (int) Math.ceil(e() / i);
        if (td9Var.getChildCount() != 0) {
            int measuredHeight = td9Var.getChildAt(0).getMeasuredHeight();
            View childAt = td9Var.getChildAt(0);
            int S = RecyclerView.S(childAt);
            if (S < 0) {
                return 0.0f;
            }
            return (((S / i) * measuredHeight) - (childAt.getTop() - td9Var.getPaddingTop())) / ((ceil * measuredHeight) - (td9Var.getMeasuredHeight() - td9Var.getPaddingTop()));
        }
        return 0.0f;
    }

    @Override
    public void I() {
        this.f.r1(0, true);
    }

    @Override
    public final void J(td9 td9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < td9Var.getChildCount(); i2++) {
                View childAt = td9Var.getChildAt(i2);
                if (childAt instanceof fqa) {
                    i = ((fqa) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.N(0, td9Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.d = true;
        xoa R = this.f.R(0);
        if (R != null) {
            bqa.q1(R, null, false);
        }
    }

    public int L(int i) {
        return this.f.w1[0].m + i;
    }

    @Override
    public int b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vpa.b():int");
    }

    @Override
    public int d(int i) {
        qpa[] qpaVarArr = this.f.w1;
        if (!this.d && qpaVarArr[0].c().size() == 0) {
            qpa qpaVar = qpaVarArr[0];
            if (!qpaVar.g && qpaVar.l) {
                return 2;
            }
        }
        qpaVarArr[0].getClass();
        qpaVarArr[0].c().size();
        qpaVarArr[0].getClass();
        return 0;
    }

    @Override
    public int e() {
        return this.f.w1[0].e();
    }

    @Override
    public void t(ue9 ue9Var, int i) {
        int i2;
        boolean z;
        char c;
        bqa bqaVar = this.f;
        int[] iArr = bqaVar.p1;
        qpa[] qpaVarArr = bqaVar.w1;
        if (ue9Var.f == 0) {
            ArrayList c2 = qpaVarArr[0].c();
            int d = i - qpaVarArr[0].d();
            View view = ue9Var.a;
            if (view instanceof fqa) {
                fqa fqaVar = (fqa) view;
                int messageId = fqaVar.getMessageId();
                boolean z2 = true;
                if (this == bqaVar.K) {
                    i2 = iArr[0];
                } else if (bqaVar.C1(this) != -1) {
                    i2 = iArr[1];
                } else {
                    i2 = bqaVar.t1;
                }
                if (d >= 0 && d < c2.size()) {
                    e97 e97Var = (e97) c2.get(d);
                    if (e97Var.f1() == messageId) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (bqaVar.F1) {
                        SparseArray[] sparseArrayArr = bqaVar.c1;
                        if (e97.B0(e97Var.k) == bqaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(e97Var.f1()) < 0) {
                            z2 = false;
                        }
                        fqaVar.i(z2, z);
                    } else {
                        fqaVar.i(false, z);
                    }
                    fqaVar.k(i2, e97Var, false);
                    return;
                }
                fqaVar.k(i2, null, false);
                fqaVar.i(false, false);
            }
        }
    }

    @Override
    public ue9 x(ViewGroup viewGroup, int i) {
        bqa bqaVar = this.f;
        hvb hvbVar = bqaVar.I1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            ki H = bqa.H(0, bqaVar.m1, hvbVar, context);
            H.setLayoutParams(new ge9(-1, -1));
            return new ue9(H);
        }
        if (this.e == null) {
            this.e = new os2(viewGroup.getContext(), hvbVar);
        }
        fqa fqaVar = new fqa(context, this.e, bqaVar.y1.getCurrentAccount());
        if (i == 19) {
            fqaVar.x0 = true;
        }
        fqaVar.setGradientView(bqaVar.E);
        if (bqaVar.C1(this) != -1) {
            fqaVar.e0 = true;
        }
        fqaVar.setLayoutParams(new ge9(-1, -2));
        return new ue9(fqaVar);
    }
}
