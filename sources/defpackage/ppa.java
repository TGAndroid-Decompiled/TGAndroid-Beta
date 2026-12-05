package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class ppa extends od9 {
    public final Context r;
    public final bqa s;

    public ppa(bqa bqaVar, Context context) {
        this.s = bqaVar;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(td9 td9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        qpa[] qpaVarArr = this.s.w1;
        int i2 = 1;
        if ((qpaVarArr[3].c.size() == 0 && !qpaVarArr[3].g) || i >= qpaVarArr[3].c.size()) {
            return 1;
        }
        qpa qpaVar = qpaVarArr[3];
        int size = ((ArrayList) qpaVar.d.get(qpaVar.c.get(i))).size();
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
        qpa[] qpaVarArr = this.s.w1;
        if (qpaVarArr[3].c.size() == 0 && !qpaVarArr[3].g) {
            return 5;
        }
        if (i < qpaVarArr[3].c.size()) {
            if (i != 0 && i2 == 0) {
                return 3;
            }
            return 4;
        }
        return 6;
    }

    @Override
    public final int R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ppa.R():int");
    }

    @Override
    public final View T(int i, View view) {
        bqa bqaVar = this.s;
        qpa[] qpaVarArr = bqaVar.w1;
        if (view == null) {
            view = new q95(28, bqaVar.I1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < qpaVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((q95) view).setText(ag6.e0(((e97) ((ArrayList) qpaVarArr[3].d.get((String) qpaVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, ue9 ue9Var) {
        qpa[] qpaVarArr = this.s.w1;
        if (qpaVarArr[3].c.size() != 0 || qpaVarArr[3].g) {
            if (i != 0 && i2 == 0) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, ue9 ue9Var) {
        boolean z;
        char c;
        bqa bqaVar = this.s;
        qpa[] qpaVarArr = bqaVar.w1;
        int i3 = ue9Var.f;
        View view = ue9Var.a;
        if (i3 != 6 && i3 != 5) {
            ArrayList arrayList = (ArrayList) qpaVarArr[3].d.get((String) qpaVarArr[3].c.get(i));
            int i4 = ue9Var.f;
            boolean z2 = false;
            if (i4 != 3) {
                if (i4 == 4) {
                    if (i != 0) {
                        i2--;
                    }
                    if ((view instanceof yla) && i2 >= 0 && i2 < arrayList.size()) {
                        yla ylaVar = (yla) view;
                        e97 e97Var = (e97) arrayList.get(i2);
                        if (i2 == arrayList.size() - 1 && (i != qpaVarArr[3].c.size() - 1 || !qpaVarArr[3].g)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        ylaVar.E = z;
                        ylaVar.e();
                        ylaVar.c0 = e97Var;
                        ylaVar.requestLayout();
                        if (bqaVar.F1) {
                            SparseArray[] sparseArrayArr = bqaVar.c1;
                            if (e97.B0(e97Var.k) == bqaVar.m1) {
                                c = 0;
                            } else {
                                c = 1;
                            }
                            if (sparseArrayArr[c].indexOfKey(e97Var.f1()) >= 0) {
                                z2 = true;
                            }
                            ylaVar.f(z2, !bqaVar.e1);
                            return;
                        }
                        ylaVar.f(false, !bqaVar.e1);
                        return;
                    }
                    return;
                }
                return;
            }
            e97 e97Var2 = (e97) arrayList.get(0);
            if (view instanceof q95) {
                ((q95) view).setText(ag6.e0(e97Var2.k.date, false));
            }
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        q95 q95Var;
        bqa bqaVar = this.s;
        hvb hvbVar = bqaVar.I1;
        Context context = this.r;
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    vn4 vn4Var = new vn4(context, hvbVar);
                    vn4Var.setIsSingleCell(true);
                    vn4Var.x = false;
                    vn4Var.setViewType(5);
                    q95Var = vn4Var;
                } else {
                    ki H = bqa.H(3, bqaVar.m1, hvbVar, context);
                    H.setLayoutParams(new ge9(-1, -1));
                    return new ue9(H);
                }
            } else {
                yla ylaVar = new yla(0, hvbVar, context);
                ylaVar.setDelegate(bqaVar.Y1);
                q95Var = ylaVar;
            }
        } else {
            q95Var = new q95(28, hvbVar, context);
        }
        return wx6.h(q95Var, q95Var, -1, -2);
    }
}
