package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class jla extends mb9 {
    public final Context r;
    public final tla s;

    public jla(tla tlaVar, Context context) {
        this.s = tlaVar;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(rb9 rb9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        kla[] klaVarArr = this.s.i1;
        int i2 = 1;
        if ((klaVarArr[3].c.size() == 0 && !klaVarArr[3].g) || i >= klaVarArr[3].c.size()) {
            return 1;
        }
        kla klaVar = klaVarArr[3];
        int size = ((ArrayList) klaVar.d.get(klaVar.c.get(i))).size();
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
        kla[] klaVarArr = this.s.i1;
        if (klaVarArr[3].c.size() == 0 && !klaVarArr[3].g) {
            return 5;
        }
        if (i < klaVarArr[3].c.size()) {
            if (i != 0 && i2 == 0) {
                return 3;
            }
            return 4;
        }
        return 6;
    }

    @Override
    public final int R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jla.R():int");
    }

    @Override
    public final View T(int i, View view) {
        tla tlaVar = this.s;
        kla[] klaVarArr = tlaVar.i1;
        if (view == null) {
            view = new qa5(28, tlaVar.u1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < klaVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((qa5) view).setText(rf6.e0(((z77) ((ArrayList) klaVarArr[3].d.get((String) klaVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, rc9 rc9Var) {
        kla[] klaVarArr = this.s.i1;
        if (klaVarArr[3].c.size() != 0 || klaVarArr[3].g) {
            if (i != 0 && i2 == 0) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, rc9 rc9Var) {
        boolean z;
        char c;
        tla tlaVar = this.s;
        kla[] klaVarArr = tlaVar.i1;
        int i3 = rc9Var.f;
        View view = rc9Var.a;
        if (i3 != 6 && i3 != 5) {
            ArrayList arrayList = (ArrayList) klaVarArr[3].d.get((String) klaVarArr[3].c.get(i));
            int i4 = rc9Var.f;
            boolean z2 = false;
            if (i4 != 3) {
                if (i4 == 4) {
                    if (i != 0) {
                        i2--;
                    }
                    if ((view instanceof tia) && i2 >= 0 && i2 < arrayList.size()) {
                        tia tiaVar = (tia) view;
                        z77 z77Var = (z77) arrayList.get(i2);
                        if (i2 == arrayList.size() - 1 && (i != klaVarArr[3].c.size() - 1 || !klaVarArr[3].g)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        tiaVar.H = z;
                        tiaVar.e();
                        tiaVar.f0 = z77Var;
                        tiaVar.requestLayout();
                        if (tlaVar.r1) {
                            SparseArray[] sparseArrayArr = tlaVar.S0;
                            if (z77.E0(z77Var.k) == tlaVar.c1) {
                                c = 0;
                            } else {
                                c = 1;
                            }
                            if (sparseArrayArr[c].indexOfKey(z77Var.j1()) >= 0) {
                                z2 = true;
                            }
                            tiaVar.f(z2, !tlaVar.U0);
                            return;
                        }
                        tiaVar.f(false, !tlaVar.U0);
                        return;
                    }
                    return;
                }
                return;
            }
            z77 z77Var2 = (z77) arrayList.get(0);
            if (view instanceof qa5) {
                ((qa5) view).setText(rf6.e0(z77Var2.k.date, false));
            }
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        qa5 qa5Var;
        tla tlaVar = this.s;
        wue wueVar = tlaVar.u1;
        Context context = this.r;
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    zm4 zm4Var = new zm4(context, wueVar);
                    zm4Var.setIsSingleCell(true);
                    zm4Var.x = false;
                    zm4Var.setViewType(5);
                    qa5Var = zm4Var;
                } else {
                    pj G = tla.G(3, tlaVar.c1, wueVar, context);
                    G.setLayoutParams(new dc9(-1, -1));
                    return new rc9(G);
                }
            } else {
                tia tiaVar = new tia(0, wueVar, context);
                tiaVar.setDelegate(tlaVar.J1);
                qa5Var = tiaVar;
            }
        } else {
            qa5Var = new qa5(28, wueVar, context);
        }
        return zo6.j(qa5Var, qa5Var, -1, -2);
    }
}
