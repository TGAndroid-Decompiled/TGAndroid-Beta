package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class f1b extends wn9 {
    public final Context c;
    public final byte d;
    public boolean e;
    public final s1b f;

    public f1b(s1b s1bVar, Context context, int i) {
        this.f = s1bVar;
        this.c = context;
        this.d = i;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        return true;
    }

    @Override
    public final String F(int i) {
        ArrayList arrayList = this.f.i1[this.d].e;
        if (!arrayList.isEmpty()) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (i <= ((s0b) arrayList.get(i2)).b) {
                    return ((s0b) arrayList.get(i2)).a;
                }
            }
            return ((s0b) w50.g(1, arrayList)).a;
        }
        return "";
    }

    @Override
    public final void G(oo9 oo9Var, float f, int[] iArr) {
        int measuredHeight = oo9Var.getChildAt(0).getMeasuredHeight();
        float e = f * ((e() * measuredHeight) - (oo9Var.getMeasuredHeight() - oo9Var.getPaddingTop()));
        iArr[0] = (int) (e / measuredHeight);
        iArr[1] = ((int) e) % measuredHeight;
    }

    @Override
    public final void J(oo9 oo9Var) {
        if (this.e) {
            this.e = false;
            int i = 0;
            for (int i2 = 0; i2 < oo9Var.getChildCount() && (i = s1b.R(oo9Var.getChildAt(i2))) == 0; i2++) {
            }
            if (i == 0) {
                this.f.N(this.d, oo9Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.e = true;
        o0b Q = this.f.Q(this.d);
        if (Q != null) {
            s1b.s1(Q, null, false);
        }
    }

    @Override
    public final int b() {
        h1b[] h1bVarArr = this.f.i1;
        byte b = this.d;
        h1b h1bVar = h1bVarArr[b];
        if (h1bVar.o) {
            return h1bVar.c();
        }
        if (h1bVar.a.size() == 0 && !h1bVarArr[b].g) {
            return 1;
        }
        if (h1bVarArr[b].a.size() == 0) {
            h1b h1bVar2 = h1bVarArr[b];
            boolean[] zArr = h1bVar2.i;
            if ((!zArr[0] || !zArr[1]) && h1bVar2.l) {
                return 0;
            }
        }
        if (h1bVarArr[b].c() == 0) {
            h1b h1bVar3 = h1bVarArr[b];
            int size = h1bVar3.a.size() + h1bVar3.m;
            if (size != 0) {
                h1b h1bVar4 = h1bVarArr[b];
                boolean[] zArr2 = h1bVar4.i;
                if (!zArr2[0] || !zArr2[1]) {
                    int i = h1bVar4.n;
                    if (i != 0) {
                        return size + i;
                    }
                    return size + 1;
                }
                return size;
            }
            return size;
        }
        int c = h1bVarArr[b].c();
        h1b h1bVar5 = h1bVarArr[b];
        return Math.max(c, h1bVar5.a.size() + h1bVar5.m);
    }

    @Override
    public final int d(int i) {
        h1b[] h1bVarArr = this.f.i1;
        byte b = this.d;
        if (h1bVarArr[b].c.size() == 0 && !h1bVarArr[b].g) {
            return 9;
        }
        h1b h1bVar = h1bVarArr[b];
        int i2 = h1bVar.m;
        if (i >= i2 && i < h1bVar.a.size() + i2) {
            if (b != 2 && b != 4) {
                return 7;
            }
            return 10;
        }
        return 8;
    }

    @Override
    public final int e() {
        return this.f.i1[this.d].c();
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        boolean z;
        char c;
        boolean z2;
        char c2;
        s1b s1bVar = this.f;
        long j = s1bVar.c1;
        SparseArray[] sparseArrayArr = s1bVar.S0;
        h1b h1bVar = s1bVar.i1[this.d];
        ArrayList arrayList = h1bVar.a;
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        boolean z3 = false;
        if (i2 != 7) {
            if (i2 == 10 && (view instanceof nxa)) {
                nxa nxaVar = (nxa) view;
                vh7 vh7Var = (vh7) arrayList.get(i - h1bVar.m);
                if (i != arrayList.size() - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                nxaVar.f(vh7Var, z2);
                if (s1bVar.r1) {
                    if (vh7.E0(vh7Var.k) == j) {
                        c2 = 0;
                    } else {
                        c2 = 1;
                    }
                    if (sparseArrayArr[c2].indexOfKey(vh7Var.i1()) >= 0) {
                        z3 = true;
                    }
                    nxaVar.e(z3, !s1bVar.U0);
                    return;
                }
                nxaVar.e(false, !s1bVar.U0);
            }
        } else if (!(view instanceof rxa)) {
        } else {
            rxa rxaVar = (rxa) view;
            vh7 vh7Var2 = (vh7) arrayList.get(i - h1bVar.m);
            if (i != arrayList.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            rxaVar.c(vh7Var2, z);
            if (s1bVar.r1) {
                if (vh7.E0(vh7Var2.k) == j) {
                    c = 0;
                } else {
                    c = 1;
                }
                if (sparseArrayArr[c].indexOfKey(vh7Var2.i1()) >= 0) {
                    z3 = true;
                }
                rxaVar.b(z3, !s1bVar.U0);
                return;
            }
            rxaVar.b(false, !s1bVar.U0);
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        View ip4Var;
        s1b s1bVar = this.f;
        it4 it4Var = s1bVar.b;
        ArrayList arrayList = s1bVar.x0;
        krd krdVar = s1bVar.u1;
        Context context = this.c;
        if (i != 7) {
            byte b = this.d;
            if (i != 8) {
                if (i != 9) {
                    if (b == 4 && !arrayList.isEmpty()) {
                        View view2 = (View) arrayList.get(0);
                        arrayList.remove(0);
                        ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                        ip4Var = view2;
                        if (viewGroup2 != null) {
                            viewGroup2.removeView(view2);
                            ip4Var = view2;
                        }
                    } else {
                        ip4Var = new ip4(this, context, krdVar, (byte) 2);
                    }
                    nxa nxaVar = (nxa) ip4Var;
                    nxaVar.setGlobalGradientView(it4Var);
                    view = ip4Var;
                    if (b == 4) {
                        s1bVar.y0.add(nxaVar);
                        view = ip4Var;
                    }
                } else {
                    wj G = s1b.G(b, s1bVar.c1, krdVar, context);
                    G.setLayoutParams(new bp9(-1, -1));
                    return new pp9(G);
                }
            } else {
                it4 it4Var2 = new it4(context, krdVar);
                if (b == 2) {
                    it4Var2.setViewType(4);
                } else {
                    it4Var2.setViewType(3);
                }
                it4Var2.x = false;
                it4Var2.setIsSingleCell(true);
                it4Var2.setGlobalGradientView(it4Var);
                view = it4Var2;
            }
        } else {
            rxa rxaVar = new rxa(0, krdVar, context);
            rxaVar.setGlobalGradientView(it4Var);
            view = rxaVar;
        }
        return qz6.h(view, view, -1, -2);
    }
}
