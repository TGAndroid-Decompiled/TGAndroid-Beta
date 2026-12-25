package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class n0b extends cn9 {
    public final Context c;
    public final byte d;
    public boolean e;
    public final a1b f;

    public n0b(a1b a1bVar, Context context, int i) {
        this.f = a1bVar;
        this.c = context;
        this.d = i;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        return true;
    }

    @Override
    public final String F(int i) {
        ArrayList arrayList = this.f.i1[this.d].e;
        if (!arrayList.isEmpty()) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (i <= ((a0b) arrayList.get(i2)).b) {
                    return ((a0b) arrayList.get(i2)).a;
                }
            }
            return ((a0b) y50.g(1, arrayList)).a;
        }
        return "";
    }

    @Override
    public final void G(un9 un9Var, float f, int[] iArr) {
        int measuredHeight = un9Var.getChildAt(0).getMeasuredHeight();
        float e = f * ((e() * measuredHeight) - (un9Var.getMeasuredHeight() - un9Var.getPaddingTop()));
        iArr[0] = (int) (e / measuredHeight);
        iArr[1] = ((int) e) % measuredHeight;
    }

    @Override
    public final void J(un9 un9Var) {
        if (this.e) {
            this.e = false;
            int i = 0;
            for (int i2 = 0; i2 < un9Var.getChildCount() && (i = a1b.R(un9Var.getChildAt(i2))) == 0; i2++) {
            }
            if (i == 0) {
                this.f.N(this.d, un9Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.e = true;
        wza Q = this.f.Q(this.d);
        if (Q != null) {
            a1b.s1(Q, null, false);
        }
    }

    @Override
    public final int b() {
        p0b[] p0bVarArr = this.f.i1;
        byte b = this.d;
        p0b p0bVar = p0bVarArr[b];
        if (p0bVar.o) {
            return p0bVar.c();
        }
        if (p0bVar.a.size() == 0 && !p0bVarArr[b].g) {
            return 1;
        }
        if (p0bVarArr[b].a.size() == 0) {
            p0b p0bVar2 = p0bVarArr[b];
            boolean[] zArr = p0bVar2.i;
            if ((!zArr[0] || !zArr[1]) && p0bVar2.l) {
                return 0;
            }
        }
        if (p0bVarArr[b].c() == 0) {
            p0b p0bVar3 = p0bVarArr[b];
            int size = p0bVar3.a.size() + p0bVar3.m;
            if (size != 0) {
                p0b p0bVar4 = p0bVarArr[b];
                boolean[] zArr2 = p0bVar4.i;
                if (!zArr2[0] || !zArr2[1]) {
                    int i = p0bVar4.n;
                    if (i != 0) {
                        return size + i;
                    }
                    return size + 1;
                }
                return size;
            }
            return size;
        }
        int c = p0bVarArr[b].c();
        p0b p0bVar5 = p0bVarArr[b];
        return Math.max(c, p0bVar5.a.size() + p0bVar5.m);
    }

    @Override
    public final int d(int i) {
        p0b[] p0bVarArr = this.f.i1;
        byte b = this.d;
        if (p0bVarArr[b].c.size() == 0 && !p0bVarArr[b].g) {
            return 9;
        }
        p0b p0bVar = p0bVarArr[b];
        int i2 = p0bVar.m;
        if (i >= i2 && i < p0bVar.a.size() + i2) {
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
    public final void t(vo9 vo9Var, int i) {
        boolean z;
        char c;
        boolean z2;
        char c2;
        a1b a1bVar = this.f;
        long j = a1bVar.c1;
        SparseArray[] sparseArrayArr = a1bVar.S0;
        p0b p0bVar = a1bVar.i1[this.d];
        ArrayList arrayList = p0bVar.a;
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        boolean z3 = false;
        if (i2 != 7) {
            if (i2 == 10 && (view instanceof vwa)) {
                vwa vwaVar = (vwa) view;
                qh7 qh7Var = (qh7) arrayList.get(i - p0bVar.m);
                if (i != arrayList.size() - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                vwaVar.f(qh7Var, z2);
                if (a1bVar.r1) {
                    if (qh7.E0(qh7Var.k) == j) {
                        c2 = 0;
                    } else {
                        c2 = 1;
                    }
                    if (sparseArrayArr[c2].indexOfKey(qh7Var.i1()) >= 0) {
                        z3 = true;
                    }
                    vwaVar.e(z3, !a1bVar.U0);
                    return;
                }
                vwaVar.e(false, !a1bVar.U0);
            }
        } else if (!(view instanceof zwa)) {
        } else {
            zwa zwaVar = (zwa) view;
            qh7 qh7Var2 = (qh7) arrayList.get(i - p0bVar.m);
            if (i != arrayList.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            zwaVar.c(qh7Var2, z);
            if (a1bVar.r1) {
                if (qh7.E0(qh7Var2.k) == j) {
                    c = 0;
                } else {
                    c = 1;
                }
                if (sparseArrayArr[c].indexOfKey(qh7Var2.i1()) >= 0) {
                    z3 = true;
                }
                zwaVar.b(z3, !a1bVar.U0);
                return;
            }
            zwaVar.b(false, !a1bVar.U0);
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        View op4Var;
        a1b a1bVar = this.f;
        nt4 nt4Var = a1bVar.b;
        ArrayList arrayList = a1bVar.x0;
        z6c z6cVar = a1bVar.u1;
        Context context = this.c;
        if (i != 7) {
            byte b = this.d;
            if (i != 8) {
                if (i != 9) {
                    if (b == 4 && !arrayList.isEmpty()) {
                        View view2 = (View) arrayList.get(0);
                        arrayList.remove(0);
                        ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                        op4Var = view2;
                        if (viewGroup2 != null) {
                            viewGroup2.removeView(view2);
                            op4Var = view2;
                        }
                    } else {
                        op4Var = new op4(this, context, z6cVar, (byte) 2);
                    }
                    vwa vwaVar = (vwa) op4Var;
                    vwaVar.setGlobalGradientView(nt4Var);
                    view = op4Var;
                    if (b == 4) {
                        a1bVar.y0.add(vwaVar);
                        view = op4Var;
                    }
                } else {
                    xj G = a1b.G(b, a1bVar.c1, z6cVar, context);
                    G.setLayoutParams(new ho9(-1, -1));
                    return new vo9(G);
                }
            } else {
                nt4 nt4Var2 = new nt4(context, z6cVar);
                if (b == 2) {
                    nt4Var2.setViewType(4);
                } else {
                    nt4Var2.setViewType(3);
                }
                nt4Var2.x = false;
                nt4Var2.setIsSingleCell(true);
                nt4Var2.setGlobalGradientView(nt4Var);
                view = nt4Var2;
            }
        } else {
            zwa zwaVar = new zwa(0, z6cVar, context);
            zwaVar.setGlobalGradientView(nt4Var);
            view = zwaVar;
        }
        return jz6.h(view, view, -1, -2);
    }
}
