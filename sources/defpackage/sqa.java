package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class sqa extends te9 {
    public final Context r;
    public final era s;

    public sqa(era eraVar, Context context) {
        this.s = eraVar;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(ye9 ye9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        tqa[] tqaVarArr = this.s.w1;
        int i2 = 1;
        if ((tqaVarArr[3].c.size() == 0 && !tqaVarArr[3].g) || i >= tqaVarArr[3].c.size()) {
            return 1;
        }
        tqa tqaVar = tqaVarArr[3];
        int size = ((ArrayList) tqaVar.d.get(tqaVar.c.get(i))).size();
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
        tqa[] tqaVarArr = this.s.w1;
        if (tqaVarArr[3].c.size() == 0 && !tqaVarArr[3].g) {
            return 5;
        }
        if (i < tqaVarArr[3].c.size()) {
            if (i != 0 && i2 == 0) {
                return 3;
            }
            return 4;
        }
        return 6;
    }

    @Override
    public final int R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sqa.R():int");
    }

    @Override
    public final View T(int i, View view) {
        era eraVar = this.s;
        tqa[] tqaVarArr = eraVar.w1;
        if (view == null) {
            view = new ab5(28, eraVar.I1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < tqaVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((ab5) view).setText(jh6.e0(((ca7) ((ArrayList) tqaVarArr[3].d.get((String) tqaVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, zf9 zf9Var) {
        tqa[] tqaVarArr = this.s.w1;
        if (tqaVarArr[3].c.size() != 0 || tqaVarArr[3].g) {
            if (i != 0 && i2 == 0) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, zf9 zf9Var) {
        boolean z;
        char c;
        era eraVar = this.s;
        tqa[] tqaVarArr = eraVar.w1;
        int i3 = zf9Var.f;
        View view = zf9Var.a;
        if (i3 != 6 && i3 != 5) {
            ArrayList arrayList = (ArrayList) tqaVarArr[3].d.get((String) tqaVarArr[3].c.get(i));
            int i4 = zf9Var.f;
            boolean z2 = false;
            if (i4 != 3) {
                if (i4 == 4) {
                    if (i != 0) {
                        i2--;
                    }
                    if ((view instanceof zma) && i2 >= 0 && i2 < arrayList.size()) {
                        zma zmaVar = (zma) view;
                        ca7 ca7Var = (ca7) arrayList.get(i2);
                        if (i2 == arrayList.size() - 1 && (i != tqaVarArr[3].c.size() - 1 || !tqaVarArr[3].g)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        zmaVar.E = z;
                        zmaVar.e();
                        zmaVar.c0 = ca7Var;
                        zmaVar.requestLayout();
                        if (eraVar.F1) {
                            SparseArray[] sparseArrayArr = eraVar.c1;
                            if (ca7.B0(ca7Var.k) == eraVar.m1) {
                                c = 0;
                            } else {
                                c = 1;
                            }
                            if (sparseArrayArr[c].indexOfKey(ca7Var.f1()) >= 0) {
                                z2 = true;
                            }
                            zmaVar.f(z2, !eraVar.e1);
                            return;
                        }
                        zmaVar.f(false, !eraVar.e1);
                        return;
                    }
                    return;
                }
                return;
            }
            ca7 ca7Var2 = (ca7) arrayList.get(0);
            if (view instanceof ab5) {
                ((ab5) view).setText(jh6.e0(ca7Var2.k.date, false));
            }
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        ab5 ab5Var;
        era eraVar = this.s;
        ewb ewbVar = eraVar.I1;
        Context context = this.r;
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    ao4 ao4Var = new ao4(context, ewbVar);
                    ao4Var.setIsSingleCell(true);
                    ao4Var.x = false;
                    ao4Var.setViewType(5);
                    ab5Var = ao4Var;
                } else {
                    vi H = era.H(3, eraVar.m1, ewbVar, context);
                    H.setLayoutParams(new lf9(-1, -1));
                    return new zf9(H);
                }
            } else {
                zma zmaVar = new zma(0, ewbVar, context);
                zmaVar.setDelegate(eraVar.Y1);
                ab5Var = zmaVar;
            }
        } else {
            ab5Var = new ab5(28, ewbVar, context);
        }
        return xz6.h(ab5Var, ab5Var, -1, -2);
    }
}
