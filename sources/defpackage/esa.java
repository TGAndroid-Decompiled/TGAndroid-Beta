package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class esa extends mf9 {
    public final Context c;
    public final byte d;
    public boolean e;
    public final rsa f;

    public esa(rsa rsaVar, Context context, int i) {
        this.f = rsaVar;
        this.c = context;
        this.d = i;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        return true;
    }

    @Override
    public final String F(int i) {
        ArrayList arrayList = this.f.w1[this.d].e;
        if (!arrayList.isEmpty()) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (i <= ((rra) arrayList.get(i2)).b) {
                    return ((rra) arrayList.get(i2)).a;
                }
            }
            return ((rra) o40.h(1, arrayList)).a;
        }
        return "";
    }

    @Override
    public final void G(eg9 eg9Var, float f, int[] iArr) {
        int measuredHeight = eg9Var.getChildAt(0).getMeasuredHeight();
        float e = f * ((e() * measuredHeight) - (eg9Var.getMeasuredHeight() - eg9Var.getPaddingTop()));
        iArr[0] = (int) (e / measuredHeight);
        iArr[1] = ((int) e) % measuredHeight;
    }

    @Override
    public final void J(eg9 eg9Var) {
        if (this.e) {
            this.e = false;
            int i = 0;
            for (int i2 = 0; i2 < eg9Var.getChildCount() && (i = rsa.S(eg9Var.getChildAt(i2))) == 0; i2++) {
            }
            if (i == 0) {
                this.f.N(this.d, eg9Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.e = true;
        lra R = this.f.R(this.d);
        if (R != null) {
            rsa.q1(R, null, false);
        }
    }

    @Override
    public final int b() {
        int i;
        int i2;
        gsa[] gsaVarArr = this.f.w1;
        byte b = this.d;
        gsa gsaVar = gsaVarArr[b];
        if (gsaVar.o) {
            return gsaVar.e();
        }
        if (gsaVar.a.size() == 0 && !gsaVarArr[b].g) {
            return 1;
        }
        if (gsaVarArr[b].a.size() == 0) {
            gsa gsaVar2 = gsaVarArr[b];
            boolean[] zArr = gsaVar2.i;
            if ((!zArr[0] || !zArr[1]) && gsaVar2.l) {
                return 0;
            }
        }
        if (gsaVarArr[b].e() == 0) {
            int size = gsaVarArr[b].c().size() + gsaVarArr[b].d();
            if (size != 0) {
                gsa gsaVar3 = gsaVarArr[b];
                boolean[] zArr2 = gsaVar3.i;
                if (!zArr2[0] || !zArr2[1]) {
                    boolean z = gsaVar3.r;
                    if (z) {
                        i = gsaVar3.u;
                    } else {
                        i = gsaVar3.n;
                    }
                    if (i != 0) {
                        if (z) {
                            i2 = gsaVar3.u;
                        } else {
                            i2 = gsaVar3.n;
                        }
                        return i2 + size;
                    }
                    return size + 1;
                }
                return size;
            }
            return size;
        }
        return Math.max(gsaVarArr[b].e(), gsaVarArr[b].c().size() + gsaVarArr[b].d());
    }

    @Override
    public final int d(int i) {
        gsa[] gsaVarArr = this.f.w1;
        byte b = this.d;
        if (gsaVarArr[b].c.size() == 0 && !gsaVarArr[b].g) {
            return 9;
        }
        gsa gsaVar = gsaVarArr[b];
        int i2 = gsaVar.m;
        if (i >= i2 && i < gsaVar.a.size() + i2) {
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
    public final void t(fh9 fh9Var, int i) {
        boolean z;
        char c;
        boolean z2;
        char c2;
        rsa rsaVar = this.f;
        long j = rsaVar.m1;
        SparseArray[] sparseArrayArr = rsaVar.c1;
        gsa gsaVar = rsaVar.w1[this.d];
        ArrayList arrayList = gsaVar.a;
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        boolean z3 = false;
        if (i2 != 7) {
            if (i2 == 10 && (view instanceof foa)) {
                foa foaVar = (foa) view;
                bb7 bb7Var = (bb7) arrayList.get(i - gsaVar.m);
                if (i != arrayList.size() - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                foaVar.f(bb7Var, z2);
                if (rsaVar.F1) {
                    if (bb7.B0(bb7Var.k) == j) {
                        c2 = 0;
                    } else {
                        c2 = 1;
                    }
                    if (sparseArrayArr[c2].indexOfKey(bb7Var.f1()) >= 0) {
                        z3 = true;
                    }
                    foaVar.e(z3, !rsaVar.e1);
                    return;
                }
                foaVar.e(false, !rsaVar.e1);
            }
        } else if (!(view instanceof joa)) {
        } else {
            joa joaVar = (joa) view;
            bb7 bb7Var2 = (bb7) arrayList.get(i - gsaVar.m);
            if (i != arrayList.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            joaVar.c(bb7Var2, z);
            if (rsaVar.F1) {
                if (bb7.B0(bb7Var2.k) == j) {
                    c = 0;
                } else {
                    c = 1;
                }
                if (sparseArrayArr[c].indexOfKey(bb7Var2.f1()) >= 0) {
                    z3 = true;
                }
                joaVar.b(z3, !rsaVar.e1);
                return;
            }
            joaVar.b(false, !rsaVar.e1);
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        View view;
        View tk4Var;
        rsa rsaVar = this.f;
        ro4 ro4Var = rsaVar.E;
        ArrayList arrayList = rsaVar.J0;
        ayb aybVar = rsaVar.I1;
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
                        tk4Var = new tk4(this, context, aybVar, (byte) 2);
                    }
                    foa foaVar = (foa) tk4Var;
                    foaVar.setGlobalGradientView(ro4Var);
                    view = tk4Var;
                    if (b == 4) {
                        rsaVar.K0.add(foaVar);
                        view = tk4Var;
                    }
                } else {
                    wi H = rsa.H(b, rsaVar.m1, aybVar, context);
                    H.setLayoutParams(new rg9(-1, -1));
                    return new fh9(H);
                }
            } else {
                ro4 ro4Var2 = new ro4(context, aybVar);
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
            joa joaVar = new joa(0, aybVar, context);
            joaVar.setGlobalGradientView(ro4Var);
            view = joaVar;
        }
        return e37.h(view, view, -1, -2);
    }
}
