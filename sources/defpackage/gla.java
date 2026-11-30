package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class gla extends g99 {
    public final Context r;
    public final sla s;

    public gla(sla slaVar, Context context) {
        this.s = slaVar;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(l99 l99Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        hla[] hlaVarArr = this.s.w1;
        int i2 = 1;
        if ((hlaVarArr[3].c.size() == 0 && !hlaVarArr[3].g) || i >= hlaVarArr[3].c.size()) {
            return 1;
        }
        hla hlaVar = hlaVarArr[3];
        int size = ((ArrayList) hlaVar.d.get(hlaVar.c.get(i))).size();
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
        hla[] hlaVarArr = this.s.w1;
        if (hlaVarArr[3].c.size() == 0 && !hlaVarArr[3].g) {
            return 5;
        }
        if (i < hlaVarArr[3].c.size()) {
            if (i != 0 && i2 == 0) {
                return 3;
            }
            return 4;
        }
        return 6;
    }

    @Override
    public final int R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gla.R():int");
    }

    @Override
    public final View T(int i, View view) {
        sla slaVar = this.s;
        hla[] hlaVarArr = slaVar.w1;
        if (view == null) {
            view = new m65(28, slaVar.I1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < hlaVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((m65) view).setText(sc6.e0(((y57) ((ArrayList) hlaVarArr[3].d.get((String) hlaVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, na9 na9Var) {
        hla[] hlaVarArr = this.s.w1;
        if (hlaVarArr[3].c.size() != 0 || hlaVarArr[3].g) {
            if (i != 0 && i2 == 0) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, na9 na9Var) {
        boolean z;
        char c;
        sla slaVar = this.s;
        hla[] hlaVarArr = slaVar.w1;
        int i3 = na9Var.f;
        View view = na9Var.a;
        if (i3 != 6 && i3 != 5) {
            ArrayList arrayList = (ArrayList) hlaVarArr[3].d.get((String) hlaVarArr[3].c.get(i));
            int i4 = na9Var.f;
            boolean z2 = false;
            if (i4 != 3) {
                if (i4 == 4) {
                    if (i != 0) {
                        i2--;
                    }
                    if ((view instanceof pha) && i2 >= 0 && i2 < arrayList.size()) {
                        pha phaVar = (pha) view;
                        y57 y57Var = (y57) arrayList.get(i2);
                        if (i2 == arrayList.size() - 1 && (i != hlaVarArr[3].c.size() - 1 || !hlaVarArr[3].g)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        phaVar.E = z;
                        phaVar.e();
                        phaVar.c0 = y57Var;
                        phaVar.requestLayout();
                        if (slaVar.F1) {
                            SparseArray[] sparseArrayArr = slaVar.c1;
                            if (y57.B0(y57Var.k) == slaVar.m1) {
                                c = 0;
                            } else {
                                c = 1;
                            }
                            if (sparseArrayArr[c].indexOfKey(y57Var.e1()) >= 0) {
                                z2 = true;
                            }
                            phaVar.f(z2, !slaVar.e1);
                            return;
                        }
                        phaVar.f(false, !slaVar.e1);
                        return;
                    }
                    return;
                }
                return;
            }
            y57 y57Var2 = (y57) arrayList.get(0);
            if (view instanceof m65) {
                ((m65) view).setText(sc6.e0(y57Var2.k.date, false));
            }
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        m65 m65Var;
        sla slaVar = this.s;
        kqb kqbVar = slaVar.I1;
        Context context = this.r;
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    pl4 pl4Var = new pl4(context, kqbVar);
                    pl4Var.setIsSingleCell(true);
                    pl4Var.x = false;
                    pl4Var.setViewType(5);
                    m65Var = pl4Var;
                } else {
                    bi G = sla.G(3, slaVar.m1, kqbVar, context);
                    G.setLayoutParams(new z99(-1, -1));
                    return new na9(G);
                }
            } else {
                pha phaVar = new pha(0, kqbVar, context);
                phaVar.setDelegate(slaVar.W1);
                m65Var = phaVar;
            }
        } else {
            m65Var = new m65(28, kqbVar, context);
        }
        return uv6.h(m65Var, m65Var, -1, -2);
    }
}
