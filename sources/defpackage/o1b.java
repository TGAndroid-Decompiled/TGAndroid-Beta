package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class o1b extends po9 {
    public final Context r;
    public final a2b s;

    public o1b(a2b a2bVar, Context context) {
        this.s = a2bVar;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(uo9 uo9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        p1b[] p1bVarArr = this.s.i1;
        int i2 = 1;
        if ((p1bVarArr[3].c.size() == 0 && !p1bVarArr[3].g) || i >= p1bVarArr[3].c.size()) {
            return 1;
        }
        p1b p1bVar = p1bVarArr[3];
        int size = ((ArrayList) p1bVar.d.get(p1bVar.c.get(i))).size();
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
        p1b[] p1bVarArr = this.s.i1;
        if (p1bVarArr[3].c.size() == 0 && !p1bVarArr[3].g) {
            return 5;
        }
        if (i < p1bVarArr[3].c.size()) {
            if (i != 0 && i2 == 0) {
                return 3;
            }
            return 4;
        }
        return 6;
    }

    @Override
    public final int R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o1b.R():int");
    }

    @Override
    public final View T(int i, View view) {
        a2b a2bVar = this.s;
        p1b[] p1bVarArr = a2bVar.i1;
        if (view == null) {
            view = new vh5(28, a2bVar.u1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < p1bVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((vh5) view).setText(xo6.e0(((fi7) ((ArrayList) p1bVarArr[3].d.get((String) p1bVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, vp9 vp9Var) {
        p1b[] p1bVarArr = this.s.i1;
        if (p1bVarArr[3].c.size() != 0 || p1bVarArr[3].g) {
            if (i != 0 && i2 == 0) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, vp9 vp9Var) {
        boolean z;
        char c;
        a2b a2bVar = this.s;
        p1b[] p1bVarArr = a2bVar.i1;
        int i3 = vp9Var.f;
        View view = vp9Var.a;
        if (i3 != 6 && i3 != 5) {
            ArrayList arrayList = (ArrayList) p1bVarArr[3].d.get((String) p1bVarArr[3].c.get(i));
            int i4 = vp9Var.f;
            boolean z2 = false;
            if (i4 != 3) {
                if (i4 == 4) {
                    if (i != 0) {
                        i2--;
                    }
                    if ((view instanceof dya) && i2 >= 0 && i2 < arrayList.size()) {
                        dya dyaVar = (dya) view;
                        fi7 fi7Var = (fi7) arrayList.get(i2);
                        if (i2 == arrayList.size() - 1 && (i != p1bVarArr[3].c.size() - 1 || !p1bVarArr[3].g)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        dyaVar.H = z;
                        dyaVar.e();
                        dyaVar.f0 = fi7Var;
                        dyaVar.requestLayout();
                        if (a2bVar.r1) {
                            SparseArray[] sparseArrayArr = a2bVar.S0;
                            if (fi7.E0(fi7Var.k) == a2bVar.c1) {
                                c = 0;
                            } else {
                                c = 1;
                            }
                            if (sparseArrayArr[c].indexOfKey(fi7Var.i1()) >= 0) {
                                z2 = true;
                            }
                            dyaVar.f(z2, !a2bVar.U0);
                            return;
                        }
                        dyaVar.f(false, !a2bVar.U0);
                        return;
                    }
                    return;
                }
                return;
            }
            fi7 fi7Var2 = (fi7) arrayList.get(0);
            if (view instanceof vh5) {
                ((vh5) view).setText(xo6.e0(fi7Var2.k.date, false));
            }
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        vh5 vh5Var;
        a2b a2bVar = this.s;
        h8c h8cVar = a2bVar.u1;
        Context context = this.r;
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    pt4 pt4Var = new pt4(context, h8cVar);
                    pt4Var.setIsSingleCell(true);
                    pt4Var.x = false;
                    pt4Var.setViewType(5);
                    vh5Var = pt4Var;
                } else {
                    xj G = a2b.G(3, a2bVar.c1, h8cVar, context);
                    G.setLayoutParams(new hp9(-1, -1));
                    return new vp9(G);
                }
            } else {
                dya dyaVar = new dya(0, h8cVar, context);
                dyaVar.setDelegate(a2bVar.J1);
                vh5Var = dyaVar;
            }
        } else {
            vh5Var = new vh5(28, h8cVar, context);
        }
        return yz6.g(vh5Var, vh5Var, -1, -2);
    }
}
