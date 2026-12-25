package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class o0b extends pn9 {
    public final Context r;
    public final a1b s;

    public o0b(a1b a1bVar, Context context) {
        this.s = a1bVar;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(un9 un9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        p0b[] p0bVarArr = this.s.i1;
        int i2 = 1;
        if ((p0bVarArr[3].c.size() == 0 && !p0bVarArr[3].g) || i >= p0bVarArr[3].c.size()) {
            return 1;
        }
        p0b p0bVar = p0bVarArr[3];
        int size = ((ArrayList) p0bVar.d.get(p0bVar.c.get(i))).size();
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
        p0b[] p0bVarArr = this.s.i1;
        if (p0bVarArr[3].c.size() == 0 && !p0bVarArr[3].g) {
            return 5;
        }
        if (i < p0bVarArr[3].c.size()) {
            if (i != 0 && i2 == 0) {
                return 3;
            }
            return 4;
        }
        return 6;
    }

    @Override
    public final int R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o0b.R():int");
    }

    @Override
    public final View T(int i, View view) {
        a1b a1bVar = this.s;
        p0b[] p0bVarArr = a1bVar.i1;
        if (view == null) {
            view = new rh5(28, a1bVar.u1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < p0bVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((rh5) view).setText(uo6.e0(((qh7) ((ArrayList) p0bVarArr[3].d.get((String) p0bVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, vo9 vo9Var) {
        p0b[] p0bVarArr = this.s.i1;
        if (p0bVarArr[3].c.size() != 0 || p0bVarArr[3].g) {
            if (i != 0 && i2 == 0) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, vo9 vo9Var) {
        boolean z;
        char c;
        a1b a1bVar = this.s;
        p0b[] p0bVarArr = a1bVar.i1;
        int i3 = vo9Var.f;
        View view = vo9Var.a;
        if (i3 != 6 && i3 != 5) {
            ArrayList arrayList = (ArrayList) p0bVarArr[3].d.get((String) p0bVarArr[3].c.get(i));
            int i4 = vo9Var.f;
            boolean z2 = false;
            if (i4 != 3) {
                if (i4 == 4) {
                    if (i != 0) {
                        i2--;
                    }
                    if ((view instanceof cxa) && i2 >= 0 && i2 < arrayList.size()) {
                        cxa cxaVar = (cxa) view;
                        qh7 qh7Var = (qh7) arrayList.get(i2);
                        if (i2 == arrayList.size() - 1 && (i != p0bVarArr[3].c.size() - 1 || !p0bVarArr[3].g)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        cxaVar.H = z;
                        cxaVar.e();
                        cxaVar.f0 = qh7Var;
                        cxaVar.requestLayout();
                        if (a1bVar.r1) {
                            SparseArray[] sparseArrayArr = a1bVar.S0;
                            if (qh7.E0(qh7Var.k) == a1bVar.c1) {
                                c = 0;
                            } else {
                                c = 1;
                            }
                            if (sparseArrayArr[c].indexOfKey(qh7Var.i1()) >= 0) {
                                z2 = true;
                            }
                            cxaVar.f(z2, !a1bVar.U0);
                            return;
                        }
                        cxaVar.f(false, !a1bVar.U0);
                        return;
                    }
                    return;
                }
                return;
            }
            qh7 qh7Var2 = (qh7) arrayList.get(0);
            if (view instanceof rh5) {
                ((rh5) view).setText(uo6.e0(qh7Var2.k.date, false));
            }
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        rh5 rh5Var;
        a1b a1bVar = this.s;
        z6c z6cVar = a1bVar.u1;
        Context context = this.r;
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    nt4 nt4Var = new nt4(context, z6cVar);
                    nt4Var.setIsSingleCell(true);
                    nt4Var.x = false;
                    nt4Var.setViewType(5);
                    rh5Var = nt4Var;
                } else {
                    xj G = a1b.G(3, a1bVar.c1, z6cVar, context);
                    G.setLayoutParams(new ho9(-1, -1));
                    return new vo9(G);
                }
            } else {
                cxa cxaVar = new cxa(0, z6cVar, context);
                cxaVar.setDelegate(a1bVar.J1);
                rh5Var = cxaVar;
            }
        } else {
            rh5Var = new rh5(28, z6cVar, context);
        }
        return jz6.h(rh5Var, rh5Var, -1, -2);
    }
}
