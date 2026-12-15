package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class esa extends yf9 {
    public final Context r;
    public final qsa s;

    public esa(qsa qsaVar, Context context) {
        this.s = qsaVar;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(dg9 dg9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        fsa[] fsaVarArr = this.s.w1;
        int i2 = 1;
        if ((fsaVarArr[3].c.size() == 0 && !fsaVarArr[3].g) || i >= fsaVarArr[3].c.size()) {
            return 1;
        }
        fsa fsaVar = fsaVarArr[3];
        int size = ((ArrayList) fsaVar.d.get(fsaVar.c.get(i))).size();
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
        fsa[] fsaVarArr = this.s.w1;
        if (fsaVarArr[3].c.size() == 0 && !fsaVarArr[3].g) {
            return 5;
        }
        if (i < fsaVarArr[3].c.size()) {
            if (i != 0 && i2 == 0) {
                return 3;
            }
            return 4;
        }
        return 6;
    }

    @Override
    public final int R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.esa.R():int");
    }

    @Override
    public final View T(int i, View view) {
        qsa qsaVar = this.s;
        fsa[] fsaVarArr = qsaVar.w1;
        if (view == null) {
            view = new ub5(28, qsaVar.I1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < fsaVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((ub5) view).setText(hi6.e0(((ab7) ((ArrayList) fsaVarArr[3].d.get((String) fsaVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, eh9 eh9Var) {
        fsa[] fsaVarArr = this.s.w1;
        if (fsaVarArr[3].c.size() != 0 || fsaVarArr[3].g) {
            if (i != 0 && i2 == 0) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, eh9 eh9Var) {
        boolean z;
        char c;
        qsa qsaVar = this.s;
        fsa[] fsaVarArr = qsaVar.w1;
        int i3 = eh9Var.f;
        View view = eh9Var.a;
        if (i3 != 6 && i3 != 5) {
            ArrayList arrayList = (ArrayList) fsaVarArr[3].d.get((String) fsaVarArr[3].c.get(i));
            int i4 = eh9Var.f;
            boolean z2 = false;
            if (i4 != 3) {
                if (i4 == 4) {
                    if (i != 0) {
                        i2--;
                    }
                    if ((view instanceof loa) && i2 >= 0 && i2 < arrayList.size()) {
                        loa loaVar = (loa) view;
                        ab7 ab7Var = (ab7) arrayList.get(i2);
                        if (i2 == arrayList.size() - 1 && (i != fsaVarArr[3].c.size() - 1 || !fsaVarArr[3].g)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        loaVar.E = z;
                        loaVar.e();
                        loaVar.c0 = ab7Var;
                        loaVar.requestLayout();
                        if (qsaVar.F1) {
                            SparseArray[] sparseArrayArr = qsaVar.c1;
                            if (ab7.B0(ab7Var.k) == qsaVar.m1) {
                                c = 0;
                            } else {
                                c = 1;
                            }
                            if (sparseArrayArr[c].indexOfKey(ab7Var.f1()) >= 0) {
                                z2 = true;
                            }
                            loaVar.f(z2, !qsaVar.e1);
                            return;
                        }
                        loaVar.f(false, !qsaVar.e1);
                        return;
                    }
                    return;
                }
                return;
            }
            ab7 ab7Var2 = (ab7) arrayList.get(0);
            if (view instanceof ub5) {
                ((ub5) view).setText(hi6.e0(ab7Var2.k.date, false));
            }
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        ub5 ub5Var;
        qsa qsaVar = this.s;
        yxb yxbVar = qsaVar.I1;
        Context context = this.r;
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    qo4 qo4Var = new qo4(context, yxbVar);
                    qo4Var.setIsSingleCell(true);
                    qo4Var.x = false;
                    qo4Var.setViewType(5);
                    ub5Var = qo4Var;
                } else {
                    wi H = qsa.H(3, qsaVar.m1, yxbVar, context);
                    H.setLayoutParams(new qg9(-1, -1));
                    return new eh9(H);
                }
            } else {
                loa loaVar = new loa(0, yxbVar, context);
                loaVar.setDelegate(qsaVar.Y1);
                ub5Var = loaVar;
            }
        } else {
            ub5Var = new ub5(28, yxbVar, context);
        }
        return d37.h(ub5Var, ub5Var, -1, -2);
    }
}
