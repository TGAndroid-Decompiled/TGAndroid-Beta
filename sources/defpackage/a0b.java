package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class a0b extends wm9 {
    public final Context r;
    public final m0b s;

    public a0b(m0b m0bVar, Context context) {
        this.s = m0bVar;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(bn9 bn9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        b0b[] b0bVarArr = this.s.g1;
        int i2 = 1;
        if ((b0bVarArr[3].c.size() == 0 && !b0bVarArr[3].g) || i >= b0bVarArr[3].c.size()) {
            return 1;
        }
        b0b b0bVar = b0bVarArr[3];
        int size = ((ArrayList) b0bVar.d.get(b0bVar.c.get(i))).size();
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
        b0b[] b0bVarArr = this.s.g1;
        if (b0bVarArr[3].c.size() == 0 && !b0bVarArr[3].g) {
            return 5;
        }
        if (i < b0bVarArr[3].c.size()) {
            if (i != 0 && i2 == 0) {
                return 3;
            }
            return 4;
        }
        return 6;
    }

    @Override
    public final int R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a0b.R():int");
    }

    @Override
    public final View T(int i, View view) {
        m0b m0bVar = this.s;
        b0b[] b0bVarArr = m0bVar.g1;
        if (view == null) {
            view = new og5(28, m0bVar.s1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < b0bVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((og5) view).setText(on6.e0(((ug7) ((ArrayList) b0bVarArr[3].d.get((String) b0bVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, co9 co9Var) {
        b0b[] b0bVarArr = this.s.g1;
        if (b0bVarArr[3].c.size() != 0 || b0bVarArr[3].g) {
            if (i != 0 && i2 == 0) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, co9 co9Var) {
        boolean z;
        char c;
        m0b m0bVar = this.s;
        b0b[] b0bVarArr = m0bVar.g1;
        int i3 = co9Var.f;
        View view = co9Var.a;
        if (i3 != 6 && i3 != 5) {
            ArrayList arrayList = (ArrayList) b0bVarArr[3].d.get((String) b0bVarArr[3].c.get(i));
            int i4 = co9Var.f;
            boolean z2 = false;
            if (i4 != 3) {
                if (i4 == 4) {
                    if (i != 0) {
                        i2--;
                    }
                    if ((view instanceof mwa) && i2 >= 0 && i2 < arrayList.size()) {
                        mwa mwaVar = (mwa) view;
                        ug7 ug7Var = (ug7) arrayList.get(i2);
                        if (i2 == arrayList.size() - 1 && (i != b0bVarArr[3].c.size() - 1 || !b0bVarArr[3].g)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        mwaVar.H = z;
                        mwaVar.e();
                        mwaVar.f0 = ug7Var;
                        mwaVar.requestLayout();
                        if (m0bVar.p1) {
                            SparseArray[] sparseArrayArr = m0bVar.Q0;
                            if (ug7.B0(ug7Var.k) == m0bVar.a1) {
                                c = 0;
                            } else {
                                c = 1;
                            }
                            if (sparseArrayArr[c].indexOfKey(ug7Var.f1()) >= 0) {
                                z2 = true;
                            }
                            mwaVar.f(z2, !m0bVar.S0);
                            return;
                        }
                        mwaVar.f(false, !m0bVar.S0);
                        return;
                    }
                    return;
                }
                return;
            }
            ug7 ug7Var2 = (ug7) arrayList.get(0);
            if (view instanceof og5) {
                ((og5) view).setText(on6.e0(ug7Var2.k.date, false));
            }
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        og5 og5Var;
        m0b m0bVar = this.s;
        f6c f6cVar = m0bVar.s1;
        Context context = this.r;
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    js4 js4Var = new js4(context, f6cVar);
                    js4Var.setIsSingleCell(true);
                    js4Var.x = false;
                    js4Var.setViewType(5);
                    og5Var = js4Var;
                } else {
                    xi G = m0b.G(3, m0bVar.a1, f6cVar, context);
                    G.setLayoutParams(new on9(-1, -1));
                    return new co9(G);
                }
            } else {
                mwa mwaVar = new mwa(0, f6cVar, context);
                mwaVar.setDelegate(m0bVar.H1);
                og5Var = mwaVar;
            }
        } else {
            og5Var = new og5(28, f6cVar, context);
        }
        return ny6.g(og5Var, og5Var, -1, -2);
    }
}
