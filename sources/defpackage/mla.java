package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public class mla extends t89 {
    public final Context c;
    public boolean d;
    public ce4 e;
    public final sla f;

    public mla(sla slaVar, Context context) {
        this.f = slaVar;
        this.c = context;
    }

    @Override
    public boolean D(na9 na9Var) {
        return false;
    }

    @Override
    public final boolean E(l99 l99Var) {
        int i;
        sla slaVar = this.f;
        if (!slaVar.q0()) {
            if (this != slaVar.K && slaVar.x1(this) == -1) {
                i = slaVar.t1;
            } else {
                i = slaVar.p1[0];
            }
            int ceil = (int) Math.ceil(e() / i);
            if (l99Var.getChildCount() != 0 && l99Var.getChildAt(0).getMeasuredHeight() * ceil > l99Var.getMeasuredHeight()) {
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
                if (i <= ((ska) arrayList.get(i2)).b) {
                    return ((ska) arrayList.get(i2)).a;
                }
            }
            return ((ska) b00.g(1, arrayList)).a;
        }
        return "";
    }

    @Override
    public final void G(l99 l99Var, float f, int[] iArr) {
        int i;
        int measuredHeight = l99Var.getChildAt(0).getMeasuredHeight();
        sla slaVar = this.f;
        if (slaVar.y1(this) == -1 && this != slaVar.L) {
            int x1 = slaVar.x1(this);
            int[] iArr2 = slaVar.p1;
            if (x1 != -1) {
                i = iArr2[1];
            } else {
                i = iArr2[0];
            }
        } else {
            i = slaVar.t1;
        }
        int ceil = (int) (Math.ceil(e() / i) * measuredHeight);
        int measuredHeight2 = l99Var.getMeasuredHeight() - l99Var.getPaddingTop();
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
    public final float H(l99 l99Var) {
        int i;
        sla slaVar = this.f;
        if (this != slaVar.L && slaVar.y1(this) == -1) {
            int x1 = slaVar.x1(this);
            int[] iArr = slaVar.p1;
            if (x1 != -1) {
                i = iArr[1];
            } else {
                i = iArr[0];
            }
        } else {
            i = slaVar.t1;
        }
        int ceil = (int) Math.ceil(e() / i);
        if (l99Var.getChildCount() != 0) {
            int measuredHeight = l99Var.getChildAt(0).getMeasuredHeight();
            View childAt = l99Var.getChildAt(0);
            int S = RecyclerView.S(childAt);
            if (S < 0) {
                return 0.0f;
            }
            return (((S / i) * measuredHeight) - (childAt.getTop() - l99Var.getPaddingTop())) / ((ceil * measuredHeight) - (l99Var.getMeasuredHeight() - l99Var.getPaddingTop()));
        }
        return 0.0f;
    }

    @Override
    public void I() {
        this.f.n1(0, true);
    }

    @Override
    public final void J(l99 l99Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < l99Var.getChildCount(); i2++) {
                View childAt = l99Var.getChildAt(i2);
                if (childAt instanceof vla) {
                    i = ((vla) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.L(0, l99Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.d = true;
        nka P = this.f.P(0);
        if (P != null) {
            sla.m1(P, null, false);
        }
    }

    public int L(int i) {
        return this.f.w1[0].m + i;
    }

    @Override
    public int b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mla.b():int");
    }

    @Override
    public int d(int i) {
        hla[] hlaVarArr = this.f.w1;
        if (!this.d && hlaVarArr[0].c().size() == 0) {
            hla hlaVar = hlaVarArr[0];
            if (!hlaVar.g && hlaVar.l) {
                return 2;
            }
        }
        hlaVarArr[0].getClass();
        hlaVarArr[0].c().size();
        hlaVarArr[0].getClass();
        return 0;
    }

    @Override
    public int e() {
        return this.f.w1[0].e();
    }

    @Override
    public void t(na9 na9Var, int i) {
        int i2;
        boolean z;
        char c;
        sla slaVar = this.f;
        int[] iArr = slaVar.p1;
        hla[] hlaVarArr = slaVar.w1;
        if (na9Var.f == 0) {
            ArrayList c2 = hlaVarArr[0].c();
            int d = i - hlaVarArr[0].d();
            View view = na9Var.a;
            if (view instanceof vla) {
                vla vlaVar = (vla) view;
                int messageId = vlaVar.getMessageId();
                boolean z2 = true;
                if (this == slaVar.K) {
                    i2 = iArr[0];
                } else if (slaVar.x1(this) != -1) {
                    i2 = iArr[1];
                } else {
                    i2 = slaVar.t1;
                }
                if (d >= 0 && d < c2.size()) {
                    y57 y57Var = (y57) c2.get(d);
                    if (y57Var.e1() == messageId) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (slaVar.F1) {
                        SparseArray[] sparseArrayArr = slaVar.c1;
                        if (y57.B0(y57Var.k) == slaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(y57Var.e1()) < 0) {
                            z2 = false;
                        }
                        vlaVar.i(z2, z);
                    } else {
                        vlaVar.i(false, z);
                    }
                    vlaVar.k(i2, y57Var, false);
                    return;
                }
                vlaVar.k(i2, null, false);
                vlaVar.i(false, false);
            }
        }
    }

    @Override
    public na9 x(ViewGroup viewGroup, int i) {
        sla slaVar = this.f;
        kqb kqbVar = slaVar.I1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            bi G = sla.G(0, slaVar.m1, kqbVar, context);
            G.setLayoutParams(new z99(-1, -1));
            return new na9(G);
        }
        if (this.e == null) {
            this.e = new ce4(viewGroup.getContext(), kqbVar);
        }
        vla vlaVar = new vla(context, this.e, slaVar.y1.getCurrentAccount());
        if (i == 19) {
            vlaVar.x0 = true;
        }
        vlaVar.setGradientView(slaVar.E);
        if (slaVar.x1(this) != -1) {
            vlaVar.e0 = true;
        }
        vlaVar.setLayoutParams(new z99(-1, -2));
        return new na9(vlaVar);
    }
}
