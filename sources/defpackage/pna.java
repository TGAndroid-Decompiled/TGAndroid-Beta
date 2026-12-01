package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class pna extends ya9 {
    public final Context c;
    public final byte d;
    public boolean e;
    public final coa f;

    public pna(coa coaVar, Context context, int i) {
        this.f = coaVar;
        this.c = context;
        this.d = i;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        return true;
    }

    @Override
    public final String F(int i) {
        ArrayList arrayList = this.f.w1[this.d].e;
        if (!arrayList.isEmpty()) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (i <= ((bna) arrayList.get(i2)).b) {
                    return ((bna) arrayList.get(i2)).a;
                }
            }
            return ((bna) m00.g(1, arrayList)).a;
        }
        return "";
    }

    @Override
    public final void G(qb9 qb9Var, float f, int[] iArr) {
        int measuredHeight = qb9Var.getChildAt(0).getMeasuredHeight();
        float e = f * ((e() * measuredHeight) - (qb9Var.getMeasuredHeight() - qb9Var.getPaddingTop()));
        iArr[0] = (int) (e / measuredHeight);
        iArr[1] = ((int) e) % measuredHeight;
    }

    @Override
    public final void J(qb9 qb9Var) {
        if (this.e) {
            this.e = false;
            int i = 0;
            for (int i2 = 0; i2 < qb9Var.getChildCount() && (i = coa.Q(qb9Var.getChildAt(i2))) == 0; i2++) {
            }
            if (i == 0) {
                this.f.L(this.d, qb9Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.e = true;
        wma P = this.f.P(this.d);
        if (P != null) {
            coa.m1(P, null, false);
        }
    }

    @Override
    public final int b() {
        int i;
        int i2;
        rna[] rnaVarArr = this.f.w1;
        byte b = this.d;
        rna rnaVar = rnaVarArr[b];
        if (rnaVar.o) {
            return rnaVar.e();
        }
        if (rnaVar.a.size() == 0 && !rnaVarArr[b].g) {
            return 1;
        }
        if (rnaVarArr[b].a.size() == 0) {
            rna rnaVar2 = rnaVarArr[b];
            boolean[] zArr = rnaVar2.i;
            if ((!zArr[0] || !zArr[1]) && rnaVar2.l) {
                return 0;
            }
        }
        if (rnaVarArr[b].e() == 0) {
            int size = rnaVarArr[b].c().size() + rnaVarArr[b].d();
            if (size != 0) {
                rna rnaVar3 = rnaVarArr[b];
                boolean[] zArr2 = rnaVar3.i;
                if (!zArr2[0] || !zArr2[1]) {
                    boolean z = rnaVar3.r;
                    if (z) {
                        i = rnaVar3.u;
                    } else {
                        i = rnaVar3.n;
                    }
                    if (i != 0) {
                        if (z) {
                            i2 = rnaVar3.u;
                        } else {
                            i2 = rnaVar3.n;
                        }
                        return i2 + size;
                    }
                    return size + 1;
                }
                return size;
            }
            return size;
        }
        return Math.max(rnaVarArr[b].e(), rnaVarArr[b].c().size() + rnaVarArr[b].d());
    }

    @Override
    public final int d(int i) {
        rna[] rnaVarArr = this.f.w1;
        byte b = this.d;
        if (rnaVarArr[b].c.size() == 0 && !rnaVarArr[b].g) {
            return 9;
        }
        rna rnaVar = rnaVarArr[b];
        int i2 = rnaVar.m;
        if (i >= i2 && i < rnaVar.a.size() + i2) {
            if (b != 2 && b != 4) {
                return 7;
            }
            return 10;
        }
        return 8;
    }

    @Override
    public final int e() {
        return this.f.w1[this.d].e();
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        boolean z;
        char c;
        boolean z2;
        char c2;
        coa coaVar = this.f;
        long j = coaVar.m1;
        SparseArray[] sparseArrayArr = coaVar.c1;
        rna rnaVar = coaVar.w1[this.d];
        ArrayList arrayList = rnaVar.a;
        int i2 = vc9Var.f;
        View view = vc9Var.a;
        boolean z3 = false;
        if (i2 != 7) {
            if (i2 == 10 && (view instanceof qja)) {
                qja qjaVar = (qja) view;
                z77 z77Var = (z77) arrayList.get(i - rnaVar.m);
                if (i != arrayList.size() - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                qjaVar.f(z77Var, z2);
                if (coaVar.F1) {
                    if (z77.B0(z77Var.k) == j) {
                        c2 = 0;
                    } else {
                        c2 = 1;
                    }
                    if (sparseArrayArr[c2].indexOfKey(z77Var.e1()) >= 0) {
                        z3 = true;
                    }
                    qjaVar.e(z3, !coaVar.e1);
                    return;
                }
                qjaVar.e(false, !coaVar.e1);
            }
        } else if (!(view instanceof uja)) {
        } else {
            uja ujaVar = (uja) view;
            z77 z77Var2 = (z77) arrayList.get(i - rnaVar.m);
            if (i != arrayList.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            ujaVar.c(z77Var2, z);
            if (coaVar.F1) {
                if (z77.B0(z77Var2.k) == j) {
                    c = 0;
                } else {
                    c = 1;
                }
                if (sparseArrayArr[c].indexOfKey(z77Var2.e1()) >= 0) {
                    z3 = true;
                }
                ujaVar.b(z3, !coaVar.e1);
                return;
            }
            ujaVar.b(false, !coaVar.e1);
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        View view;
        View ti4Var;
        coa coaVar = this.f;
        rm4 rm4Var = coaVar.E;
        ArrayList arrayList = coaVar.J0;
        vsb vsbVar = coaVar.I1;
        Context context = this.c;
        if (i != 7) {
            byte b = this.d;
            if (i != 8) {
                if (i != 9) {
                    if (b == 4 && !arrayList.isEmpty()) {
                        View view2 = (View) arrayList.get(0);
                        arrayList.remove(0);
                        ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                        ti4Var = view2;
                        if (viewGroup2 != null) {
                            viewGroup2.removeView(view2);
                            ti4Var = view2;
                        }
                    } else {
                        ti4Var = new ti4(this, context, vsbVar, (byte) 2);
                    }
                    qja qjaVar = (qja) ti4Var;
                    qjaVar.setGlobalGradientView(rm4Var);
                    view = ti4Var;
                    if (b == 4) {
                        coaVar.K0.add(qjaVar);
                        view = ti4Var;
                    }
                } else {
                    bi G = coa.G(b, coaVar.m1, vsbVar, context);
                    G.setLayoutParams(new hc9(-1, -1));
                    return new vc9(G);
                }
            } else {
                rm4 rm4Var2 = new rm4(context, vsbVar);
                if (b == 2) {
                    rm4Var2.setViewType(4);
                } else {
                    rm4Var2.setViewType(3);
                }
                rm4Var2.x = false;
                rm4Var2.setIsSingleCell(true);
                rm4Var2.setGlobalGradientView(rm4Var);
                view = rm4Var2;
            }
        } else {
            uja ujaVar = new uja(0, vsbVar, context);
            ujaVar.setGlobalGradientView(rm4Var);
            view = ujaVar;
        }
        return rw6.h(view, view, -1, -2);
    }
}
