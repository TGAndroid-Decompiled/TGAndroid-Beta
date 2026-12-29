package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class bsa extends kg9 {
    public final Context c;
    public final byte d;
    public boolean e;
    public final nsa f;

    public bsa(nsa nsaVar, Context context, int i) {
        this.f = nsaVar;
        this.c = context;
        this.d = i;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        return true;
    }

    @Override
    public final String F(int i) {
        ArrayList arrayList = this.f.i1[this.d].e;
        if (!arrayList.isEmpty()) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (i <= ((pra) arrayList.get(i2)).b) {
                    return ((pra) arrayList.get(i2)).a;
                }
            }
            return ((pra) h50.g(1, arrayList)).a;
        }
        return "";
    }

    @Override
    public final void G(ch9 ch9Var, float f, int[] iArr) {
        int measuredHeight = ch9Var.getChildAt(0).getMeasuredHeight();
        float e = f * ((e() * measuredHeight) - (ch9Var.getMeasuredHeight() - ch9Var.getPaddingTop()));
        iArr[0] = (int) (e / measuredHeight);
        iArr[1] = ((int) e) % measuredHeight;
    }

    @Override
    public final void J(ch9 ch9Var) {
        if (this.e) {
            this.e = false;
            int i = 0;
            for (int i2 = 0; i2 < ch9Var.getChildCount() && (i = nsa.S(ch9Var.getChildAt(i2))) == 0; i2++) {
            }
            if (i == 0) {
                this.f.N(this.d, ch9Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.e = true;
        lra R = this.f.R(this.d);
        if (R != null) {
            nsa.t1(R, null, false);
        }
    }

    @Override
    public final int b() {
        dsa[] dsaVarArr = this.f.i1;
        byte b = this.d;
        dsa dsaVar = dsaVarArr[b];
        if (dsaVar.o) {
            return dsaVar.c();
        }
        if (dsaVar.a.size() == 0 && !dsaVarArr[b].g) {
            return 1;
        }
        if (dsaVarArr[b].a.size() == 0) {
            dsa dsaVar2 = dsaVarArr[b];
            boolean[] zArr = dsaVar2.i;
            if ((!zArr[0] || !zArr[1]) && dsaVar2.l) {
                return 0;
            }
        }
        if (dsaVarArr[b].c() == 0) {
            dsa dsaVar3 = dsaVarArr[b];
            int size = dsaVar3.a.size() + dsaVar3.m;
            if (size != 0) {
                dsa dsaVar4 = dsaVarArr[b];
                boolean[] zArr2 = dsaVar4.i;
                if (!zArr2[0] || !zArr2[1]) {
                    int i = dsaVar4.n;
                    if (i != 0) {
                        return size + i;
                    }
                    return size + 1;
                }
                return size;
            }
            return size;
        }
        int c = dsaVarArr[b].c();
        dsa dsaVar5 = dsaVarArr[b];
        return Math.max(c, dsaVar5.a.size() + dsaVar5.m);
    }

    @Override
    public final int d(int i) {
        dsa[] dsaVarArr = this.f.i1;
        byte b = this.d;
        if (dsaVarArr[b].c.size() == 0 && !dsaVarArr[b].g) {
            return 9;
        }
        dsa dsaVar = dsaVarArr[b];
        int i2 = dsaVar.m;
        if (i >= i2 && i < dsaVar.a.size() + i2) {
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
    public final void t(ci9 ci9Var, int i) {
        boolean z;
        char c;
        boolean z2;
        char c2;
        nsa nsaVar = this.f;
        long j = nsaVar.c1;
        SparseArray[] sparseArrayArr = nsaVar.S0;
        dsa dsaVar = nsaVar.i1[this.d];
        ArrayList arrayList = dsaVar.a;
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        boolean z3 = false;
        if (i2 != 7) {
            if (i2 == 10 && (view instanceof yoa)) {
                yoa yoaVar = (yoa) view;
                dc7 dc7Var = (dc7) arrayList.get(i - dsaVar.m);
                if (i != arrayList.size() - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                yoaVar.f(dc7Var, z2);
                if (nsaVar.r1) {
                    if (dc7.E0(dc7Var.k) == j) {
                        c2 = 0;
                    } else {
                        c2 = 1;
                    }
                    if (sparseArrayArr[c2].indexOfKey(dc7Var.j1()) >= 0) {
                        z3 = true;
                    }
                    yoaVar.e(z3, !nsaVar.U0);
                    return;
                }
                yoaVar.e(false, !nsaVar.U0);
            }
        } else if (!(view instanceof cpa)) {
        } else {
            cpa cpaVar = (cpa) view;
            dc7 dc7Var2 = (dc7) arrayList.get(i - dsaVar.m);
            if (i != arrayList.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            cpaVar.c(dc7Var2, z);
            if (nsaVar.r1) {
                if (dc7.E0(dc7Var2.k) == j) {
                    c = 0;
                } else {
                    c = 1;
                }
                if (sparseArrayArr[c].indexOfKey(dc7Var2.j1()) >= 0) {
                    z3 = true;
                }
                cpaVar.b(z3, !nsaVar.U0);
                return;
            }
            cpaVar.b(false, !nsaVar.U0);
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        View view;
        View ql4Var;
        nsa nsaVar = this.f;
        lp4 lp4Var = nsaVar.b;
        ArrayList arrayList = nsaVar.x0;
        ule uleVar = nsaVar.u1;
        Context context = this.c;
        if (i != 7) {
            byte b = this.d;
            if (i != 8) {
                if (i != 9) {
                    if (b == 4 && !arrayList.isEmpty()) {
                        View view2 = (View) arrayList.get(0);
                        arrayList.remove(0);
                        ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                        ql4Var = view2;
                        if (viewGroup2 != null) {
                            viewGroup2.removeView(view2);
                            ql4Var = view2;
                        }
                    } else {
                        ql4Var = new ql4(this, context, uleVar, (byte) 3);
                    }
                    yoa yoaVar = (yoa) ql4Var;
                    yoaVar.setGlobalGradientView(lp4Var);
                    view = ql4Var;
                    if (b == 4) {
                        nsaVar.y0.add(yoaVar);
                        view = ql4Var;
                    }
                } else {
                    nj G = nsa.G(b, nsaVar.c1, uleVar, context);
                    G.setLayoutParams(new oh9(-1, -1));
                    return new ci9(G);
                }
            } else {
                lp4 lp4Var2 = new lp4(context, uleVar);
                if (b == 2) {
                    lp4Var2.setViewType(4);
                } else {
                    lp4Var2.setViewType(3);
                }
                lp4Var2.x = false;
                lp4Var2.setIsSingleCell(true);
                lp4Var2.setGlobalGradientView(lp4Var);
                view = lp4Var2;
            }
        } else {
            cpa cpaVar = new cpa(0, uleVar, context);
            cpaVar.setGlobalGradientView(lp4Var);
            view = cpaVar;
        }
        return zt6.i(view, view, -1, -2);
    }
}
