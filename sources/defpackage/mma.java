package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class mma extends ma9 {
    public final Context r;
    public final yma s;

    public mma(yma ymaVar, Context context) {
        this.s = ymaVar;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(ra9 ra9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        nma[] nmaVarArr = this.s.w1;
        int i2 = 1;
        if ((nmaVarArr[3].c.size() == 0 && !nmaVarArr[3].g) || i >= nmaVarArr[3].c.size()) {
            return 1;
        }
        nma nmaVar = nmaVarArr[3];
        int size = ((ArrayList) nmaVar.d.get(nmaVar.c.get(i))).size();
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
        nma[] nmaVarArr = this.s.w1;
        if (nmaVarArr[3].c.size() == 0 && !nmaVarArr[3].g) {
            return 5;
        }
        if (i < nmaVarArr[3].c.size()) {
            if (i != 0 && i2 == 0) {
                return 3;
            }
            return 4;
        }
        return 6;
    }

    @Override
    public final int R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mma.R():int");
    }

    @Override
    public final View T(int i, View view) {
        yma ymaVar = this.s;
        nma[] nmaVarArr = ymaVar.w1;
        if (view == null) {
            view = new p75(28, ymaVar.I1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < nmaVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((p75) view).setText(xd6.e0(((a77) ((ArrayList) nmaVarArr[3].d.get((String) nmaVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, ub9 ub9Var) {
        nma[] nmaVarArr = this.s.w1;
        if (nmaVarArr[3].c.size() != 0 || nmaVarArr[3].g) {
            if (i != 0 && i2 == 0) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, ub9 ub9Var) {
        boolean z;
        char c;
        yma ymaVar = this.s;
        nma[] nmaVarArr = ymaVar.w1;
        int i3 = ub9Var.f;
        View view = ub9Var.a;
        if (i3 != 6 && i3 != 5) {
            ArrayList arrayList = (ArrayList) nmaVarArr[3].d.get((String) nmaVarArr[3].c.get(i));
            int i4 = ub9Var.f;
            boolean z2 = false;
            if (i4 != 3) {
                if (i4 == 4) {
                    if (i != 0) {
                        i2--;
                    }
                    if ((view instanceof via) && i2 >= 0 && i2 < arrayList.size()) {
                        via viaVar = (via) view;
                        a77 a77Var = (a77) arrayList.get(i2);
                        if (i2 == arrayList.size() - 1 && (i != nmaVarArr[3].c.size() - 1 || !nmaVarArr[3].g)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        viaVar.E = z;
                        viaVar.e();
                        viaVar.c0 = a77Var;
                        viaVar.requestLayout();
                        if (ymaVar.F1) {
                            SparseArray[] sparseArrayArr = ymaVar.c1;
                            if (a77.B0(a77Var.k) == ymaVar.m1) {
                                c = 0;
                            } else {
                                c = 1;
                            }
                            if (sparseArrayArr[c].indexOfKey(a77Var.e1()) >= 0) {
                                z2 = true;
                            }
                            viaVar.f(z2, !ymaVar.e1);
                            return;
                        }
                        viaVar.f(false, !ymaVar.e1);
                        return;
                    }
                    return;
                }
                return;
            }
            a77 a77Var2 = (a77) arrayList.get(0);
            if (view instanceof p75) {
                ((p75) view).setText(xd6.e0(a77Var2.k.date, false));
            }
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        p75 p75Var;
        yma ymaVar = this.s;
        trb trbVar = ymaVar.I1;
        Context context = this.r;
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    ul4 ul4Var = new ul4(context, trbVar);
                    ul4Var.setIsSingleCell(true);
                    ul4Var.x = false;
                    ul4Var.setViewType(5);
                    p75Var = ul4Var;
                } else {
                    ci G = yma.G(3, ymaVar.m1, trbVar, context);
                    G.setLayoutParams(new gb9(-1, -1));
                    return new ub9(G);
                }
            } else {
                via viaVar = new via(0, trbVar, context);
                viaVar.setDelegate(ymaVar.W1);
                p75Var = viaVar;
            }
        } else {
            p75Var = new p75(28, trbVar, context);
        }
        return uv6.h(p75Var, p75Var, -1, -2);
    }
}
