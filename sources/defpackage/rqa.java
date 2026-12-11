package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class rqa extends ge9 {
    public final Context c;
    public final byte d;
    public boolean e;
    public final era f;

    public rqa(era eraVar, Context context, int i) {
        this.f = eraVar;
        this.c = context;
        this.d = i;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        return true;
    }

    @Override
    public final String F(int i) {
        ArrayList arrayList = this.f.w1[this.d].e;
        if (!arrayList.isEmpty()) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (i <= ((eqa) arrayList.get(i2)).b) {
                    return ((eqa) arrayList.get(i2)).a;
                }
            }
            return ((eqa) j10.g(1, arrayList)).a;
        }
        return "";
    }

    @Override
    public final void G(ye9 ye9Var, float f, int[] iArr) {
        int measuredHeight = ye9Var.getChildAt(0).getMeasuredHeight();
        float e = f * ((e() * measuredHeight) - (ye9Var.getMeasuredHeight() - ye9Var.getPaddingTop()));
        iArr[0] = (int) (e / measuredHeight);
        iArr[1] = ((int) e) % measuredHeight;
    }

    @Override
    public final void J(ye9 ye9Var) {
        if (this.e) {
            this.e = false;
            int i = 0;
            for (int i2 = 0; i2 < ye9Var.getChildCount() && (i = era.S(ye9Var.getChildAt(i2))) == 0; i2++) {
            }
            if (i == 0) {
                this.f.N(this.d, ye9Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.e = true;
        ypa R = this.f.R(this.d);
        if (R != null) {
            era.q1(R, null, false);
        }
    }

    @Override
    public final int b() {
        int i;
        int i2;
        tqa[] tqaVarArr = this.f.w1;
        byte b = this.d;
        tqa tqaVar = tqaVarArr[b];
        if (tqaVar.o) {
            return tqaVar.e();
        }
        if (tqaVar.a.size() == 0 && !tqaVarArr[b].g) {
            return 1;
        }
        if (tqaVarArr[b].a.size() == 0) {
            tqa tqaVar2 = tqaVarArr[b];
            boolean[] zArr = tqaVar2.i;
            if ((!zArr[0] || !zArr[1]) && tqaVar2.l) {
                return 0;
            }
        }
        if (tqaVarArr[b].e() == 0) {
            int size = tqaVarArr[b].c().size() + tqaVarArr[b].d();
            if (size != 0) {
                tqa tqaVar3 = tqaVarArr[b];
                boolean[] zArr2 = tqaVar3.i;
                if (!zArr2[0] || !zArr2[1]) {
                    boolean z = tqaVar3.r;
                    if (z) {
                        i = tqaVar3.u;
                    } else {
                        i = tqaVar3.n;
                    }
                    if (i != 0) {
                        if (z) {
                            i2 = tqaVar3.u;
                        } else {
                            i2 = tqaVar3.n;
                        }
                        return i2 + size;
                    }
                    return size + 1;
                }
                return size;
            }
            return size;
        }
        return Math.max(tqaVarArr[b].e(), tqaVarArr[b].c().size() + tqaVarArr[b].d());
    }

    @Override
    public final int d(int i) {
        tqa[] tqaVarArr = this.f.w1;
        byte b = this.d;
        if (tqaVarArr[b].c.size() == 0 && !tqaVarArr[b].g) {
            return 9;
        }
        tqa tqaVar = tqaVarArr[b];
        int i2 = tqaVar.m;
        if (i >= i2 && i < tqaVar.a.size() + i2) {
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
    public final void t(zf9 zf9Var, int i) {
        boolean z;
        char c;
        boolean z2;
        char c2;
        era eraVar = this.f;
        long j = eraVar.m1;
        SparseArray[] sparseArrayArr = eraVar.c1;
        tqa tqaVar = eraVar.w1[this.d];
        ArrayList arrayList = tqaVar.a;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        boolean z3 = false;
        if (i2 != 7) {
            if (i2 == 10 && (view instanceof rma)) {
                rma rmaVar = (rma) view;
                ca7 ca7Var = (ca7) arrayList.get(i - tqaVar.m);
                if (i != arrayList.size() - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                rmaVar.f(ca7Var, z2);
                if (eraVar.F1) {
                    if (ca7.B0(ca7Var.k) == j) {
                        c2 = 0;
                    } else {
                        c2 = 1;
                    }
                    if (sparseArrayArr[c2].indexOfKey(ca7Var.f1()) >= 0) {
                        z3 = true;
                    }
                    rmaVar.e(z3, !eraVar.e1);
                    return;
                }
                rmaVar.e(false, !eraVar.e1);
            }
        } else if (!(view instanceof wma)) {
        } else {
            wma wmaVar = (wma) view;
            ca7 ca7Var2 = (ca7) arrayList.get(i - tqaVar.m);
            if (i != arrayList.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            wmaVar.c(ca7Var2, z);
            if (eraVar.F1) {
                if (ca7.B0(ca7Var2.k) == j) {
                    c = 0;
                } else {
                    c = 1;
                }
                if (sparseArrayArr[c].indexOfKey(ca7Var2.f1()) >= 0) {
                    z3 = true;
                }
                wmaVar.b(z3, !eraVar.e1);
                return;
            }
            wmaVar.b(false, !eraVar.e1);
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        View view;
        View ek4Var;
        era eraVar = this.f;
        ao4 ao4Var = eraVar.E;
        ArrayList arrayList = eraVar.J0;
        ewb ewbVar = eraVar.I1;
        Context context = this.c;
        if (i != 7) {
            byte b = this.d;
            if (i != 8) {
                if (i != 9) {
                    if (b == 4 && !arrayList.isEmpty()) {
                        View view2 = (View) arrayList.get(0);
                        arrayList.remove(0);
                        ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                        ek4Var = view2;
                        if (viewGroup2 != null) {
                            viewGroup2.removeView(view2);
                            ek4Var = view2;
                        }
                    } else {
                        ek4Var = new ek4(this, context, ewbVar, (byte) 2);
                    }
                    rma rmaVar = (rma) ek4Var;
                    rmaVar.setGlobalGradientView(ao4Var);
                    view = ek4Var;
                    if (b == 4) {
                        eraVar.K0.add(rmaVar);
                        view = ek4Var;
                    }
                } else {
                    vi H = era.H(b, eraVar.m1, ewbVar, context);
                    H.setLayoutParams(new lf9(-1, -1));
                    return new zf9(H);
                }
            } else {
                ao4 ao4Var2 = new ao4(context, ewbVar);
                if (b == 2) {
                    ao4Var2.setViewType(4);
                } else {
                    ao4Var2.setViewType(3);
                }
                ao4Var2.x = false;
                ao4Var2.setIsSingleCell(true);
                ao4Var2.setGlobalGradientView(ao4Var);
                view = ao4Var2;
            }
        } else {
            wma wmaVar = new wma(0, ewbVar, context);
            wmaVar.setGlobalGradientView(ao4Var);
            view = wmaVar;
        }
        return xz6.h(view, view, -1, -2);
    }
}
