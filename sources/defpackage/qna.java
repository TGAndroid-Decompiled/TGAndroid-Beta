package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class qna extends lb9 {
    public final Context r;
    public final coa s;

    public qna(coa coaVar, Context context) {
        this.s = coaVar;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(qb9 qb9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        rna[] rnaVarArr = this.s.w1;
        int i2 = 1;
        if ((rnaVarArr[3].c.size() == 0 && !rnaVarArr[3].g) || i >= rnaVarArr[3].c.size()) {
            return 1;
        }
        rna rnaVar = rnaVarArr[3];
        int size = ((ArrayList) rnaVar.d.get(rnaVar.c.get(i))).size();
        if (i == 0) {
            i2 = 0;
        }
        return size + i2;
    }

    @Override
    public final Object O(int i, int i2) {
        return null;
    }

    @Override
    public final int P(int i, int i2) {
        rna[] rnaVarArr = this.s.w1;
        if (rnaVarArr[3].c.size() == 0 && !rnaVarArr[3].g) {
            return 5;
        }
        if (i < rnaVarArr[3].c.size()) {
            if (i != 0 && i2 == 0) {
                return 3;
            }
            return 4;
        }
        return 6;
    }

    @Override
    public final int R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qna.R():int");
    }

    @Override
    public final View T(int i, View view) {
        coa coaVar = this.s;
        rna[] rnaVarArr = coaVar.w1;
        if (view == null) {
            view = new m85(28, coaVar.I1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < rnaVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((m85) view).setText(ue6.e0(((z77) ((ArrayList) rnaVarArr[3].d.get((String) rnaVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, vc9 vc9Var) {
        rna[] rnaVarArr = this.s.w1;
        if (rnaVarArr[3].c.size() != 0 || rnaVarArr[3].g) {
            if (i != 0 && i2 == 0) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, vc9 vc9Var) {
        boolean z;
        char c;
        coa coaVar = this.s;
        rna[] rnaVarArr = coaVar.w1;
        int i3 = vc9Var.f;
        View view = vc9Var.a;
        if (i3 != 6 && i3 != 5) {
            ArrayList arrayList = (ArrayList) rnaVarArr[3].d.get((String) rnaVarArr[3].c.get(i));
            int i4 = vc9Var.f;
            boolean z2 = false;
            if (i4 != 3) {
                if (i4 == 4) {
                    if (i != 0) {
                        i2--;
                    }
                    if ((view instanceof xja) && i2 >= 0 && i2 < arrayList.size()) {
                        xja xjaVar = (xja) view;
                        z77 z77Var = (z77) arrayList.get(i2);
                        if (i2 == arrayList.size() - 1 && (i != rnaVarArr[3].c.size() - 1 || !rnaVarArr[3].g)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        xjaVar.E = z;
                        xjaVar.e();
                        xjaVar.c0 = z77Var;
                        xjaVar.requestLayout();
                        if (coaVar.F1) {
                            SparseArray[] sparseArrayArr = coaVar.c1;
                            if (z77.B0(z77Var.k) == coaVar.m1) {
                                c = 0;
                            } else {
                                c = 1;
                            }
                            if (sparseArrayArr[c].indexOfKey(z77Var.e1()) >= 0) {
                                z2 = true;
                            }
                            xjaVar.f(z2, !coaVar.e1);
                            return;
                        }
                        xjaVar.f(false, !coaVar.e1);
                        return;
                    }
                    return;
                }
                return;
            }
            z77 z77Var2 = (z77) arrayList.get(0);
            if (view instanceof m85) {
                ((m85) view).setText(ue6.e0(z77Var2.k.date, false));
            }
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        m85 m85Var;
        coa coaVar = this.s;
        vsb vsbVar = coaVar.I1;
        Context context = this.r;
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    rm4 rm4Var = new rm4(context, vsbVar);
                    rm4Var.setIsSingleCell(true);
                    rm4Var.x = false;
                    rm4Var.setViewType(5);
                    m85Var = rm4Var;
                } else {
                    bi G = coa.G(3, coaVar.m1, vsbVar, context);
                    G.setLayoutParams(new hc9(-1, -1));
                    return new vc9(G);
                }
            } else {
                xja xjaVar = new xja(0, vsbVar, context);
                xjaVar.setDelegate(coaVar.W1);
                m85Var = xjaVar;
            }
        } else {
            m85Var = new m85(28, vsbVar, context);
        }
        return rw6.h(m85Var, m85Var, -1, -2);
    }
}
