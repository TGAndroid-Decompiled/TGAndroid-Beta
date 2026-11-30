package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class lma extends z99 {
    public final Context c;
    public final byte d;
    public boolean e;
    public final yma f;

    public lma(yma ymaVar, Context context, int i) {
        this.f = ymaVar;
        this.c = context;
        this.d = i;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        return true;
    }

    @Override
    public final String F(int i) {
        ArrayList arrayList = this.f.w1[this.d].e;
        if (!arrayList.isEmpty()) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (i <= ((yla) arrayList.get(i2)).b) {
                    return ((yla) arrayList.get(i2)).a;
                }
            }
            return ((yla) b00.g(1, arrayList)).a;
        }
        return "";
    }

    @Override
    public final void G(ra9 ra9Var, float f, int[] iArr) {
        int measuredHeight = ra9Var.getChildAt(0).getMeasuredHeight();
        float e = f * ((e() * measuredHeight) - (ra9Var.getMeasuredHeight() - ra9Var.getPaddingTop()));
        iArr[0] = (int) (e / measuredHeight);
        iArr[1] = ((int) e) % measuredHeight;
    }

    @Override
    public final void J(ra9 ra9Var) {
        if (this.e) {
            this.e = false;
            int i = 0;
            for (int i2 = 0; i2 < ra9Var.getChildCount() && (i = yma.Q(ra9Var.getChildAt(i2))) == 0; i2++) {
            }
            if (i == 0) {
                this.f.L(this.d, ra9Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.e = true;
        tla P = this.f.P(this.d);
        if (P != null) {
            yma.m1(P, null, false);
        }
    }

    @Override
    public final int b() {
        int i;
        int i2;
        nma[] nmaVarArr = this.f.w1;
        byte b = this.d;
        nma nmaVar = nmaVarArr[b];
        if (nmaVar.o) {
            return nmaVar.e();
        }
        if (nmaVar.a.size() == 0 && !nmaVarArr[b].g) {
            return 1;
        }
        if (nmaVarArr[b].a.size() == 0) {
            nma nmaVar2 = nmaVarArr[b];
            boolean[] zArr = nmaVar2.i;
            if ((!zArr[0] || !zArr[1]) && nmaVar2.l) {
                return 0;
            }
        }
        if (nmaVarArr[b].e() == 0) {
            int size = nmaVarArr[b].c().size() + nmaVarArr[b].d();
            if (size != 0) {
                nma nmaVar3 = nmaVarArr[b];
                boolean[] zArr2 = nmaVar3.i;
                if (!zArr2[0] || !zArr2[1]) {
                    boolean z = nmaVar3.r;
                    if (z) {
                        i = nmaVar3.u;
                    } else {
                        i = nmaVar3.n;
                    }
                    if (i != 0) {
                        if (z) {
                            i2 = nmaVar3.u;
                        } else {
                            i2 = nmaVar3.n;
                        }
                        return i2 + size;
                    }
                    return size + 1;
                }
                return size;
            }
            return size;
        }
        return Math.max(nmaVarArr[b].e(), nmaVarArr[b].c().size() + nmaVarArr[b].d());
    }

    @Override
    public final int d(int i) {
        nma[] nmaVarArr = this.f.w1;
        byte b = this.d;
        if (nmaVarArr[b].c.size() == 0 && !nmaVarArr[b].g) {
            return 9;
        }
        nma nmaVar = nmaVarArr[b];
        int i2 = nmaVar.m;
        if (i >= i2 && i < nmaVar.a.size() + i2) {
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
    public final void t(ub9 ub9Var, int i) {
        boolean z;
        char c;
        boolean z2;
        char c2;
        yma ymaVar = this.f;
        long j = ymaVar.m1;
        SparseArray[] sparseArrayArr = ymaVar.c1;
        nma nmaVar = ymaVar.w1[this.d];
        ArrayList arrayList = nmaVar.a;
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        boolean z3 = false;
        if (i2 != 7) {
            if (i2 == 10 && (view instanceof oia)) {
                oia oiaVar = (oia) view;
                a77 a77Var = (a77) arrayList.get(i - nmaVar.m);
                if (i != arrayList.size() - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                oiaVar.f(a77Var, z2);
                if (ymaVar.F1) {
                    if (a77.B0(a77Var.k) == j) {
                        c2 = 0;
                    } else {
                        c2 = 1;
                    }
                    if (sparseArrayArr[c2].indexOfKey(a77Var.e1()) >= 0) {
                        z3 = true;
                    }
                    oiaVar.e(z3, !ymaVar.e1);
                    return;
                }
                oiaVar.e(false, !ymaVar.e1);
            }
        } else if (!(view instanceof sia)) {
        } else {
            sia siaVar = (sia) view;
            a77 a77Var2 = (a77) arrayList.get(i - nmaVar.m);
            if (i != arrayList.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            siaVar.c(a77Var2, z);
            if (ymaVar.F1) {
                if (a77.B0(a77Var2.k) == j) {
                    c = 0;
                } else {
                    c = 1;
                }
                if (sparseArrayArr[c].indexOfKey(a77Var2.e1()) >= 0) {
                    z3 = true;
                }
                siaVar.b(z3, !ymaVar.e1);
                return;
            }
            siaVar.b(false, !ymaVar.e1);
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        View view;
        View vh4Var;
        yma ymaVar = this.f;
        ul4 ul4Var = ymaVar.E;
        ArrayList arrayList = ymaVar.J0;
        trb trbVar = ymaVar.I1;
        Context context = this.c;
        if (i != 7) {
            byte b = this.d;
            if (i != 8) {
                if (i != 9) {
                    if (b == 4 && !arrayList.isEmpty()) {
                        View view2 = (View) arrayList.get(0);
                        arrayList.remove(0);
                        ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                        vh4Var = view2;
                        if (viewGroup2 != null) {
                            viewGroup2.removeView(view2);
                            vh4Var = view2;
                        }
                    } else {
                        vh4Var = new vh4(this, context, trbVar, (byte) 2);
                    }
                    oia oiaVar = (oia) vh4Var;
                    oiaVar.setGlobalGradientView(ul4Var);
                    view = vh4Var;
                    if (b == 4) {
                        ymaVar.K0.add(oiaVar);
                        view = vh4Var;
                    }
                } else {
                    ci G = yma.G(b, ymaVar.m1, trbVar, context);
                    G.setLayoutParams(new gb9(-1, -1));
                    return new ub9(G);
                }
            } else {
                ul4 ul4Var2 = new ul4(context, trbVar);
                if (b == 2) {
                    ul4Var2.setViewType(4);
                } else {
                    ul4Var2.setViewType(3);
                }
                ul4Var2.x = false;
                ul4Var2.setIsSingleCell(true);
                ul4Var2.setGlobalGradientView(ul4Var);
                view = ul4Var2;
            }
        } else {
            sia siaVar = new sia(0, trbVar, context);
            siaVar.setGlobalGradientView(ul4Var);
            view = siaVar;
        }
        return uv6.h(view, view, -1, -2);
    }
}
