package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class sna extends cb9 {
    public final Context c;
    public final byte d;
    public boolean e;
    public final foa f;

    public sna(foa foaVar, Context context, int i) {
        this.f = foaVar;
        this.c = context;
        this.d = i;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        return true;
    }

    @Override
    public final String F(int i) {
        ArrayList arrayList = this.f.w1[this.d].e;
        if (!arrayList.isEmpty()) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (i <= ((ena) arrayList.get(i2)).b) {
                    return ((ena) arrayList.get(i2)).a;
                }
            }
            return ((ena) m00.g(1, arrayList)).a;
        }
        return "";
    }

    @Override
    public final void G(ub9 ub9Var, float f, int[] iArr) {
        int measuredHeight = ub9Var.getChildAt(0).getMeasuredHeight();
        float e = f * ((e() * measuredHeight) - (ub9Var.getMeasuredHeight() - ub9Var.getPaddingTop()));
        iArr[0] = (int) (e / measuredHeight);
        iArr[1] = ((int) e) % measuredHeight;
    }

    @Override
    public final void J(ub9 ub9Var) {
        if (this.e) {
            this.e = false;
            int i = 0;
            for (int i2 = 0; i2 < ub9Var.getChildCount() && (i = foa.Q(ub9Var.getChildAt(i2))) == 0; i2++) {
            }
            if (i == 0) {
                this.f.L(this.d, ub9Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.e = true;
        zma P = this.f.P(this.d);
        if (P != null) {
            foa.m1(P, null, false);
        }
    }

    @Override
    public final int b() {
        int i;
        int i2;
        una[] unaVarArr = this.f.w1;
        byte b = this.d;
        una unaVar = unaVarArr[b];
        if (unaVar.o) {
            return unaVar.e();
        }
        if (unaVar.a.size() == 0 && !unaVarArr[b].g) {
            return 1;
        }
        if (unaVarArr[b].a.size() == 0) {
            una unaVar2 = unaVarArr[b];
            boolean[] zArr = unaVar2.i;
            if ((!zArr[0] || !zArr[1]) && unaVar2.l) {
                return 0;
            }
        }
        if (unaVarArr[b].e() == 0) {
            int size = unaVarArr[b].c().size() + unaVarArr[b].d();
            if (size != 0) {
                una unaVar3 = unaVarArr[b];
                boolean[] zArr2 = unaVar3.i;
                if (!zArr2[0] || !zArr2[1]) {
                    boolean z = unaVar3.r;
                    if (z) {
                        i = unaVar3.u;
                    } else {
                        i = unaVar3.n;
                    }
                    if (i != 0) {
                        if (z) {
                            i2 = unaVar3.u;
                        } else {
                            i2 = unaVar3.n;
                        }
                        return i2 + size;
                    }
                    return size + 1;
                }
                return size;
            }
            return size;
        }
        return Math.max(unaVarArr[b].e(), unaVarArr[b].c().size() + unaVarArr[b].d());
    }

    @Override
    public final int d(int i) {
        una[] unaVarArr = this.f.w1;
        byte b = this.d;
        if (unaVarArr[b].c.size() == 0 && !unaVarArr[b].g) {
            return 9;
        }
        una unaVar = unaVarArr[b];
        int i2 = unaVar.m;
        if (i >= i2 && i < unaVar.a.size() + i2) {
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
    public final void t(zc9 zc9Var, int i) {
        boolean z;
        char c;
        boolean z2;
        char c2;
        foa foaVar = this.f;
        long j = foaVar.m1;
        SparseArray[] sparseArrayArr = foaVar.c1;
        una unaVar = foaVar.w1[this.d];
        ArrayList arrayList = unaVar.a;
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        boolean z3 = false;
        if (i2 != 7) {
            if (i2 == 10 && (view instanceof uja)) {
                uja ujaVar = (uja) view;
                z77 z77Var = (z77) arrayList.get(i - unaVar.m);
                if (i != arrayList.size() - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ujaVar.f(z77Var, z2);
                if (foaVar.F1) {
                    if (z77.B0(z77Var.k) == j) {
                        c2 = 0;
                    } else {
                        c2 = 1;
                    }
                    if (sparseArrayArr[c2].indexOfKey(z77Var.e1()) >= 0) {
                        z3 = true;
                    }
                    ujaVar.e(z3, !foaVar.e1);
                    return;
                }
                ujaVar.e(false, !foaVar.e1);
            }
        } else if (!(view instanceof yja)) {
        } else {
            yja yjaVar = (yja) view;
            z77 z77Var2 = (z77) arrayList.get(i - unaVar.m);
            if (i != arrayList.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            yjaVar.c(z77Var2, z);
            if (foaVar.F1) {
                if (z77.B0(z77Var2.k) == j) {
                    c = 0;
                } else {
                    c = 1;
                }
                if (sparseArrayArr[c].indexOfKey(z77Var2.e1()) >= 0) {
                    z3 = true;
                }
                yjaVar.b(z3, !foaVar.e1);
                return;
            }
            yjaVar.b(false, !foaVar.e1);
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        View view;
        View ti4Var;
        foa foaVar = this.f;
        rm4 rm4Var = foaVar.E;
        ArrayList arrayList = foaVar.J0;
        atb atbVar = foaVar.I1;
        Context context = this.c;
        if (i != 7) {
            byte b = this.d;
            if (i != 8) {
                if (i != 9) {
                    if (b == 4 && !arrayList.isEmpty()) {
                        View view2 = (View) arrayList.get(0);
                        arrayList.remove(0);
                        ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                        ti4Var = view2;
                        if (viewGroup2 != null) {
                            viewGroup2.removeView(view2);
                            ti4Var = view2;
                        }
                    } else {
                        ti4Var = new ti4(this, context, atbVar, (byte) 2);
                    }
                    uja ujaVar = (uja) ti4Var;
                    ujaVar.setGlobalGradientView(rm4Var);
                    view = ti4Var;
                    if (b == 4) {
                        foaVar.K0.add(ujaVar);
                        view = ti4Var;
                    }
                } else {
                    bi G = foa.G(b, foaVar.m1, atbVar, context);
                    G.setLayoutParams(new lc9(-1, -1));
                    return new zc9(G);
                }
            } else {
                rm4 rm4Var2 = new rm4(context, atbVar);
                if (b == 2) {
                    rm4Var2.setViewType(4);
                } else {
                    rm4Var2.setViewType(3);
                }
                rm4Var2.x = false;
                rm4Var2.setIsSingleCell(true);
                rm4Var2.setGlobalGradientView(rm4Var);
                view = rm4Var2;
            }
        } else {
            yja yjaVar = new yja(0, atbVar, context);
            yjaVar.setGlobalGradientView(rm4Var);
            view = yjaVar;
        }
        return rw6.h(view, view, -1, -2);
    }
}
