package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class fla extends t89 {
    public final Context c;
    public final byte d;
    public boolean e;
    public final sla f;

    public fla(sla slaVar, Context context, int i) {
        this.f = slaVar;
        this.c = context;
        this.d = i;
    }

    @Override
    public final boolean D(na9 na9Var) {
        return true;
    }

    @Override
    public final String F(int i) {
        ArrayList arrayList = this.f.w1[this.d].e;
        if (!arrayList.isEmpty()) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (i <= ((ska) arrayList.get(i2)).b) {
                    return ((ska) arrayList.get(i2)).a;
                }
            }
            return ((ska) b00.g(1, arrayList)).a;
        }
        return "";
    }

    @Override
    public final void G(l99 l99Var, float f, int[] iArr) {
        int measuredHeight = l99Var.getChildAt(0).getMeasuredHeight();
        float e = f * ((e() * measuredHeight) - (l99Var.getMeasuredHeight() - l99Var.getPaddingTop()));
        iArr[0] = (int) (e / measuredHeight);
        iArr[1] = ((int) e) % measuredHeight;
    }

    @Override
    public final void J(l99 l99Var) {
        if (this.e) {
            this.e = false;
            int i = 0;
            for (int i2 = 0; i2 < l99Var.getChildCount() && (i = sla.Q(l99Var.getChildAt(i2))) == 0; i2++) {
            }
            if (i == 0) {
                this.f.L(this.d, l99Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.e = true;
        nka P = this.f.P(this.d);
        if (P != null) {
            sla.m1(P, null, false);
        }
    }

    @Override
    public final int b() {
        int i;
        int i2;
        hla[] hlaVarArr = this.f.w1;
        byte b = this.d;
        hla hlaVar = hlaVarArr[b];
        if (hlaVar.o) {
            return hlaVar.e();
        }
        if (hlaVar.a.size() == 0 && !hlaVarArr[b].g) {
            return 1;
        }
        if (hlaVarArr[b].a.size() == 0) {
            hla hlaVar2 = hlaVarArr[b];
            boolean[] zArr = hlaVar2.i;
            if ((!zArr[0] || !zArr[1]) && hlaVar2.l) {
                return 0;
            }
        }
        if (hlaVarArr[b].e() == 0) {
            int size = hlaVarArr[b].c().size() + hlaVarArr[b].d();
            if (size != 0) {
                hla hlaVar3 = hlaVarArr[b];
                boolean[] zArr2 = hlaVar3.i;
                if (!zArr2[0] || !zArr2[1]) {
                    boolean z = hlaVar3.r;
                    if (z) {
                        i = hlaVar3.u;
                    } else {
                        i = hlaVar3.n;
                    }
                    if (i != 0) {
                        if (z) {
                            i2 = hlaVar3.u;
                        } else {
                            i2 = hlaVar3.n;
                        }
                        return i2 + size;
                    }
                    return size + 1;
                }
                return size;
            }
            return size;
        }
        return Math.max(hlaVarArr[b].e(), hlaVarArr[b].c().size() + hlaVarArr[b].d());
    }

    @Override
    public final int d(int i) {
        hla[] hlaVarArr = this.f.w1;
        byte b = this.d;
        if (hlaVarArr[b].c.size() == 0 && !hlaVarArr[b].g) {
            return 9;
        }
        hla hlaVar = hlaVarArr[b];
        int i2 = hlaVar.m;
        if (i >= i2 && i < hlaVar.a.size() + i2) {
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
    public final void t(na9 na9Var, int i) {
        boolean z;
        char c;
        boolean z2;
        char c2;
        sla slaVar = this.f;
        long j = slaVar.m1;
        SparseArray[] sparseArrayArr = slaVar.c1;
        hla hlaVar = slaVar.w1[this.d];
        ArrayList arrayList = hlaVar.a;
        int i2 = na9Var.f;
        View view = na9Var.a;
        boolean z3 = false;
        if (i2 != 7) {
            if (i2 == 10 && (view instanceof iha)) {
                iha ihaVar = (iha) view;
                y57 y57Var = (y57) arrayList.get(i - hlaVar.m);
                if (i != arrayList.size() - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ihaVar.f(y57Var, z2);
                if (slaVar.F1) {
                    if (y57.B0(y57Var.k) == j) {
                        c2 = 0;
                    } else {
                        c2 = 1;
                    }
                    if (sparseArrayArr[c2].indexOfKey(y57Var.e1()) >= 0) {
                        z3 = true;
                    }
                    ihaVar.e(z3, !slaVar.e1);
                    return;
                }
                ihaVar.e(false, !slaVar.e1);
            }
        } else if (!(view instanceof mha)) {
        } else {
            mha mhaVar = (mha) view;
            y57 y57Var2 = (y57) arrayList.get(i - hlaVar.m);
            if (i != arrayList.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            mhaVar.c(y57Var2, z);
            if (slaVar.F1) {
                if (y57.B0(y57Var2.k) == j) {
                    c = 0;
                } else {
                    c = 1;
                }
                if (sparseArrayArr[c].indexOfKey(y57Var2.e1()) >= 0) {
                    z3 = true;
                }
                mhaVar.b(z3, !slaVar.e1);
                return;
            }
            mhaVar.b(false, !slaVar.e1);
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        View ph4Var;
        sla slaVar = this.f;
        pl4 pl4Var = slaVar.E;
        ArrayList arrayList = slaVar.J0;
        kqb kqbVar = slaVar.I1;
        Context context = this.c;
        if (i != 7) {
            byte b = this.d;
            if (i != 8) {
                if (i != 9) {
                    if (b == 4 && !arrayList.isEmpty()) {
                        View view2 = (View) arrayList.get(0);
                        arrayList.remove(0);
                        ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                        ph4Var = view2;
                        if (viewGroup2 != null) {
                            viewGroup2.removeView(view2);
                            ph4Var = view2;
                        }
                    } else {
                        ph4Var = new ph4(this, context, kqbVar, (byte) 2);
                    }
                    iha ihaVar = (iha) ph4Var;
                    ihaVar.setGlobalGradientView(pl4Var);
                    view = ph4Var;
                    if (b == 4) {
                        slaVar.K0.add(ihaVar);
                        view = ph4Var;
                    }
                } else {
                    bi G = sla.G(b, slaVar.m1, kqbVar, context);
                    G.setLayoutParams(new z99(-1, -1));
                    return new na9(G);
                }
            } else {
                pl4 pl4Var2 = new pl4(context, kqbVar);
                if (b == 2) {
                    pl4Var2.setViewType(4);
                } else {
                    pl4Var2.setViewType(3);
                }
                pl4Var2.x = false;
                pl4Var2.setIsSingleCell(true);
                pl4Var2.setGlobalGradientView(pl4Var);
                view = pl4Var2;
            }
        } else {
            mha mhaVar = new mha(0, kqbVar, context);
            mhaVar.setGlobalGradientView(pl4Var);
            view = mhaVar;
        }
        return uv6.h(view, view, -1, -2);
    }
}
