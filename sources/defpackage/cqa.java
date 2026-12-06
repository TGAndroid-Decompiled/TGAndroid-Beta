package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class cqa extends xd9 {
    public final Context r;
    public final oqa s;

    public cqa(oqa oqaVar, Context context) {
        this.s = oqaVar;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(ce9 ce9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        dqa[] dqaVarArr = this.s.w1;
        int i2 = 1;
        if ((dqaVarArr[3].c.size() == 0 && !dqaVarArr[3].g) || i >= dqaVarArr[3].c.size()) {
            return 1;
        }
        dqa dqaVar = dqaVarArr[3];
        int size = ((ArrayList) dqaVar.d.get(dqaVar.c.get(i))).size();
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
        dqa[] dqaVarArr = this.s.w1;
        if (dqaVarArr[3].c.size() == 0 && !dqaVarArr[3].g) {
            return 5;
        }
        if (i < dqaVarArr[3].c.size()) {
            if (i != 0 && i2 == 0) {
                return 3;
            }
            return 4;
        }
        return 6;
    }

    @Override
    public final int R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cqa.R():int");
    }

    @Override
    public final View T(int i, View view) {
        oqa oqaVar = this.s;
        dqa[] dqaVarArr = oqaVar.w1;
        if (view == null) {
            view = new w95(28, oqaVar.I1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < dqaVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((w95) view).setText(fg6.e0(((k97) ((ArrayList) dqaVarArr[3].d.get((String) dqaVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, ef9 ef9Var) {
        dqa[] dqaVarArr = this.s.w1;
        if (dqaVarArr[3].c.size() != 0 || dqaVarArr[3].g) {
            if (i != 0 && i2 == 0) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, ef9 ef9Var) {
        boolean z;
        char c;
        oqa oqaVar = this.s;
        dqa[] dqaVarArr = oqaVar.w1;
        int i3 = ef9Var.f;
        View view = ef9Var.a;
        if (i3 != 6 && i3 != 5) {
            ArrayList arrayList = (ArrayList) dqaVarArr[3].d.get((String) dqaVarArr[3].c.get(i));
            int i4 = ef9Var.f;
            boolean z2 = false;
            if (i4 != 3) {
                if (i4 == 4) {
                    if (i != 0) {
                        i2--;
                    }
                    if ((view instanceof kma) && i2 >= 0 && i2 < arrayList.size()) {
                        kma kmaVar = (kma) view;
                        k97 k97Var = (k97) arrayList.get(i2);
                        if (i2 == arrayList.size() - 1 && (i != dqaVarArr[3].c.size() - 1 || !dqaVarArr[3].g)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        kmaVar.E = z;
                        kmaVar.e();
                        kmaVar.c0 = k97Var;
                        kmaVar.requestLayout();
                        if (oqaVar.F1) {
                            SparseArray[] sparseArrayArr = oqaVar.c1;
                            if (k97.B0(k97Var.k) == oqaVar.m1) {
                                c = 0;
                            } else {
                                c = 1;
                            }
                            if (sparseArrayArr[c].indexOfKey(k97Var.f1()) >= 0) {
                                z2 = true;
                            }
                            kmaVar.f(z2, !oqaVar.e1);
                            return;
                        }
                        kmaVar.f(false, !oqaVar.e1);
                        return;
                    }
                    return;
                }
                return;
            }
            k97 k97Var2 = (k97) arrayList.get(0);
            if (view instanceof w95) {
                ((w95) view).setText(fg6.e0(k97Var2.k.date, false));
            }
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        w95 w95Var;
        oqa oqaVar = this.s;
        nvb nvbVar = oqaVar.I1;
        Context context = this.r;
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    wn4 wn4Var = new wn4(context, nvbVar);
                    wn4Var.setIsSingleCell(true);
                    wn4Var.x = false;
                    wn4Var.setViewType(5);
                    w95Var = wn4Var;
                } else {
                    qi H = oqa.H(3, oqaVar.m1, nvbVar, context);
                    H.setLayoutParams(new qe9(-1, -1));
                    return new ef9(H);
                }
            } else {
                kma kmaVar = new kma(0, nvbVar, context);
                kmaVar.setDelegate(oqaVar.Y1);
                w95Var = kmaVar;
            }
        } else {
            w95Var = new w95(28, nvbVar, context);
        }
        return ez6.h(w95Var, w95Var, -1, -2);
    }
}
