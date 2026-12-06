package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class bqa extends kd9 {
    public final Context c;
    public final byte d;
    public boolean e;
    public final oqa f;

    public bqa(oqa oqaVar, Context context, int i) {
        this.f = oqaVar;
        this.c = context;
        this.d = i;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        return true;
    }

    @Override
    public final String F(int i) {
        ArrayList arrayList = this.f.w1[this.d].e;
        if (!arrayList.isEmpty()) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (i <= ((opa) arrayList.get(i2)).b) {
                    return ((opa) arrayList.get(i2)).a;
                }
            }
            return ((opa) f10.g(1, arrayList)).a;
        }
        return "";
    }

    @Override
    public final void G(ce9 ce9Var, float f, int[] iArr) {
        int measuredHeight = ce9Var.getChildAt(0).getMeasuredHeight();
        float e = f * ((e() * measuredHeight) - (ce9Var.getMeasuredHeight() - ce9Var.getPaddingTop()));
        iArr[0] = (int) (e / measuredHeight);
        iArr[1] = ((int) e) % measuredHeight;
    }

    @Override
    public final void J(ce9 ce9Var) {
        if (this.e) {
            this.e = false;
            int i = 0;
            for (int i2 = 0; i2 < ce9Var.getChildCount() && (i = oqa.S(ce9Var.getChildAt(i2))) == 0; i2++) {
            }
            if (i == 0) {
                this.f.N(this.d, ce9Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.e = true;
        jpa R = this.f.R(this.d);
        if (R != null) {
            oqa.q1(R, null, false);
        }
    }

    @Override
    public final int b() {
        int i;
        int i2;
        dqa[] dqaVarArr = this.f.w1;
        byte b = this.d;
        dqa dqaVar = dqaVarArr[b];
        if (dqaVar.o) {
            return dqaVar.e();
        }
        if (dqaVar.a.size() == 0 && !dqaVarArr[b].g) {
            return 1;
        }
        if (dqaVarArr[b].a.size() == 0) {
            dqa dqaVar2 = dqaVarArr[b];
            boolean[] zArr = dqaVar2.i;
            if ((!zArr[0] || !zArr[1]) && dqaVar2.l) {
                return 0;
            }
        }
        if (dqaVarArr[b].e() == 0) {
            int size = dqaVarArr[b].c().size() + dqaVarArr[b].d();
            if (size != 0) {
                dqa dqaVar3 = dqaVarArr[b];
                boolean[] zArr2 = dqaVar3.i;
                if (!zArr2[0] || !zArr2[1]) {
                    boolean z = dqaVar3.r;
                    if (z) {
                        i = dqaVar3.u;
                    } else {
                        i = dqaVar3.n;
                    }
                    if (i != 0) {
                        if (z) {
                            i2 = dqaVar3.u;
                        } else {
                            i2 = dqaVar3.n;
                        }
                        return i2 + size;
                    }
                    return size + 1;
                }
                return size;
            }
            return size;
        }
        return Math.max(dqaVarArr[b].e(), dqaVarArr[b].c().size() + dqaVarArr[b].d());
    }

    @Override
    public final int d(int i) {
        dqa[] dqaVarArr = this.f.w1;
        byte b = this.d;
        if (dqaVarArr[b].c.size() == 0 && !dqaVarArr[b].g) {
            return 9;
        }
        dqa dqaVar = dqaVarArr[b];
        int i2 = dqaVar.m;
        if (i >= i2 && i < dqaVar.a.size() + i2) {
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
    public final void t(ef9 ef9Var, int i) {
        boolean z;
        char c;
        boolean z2;
        char c2;
        oqa oqaVar = this.f;
        long j = oqaVar.m1;
        SparseArray[] sparseArrayArr = oqaVar.c1;
        dqa dqaVar = oqaVar.w1[this.d];
        ArrayList arrayList = dqaVar.a;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        boolean z3 = false;
        if (i2 != 7) {
            if (i2 == 10 && (view instanceof cma)) {
                cma cmaVar = (cma) view;
                k97 k97Var = (k97) arrayList.get(i - dqaVar.m);
                if (i != arrayList.size() - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                cmaVar.f(k97Var, z2);
                if (oqaVar.F1) {
                    if (k97.B0(k97Var.k) == j) {
                        c2 = 0;
                    } else {
                        c2 = 1;
                    }
                    if (sparseArrayArr[c2].indexOfKey(k97Var.f1()) >= 0) {
                        z3 = true;
                    }
                    cmaVar.e(z3, !oqaVar.e1);
                    return;
                }
                cmaVar.e(false, !oqaVar.e1);
            }
        } else if (!(view instanceof hma)) {
        } else {
            hma hmaVar = (hma) view;
            k97 k97Var2 = (k97) arrayList.get(i - dqaVar.m);
            if (i != arrayList.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            hmaVar.c(k97Var2, z);
            if (oqaVar.F1) {
                if (k97.B0(k97Var2.k) == j) {
                    c = 0;
                } else {
                    c = 1;
                }
                if (sparseArrayArr[c].indexOfKey(k97Var2.f1()) >= 0) {
                    z3 = true;
                }
                hmaVar.b(z3, !oqaVar.e1);
                return;
            }
            hmaVar.b(false, !oqaVar.e1);
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        View view;
        View ak4Var;
        oqa oqaVar = this.f;
        wn4 wn4Var = oqaVar.E;
        ArrayList arrayList = oqaVar.J0;
        nvb nvbVar = oqaVar.I1;
        Context context = this.c;
        if (i != 7) {
            byte b = this.d;
            if (i != 8) {
                if (i != 9) {
                    if (b == 4 && !arrayList.isEmpty()) {
                        View view2 = (View) arrayList.get(0);
                        arrayList.remove(0);
                        ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                        ak4Var = view2;
                        if (viewGroup2 != null) {
                            viewGroup2.removeView(view2);
                            ak4Var = view2;
                        }
                    } else {
                        ak4Var = new ak4(this, context, nvbVar, (byte) 2);
                    }
                    cma cmaVar = (cma) ak4Var;
                    cmaVar.setGlobalGradientView(wn4Var);
                    view = ak4Var;
                    if (b == 4) {
                        oqaVar.K0.add(cmaVar);
                        view = ak4Var;
                    }
                } else {
                    qi H = oqa.H(b, oqaVar.m1, nvbVar, context);
                    H.setLayoutParams(new qe9(-1, -1));
                    return new ef9(H);
                }
            } else {
                wn4 wn4Var2 = new wn4(context, nvbVar);
                if (b == 2) {
                    wn4Var2.setViewType(4);
                } else {
                    wn4Var2.setViewType(3);
                }
                wn4Var2.x = false;
                wn4Var2.setIsSingleCell(true);
                wn4Var2.setGlobalGradientView(wn4Var);
                view = wn4Var2;
            }
        } else {
            hma hmaVar = new hma(0, nvbVar, context);
            hmaVar.setGlobalGradientView(wn4Var);
            view = hmaVar;
        }
        return ez6.h(view, view, -1, -2);
    }
}
