package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class tna extends pb9 {
    public final Context r;
    public final foa s;

    public tna(foa foaVar, Context context) {
        this.s = foaVar;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(ub9 ub9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        una[] unaVarArr = this.s.w1;
        int i2 = 1;
        if ((unaVarArr[3].c.size() == 0 && !unaVarArr[3].g) || i >= unaVarArr[3].c.size()) {
            return 1;
        }
        una unaVar = unaVarArr[3];
        int size = ((ArrayList) unaVar.d.get(unaVar.c.get(i))).size();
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
        una[] unaVarArr = this.s.w1;
        if (unaVarArr[3].c.size() == 0 && !unaVarArr[3].g) {
            return 5;
        }
        if (i < unaVarArr[3].c.size()) {
            if (i != 0 && i2 == 0) {
                return 3;
            }
            return 4;
        }
        return 6;
    }

    @Override
    public final int R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tna.R():int");
    }

    @Override
    public final View T(int i, View view) {
        foa foaVar = this.s;
        una[] unaVarArr = foaVar.w1;
        if (view == null) {
            view = new m85(28, foaVar.I1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < unaVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((m85) view).setText(ue6.e0(((z77) ((ArrayList) unaVarArr[3].d.get((String) unaVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, zc9 zc9Var) {
        una[] unaVarArr = this.s.w1;
        if (unaVarArr[3].c.size() != 0 || unaVarArr[3].g) {
            if (i != 0 && i2 == 0) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, zc9 zc9Var) {
        boolean z;
        char c;
        foa foaVar = this.s;
        una[] unaVarArr = foaVar.w1;
        int i3 = zc9Var.f;
        View view = zc9Var.a;
        if (i3 != 6 && i3 != 5) {
            ArrayList arrayList = (ArrayList) unaVarArr[3].d.get((String) unaVarArr[3].c.get(i));
            int i4 = zc9Var.f;
            boolean z2 = false;
            if (i4 != 3) {
                if (i4 == 4) {
                    if (i != 0) {
                        i2--;
                    }
                    if ((view instanceof bka) && i2 >= 0 && i2 < arrayList.size()) {
                        bka bkaVar = (bka) view;
                        z77 z77Var = (z77) arrayList.get(i2);
                        if (i2 == arrayList.size() - 1 && (i != unaVarArr[3].c.size() - 1 || !unaVarArr[3].g)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        bkaVar.E = z;
                        bkaVar.e();
                        bkaVar.c0 = z77Var;
                        bkaVar.requestLayout();
                        if (foaVar.F1) {
                            SparseArray[] sparseArrayArr = foaVar.c1;
                            if (z77.B0(z77Var.k) == foaVar.m1) {
                                c = 0;
                            } else {
                                c = 1;
                            }
                            if (sparseArrayArr[c].indexOfKey(z77Var.e1()) >= 0) {
                                z2 = true;
                            }
                            bkaVar.f(z2, !foaVar.e1);
                            return;
                        }
                        bkaVar.f(false, !foaVar.e1);
                        return;
                    }
                    return;
                }
                return;
            }
            z77 z77Var2 = (z77) arrayList.get(0);
            if (view instanceof m85) {
                ((m85) view).setText(ue6.e0(z77Var2.k.date, false));
            }
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        m85 m85Var;
        foa foaVar = this.s;
        atb atbVar = foaVar.I1;
        Context context = this.r;
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    rm4 rm4Var = new rm4(context, atbVar);
                    rm4Var.setIsSingleCell(true);
                    rm4Var.x = false;
                    rm4Var.setViewType(5);
                    m85Var = rm4Var;
                } else {
                    bi G = foa.G(3, foaVar.m1, atbVar, context);
                    G.setLayoutParams(new lc9(-1, -1));
                    return new zc9(G);
                }
            } else {
                bka bkaVar = new bka(0, atbVar, context);
                bkaVar.setDelegate(foaVar.W1);
                m85Var = bkaVar;
            }
        } else {
            m85Var = new m85(28, atbVar, context);
        }
        return rw6.h(m85Var, m85Var, -1, -2);
    }
}
