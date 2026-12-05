package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class opa extends bd9 {
    public final Context c;
    public final byte d;
    public boolean e;
    public final bqa f;

    public opa(bqa bqaVar, Context context, int i) {
        this.f = bqaVar;
        this.c = context;
        this.d = i;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        return true;
    }

    @Override
    public final String F(int i) {
        ArrayList arrayList = this.f.w1[this.d].e;
        if (!arrayList.isEmpty()) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (i <= ((bpa) arrayList.get(i2)).b) {
                    return ((bpa) arrayList.get(i2)).a;
                }
            }
            return ((bpa) a10.g(1, arrayList)).a;
        }
        return "";
    }

    @Override
    public final void G(td9 td9Var, float f, int[] iArr) {
        int measuredHeight = td9Var.getChildAt(0).getMeasuredHeight();
        float e = f * ((e() * measuredHeight) - (td9Var.getMeasuredHeight() - td9Var.getPaddingTop()));
        iArr[0] = (int) (e / measuredHeight);
        iArr[1] = ((int) e) % measuredHeight;
    }

    @Override
    public final void J(td9 td9Var) {
        if (this.e) {
            this.e = false;
            int i = 0;
            for (int i2 = 0; i2 < td9Var.getChildCount() && (i = bqa.S(td9Var.getChildAt(i2))) == 0; i2++) {
            }
            if (i == 0) {
                this.f.N(this.d, td9Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.e = true;
        xoa R = this.f.R(this.d);
        if (R != null) {
            bqa.q1(R, null, false);
        }
    }

    @Override
    public final int b() {
        int i;
        int i2;
        qpa[] qpaVarArr = this.f.w1;
        byte b = this.d;
        qpa qpaVar = qpaVarArr[b];
        if (qpaVar.o) {
            return qpaVar.e();
        }
        if (qpaVar.a.size() == 0 && !qpaVarArr[b].g) {
            return 1;
        }
        if (qpaVarArr[b].a.size() == 0) {
            qpa qpaVar2 = qpaVarArr[b];
            boolean[] zArr = qpaVar2.i;
            if ((!zArr[0] || !zArr[1]) && qpaVar2.l) {
                return 0;
            }
        }
        if (qpaVarArr[b].e() == 0) {
            int size = qpaVarArr[b].c().size() + qpaVarArr[b].d();
            if (size != 0) {
                qpa qpaVar3 = qpaVarArr[b];
                boolean[] zArr2 = qpaVar3.i;
                if (!zArr2[0] || !zArr2[1]) {
                    boolean z = qpaVar3.r;
                    if (z) {
                        i = qpaVar3.u;
                    } else {
                        i = qpaVar3.n;
                    }
                    if (i != 0) {
                        if (z) {
                            i2 = qpaVar3.u;
                        } else {
                            i2 = qpaVar3.n;
                        }
                        return i2 + size;
                    }
                    return size + 1;
                }
                return size;
            }
            return size;
        }
        return Math.max(qpaVarArr[b].e(), qpaVarArr[b].c().size() + qpaVarArr[b].d());
    }

    @Override
    public final int d(int i) {
        qpa[] qpaVarArr = this.f.w1;
        byte b = this.d;
        if (qpaVarArr[b].c.size() == 0 && !qpaVarArr[b].g) {
            return 9;
        }
        qpa qpaVar = qpaVarArr[b];
        int i2 = qpaVar.m;
        if (i >= i2 && i < qpaVar.a.size() + i2) {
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
    public final void t(ue9 ue9Var, int i) {
        boolean z;
        char c;
        boolean z2;
        char c2;
        bqa bqaVar = this.f;
        long j = bqaVar.m1;
        SparseArray[] sparseArrayArr = bqaVar.c1;
        qpa qpaVar = bqaVar.w1[this.d];
        ArrayList arrayList = qpaVar.a;
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        boolean z3 = false;
        if (i2 != 7) {
            if (i2 == 10 && (view instanceof qla)) {
                qla qlaVar = (qla) view;
                e97 e97Var = (e97) arrayList.get(i - qpaVar.m);
                if (i != arrayList.size() - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                qlaVar.f(e97Var, z2);
                if (bqaVar.F1) {
                    if (e97.B0(e97Var.k) == j) {
                        c2 = 0;
                    } else {
                        c2 = 1;
                    }
                    if (sparseArrayArr[c2].indexOfKey(e97Var.f1()) >= 0) {
                        z3 = true;
                    }
                    qlaVar.e(z3, !bqaVar.e1);
                    return;
                }
                qlaVar.e(false, !bqaVar.e1);
            }
        } else if (!(view instanceof vla)) {
        } else {
            vla vlaVar = (vla) view;
            e97 e97Var2 = (e97) arrayList.get(i - qpaVar.m);
            if (i != arrayList.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            vlaVar.c(e97Var2, z);
            if (bqaVar.F1) {
                if (e97.B0(e97Var2.k) == j) {
                    c = 0;
                } else {
                    c = 1;
                }
                if (sparseArrayArr[c].indexOfKey(e97Var2.f1()) >= 0) {
                    z3 = true;
                }
                vlaVar.b(z3, !bqaVar.e1);
                return;
            }
            vlaVar.b(false, !bqaVar.e1);
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        View view;
        View yj4Var;
        bqa bqaVar = this.f;
        vn4 vn4Var = bqaVar.E;
        ArrayList arrayList = bqaVar.J0;
        hvb hvbVar = bqaVar.I1;
        Context context = this.c;
        if (i != 7) {
            byte b = this.d;
            if (i != 8) {
                if (i != 9) {
                    if (b == 4 && !arrayList.isEmpty()) {
                        View view2 = (View) arrayList.get(0);
                        arrayList.remove(0);
                        ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                        yj4Var = view2;
                        if (viewGroup2 != null) {
                            viewGroup2.removeView(view2);
                            yj4Var = view2;
                        }
                    } else {
                        yj4Var = new yj4(this, context, hvbVar, (byte) 2);
                    }
                    qla qlaVar = (qla) yj4Var;
                    qlaVar.setGlobalGradientView(vn4Var);
                    view = yj4Var;
                    if (b == 4) {
                        bqaVar.K0.add(qlaVar);
                        view = yj4Var;
                    }
                } else {
                    ki H = bqa.H(b, bqaVar.m1, hvbVar, context);
                    H.setLayoutParams(new ge9(-1, -1));
                    return new ue9(H);
                }
            } else {
                vn4 vn4Var2 = new vn4(context, hvbVar);
                if (b == 2) {
                    vn4Var2.setViewType(4);
                } else {
                    vn4Var2.setViewType(3);
                }
                vn4Var2.x = false;
                vn4Var2.setIsSingleCell(true);
                vn4Var2.setGlobalGradientView(vn4Var);
                view = vn4Var2;
            }
        } else {
            vla vlaVar = new vla(0, hvbVar, context);
            vlaVar.setGlobalGradientView(vn4Var);
            view = vlaVar;
        }
        return wx6.h(view, view, -1, -2);
    }
}
