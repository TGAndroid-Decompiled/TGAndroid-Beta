package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class n1b extends co9 {
    public final Context c;
    public final byte d;
    public boolean e;
    public final a2b f;

    public n1b(a2b a2bVar, Context context, int i) {
        this.f = a2bVar;
        this.c = context;
        this.d = i;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        return true;
    }

    @Override
    public final String F(int i) {
        ArrayList arrayList = this.f.i1[this.d].e;
        if (!arrayList.isEmpty()) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (i <= ((a1b) arrayList.get(i2)).b) {
                    return ((a1b) arrayList.get(i2)).a;
                }
            }
            return ((a1b) y50.g(1, arrayList)).a;
        }
        return "";
    }

    @Override
    public final void G(uo9 uo9Var, float f, int[] iArr) {
        int measuredHeight = uo9Var.getChildAt(0).getMeasuredHeight();
        float e = f * ((e() * measuredHeight) - (uo9Var.getMeasuredHeight() - uo9Var.getPaddingTop()));
        iArr[0] = (int) (e / measuredHeight);
        iArr[1] = ((int) e) % measuredHeight;
    }

    @Override
    public final void J(uo9 uo9Var) {
        if (this.e) {
            this.e = false;
            int i = 0;
            for (int i2 = 0; i2 < uo9Var.getChildCount() && (i = a2b.R(uo9Var.getChildAt(i2))) == 0; i2++) {
            }
            if (i == 0) {
                this.f.N(this.d, uo9Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.e = true;
        w0b Q = this.f.Q(this.d);
        if (Q != null) {
            a2b.s1(Q, null, false);
        }
    }

    @Override
    public final int b() {
        p1b[] p1bVarArr = this.f.i1;
        byte b = this.d;
        p1b p1bVar = p1bVarArr[b];
        if (p1bVar.o) {
            return p1bVar.c();
        }
        if (p1bVar.a.size() == 0 && !p1bVarArr[b].g) {
            return 1;
        }
        if (p1bVarArr[b].a.size() == 0) {
            p1b p1bVar2 = p1bVarArr[b];
            boolean[] zArr = p1bVar2.i;
            if ((!zArr[0] || !zArr[1]) && p1bVar2.l) {
                return 0;
            }
        }
        if (p1bVarArr[b].c() == 0) {
            p1b p1bVar3 = p1bVarArr[b];
            int size = p1bVar3.a.size() + p1bVar3.m;
            if (size != 0) {
                p1b p1bVar4 = p1bVarArr[b];
                boolean[] zArr2 = p1bVar4.i;
                if (!zArr2[0] || !zArr2[1]) {
                    int i = p1bVar4.n;
                    if (i != 0) {
                        return size + i;
                    }
                    return size + 1;
                }
                return size;
            }
            return size;
        }
        int c = p1bVarArr[b].c();
        p1b p1bVar5 = p1bVarArr[b];
        return Math.max(c, p1bVar5.a.size() + p1bVar5.m);
    }

    @Override
    public final int d(int i) {
        p1b[] p1bVarArr = this.f.i1;
        byte b = this.d;
        if (p1bVarArr[b].c.size() == 0 && !p1bVarArr[b].g) {
            return 9;
        }
        p1b p1bVar = p1bVarArr[b];
        int i2 = p1bVar.m;
        if (i >= i2 && i < p1bVar.a.size() + i2) {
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
    public final void t(vp9 vp9Var, int i) {
        boolean z;
        char c;
        boolean z2;
        char c2;
        a2b a2bVar = this.f;
        long j = a2bVar.c1;
        SparseArray[] sparseArrayArr = a2bVar.S0;
        p1b p1bVar = a2bVar.i1[this.d];
        ArrayList arrayList = p1bVar.a;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        boolean z3 = false;
        if (i2 != 7) {
            if (i2 == 10 && (view instanceof wxa)) {
                wxa wxaVar = (wxa) view;
                fi7 fi7Var = (fi7) arrayList.get(i - p1bVar.m);
                if (i != arrayList.size() - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                wxaVar.f(fi7Var, z2);
                if (a2bVar.r1) {
                    if (fi7.E0(fi7Var.k) == j) {
                        c2 = 0;
                    } else {
                        c2 = 1;
                    }
                    if (sparseArrayArr[c2].indexOfKey(fi7Var.i1()) >= 0) {
                        z3 = true;
                    }
                    wxaVar.e(z3, !a2bVar.U0);
                    return;
                }
                wxaVar.e(false, !a2bVar.U0);
            }
        } else if (!(view instanceof aya)) {
        } else {
            aya ayaVar = (aya) view;
            fi7 fi7Var2 = (fi7) arrayList.get(i - p1bVar.m);
            if (i != arrayList.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            ayaVar.c(fi7Var2, z);
            if (a2bVar.r1) {
                if (fi7.E0(fi7Var2.k) == j) {
                    c = 0;
                } else {
                    c = 1;
                }
                if (sparseArrayArr[c].indexOfKey(fi7Var2.i1()) >= 0) {
                    z3 = true;
                }
                ayaVar.b(z3, !a2bVar.U0);
                return;
            }
            ayaVar.b(false, !a2bVar.U0);
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        View qp4Var;
        a2b a2bVar = this.f;
        pt4 pt4Var = a2bVar.b;
        ArrayList arrayList = a2bVar.x0;
        h8c h8cVar = a2bVar.u1;
        Context context = this.c;
        if (i != 7) {
            byte b = this.d;
            if (i != 8) {
                if (i != 9) {
                    if (b == 4 && !arrayList.isEmpty()) {
                        View view2 = (View) arrayList.get(0);
                        arrayList.remove(0);
                        ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                        qp4Var = view2;
                        if (viewGroup2 != null) {
                            viewGroup2.removeView(view2);
                            qp4Var = view2;
                        }
                    } else {
                        qp4Var = new qp4(this, context, h8cVar, (byte) 2);
                    }
                    wxa wxaVar = (wxa) qp4Var;
                    wxaVar.setGlobalGradientView(pt4Var);
                    view = qp4Var;
                    if (b == 4) {
                        a2bVar.y0.add(wxaVar);
                        view = qp4Var;
                    }
                } else {
                    xj G = a2b.G(b, a2bVar.c1, h8cVar, context);
                    G.setLayoutParams(new hp9(-1, -1));
                    return new vp9(G);
                }
            } else {
                pt4 pt4Var2 = new pt4(context, h8cVar);
                if (b == 2) {
                    pt4Var2.setViewType(4);
                } else {
                    pt4Var2.setViewType(3);
                }
                pt4Var2.x = false;
                pt4Var2.setIsSingleCell(true);
                pt4Var2.setGlobalGradientView(pt4Var);
                view = pt4Var2;
            }
        } else {
            aya ayaVar = new aya(0, h8cVar, context);
            ayaVar.setGlobalGradientView(pt4Var);
            view = ayaVar;
        }
        return yz6.g(view, view, -1, -2);
    }
}
