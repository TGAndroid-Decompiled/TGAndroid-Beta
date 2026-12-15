package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class dsa extends lf9 {
    public final Context c;
    public final byte d;
    public boolean e;
    public final qsa f;

    public dsa(qsa qsaVar, Context context, int i) {
        this.f = qsaVar;
        this.c = context;
        this.d = i;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        return true;
    }

    @Override
    public final String F(int i) {
        ArrayList arrayList = this.f.w1[this.d].e;
        if (!arrayList.isEmpty()) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (i <= ((qra) arrayList.get(i2)).b) {
                    return ((qra) arrayList.get(i2)).a;
                }
            }
            return ((qra) o40.h(1, arrayList)).a;
        }
        return "";
    }

    @Override
    public final void G(dg9 dg9Var, float f, int[] iArr) {
        int measuredHeight = dg9Var.getChildAt(0).getMeasuredHeight();
        float e = f * ((e() * measuredHeight) - (dg9Var.getMeasuredHeight() - dg9Var.getPaddingTop()));
        iArr[0] = (int) (e / measuredHeight);
        iArr[1] = ((int) e) % measuredHeight;
    }

    @Override
    public final void J(dg9 dg9Var) {
        if (this.e) {
            this.e = false;
            int i = 0;
            for (int i2 = 0; i2 < dg9Var.getChildCount() && (i = qsa.S(dg9Var.getChildAt(i2))) == 0; i2++) {
            }
            if (i == 0) {
                this.f.N(this.d, dg9Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.e = true;
        kra R = this.f.R(this.d);
        if (R != null) {
            qsa.q1(R, null, false);
        }
    }

    @Override
    public final int b() {
        int i;
        int i2;
        fsa[] fsaVarArr = this.f.w1;
        byte b = this.d;
        fsa fsaVar = fsaVarArr[b];
        if (fsaVar.o) {
            return fsaVar.e();
        }
        if (fsaVar.a.size() == 0 && !fsaVarArr[b].g) {
            return 1;
        }
        if (fsaVarArr[b].a.size() == 0) {
            fsa fsaVar2 = fsaVarArr[b];
            boolean[] zArr = fsaVar2.i;
            if ((!zArr[0] || !zArr[1]) && fsaVar2.l) {
                return 0;
            }
        }
        if (fsaVarArr[b].e() == 0) {
            int size = fsaVarArr[b].c().size() + fsaVarArr[b].d();
            if (size != 0) {
                fsa fsaVar3 = fsaVarArr[b];
                boolean[] zArr2 = fsaVar3.i;
                if (!zArr2[0] || !zArr2[1]) {
                    boolean z = fsaVar3.r;
                    if (z) {
                        i = fsaVar3.u;
                    } else {
                        i = fsaVar3.n;
                    }
                    if (i != 0) {
                        if (z) {
                            i2 = fsaVar3.u;
                        } else {
                            i2 = fsaVar3.n;
                        }
                        return i2 + size;
                    }
                    return size + 1;
                }
                return size;
            }
            return size;
        }
        return Math.max(fsaVarArr[b].e(), fsaVarArr[b].c().size() + fsaVarArr[b].d());
    }

    @Override
    public final int d(int i) {
        fsa[] fsaVarArr = this.f.w1;
        byte b = this.d;
        if (fsaVarArr[b].c.size() == 0 && !fsaVarArr[b].g) {
            return 9;
        }
        fsa fsaVar = fsaVarArr[b];
        int i2 = fsaVar.m;
        if (i >= i2 && i < fsaVar.a.size() + i2) {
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
    public final void t(eh9 eh9Var, int i) {
        boolean z;
        char c;
        boolean z2;
        char c2;
        qsa qsaVar = this.f;
        long j = qsaVar.m1;
        SparseArray[] sparseArrayArr = qsaVar.c1;
        fsa fsaVar = qsaVar.w1[this.d];
        ArrayList arrayList = fsaVar.a;
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        boolean z3 = false;
        if (i2 != 7) {
            if (i2 == 10 && (view instanceof eoa)) {
                eoa eoaVar = (eoa) view;
                ab7 ab7Var = (ab7) arrayList.get(i - fsaVar.m);
                if (i != arrayList.size() - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                eoaVar.f(ab7Var, z2);
                if (qsaVar.F1) {
                    if (ab7.B0(ab7Var.k) == j) {
                        c2 = 0;
                    } else {
                        c2 = 1;
                    }
                    if (sparseArrayArr[c2].indexOfKey(ab7Var.f1()) >= 0) {
                        z3 = true;
                    }
                    eoaVar.e(z3, !qsaVar.e1);
                    return;
                }
                eoaVar.e(false, !qsaVar.e1);
            }
        } else if (!(view instanceof ioa)) {
        } else {
            ioa ioaVar = (ioa) view;
            ab7 ab7Var2 = (ab7) arrayList.get(i - fsaVar.m);
            if (i != arrayList.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            ioaVar.c(ab7Var2, z);
            if (qsaVar.F1) {
                if (ab7.B0(ab7Var2.k) == j) {
                    c = 0;
                } else {
                    c = 1;
                }
                if (sparseArrayArr[c].indexOfKey(ab7Var2.f1()) >= 0) {
                    z3 = true;
                }
                ioaVar.b(z3, !qsaVar.e1);
                return;
            }
            ioaVar.b(false, !qsaVar.e1);
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        View view;
        View sk4Var;
        qsa qsaVar = this.f;
        qo4 qo4Var = qsaVar.E;
        ArrayList arrayList = qsaVar.J0;
        yxb yxbVar = qsaVar.I1;
        Context context = this.c;
        if (i != 7) {
            byte b = this.d;
            if (i != 8) {
                if (i != 9) {
                    if (b == 4 && !arrayList.isEmpty()) {
                        View view2 = (View) arrayList.get(0);
                        arrayList.remove(0);
                        ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                        sk4Var = view2;
                        if (viewGroup2 != null) {
                            viewGroup2.removeView(view2);
                            sk4Var = view2;
                        }
                    } else {
                        sk4Var = new sk4(this, context, yxbVar, (byte) 2);
                    }
                    eoa eoaVar = (eoa) sk4Var;
                    eoaVar.setGlobalGradientView(qo4Var);
                    view = sk4Var;
                    if (b == 4) {
                        qsaVar.K0.add(eoaVar);
                        view = sk4Var;
                    }
                } else {
                    wi H = qsa.H(b, qsaVar.m1, yxbVar, context);
                    H.setLayoutParams(new qg9(-1, -1));
                    return new eh9(H);
                }
            } else {
                qo4 qo4Var2 = new qo4(context, yxbVar);
                if (b == 2) {
                    qo4Var2.setViewType(4);
                } else {
                    qo4Var2.setViewType(3);
                }
                qo4Var2.x = false;
                qo4Var2.setIsSingleCell(true);
                qo4Var2.setGlobalGradientView(qo4Var);
                view = qo4Var2;
            }
        } else {
            ioa ioaVar = new ioa(0, yxbVar, context);
            ioaVar.setGlobalGradientView(qo4Var);
            view = ioaVar;
        }
        return d37.h(view, view, -1, -2);
    }
}
