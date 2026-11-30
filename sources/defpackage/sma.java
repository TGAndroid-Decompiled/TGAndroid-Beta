package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public class sma extends z99 {
    public final Context c;
    public boolean d;
    public hr2 e;
    public final yma f;

    public sma(yma ymaVar, Context context) {
        this.f = ymaVar;
        this.c = context;
    }

    @Override
    public boolean D(ub9 ub9Var) {
        return false;
    }

    @Override
    public final boolean E(ra9 ra9Var) {
        int i;
        yma ymaVar = this.f;
        if (!ymaVar.q0()) {
            if (this != ymaVar.K && ymaVar.x1(this) == -1) {
                i = ymaVar.t1;
            } else {
                i = ymaVar.p1[0];
            }
            int ceil = (int) Math.ceil(e() / i);
            if (ra9Var.getChildCount() != 0 && ra9Var.getChildAt(0).getMeasuredHeight() * ceil > ra9Var.getMeasuredHeight()) {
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
                if (i <= ((yla) arrayList.get(i2)).b) {
                    return ((yla) arrayList.get(i2)).a;
                }
            }
            return ((yla) b00.g(1, arrayList)).a;
        }
        return "";
    }

    @Override
    public final void G(ra9 ra9Var, float f, int[] iArr) {
        int i;
        int measuredHeight = ra9Var.getChildAt(0).getMeasuredHeight();
        yma ymaVar = this.f;
        if (ymaVar.y1(this) == -1 && this != ymaVar.L) {
            int x1 = ymaVar.x1(this);
            int[] iArr2 = ymaVar.p1;
            if (x1 != -1) {
                i = iArr2[1];
            } else {
                i = iArr2[0];
            }
        } else {
            i = ymaVar.t1;
        }
        int ceil = (int) (Math.ceil(e() / i) * measuredHeight);
        int measuredHeight2 = ra9Var.getMeasuredHeight() - ra9Var.getPaddingTop();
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
    public final float H(ra9 ra9Var) {
        int i;
        yma ymaVar = this.f;
        if (this != ymaVar.L && ymaVar.y1(this) == -1) {
            int x1 = ymaVar.x1(this);
            int[] iArr = ymaVar.p1;
            if (x1 != -1) {
                i = iArr[1];
            } else {
                i = iArr[0];
            }
        } else {
            i = ymaVar.t1;
        }
        int ceil = (int) Math.ceil(e() / i);
        if (ra9Var.getChildCount() != 0) {
            int measuredHeight = ra9Var.getChildAt(0).getMeasuredHeight();
            View childAt = ra9Var.getChildAt(0);
            int S = RecyclerView.S(childAt);
            if (S < 0) {
                return 0.0f;
            }
            return (((S / i) * measuredHeight) - (childAt.getTop() - ra9Var.getPaddingTop())) / ((ceil * measuredHeight) - (ra9Var.getMeasuredHeight() - ra9Var.getPaddingTop()));
        }
        return 0.0f;
    }

    @Override
    public void I() {
        this.f.n1(0, true);
    }

    @Override
    public final void J(ra9 ra9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < ra9Var.getChildCount(); i2++) {
                View childAt = ra9Var.getChildAt(i2);
                if (childAt instanceof cna) {
                    i = ((cna) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.L(0, ra9Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.d = true;
        tla P = this.f.P(0);
        if (P != null) {
            yma.m1(P, null, false);
        }
    }

    public int L(int i) {
        return this.f.w1[0].m + i;
    }

    @Override
    public int b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sma.b():int");
    }

    @Override
    public int d(int i) {
        nma[] nmaVarArr = this.f.w1;
        if (!this.d && nmaVarArr[0].c().size() == 0) {
            nma nmaVar = nmaVarArr[0];
            if (!nmaVar.g && nmaVar.l) {
                return 2;
            }
        }
        nmaVarArr[0].getClass();
        nmaVarArr[0].c().size();
        nmaVarArr[0].getClass();
        return 0;
    }

    @Override
    public int e() {
        return this.f.w1[0].e();
    }

    @Override
    public void t(ub9 ub9Var, int i) {
        int i2;
        boolean z;
        char c;
        yma ymaVar = this.f;
        int[] iArr = ymaVar.p1;
        nma[] nmaVarArr = ymaVar.w1;
        if (ub9Var.f == 0) {
            ArrayList c2 = nmaVarArr[0].c();
            int d = i - nmaVarArr[0].d();
            View view = ub9Var.a;
            if (view instanceof cna) {
                cna cnaVar = (cna) view;
                int messageId = cnaVar.getMessageId();
                boolean z2 = true;
                if (this == ymaVar.K) {
                    i2 = iArr[0];
                } else if (ymaVar.x1(this) != -1) {
                    i2 = iArr[1];
                } else {
                    i2 = ymaVar.t1;
                }
                if (d >= 0 && d < c2.size()) {
                    a77 a77Var = (a77) c2.get(d);
                    if (a77Var.e1() == messageId) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (ymaVar.F1) {
                        SparseArray[] sparseArrayArr = ymaVar.c1;
                        if (a77.B0(a77Var.k) == ymaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(a77Var.e1()) < 0) {
                            z2 = false;
                        }
                        cnaVar.i(z2, z);
                    } else {
                        cnaVar.i(false, z);
                    }
                    cnaVar.k(i2, a77Var, false);
                    return;
                }
                cnaVar.k(i2, null, false);
                cnaVar.i(false, false);
            }
        }
    }

    @Override
    public ub9 x(ViewGroup viewGroup, int i) {
        yma ymaVar = this.f;
        trb trbVar = ymaVar.I1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            ci G = yma.G(0, ymaVar.m1, trbVar, context);
            G.setLayoutParams(new gb9(-1, -1));
            return new ub9(G);
        }
        if (this.e == null) {
            this.e = new hr2(viewGroup.getContext(), trbVar);
        }
        cna cnaVar = new cna(context, this.e, ymaVar.y1.getCurrentAccount());
        if (i == 19) {
            cnaVar.x0 = true;
        }
        cnaVar.setGradientView(ymaVar.E);
        if (ymaVar.x1(this) != -1) {
            cnaVar.e0 = true;
        }
        cnaVar.setLayoutParams(new gb9(-1, -2));
        return new ub9(cnaVar);
    }
}
