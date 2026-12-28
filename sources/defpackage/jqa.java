package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class jqa extends ff9 {
    public final Context r;
    public final uqa s;

    public jqa(uqa uqaVar, Context context) {
        this.s = uqaVar;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(kf9 kf9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        kqa[] kqaVarArr = this.s.i1;
        int i2 = 1;
        if ((kqaVarArr[3].c.size() == 0 && !kqaVarArr[3].g) || i >= kqaVarArr[3].c.size()) {
            return 1;
        }
        kqa kqaVar = kqaVarArr[3];
        int size = ((ArrayList) kqaVar.d.get(kqaVar.c.get(i))).size();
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
        kqa[] kqaVarArr = this.s.i1;
        if (kqaVarArr[3].c.size() == 0 && !kqaVarArr[3].g) {
            return 5;
        }
        if (i < kqaVarArr[3].c.size()) {
            if (i != 0 && i2 == 0) {
                return 3;
            }
            return 4;
        }
        return 6;
    }

    @Override
    public final int R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jqa.R():int");
    }

    @Override
    public final View T(int i, View view) {
        uqa uqaVar = this.s;
        kqa[] kqaVarArr = uqaVar.i1;
        if (view == null) {
            view = new id5(28, uqaVar.u1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < kqaVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((id5) view).setText(ki6.e0(((xa7) ((ArrayList) kqaVarArr[3].d.get((String) kqaVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, kg9 kg9Var) {
        kqa[] kqaVarArr = this.s.i1;
        if (kqaVarArr[3].c.size() != 0 || kqaVarArr[3].g) {
            if (i != 0 && i2 == 0) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, kg9 kg9Var) {
        boolean z;
        char c;
        uqa uqaVar = this.s;
        kqa[] kqaVarArr = uqaVar.i1;
        int i3 = kg9Var.f;
        View view = kg9Var.a;
        if (i3 != 6 && i3 != 5) {
            ArrayList arrayList = (ArrayList) kqaVarArr[3].d.get((String) kqaVarArr[3].c.get(i));
            int i4 = kg9Var.f;
            boolean z2 = false;
            if (i4 != 3) {
                if (i4 == 4) {
                    if (i != 0) {
                        i2--;
                    }
                    if ((view instanceof kna) && i2 >= 0 && i2 < arrayList.size()) {
                        kna knaVar = (kna) view;
                        xa7 xa7Var = (xa7) arrayList.get(i2);
                        if (i2 == arrayList.size() - 1 && (i != kqaVarArr[3].c.size() - 1 || !kqaVarArr[3].g)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        knaVar.H = z;
                        knaVar.e();
                        knaVar.f0 = xa7Var;
                        knaVar.requestLayout();
                        if (uqaVar.r1) {
                            SparseArray[] sparseArrayArr = uqaVar.S0;
                            if (xa7.E0(xa7Var.k) == uqaVar.c1) {
                                c = 0;
                            } else {
                                c = 1;
                            }
                            if (sparseArrayArr[c].indexOfKey(xa7Var.j1()) >= 0) {
                                z2 = true;
                            }
                            knaVar.f(z2, !uqaVar.U0);
                            return;
                        }
                        knaVar.f(false, !uqaVar.U0);
                        return;
                    }
                    return;
                }
                return;
            }
            xa7 xa7Var2 = (xa7) arrayList.get(0);
            if (view instanceof id5) {
                ((id5) view).setText(ki6.e0(xa7Var2.k.date, false));
            }
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        id5 id5Var;
        uqa uqaVar = this.s;
        wie wieVar = uqaVar.u1;
        Context context = this.r;
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    kp4 kp4Var = new kp4(context, wieVar);
                    kp4Var.setIsSingleCell(true);
                    kp4Var.x = false;
                    kp4Var.setViewType(5);
                    id5Var = kp4Var;
                } else {
                    nj G = uqa.G(3, uqaVar.c1, wieVar, context);
                    G.setLayoutParams(new wf9(-1, -1));
                    return new kg9(G);
                }
            } else {
                kna knaVar = new kna(0, wieVar, context);
                knaVar.setDelegate(uqaVar.J1);
                id5Var = knaVar;
            }
        } else {
            id5Var = new id5(28, wieVar, context);
        }
        return ss6.i(id5Var, id5Var, -1, -2);
    }
}
