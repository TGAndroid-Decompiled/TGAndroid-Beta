package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class g1b extends jo9 {
    public final Context r;
    public final s1b s;

    public g1b(s1b s1bVar, Context context) {
        this.s = s1bVar;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(oo9 oo9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        h1b[] h1bVarArr = this.s.i1;
        int i2 = 1;
        if ((h1bVarArr[3].c.size() == 0 && !h1bVarArr[3].g) || i >= h1bVarArr[3].c.size()) {
            return 1;
        }
        h1b h1bVar = h1bVarArr[3];
        int size = ((ArrayList) h1bVar.d.get(h1bVar.c.get(i))).size();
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
        h1b[] h1bVarArr = this.s.i1;
        if (h1bVarArr[3].c.size() == 0 && !h1bVarArr[3].g) {
            return 5;
        }
        if (i < h1bVarArr[3].c.size()) {
            if (i != 0 && i2 == 0) {
                return 3;
            }
            return 4;
        }
        return 6;
    }

    @Override
    public final int R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g1b.R():int");
    }

    @Override
    public final View T(int i, View view) {
        s1b s1bVar = this.s;
        h1b[] h1bVarArr = s1bVar.i1;
        if (view == null) {
            view = new mh5(28, s1bVar.u1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < h1bVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((mh5) view).setText(qo6.e0(((vh7) ((ArrayList) h1bVarArr[3].d.get((String) h1bVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, pp9 pp9Var) {
        h1b[] h1bVarArr = this.s.i1;
        if (h1bVarArr[3].c.size() != 0 || h1bVarArr[3].g) {
            if (i != 0 && i2 == 0) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, pp9 pp9Var) {
        boolean z;
        char c;
        s1b s1bVar = this.s;
        h1b[] h1bVarArr = s1bVar.i1;
        int i3 = pp9Var.f;
        View view = pp9Var.a;
        if (i3 != 6 && i3 != 5) {
            ArrayList arrayList = (ArrayList) h1bVarArr[3].d.get((String) h1bVarArr[3].c.get(i));
            int i4 = pp9Var.f;
            boolean z2 = false;
            if (i4 != 3) {
                if (i4 == 4) {
                    if (i != 0) {
                        i2--;
                    }
                    if ((view instanceof uxa) && i2 >= 0 && i2 < arrayList.size()) {
                        uxa uxaVar = (uxa) view;
                        vh7 vh7Var = (vh7) arrayList.get(i2);
                        if (i2 == arrayList.size() - 1 && (i != h1bVarArr[3].c.size() - 1 || !h1bVarArr[3].g)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        uxaVar.H = z;
                        uxaVar.e();
                        uxaVar.f0 = vh7Var;
                        uxaVar.requestLayout();
                        if (s1bVar.r1) {
                            SparseArray[] sparseArrayArr = s1bVar.S0;
                            if (vh7.E0(vh7Var.k) == s1bVar.c1) {
                                c = 0;
                            } else {
                                c = 1;
                            }
                            if (sparseArrayArr[c].indexOfKey(vh7Var.i1()) >= 0) {
                                z2 = true;
                            }
                            uxaVar.f(z2, !s1bVar.U0);
                            return;
                        }
                        uxaVar.f(false, !s1bVar.U0);
                        return;
                    }
                    return;
                }
                return;
            }
            vh7 vh7Var2 = (vh7) arrayList.get(0);
            if (view instanceof mh5) {
                ((mh5) view).setText(qo6.e0(vh7Var2.k.date, false));
            }
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        mh5 mh5Var;
        s1b s1bVar = this.s;
        krd krdVar = s1bVar.u1;
        Context context = this.r;
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    it4 it4Var = new it4(context, krdVar);
                    it4Var.setIsSingleCell(true);
                    it4Var.x = false;
                    it4Var.setViewType(5);
                    mh5Var = it4Var;
                } else {
                    wj G = s1b.G(3, s1bVar.c1, krdVar, context);
                    G.setLayoutParams(new bp9(-1, -1));
                    return new pp9(G);
                }
            } else {
                uxa uxaVar = new uxa(0, krdVar, context);
                uxaVar.setDelegate(s1bVar.J1);
                mh5Var = uxaVar;
            }
        } else {
            mh5Var = new mh5(28, krdVar, context);
        }
        return qz6.h(mh5Var, mh5Var, -1, -2);
    }
}
