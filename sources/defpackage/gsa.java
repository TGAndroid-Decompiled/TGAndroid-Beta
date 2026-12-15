package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class gsa extends of9 {
    public final Context c;
    public final byte d;
    public boolean e;
    public final tsa f;

    public gsa(tsa tsaVar, Context context, int i) {
        this.f = tsaVar;
        this.c = context;
        this.d = i;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        return true;
    }

    @Override
    public final String F(int i) {
        ArrayList arrayList = this.f.w1[this.d].e;
        if (!arrayList.isEmpty()) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (i <= ((tra) arrayList.get(i2)).b) {
                    return ((tra) arrayList.get(i2)).a;
                }
            }
            return ((tra) o40.h(1, arrayList)).a;
        }
        return "";
    }

    @Override
    public final void G(gg9 gg9Var, float f, int[] iArr) {
        int measuredHeight = gg9Var.getChildAt(0).getMeasuredHeight();
        float e = f * ((e() * measuredHeight) - (gg9Var.getMeasuredHeight() - gg9Var.getPaddingTop()));
        iArr[0] = (int) (e / measuredHeight);
        iArr[1] = ((int) e) % measuredHeight;
    }

    @Override
    public final void J(gg9 gg9Var) {
        if (this.e) {
            this.e = false;
            int i = 0;
            for (int i2 = 0; i2 < gg9Var.getChildCount() && (i = tsa.S(gg9Var.getChildAt(i2))) == 0; i2++) {
            }
            if (i == 0) {
                this.f.N(this.d, gg9Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.e = true;
        nra R = this.f.R(this.d);
        if (R != null) {
            tsa.q1(R, null, false);
        }
    }

    @Override
    public final int b() {
        int i;
        int i2;
        isa[] isaVarArr = this.f.w1;
        byte b = this.d;
        isa isaVar = isaVarArr[b];
        if (isaVar.o) {
            return isaVar.e();
        }
        if (isaVar.a.size() == 0 && !isaVarArr[b].g) {
            return 1;
        }
        if (isaVarArr[b].a.size() == 0) {
            isa isaVar2 = isaVarArr[b];
            boolean[] zArr = isaVar2.i;
            if ((!zArr[0] || !zArr[1]) && isaVar2.l) {
                return 0;
            }
        }
        if (isaVarArr[b].e() == 0) {
            int size = isaVarArr[b].c().size() + isaVarArr[b].d();
            if (size != 0) {
                isa isaVar3 = isaVarArr[b];
                boolean[] zArr2 = isaVar3.i;
                if (!zArr2[0] || !zArr2[1]) {
                    boolean z = isaVar3.r;
                    if (z) {
                        i = isaVar3.u;
                    } else {
                        i = isaVar3.n;
                    }
                    if (i != 0) {
                        if (z) {
                            i2 = isaVar3.u;
                        } else {
                            i2 = isaVar3.n;
                        }
                        return i2 + size;
                    }
                    return size + 1;
                }
                return size;
            }
            return size;
        }
        return Math.max(isaVarArr[b].e(), isaVarArr[b].c().size() + isaVarArr[b].d());
    }

    @Override
    public final int d(int i) {
        isa[] isaVarArr = this.f.w1;
        byte b = this.d;
        if (isaVarArr[b].c.size() == 0 && !isaVarArr[b].g) {
            return 9;
        }
        isa isaVar = isaVarArr[b];
        int i2 = isaVar.m;
        if (i >= i2 && i < isaVar.a.size() + i2) {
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
    public final void t(hh9 hh9Var, int i) {
        boolean z;
        char c;
        boolean z2;
        char c2;
        tsa tsaVar = this.f;
        long j = tsaVar.m1;
        SparseArray[] sparseArrayArr = tsaVar.c1;
        isa isaVar = tsaVar.w1[this.d];
        ArrayList arrayList = isaVar.a;
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        boolean z3 = false;
        if (i2 != 7) {
            if (i2 == 10 && (view instanceof hoa)) {
                hoa hoaVar = (hoa) view;
                db7 db7Var = (db7) arrayList.get(i - isaVar.m);
                if (i != arrayList.size() - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                hoaVar.f(db7Var, z2);
                if (tsaVar.F1) {
                    if (db7.B0(db7Var.k) == j) {
                        c2 = 0;
                    } else {
                        c2 = 1;
                    }
                    if (sparseArrayArr[c2].indexOfKey(db7Var.f1()) >= 0) {
                        z3 = true;
                    }
                    hoaVar.e(z3, !tsaVar.e1);
                    return;
                }
                hoaVar.e(false, !tsaVar.e1);
            }
        } else if (!(view instanceof loa)) {
        } else {
            loa loaVar = (loa) view;
            db7 db7Var2 = (db7) arrayList.get(i - isaVar.m);
            if (i != arrayList.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            loaVar.c(db7Var2, z);
            if (tsaVar.F1) {
                if (db7.B0(db7Var2.k) == j) {
                    c = 0;
                } else {
                    c = 1;
                }
                if (sparseArrayArr[c].indexOfKey(db7Var2.f1()) >= 0) {
                    z3 = true;
                }
                loaVar.b(z3, !tsaVar.e1);
                return;
            }
            loaVar.b(false, !tsaVar.e1);
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        View view;
        View tk4Var;
        tsa tsaVar = this.f;
        ro4 ro4Var = tsaVar.E;
        ArrayList arrayList = tsaVar.J0;
        cyb cybVar = tsaVar.I1;
        Context context = this.c;
        if (i != 7) {
            byte b = this.d;
            if (i != 8) {
                if (i != 9) {
                    if (b == 4 && !arrayList.isEmpty()) {
                        View view2 = (View) arrayList.get(0);
                        arrayList.remove(0);
                        ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                        tk4Var = view2;
                        if (viewGroup2 != null) {
                            viewGroup2.removeView(view2);
                            tk4Var = view2;
                        }
                    } else {
                        tk4Var = new tk4(this, context, cybVar, (byte) 2);
                    }
                    hoa hoaVar = (hoa) tk4Var;
                    hoaVar.setGlobalGradientView(ro4Var);
                    view = tk4Var;
                    if (b == 4) {
                        tsaVar.K0.add(hoaVar);
                        view = tk4Var;
                    }
                } else {
                    wi H = tsa.H(b, tsaVar.m1, cybVar, context);
                    H.setLayoutParams(new tg9(-1, -1));
                    return new hh9(H);
                }
            } else {
                ro4 ro4Var2 = new ro4(context, cybVar);
                if (b == 2) {
                    ro4Var2.setViewType(4);
                } else {
                    ro4Var2.setViewType(3);
                }
                ro4Var2.x = false;
                ro4Var2.setIsSingleCell(true);
                ro4Var2.setGlobalGradientView(ro4Var);
                view = ro4Var2;
            }
        } else {
            loa loaVar = new loa(0, cybVar, context);
            loaVar.setGlobalGradientView(ro4Var);
            view = loaVar;
        }
        return g37.h(view, view, -1, -2);
    }
}
