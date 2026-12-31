package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class ila extends za9 {
    public final Context c;
    public final byte d;
    public boolean e;
    public final tla f;

    public ila(tla tlaVar, Context context, int i) {
        this.f = tlaVar;
        this.c = context;
        this.d = i;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        return true;
    }

    @Override
    public final String F(int i) {
        ArrayList arrayList = this.f.i1[this.d].e;
        if (!arrayList.isEmpty()) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (i <= ((ala) arrayList.get(i2)).b) {
                    return ((ala) arrayList.get(i2)).a;
                }
            }
            return ((ala) c50.g(1, arrayList)).a;
        }
        return "";
    }

    @Override
    public final void G(rb9 rb9Var, float f, int[] iArr) {
        int measuredHeight = rb9Var.getChildAt(0).getMeasuredHeight();
        float e = f * ((e() * measuredHeight) - (rb9Var.getMeasuredHeight() - rb9Var.getPaddingTop()));
        iArr[0] = (int) (e / measuredHeight);
        iArr[1] = ((int) e) % measuredHeight;
    }

    @Override
    public final void J(rb9 rb9Var) {
        if (this.e) {
            this.e = false;
            int i = 0;
            for (int i2 = 0; i2 < rb9Var.getChildCount() && (i = tla.S(rb9Var.getChildAt(i2))) == 0; i2++) {
            }
            if (i == 0) {
                this.f.N(this.d, rb9Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.e = true;
        wka R = this.f.R(this.d);
        if (R != null) {
            tla.t1(R, null, false);
        }
    }

    @Override
    public final int b() {
        kla[] klaVarArr = this.f.i1;
        byte b = this.d;
        kla klaVar = klaVarArr[b];
        if (klaVar.o) {
            return klaVar.c();
        }
        if (klaVar.a.size() == 0 && !klaVarArr[b].g) {
            return 1;
        }
        if (klaVarArr[b].a.size() == 0) {
            kla klaVar2 = klaVarArr[b];
            boolean[] zArr = klaVar2.i;
            if ((!zArr[0] || !zArr[1]) && klaVar2.l) {
                return 0;
            }
        }
        if (klaVarArr[b].c() == 0) {
            kla klaVar3 = klaVarArr[b];
            int size = klaVar3.a.size() + klaVar3.m;
            if (size != 0) {
                kla klaVar4 = klaVarArr[b];
                boolean[] zArr2 = klaVar4.i;
                if (!zArr2[0] || !zArr2[1]) {
                    int i = klaVar4.n;
                    if (i != 0) {
                        return size + i;
                    }
                    return size + 1;
                }
                return size;
            }
            return size;
        }
        int c = klaVarArr[b].c();
        kla klaVar5 = klaVarArr[b];
        return Math.max(c, klaVar5.a.size() + klaVar5.m);
    }

    @Override
    public final int d(int i) {
        kla[] klaVarArr = this.f.i1;
        byte b = this.d;
        if (klaVarArr[b].c.size() == 0 && !klaVarArr[b].g) {
            return 9;
        }
        kla klaVar = klaVarArr[b];
        int i2 = klaVar.m;
        if (i >= i2 && i < klaVar.a.size() + i2) {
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
    public final void t(rc9 rc9Var, int i) {
        boolean z;
        char c;
        boolean z2;
        char c2;
        tla tlaVar = this.f;
        long j = tlaVar.c1;
        SparseArray[] sparseArrayArr = tlaVar.S0;
        kla klaVar = tlaVar.i1[this.d];
        ArrayList arrayList = klaVar.a;
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        boolean z3 = false;
        if (i2 != 7) {
            if (i2 == 10 && (view instanceof mia)) {
                mia miaVar = (mia) view;
                z77 z77Var = (z77) arrayList.get(i - klaVar.m);
                if (i != arrayList.size() - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                miaVar.f(z77Var, z2);
                if (tlaVar.r1) {
                    if (z77.E0(z77Var.k) == j) {
                        c2 = 0;
                    } else {
                        c2 = 1;
                    }
                    if (sparseArrayArr[c2].indexOfKey(z77Var.j1()) >= 0) {
                        z3 = true;
                    }
                    miaVar.e(z3, !tlaVar.U0);
                    return;
                }
                miaVar.e(false, !tlaVar.U0);
            }
        } else if (!(view instanceof qia)) {
        } else {
            qia qiaVar = (qia) view;
            z77 z77Var2 = (z77) arrayList.get(i - klaVar.m);
            if (i != arrayList.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            qiaVar.c(z77Var2, z);
            if (tlaVar.r1) {
                if (z77.E0(z77Var2.k) == j) {
                    c = 0;
                } else {
                    c = 1;
                }
                if (sparseArrayArr[c].indexOfKey(z77Var2.j1()) >= 0) {
                    z3 = true;
                }
                qiaVar.b(z3, !tlaVar.U0);
                return;
            }
            qiaVar.b(false, !tlaVar.U0);
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        View view;
        View cj4Var;
        tla tlaVar = this.f;
        zm4 zm4Var = tlaVar.b;
        ArrayList arrayList = tlaVar.x0;
        wue wueVar = tlaVar.u1;
        Context context = this.c;
        if (i != 7) {
            byte b = this.d;
            if (i != 8) {
                if (i != 9) {
                    if (b == 4 && !arrayList.isEmpty()) {
                        View view2 = (View) arrayList.get(0);
                        arrayList.remove(0);
                        ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                        cj4Var = view2;
                        if (viewGroup2 != null) {
                            viewGroup2.removeView(view2);
                            cj4Var = view2;
                        }
                    } else {
                        cj4Var = new cj4(this, context, wueVar, (byte) 3);
                    }
                    mia miaVar = (mia) cj4Var;
                    miaVar.setGlobalGradientView(zm4Var);
                    view = cj4Var;
                    if (b == 4) {
                        tlaVar.y0.add(miaVar);
                        view = cj4Var;
                    }
                } else {
                    pj G = tla.G(b, tlaVar.c1, wueVar, context);
                    G.setLayoutParams(new dc9(-1, -1));
                    return new rc9(G);
                }
            } else {
                zm4 zm4Var2 = new zm4(context, wueVar);
                if (b == 2) {
                    zm4Var2.setViewType(4);
                } else {
                    zm4Var2.setViewType(3);
                }
                zm4Var2.x = false;
                zm4Var2.setIsSingleCell(true);
                zm4Var2.setGlobalGradientView(zm4Var);
                view = zm4Var2;
            }
        } else {
            qia qiaVar = new qia(0, wueVar, context);
            qiaVar.setGlobalGradientView(zm4Var);
            view = qiaVar;
        }
        return zo6.j(view, view, -1, -2);
    }
}
