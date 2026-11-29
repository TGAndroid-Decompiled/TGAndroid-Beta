package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class nla extends p99 {
    public final Context r;
    public final zla s;

    public nla(zla zlaVar, Context context) {
        this.s = zlaVar;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(u99 u99Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        ola[] olaVarArr = this.s.w1;
        int i2 = 1;
        if ((olaVarArr[3].c.size() == 0 && !olaVarArr[3].g) || i >= olaVarArr[3].c.size()) {
            return 1;
        }
        ola olaVar = olaVarArr[3];
        int size = ((ArrayList) olaVar.d.get(olaVar.c.get(i))).size();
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
        ola[] olaVarArr = this.s.w1;
        if (olaVarArr[3].c.size() == 0 && !olaVarArr[3].g) {
            return 5;
        }
        if (i < olaVarArr[3].c.size()) {
            if (i != 0 && i2 == 0) {
                return 3;
            }
            return 4;
        }
        return 6;
    }

    @Override
    public final int R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nla.R():int");
    }

    @Override
    public final View T(int i, View view) {
        zla zlaVar = this.s;
        ola[] olaVarArr = zlaVar.w1;
        if (view == null) {
            view = new h75(28, zlaVar.I1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < olaVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((h75) view).setText(nd6.e0(((s67) ((ArrayList) olaVarArr[3].d.get((String) olaVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, xa9 xa9Var) {
        ola[] olaVarArr = this.s.w1;
        if (olaVarArr[3].c.size() != 0 || olaVarArr[3].g) {
            if (i != 0 && i2 == 0) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, xa9 xa9Var) {
        boolean z;
        char c;
        zla zlaVar = this.s;
        ola[] olaVarArr = zlaVar.w1;
        int i3 = xa9Var.f;
        View view = xa9Var.a;
        if (i3 != 6 && i3 != 5) {
            ArrayList arrayList = (ArrayList) olaVarArr[3].d.get((String) olaVarArr[3].c.get(i));
            int i4 = xa9Var.f;
            boolean z2 = false;
            if (i4 != 3) {
                if (i4 == 4) {
                    if (i != 0) {
                        i2--;
                    }
                    if ((view instanceof wha) && i2 >= 0 && i2 < arrayList.size()) {
                        wha whaVar = (wha) view;
                        s67 s67Var = (s67) arrayList.get(i2);
                        if (i2 == arrayList.size() - 1 && (i != olaVarArr[3].c.size() - 1 || !olaVarArr[3].g)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        whaVar.E = z;
                        whaVar.e();
                        whaVar.c0 = s67Var;
                        whaVar.requestLayout();
                        if (zlaVar.F1) {
                            SparseArray[] sparseArrayArr = zlaVar.c1;
                            if (s67.B0(s67Var.k) == zlaVar.m1) {
                                c = 0;
                            } else {
                                c = 1;
                            }
                            if (sparseArrayArr[c].indexOfKey(s67Var.e1()) >= 0) {
                                z2 = true;
                            }
                            whaVar.f(z2, !zlaVar.e1);
                            return;
                        }
                        whaVar.f(false, !zlaVar.e1);
                        return;
                    }
                    return;
                }
                return;
            }
            s67 s67Var2 = (s67) arrayList.get(0);
            if (view instanceof h75) {
                ((h75) view).setText(nd6.e0(s67Var2.k.date, false));
            }
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        h75 h75Var;
        zla zlaVar = this.s;
        wqb wqbVar = zlaVar.I1;
        Context context = this.r;
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    xl4 xl4Var = new xl4(context, wqbVar);
                    xl4Var.setIsSingleCell(true);
                    xl4Var.x = false;
                    xl4Var.setViewType(5);
                    h75Var = xl4Var;
                } else {
                    cj G = zla.G(3, zlaVar.m1, wqbVar, context);
                    G.setLayoutParams(new ja9(-1, -1));
                    return new xa9(G);
                }
            } else {
                wha whaVar = new wha(0, wqbVar, context);
                whaVar.setDelegate(zlaVar.W1);
                h75Var = whaVar;
            }
        } else {
            h75Var = new h75(28, wqbVar, context);
        }
        return ow6.h(h75Var, h75Var, -1, -2);
    }
}
