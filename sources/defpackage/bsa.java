package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class bsa extends vf9 {
    public final Context r;
    public final nsa s;

    public bsa(nsa nsaVar, Context context) {
        this.s = nsaVar;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(ag9 ag9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        csa[] csaVarArr = this.s.w1;
        int i2 = 1;
        if ((csaVarArr[3].c.size() == 0 && !csaVarArr[3].g) || i >= csaVarArr[3].c.size()) {
            return 1;
        }
        csa csaVar = csaVarArr[3];
        int size = ((ArrayList) csaVar.d.get(csaVar.c.get(i))).size();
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
        csa[] csaVarArr = this.s.w1;
        if (csaVarArr[3].c.size() == 0 && !csaVarArr[3].g) {
            return 5;
        }
        if (i < csaVarArr[3].c.size()) {
            if (i != 0 && i2 == 0) {
                return 3;
            }
            return 4;
        }
        return 6;
    }

    @Override
    public final int R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bsa.R():int");
    }

    @Override
    public final View T(int i, View view) {
        nsa nsaVar = this.s;
        csa[] csaVarArr = nsaVar.w1;
        if (view == null) {
            view = new sb5(28, nsaVar.I1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < csaVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((sb5) view).setText(fi6.e0(((xa7) ((ArrayList) csaVarArr[3].d.get((String) csaVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, bh9 bh9Var) {
        csa[] csaVarArr = this.s.w1;
        if (csaVarArr[3].c.size() != 0 || csaVarArr[3].g) {
            if (i != 0 && i2 == 0) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, bh9 bh9Var) {
        boolean z;
        char c;
        nsa nsaVar = this.s;
        csa[] csaVarArr = nsaVar.w1;
        int i3 = bh9Var.f;
        View view = bh9Var.a;
        if (i3 != 6 && i3 != 5) {
            ArrayList arrayList = (ArrayList) csaVarArr[3].d.get((String) csaVarArr[3].c.get(i));
            int i4 = bh9Var.f;
            boolean z2 = false;
            if (i4 != 3) {
                if (i4 == 4) {
                    if (i != 0) {
                        i2--;
                    }
                    if ((view instanceof ioa) && i2 >= 0 && i2 < arrayList.size()) {
                        ioa ioaVar = (ioa) view;
                        xa7 xa7Var = (xa7) arrayList.get(i2);
                        if (i2 == arrayList.size() - 1 && (i != csaVarArr[3].c.size() - 1 || !csaVarArr[3].g)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        ioaVar.E = z;
                        ioaVar.e();
                        ioaVar.c0 = xa7Var;
                        ioaVar.requestLayout();
                        if (nsaVar.F1) {
                            SparseArray[] sparseArrayArr = nsaVar.c1;
                            if (xa7.B0(xa7Var.k) == nsaVar.m1) {
                                c = 0;
                            } else {
                                c = 1;
                            }
                            if (sparseArrayArr[c].indexOfKey(xa7Var.f1()) >= 0) {
                                z2 = true;
                            }
                            ioaVar.f(z2, !nsaVar.e1);
                            return;
                        }
                        ioaVar.f(false, !nsaVar.e1);
                        return;
                    }
                    return;
                }
                return;
            }
            xa7 xa7Var2 = (xa7) arrayList.get(0);
            if (view instanceof sb5) {
                ((sb5) view).setText(fi6.e0(xa7Var2.k.date, false));
            }
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        sb5 sb5Var;
        nsa nsaVar = this.s;
        rxb rxbVar = nsaVar.I1;
        Context context = this.r;
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    oo4 oo4Var = new oo4(context, rxbVar);
                    oo4Var.setIsSingleCell(true);
                    oo4Var.x = false;
                    oo4Var.setViewType(5);
                    sb5Var = oo4Var;
                } else {
                    wi H = nsa.H(3, nsaVar.m1, rxbVar, context);
                    H.setLayoutParams(new ng9(-1, -1));
                    return new bh9(H);
                }
            } else {
                ioa ioaVar = new ioa(0, rxbVar, context);
                ioaVar.setDelegate(nsaVar.Y1);
                sb5Var = ioaVar;
            }
        } else {
            sb5Var = new sb5(28, rxbVar, context);
        }
        return a37.h(sb5Var, sb5Var, -1, -2);
    }
}
