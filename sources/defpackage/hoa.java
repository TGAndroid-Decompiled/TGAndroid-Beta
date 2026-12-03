package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class hoa extends gc9 {
    public final Context r;
    public final toa s;

    public hoa(toa toaVar, Context context) {
        this.s = toaVar;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(lc9 lc9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        ioa[] ioaVarArr = this.s.w1;
        int i2 = 1;
        if ((ioaVarArr[3].c.size() == 0 && !ioaVarArr[3].g) || i >= ioaVarArr[3].c.size()) {
            return 1;
        }
        ioa ioaVar = ioaVarArr[3];
        int size = ((ArrayList) ioaVar.d.get(ioaVar.c.get(i))).size();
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
        ioa[] ioaVarArr = this.s.w1;
        if (ioaVarArr[3].c.size() == 0 && !ioaVarArr[3].g) {
            return 5;
        }
        if (i < ioaVarArr[3].c.size()) {
            if (i != 0 && i2 == 0) {
                return 3;
            }
            return 4;
        }
        return 6;
    }

    @Override
    public final int R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hoa.R():int");
    }

    @Override
    public final View T(int i, View view) {
        toa toaVar = this.s;
        ioa[] ioaVarArr = toaVar.w1;
        if (view == null) {
            view = new g95(28, toaVar.I1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < ioaVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((g95) view).setText(of6.e0(((s87) ((ArrayList) ioaVarArr[3].d.get((String) ioaVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, od9 od9Var) {
        ioa[] ioaVarArr = this.s.w1;
        if (ioaVarArr[3].c.size() != 0 || ioaVarArr[3].g) {
            if (i != 0 && i2 == 0) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, od9 od9Var) {
        boolean z;
        char c;
        toa toaVar = this.s;
        ioa[] ioaVarArr = toaVar.w1;
        int i3 = od9Var.f;
        View view = od9Var.a;
        if (i3 != 6 && i3 != 5) {
            ArrayList arrayList = (ArrayList) ioaVarArr[3].d.get((String) ioaVarArr[3].c.get(i));
            int i4 = od9Var.f;
            boolean z2 = false;
            if (i4 != 3) {
                if (i4 == 4) {
                    if (i != 0) {
                        i2--;
                    }
                    if ((view instanceof qka) && i2 >= 0 && i2 < arrayList.size()) {
                        qka qkaVar = (qka) view;
                        s87 s87Var = (s87) arrayList.get(i2);
                        if (i2 == arrayList.size() - 1 && (i != ioaVarArr[3].c.size() - 1 || !ioaVarArr[3].g)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        qkaVar.E = z;
                        qkaVar.e();
                        qkaVar.c0 = s87Var;
                        qkaVar.requestLayout();
                        if (toaVar.F1) {
                            SparseArray[] sparseArrayArr = toaVar.c1;
                            if (s87.B0(s87Var.k) == toaVar.m1) {
                                c = 0;
                            } else {
                                c = 1;
                            }
                            if (sparseArrayArr[c].indexOfKey(s87Var.e1()) >= 0) {
                                z2 = true;
                            }
                            qkaVar.f(z2, !toaVar.e1);
                            return;
                        }
                        qkaVar.f(false, !toaVar.e1);
                        return;
                    }
                    return;
                }
                return;
            }
            s87 s87Var2 = (s87) arrayList.get(0);
            if (view instanceof g95) {
                ((g95) view).setText(of6.e0(s87Var2.k.date, false));
            }
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        g95 g95Var;
        toa toaVar = this.s;
        rtb rtbVar = toaVar.I1;
        Context context = this.r;
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    kn4 kn4Var = new kn4(context, rtbVar);
                    kn4Var.setIsSingleCell(true);
                    kn4Var.x = false;
                    kn4Var.setViewType(5);
                    g95Var = kn4Var;
                } else {
                    ji G = toa.G(3, toaVar.m1, rtbVar, context);
                    G.setLayoutParams(new ad9(-1, -1));
                    return new od9(G);
                }
            } else {
                qka qkaVar = new qka(0, rtbVar, context);
                qkaVar.setDelegate(toaVar.W1);
                g95Var = qkaVar;
            }
        } else {
            g95Var = new g95(28, rtbVar, context);
        }
        return my6.h(g95Var, g95Var, -1, -2);
    }
}
