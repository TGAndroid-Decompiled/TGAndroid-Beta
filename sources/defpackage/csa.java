package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class csa extends xg9 {
    public final Context r;
    public final nsa s;

    public csa(nsa nsaVar, Context context) {
        this.s = nsaVar;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(ch9 ch9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        dsa[] dsaVarArr = this.s.i1;
        int i2 = 1;
        if ((dsaVarArr[3].c.size() == 0 && !dsaVarArr[3].g) || i >= dsaVarArr[3].c.size()) {
            return 1;
        }
        dsa dsaVar = dsaVarArr[3];
        int size = ((ArrayList) dsaVar.d.get(dsaVar.c.get(i))).size();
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
        dsa[] dsaVarArr = this.s.i1;
        if (dsaVarArr[3].c.size() == 0 && !dsaVarArr[3].g) {
            return 5;
        }
        if (i < dsaVarArr[3].c.size()) {
            if (i != 0 && i2 == 0) {
                return 3;
            }
            return 4;
        }
        return 6;
    }

    @Override
    public final int R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.csa.R():int");
    }

    @Override
    public final View T(int i, View view) {
        nsa nsaVar = this.s;
        dsa[] dsaVarArr = nsaVar.i1;
        if (view == null) {
            view = new kd5(28, nsaVar.u1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < dsaVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((kd5) view).setText(fj6.e0(((dc7) ((ArrayList) dsaVarArr[3].d.get((String) dsaVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, ci9 ci9Var) {
        dsa[] dsaVarArr = this.s.i1;
        if (dsaVarArr[3].c.size() != 0 || dsaVarArr[3].g) {
            if (i != 0 && i2 == 0) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, ci9 ci9Var) {
        boolean z;
        char c;
        nsa nsaVar = this.s;
        dsa[] dsaVarArr = nsaVar.i1;
        int i3 = ci9Var.f;
        View view = ci9Var.a;
        if (i3 != 6 && i3 != 5) {
            ArrayList arrayList = (ArrayList) dsaVarArr[3].d.get((String) dsaVarArr[3].c.get(i));
            int i4 = ci9Var.f;
            boolean z2 = false;
            if (i4 != 3) {
                if (i4 == 4) {
                    if (i != 0) {
                        i2--;
                    }
                    if ((view instanceof fpa) && i2 >= 0 && i2 < arrayList.size()) {
                        fpa fpaVar = (fpa) view;
                        dc7 dc7Var = (dc7) arrayList.get(i2);
                        if (i2 == arrayList.size() - 1 && (i != dsaVarArr[3].c.size() - 1 || !dsaVarArr[3].g)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        fpaVar.H = z;
                        fpaVar.e();
                        fpaVar.f0 = dc7Var;
                        fpaVar.requestLayout();
                        if (nsaVar.r1) {
                            SparseArray[] sparseArrayArr = nsaVar.S0;
                            if (dc7.E0(dc7Var.k) == nsaVar.c1) {
                                c = 0;
                            } else {
                                c = 1;
                            }
                            if (sparseArrayArr[c].indexOfKey(dc7Var.j1()) >= 0) {
                                z2 = true;
                            }
                            fpaVar.f(z2, !nsaVar.U0);
                            return;
                        }
                        fpaVar.f(false, !nsaVar.U0);
                        return;
                    }
                    return;
                }
                return;
            }
            dc7 dc7Var2 = (dc7) arrayList.get(0);
            if (view instanceof kd5) {
                ((kd5) view).setText(fj6.e0(dc7Var2.k.date, false));
            }
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        kd5 kd5Var;
        nsa nsaVar = this.s;
        ule uleVar = nsaVar.u1;
        Context context = this.r;
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    lp4 lp4Var = new lp4(context, uleVar);
                    lp4Var.setIsSingleCell(true);
                    lp4Var.x = false;
                    lp4Var.setViewType(5);
                    kd5Var = lp4Var;
                } else {
                    nj G = nsa.G(3, nsaVar.c1, uleVar, context);
                    G.setLayoutParams(new oh9(-1, -1));
                    return new ci9(G);
                }
            } else {
                fpa fpaVar = new fpa(0, uleVar, context);
                fpaVar.setDelegate(nsaVar.J1);
                kd5Var = fpaVar;
            }
        } else {
            kd5Var = new kd5(28, uleVar, context);
        }
        return zt6.i(kd5Var, kd5Var, -1, -2);
    }
}
