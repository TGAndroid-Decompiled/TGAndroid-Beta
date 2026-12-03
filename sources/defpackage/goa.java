package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class goa extends tb9 {
    public final Context c;
    public final byte d;
    public boolean e;
    public final toa f;

    public goa(toa toaVar, Context context, int i) {
        this.f = toaVar;
        this.c = context;
        this.d = i;
    }

    @Override
    public final boolean D(od9 od9Var) {
        return true;
    }

    @Override
    public final String F(int i) {
        ArrayList arrayList = this.f.w1[this.d].e;
        if (!arrayList.isEmpty()) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (i <= ((sna) arrayList.get(i2)).b) {
                    return ((sna) arrayList.get(i2)).a;
                }
            }
            return ((sna) z00.g(1, arrayList)).a;
        }
        return "";
    }

    @Override
    public final void G(lc9 lc9Var, float f, int[] iArr) {
        int measuredHeight = lc9Var.getChildAt(0).getMeasuredHeight();
        float e = f * ((e() * measuredHeight) - (lc9Var.getMeasuredHeight() - lc9Var.getPaddingTop()));
        iArr[0] = (int) (e / measuredHeight);
        iArr[1] = ((int) e) % measuredHeight;
    }

    @Override
    public final void J(lc9 lc9Var) {
        if (this.e) {
            this.e = false;
            int i = 0;
            for (int i2 = 0; i2 < lc9Var.getChildCount() && (i = toa.Q(lc9Var.getChildAt(i2))) == 0; i2++) {
            }
            if (i == 0) {
                this.f.L(this.d, lc9Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.e = true;
        nna P = this.f.P(this.d);
        if (P != null) {
            toa.m1(P, null, false);
        }
    }

    @Override
    public final int b() {
        int i;
        int i2;
        ioa[] ioaVarArr = this.f.w1;
        byte b = this.d;
        ioa ioaVar = ioaVarArr[b];
        if (ioaVar.o) {
            return ioaVar.e();
        }
        if (ioaVar.a.size() == 0 && !ioaVarArr[b].g) {
            return 1;
        }
        if (ioaVarArr[b].a.size() == 0) {
            ioa ioaVar2 = ioaVarArr[b];
            boolean[] zArr = ioaVar2.i;
            if ((!zArr[0] || !zArr[1]) && ioaVar2.l) {
                return 0;
            }
        }
        if (ioaVarArr[b].e() == 0) {
            int size = ioaVarArr[b].c().size() + ioaVarArr[b].d();
            if (size != 0) {
                ioa ioaVar3 = ioaVarArr[b];
                boolean[] zArr2 = ioaVar3.i;
                if (!zArr2[0] || !zArr2[1]) {
                    boolean z = ioaVar3.r;
                    if (z) {
                        i = ioaVar3.u;
                    } else {
                        i = ioaVar3.n;
                    }
                    if (i != 0) {
                        if (z) {
                            i2 = ioaVar3.u;
                        } else {
                            i2 = ioaVar3.n;
                        }
                        return i2 + size;
                    }
                    return size + 1;
                }
                return size;
            }
            return size;
        }
        return Math.max(ioaVarArr[b].e(), ioaVarArr[b].c().size() + ioaVarArr[b].d());
    }

    @Override
    public final int d(int i) {
        ioa[] ioaVarArr = this.f.w1;
        byte b = this.d;
        if (ioaVarArr[b].c.size() == 0 && !ioaVarArr[b].g) {
            return 9;
        }
        ioa ioaVar = ioaVarArr[b];
        int i2 = ioaVar.m;
        if (i >= i2 && i < ioaVar.a.size() + i2) {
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
    public final void t(od9 od9Var, int i) {
        boolean z;
        char c;
        boolean z2;
        char c2;
        toa toaVar = this.f;
        long j = toaVar.m1;
        SparseArray[] sparseArrayArr = toaVar.c1;
        ioa ioaVar = toaVar.w1[this.d];
        ArrayList arrayList = ioaVar.a;
        int i2 = od9Var.f;
        View view = od9Var.a;
        boolean z3 = false;
        if (i2 != 7) {
            if (i2 == 10 && (view instanceof jka)) {
                jka jkaVar = (jka) view;
                s87 s87Var = (s87) arrayList.get(i - ioaVar.m);
                if (i != arrayList.size() - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                jkaVar.f(s87Var, z2);
                if (toaVar.F1) {
                    if (s87.B0(s87Var.k) == j) {
                        c2 = 0;
                    } else {
                        c2 = 1;
                    }
                    if (sparseArrayArr[c2].indexOfKey(s87Var.e1()) >= 0) {
                        z3 = true;
                    }
                    jkaVar.e(z3, !toaVar.e1);
                    return;
                }
                jkaVar.e(false, !toaVar.e1);
            }
        } else if (!(view instanceof nka)) {
        } else {
            nka nkaVar = (nka) view;
            s87 s87Var2 = (s87) arrayList.get(i - ioaVar.m);
            if (i != arrayList.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            nkaVar.c(s87Var2, z);
            if (toaVar.F1) {
                if (s87.B0(s87Var2.k) == j) {
                    c = 0;
                } else {
                    c = 1;
                }
                if (sparseArrayArr[c].indexOfKey(s87Var2.e1()) >= 0) {
                    z3 = true;
                }
                nkaVar.b(z3, !toaVar.e1);
                return;
            }
            nkaVar.b(false, !toaVar.e1);
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        View view;
        View nj4Var;
        toa toaVar = this.f;
        kn4 kn4Var = toaVar.E;
        ArrayList arrayList = toaVar.J0;
        rtb rtbVar = toaVar.I1;
        Context context = this.c;
        if (i != 7) {
            byte b = this.d;
            if (i != 8) {
                if (i != 9) {
                    if (b == 4 && !arrayList.isEmpty()) {
                        View view2 = (View) arrayList.get(0);
                        arrayList.remove(0);
                        ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                        nj4Var = view2;
                        if (viewGroup2 != null) {
                            viewGroup2.removeView(view2);
                            nj4Var = view2;
                        }
                    } else {
                        nj4Var = new nj4(this, context, rtbVar, (byte) 2);
                    }
                    jka jkaVar = (jka) nj4Var;
                    jkaVar.setGlobalGradientView(kn4Var);
                    view = nj4Var;
                    if (b == 4) {
                        toaVar.K0.add(jkaVar);
                        view = nj4Var;
                    }
                } else {
                    ji G = toa.G(b, toaVar.m1, rtbVar, context);
                    G.setLayoutParams(new ad9(-1, -1));
                    return new od9(G);
                }
            } else {
                kn4 kn4Var2 = new kn4(context, rtbVar);
                if (b == 2) {
                    kn4Var2.setViewType(4);
                } else {
                    kn4Var2.setViewType(3);
                }
                kn4Var2.x = false;
                kn4Var2.setIsSingleCell(true);
                kn4Var2.setGlobalGradientView(kn4Var);
                view = kn4Var2;
            }
        } else {
            nka nkaVar = new nka(0, rtbVar, context);
            nkaVar.setGlobalGradientView(kn4Var);
            view = nkaVar;
        }
        return my6.h(view, view, -1, -2);
    }
}
