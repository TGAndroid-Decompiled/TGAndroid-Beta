package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class sna extends ob9 {
    public final Context r;
    public final eoa s;

    public sna(eoa eoaVar, Context context) {
        this.s = eoaVar;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(tb9 tb9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        tna[] tnaVarArr = this.s.w1;
        int i2 = 1;
        if ((tnaVarArr[3].c.size() == 0 && !tnaVarArr[3].g) || i >= tnaVarArr[3].c.size()) {
            return 1;
        }
        tna tnaVar = tnaVarArr[3];
        int size = ((ArrayList) tnaVar.d.get(tnaVar.c.get(i))).size();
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
        tna[] tnaVarArr = this.s.w1;
        if (tnaVarArr[3].c.size() == 0 && !tnaVarArr[3].g) {
            return 5;
        }
        if (i < tnaVarArr[3].c.size()) {
            if (i != 0 && i2 == 0) {
                return 3;
            }
            return 4;
        }
        return 6;
    }

    @Override
    public final int R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sna.R():int");
    }

    @Override
    public final View T(int i, View view) {
        eoa eoaVar = this.s;
        tna[] tnaVarArr = eoaVar.w1;
        if (view == null) {
            view = new n85(28, eoaVar.I1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < tnaVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((n85) view).setText(ve6.e0(((a87) ((ArrayList) tnaVarArr[3].d.get((String) tnaVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, yc9 yc9Var) {
        tna[] tnaVarArr = this.s.w1;
        if (tnaVarArr[3].c.size() != 0 || tnaVarArr[3].g) {
            if (i != 0 && i2 == 0) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, yc9 yc9Var) {
        boolean z;
        char c;
        eoa eoaVar = this.s;
        tna[] tnaVarArr = eoaVar.w1;
        int i3 = yc9Var.f;
        View view = yc9Var.a;
        if (i3 != 6 && i3 != 5) {
            ArrayList arrayList = (ArrayList) tnaVarArr[3].d.get((String) tnaVarArr[3].c.get(i));
            int i4 = yc9Var.f;
            boolean z2 = false;
            if (i4 != 3) {
                if (i4 == 4) {
                    if (i != 0) {
                        i2--;
                    }
                    if ((view instanceof aka) && i2 >= 0 && i2 < arrayList.size()) {
                        aka akaVar = (aka) view;
                        a87 a87Var = (a87) arrayList.get(i2);
                        if (i2 == arrayList.size() - 1 && (i != tnaVarArr[3].c.size() - 1 || !tnaVarArr[3].g)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        akaVar.E = z;
                        akaVar.e();
                        akaVar.c0 = a87Var;
                        akaVar.requestLayout();
                        if (eoaVar.F1) {
                            SparseArray[] sparseArrayArr = eoaVar.c1;
                            if (a87.B0(a87Var.k) == eoaVar.m1) {
                                c = 0;
                            } else {
                                c = 1;
                            }
                            if (sparseArrayArr[c].indexOfKey(a87Var.e1()) >= 0) {
                                z2 = true;
                            }
                            akaVar.f(z2, !eoaVar.e1);
                            return;
                        }
                        akaVar.f(false, !eoaVar.e1);
                        return;
                    }
                    return;
                }
                return;
            }
            a87 a87Var2 = (a87) arrayList.get(0);
            if (view instanceof n85) {
                ((n85) view).setText(ve6.e0(a87Var2.k.date, false));
            }
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        n85 n85Var;
        eoa eoaVar = this.s;
        ysb ysbVar = eoaVar.I1;
        Context context = this.r;
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    sm4 sm4Var = new sm4(context, ysbVar);
                    sm4Var.setIsSingleCell(true);
                    sm4Var.x = false;
                    sm4Var.setViewType(5);
                    n85Var = sm4Var;
                } else {
                    bi G = eoa.G(3, eoaVar.m1, ysbVar, context);
                    G.setLayoutParams(new kc9(-1, -1));
                    return new yc9(G);
                }
            } else {
                aka akaVar = new aka(0, ysbVar, context);
                akaVar.setDelegate(eoaVar.W1);
                n85Var = akaVar;
            }
        } else {
            n85Var = new n85(28, ysbVar, context);
        }
        return sw6.h(n85Var, n85Var, -1, -2);
    }
}
