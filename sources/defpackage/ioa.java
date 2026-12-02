package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class ioa extends hc9 {
    public final Context r;
    public final uoa s;

    public ioa(uoa uoaVar, Context context) {
        this.s = uoaVar;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(mc9 mc9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        joa[] joaVarArr = this.s.w1;
        int i2 = 1;
        if ((joaVarArr[3].c.size() == 0 && !joaVarArr[3].g) || i >= joaVarArr[3].c.size()) {
            return 1;
        }
        joa joaVar = joaVarArr[3];
        int size = ((ArrayList) joaVar.d.get(joaVar.c.get(i))).size();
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
        joa[] joaVarArr = this.s.w1;
        if (joaVarArr[3].c.size() == 0 && !joaVarArr[3].g) {
            return 5;
        }
        if (i < joaVarArr[3].c.size()) {
            if (i != 0 && i2 == 0) {
                return 3;
            }
            return 4;
        }
        return 6;
    }

    @Override
    public final int R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ioa.R():int");
    }

    @Override
    public final View T(int i, View view) {
        uoa uoaVar = this.s;
        joa[] joaVarArr = uoaVar.w1;
        if (view == null) {
            view = new h95(28, uoaVar.I1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < joaVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((h95) view).setText(pf6.e0(((t87) ((ArrayList) joaVarArr[3].d.get((String) joaVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, pd9 pd9Var) {
        joa[] joaVarArr = this.s.w1;
        if (joaVarArr[3].c.size() != 0 || joaVarArr[3].g) {
            if (i != 0 && i2 == 0) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, pd9 pd9Var) {
        boolean z;
        char c;
        uoa uoaVar = this.s;
        joa[] joaVarArr = uoaVar.w1;
        int i3 = pd9Var.f;
        View view = pd9Var.a;
        if (i3 != 6 && i3 != 5) {
            ArrayList arrayList = (ArrayList) joaVarArr[3].d.get((String) joaVarArr[3].c.get(i));
            int i4 = pd9Var.f;
            boolean z2 = false;
            if (i4 != 3) {
                if (i4 == 4) {
                    if (i != 0) {
                        i2--;
                    }
                    if ((view instanceof rka) && i2 >= 0 && i2 < arrayList.size()) {
                        rka rkaVar = (rka) view;
                        t87 t87Var = (t87) arrayList.get(i2);
                        if (i2 == arrayList.size() - 1 && (i != joaVarArr[3].c.size() - 1 || !joaVarArr[3].g)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        rkaVar.E = z;
                        rkaVar.e();
                        rkaVar.c0 = t87Var;
                        rkaVar.requestLayout();
                        if (uoaVar.F1) {
                            SparseArray[] sparseArrayArr = uoaVar.c1;
                            if (t87.B0(t87Var.k) == uoaVar.m1) {
                                c = 0;
                            } else {
                                c = 1;
                            }
                            if (sparseArrayArr[c].indexOfKey(t87Var.e1()) >= 0) {
                                z2 = true;
                            }
                            rkaVar.f(z2, !uoaVar.e1);
                            return;
                        }
                        rkaVar.f(false, !uoaVar.e1);
                        return;
                    }
                    return;
                }
                return;
            }
            t87 t87Var2 = (t87) arrayList.get(0);
            if (view instanceof h95) {
                ((h95) view).setText(pf6.e0(t87Var2.k.date, false));
            }
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        h95 h95Var;
        uoa uoaVar = this.s;
        stb stbVar = uoaVar.I1;
        Context context = this.r;
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    ln4 ln4Var = new ln4(context, stbVar);
                    ln4Var.setIsSingleCell(true);
                    ln4Var.x = false;
                    ln4Var.setViewType(5);
                    h95Var = ln4Var;
                } else {
                    ji G = uoa.G(3, uoaVar.m1, stbVar, context);
                    G.setLayoutParams(new bd9(-1, -1));
                    return new pd9(G);
                }
            } else {
                rka rkaVar = new rka(0, stbVar, context);
                rkaVar.setDelegate(uoaVar.W1);
                h95Var = rkaVar;
            }
        } else {
            h95Var = new h95(28, stbVar, context);
        }
        return ny6.h(h95Var, h95Var, -1, -2);
    }
}
