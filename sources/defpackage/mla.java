package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class mla extends c99 {
    public final Context c;
    public final byte d;
    public boolean e;
    public final zla f;

    public mla(zla zlaVar, Context context, int i) {
        this.f = zlaVar;
        this.c = context;
        this.d = i;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        return true;
    }

    @Override
    public final String F(int i) {
        ArrayList arrayList = this.f.w1[this.d].e;
        if (!arrayList.isEmpty()) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (i <= ((zka) arrayList.get(i2)).b) {
                    return ((zka) arrayList.get(i2)).a;
                }
            }
            return ((zka) b10.g(1, arrayList)).a;
        }
        return "";
    }

    @Override
    public final void G(u99 u99Var, float f, int[] iArr) {
        int measuredHeight = u99Var.getChildAt(0).getMeasuredHeight();
        float e = f * ((e() * measuredHeight) - (u99Var.getMeasuredHeight() - u99Var.getPaddingTop()));
        iArr[0] = (int) (e / measuredHeight);
        iArr[1] = ((int) e) % measuredHeight;
    }

    @Override
    public final void J(u99 u99Var) {
        if (this.e) {
            this.e = false;
            int i = 0;
            for (int i2 = 0; i2 < u99Var.getChildCount() && (i = zla.Q(u99Var.getChildAt(i2))) == 0; i2++) {
            }
            if (i == 0) {
                this.f.L(this.d, u99Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.e = true;
        uka P = this.f.P(this.d);
        if (P != null) {
            zla.m1(P, null, false);
        }
    }

    @Override
    public final int b() {
        int i;
        int i2;
        ola[] olaVarArr = this.f.w1;
        byte b = this.d;
        ola olaVar = olaVarArr[b];
        if (olaVar.o) {
            return olaVar.e();
        }
        if (olaVar.a.size() == 0 && !olaVarArr[b].g) {
            return 1;
        }
        if (olaVarArr[b].a.size() == 0) {
            ola olaVar2 = olaVarArr[b];
            boolean[] zArr = olaVar2.i;
            if ((!zArr[0] || !zArr[1]) && olaVar2.l) {
                return 0;
            }
        }
        if (olaVarArr[b].e() == 0) {
            int size = olaVarArr[b].c().size() + olaVarArr[b].d();
            if (size != 0) {
                ola olaVar3 = olaVarArr[b];
                boolean[] zArr2 = olaVar3.i;
                if (!zArr2[0] || !zArr2[1]) {
                    boolean z = olaVar3.r;
                    if (z) {
                        i = olaVar3.u;
                    } else {
                        i = olaVar3.n;
                    }
                    if (i != 0) {
                        if (z) {
                            i2 = olaVar3.u;
                        } else {
                            i2 = olaVar3.n;
                        }
                        return i2 + size;
                    }
                    return size + 1;
                }
                return size;
            }
            return size;
        }
        return Math.max(olaVarArr[b].e(), olaVarArr[b].c().size() + olaVarArr[b].d());
    }

    @Override
    public final int d(int i) {
        ola[] olaVarArr = this.f.w1;
        byte b = this.d;
        if (olaVarArr[b].c.size() == 0 && !olaVarArr[b].g) {
            return 9;
        }
        ola olaVar = olaVarArr[b];
        int i2 = olaVar.m;
        if (i >= i2 && i < olaVar.a.size() + i2) {
            if (b != 2 && b != 4) {
                return 7;
            }
            return 10;
        }
        return 8;
    }

    @Override
    public final int e() {
        return this.f.w1[this.d].e();
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        boolean z;
        char c;
        boolean z2;
        char c2;
        zla zlaVar = this.f;
        long j = zlaVar.m1;
        SparseArray[] sparseArrayArr = zlaVar.c1;
        ola olaVar = zlaVar.w1[this.d];
        ArrayList arrayList = olaVar.a;
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        boolean z3 = false;
        if (i2 != 7) {
            if (i2 == 10 && (view instanceof pha)) {
                pha phaVar = (pha) view;
                s67 s67Var = (s67) arrayList.get(i - olaVar.m);
                if (i != arrayList.size() - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                phaVar.f(s67Var, z2);
                if (zlaVar.F1) {
                    if (s67.B0(s67Var.k) == j) {
                        c2 = 0;
                    } else {
                        c2 = 1;
                    }
                    if (sparseArrayArr[c2].indexOfKey(s67Var.e1()) >= 0) {
                        z3 = true;
                    }
                    phaVar.e(z3, !zlaVar.e1);
                    return;
                }
                phaVar.e(false, !zlaVar.e1);
            }
        } else if (!(view instanceof tha)) {
        } else {
            tha thaVar = (tha) view;
            s67 s67Var2 = (s67) arrayList.get(i - olaVar.m);
            if (i != arrayList.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            thaVar.c(s67Var2, z);
            if (zlaVar.F1) {
                if (s67.B0(s67Var2.k) == j) {
                    c = 0;
                } else {
                    c = 1;
                }
                if (sparseArrayArr[c].indexOfKey(s67Var2.e1()) >= 0) {
                    z3 = true;
                }
                thaVar.b(z3, !zlaVar.e1);
                return;
            }
            thaVar.b(false, !zlaVar.e1);
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        View yh4Var;
        zla zlaVar = this.f;
        xl4 xl4Var = zlaVar.E;
        ArrayList arrayList = zlaVar.J0;
        wqb wqbVar = zlaVar.I1;
        Context context = this.c;
        if (i != 7) {
            byte b = this.d;
            if (i != 8) {
                if (i != 9) {
                    if (b == 4 && !arrayList.isEmpty()) {
                        View view2 = (View) arrayList.get(0);
                        arrayList.remove(0);
                        ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                        yh4Var = view2;
                        if (viewGroup2 != null) {
                            viewGroup2.removeView(view2);
                            yh4Var = view2;
                        }
                    } else {
                        yh4Var = new yh4(this, context, wqbVar, (byte) 2);
                    }
                    pha phaVar = (pha) yh4Var;
                    phaVar.setGlobalGradientView(xl4Var);
                    view = yh4Var;
                    if (b == 4) {
                        zlaVar.K0.add(phaVar);
                        view = yh4Var;
                    }
                } else {
                    cj G = zla.G(b, zlaVar.m1, wqbVar, context);
                    G.setLayoutParams(new ja9(-1, -1));
                    return new xa9(G);
                }
            } else {
                xl4 xl4Var2 = new xl4(context, wqbVar);
                if (b == 2) {
                    xl4Var2.setViewType(4);
                } else {
                    xl4Var2.setViewType(3);
                }
                xl4Var2.x = false;
                xl4Var2.setIsSingleCell(true);
                xl4Var2.setGlobalGradientView(xl4Var);
                view = xl4Var2;
            }
        } else {
            tha thaVar = new tha(0, wqbVar, context);
            thaVar.setGlobalGradientView(xl4Var);
            view = thaVar;
        }
        return ow6.h(view, view, -1, -2);
    }
}
