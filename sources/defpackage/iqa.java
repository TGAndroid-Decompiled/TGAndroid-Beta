package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class iqa extends se9 {
    public final Context c;
    public final byte d;
    public boolean e;
    public final uqa f;

    public iqa(uqa uqaVar, Context context, int i) {
        this.f = uqaVar;
        this.c = context;
        this.d = i;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        return true;
    }

    @Override
    public final String F(int i) {
        ArrayList arrayList = this.f.i1[this.d].e;
        if (!arrayList.isEmpty()) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (i <= ((wpa) arrayList.get(i2)).b) {
                    return ((wpa) arrayList.get(i2)).a;
                }
            }
            return ((wpa) h50.g(1, arrayList)).a;
        }
        return "";
    }

    @Override
    public final void G(kf9 kf9Var, float f, int[] iArr) {
        int measuredHeight = kf9Var.getChildAt(0).getMeasuredHeight();
        float e = f * ((e() * measuredHeight) - (kf9Var.getMeasuredHeight() - kf9Var.getPaddingTop()));
        iArr[0] = (int) (e / measuredHeight);
        iArr[1] = ((int) e) % measuredHeight;
    }

    @Override
    public final void J(kf9 kf9Var) {
        if (this.e) {
            this.e = false;
            int i = 0;
            for (int i2 = 0; i2 < kf9Var.getChildCount() && (i = uqa.S(kf9Var.getChildAt(i2))) == 0; i2++) {
            }
            if (i == 0) {
                this.f.N(this.d, kf9Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.e = true;
        spa R = this.f.R(this.d);
        if (R != null) {
            uqa.t1(R, null, false);
        }
    }

    @Override
    public final int b() {
        kqa[] kqaVarArr = this.f.i1;
        byte b = this.d;
        kqa kqaVar = kqaVarArr[b];
        if (kqaVar.o) {
            return kqaVar.c();
        }
        if (kqaVar.a.size() == 0 && !kqaVarArr[b].g) {
            return 1;
        }
        if (kqaVarArr[b].a.size() == 0) {
            kqa kqaVar2 = kqaVarArr[b];
            boolean[] zArr = kqaVar2.i;
            if ((!zArr[0] || !zArr[1]) && kqaVar2.l) {
                return 0;
            }
        }
        if (kqaVarArr[b].c() == 0) {
            kqa kqaVar3 = kqaVarArr[b];
            int size = kqaVar3.a.size() + kqaVar3.m;
            if (size != 0) {
                kqa kqaVar4 = kqaVarArr[b];
                boolean[] zArr2 = kqaVar4.i;
                if (!zArr2[0] || !zArr2[1]) {
                    int i = kqaVar4.n;
                    if (i != 0) {
                        return size + i;
                    }
                    return size + 1;
                }
                return size;
            }
            return size;
        }
        int c = kqaVarArr[b].c();
        kqa kqaVar5 = kqaVarArr[b];
        return Math.max(c, kqaVar5.a.size() + kqaVar5.m);
    }

    @Override
    public final int d(int i) {
        kqa[] kqaVarArr = this.f.i1;
        byte b = this.d;
        if (kqaVarArr[b].c.size() == 0 && !kqaVarArr[b].g) {
            return 9;
        }
        kqa kqaVar = kqaVarArr[b];
        int i2 = kqaVar.m;
        if (i >= i2 && i < kqaVar.a.size() + i2) {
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
    public final void t(kg9 kg9Var, int i) {
        boolean z;
        char c;
        boolean z2;
        char c2;
        uqa uqaVar = this.f;
        long j = uqaVar.c1;
        SparseArray[] sparseArrayArr = uqaVar.S0;
        kqa kqaVar = uqaVar.i1[this.d];
        ArrayList arrayList = kqaVar.a;
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        boolean z3 = false;
        if (i2 != 7) {
            if (i2 == 10 && (view instanceof dna)) {
                dna dnaVar = (dna) view;
                xa7 xa7Var = (xa7) arrayList.get(i - kqaVar.m);
                if (i != arrayList.size() - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                dnaVar.f(xa7Var, z2);
                if (uqaVar.r1) {
                    if (xa7.E0(xa7Var.k) == j) {
                        c2 = 0;
                    } else {
                        c2 = 1;
                    }
                    if (sparseArrayArr[c2].indexOfKey(xa7Var.j1()) >= 0) {
                        z3 = true;
                    }
                    dnaVar.e(z3, !uqaVar.U0);
                    return;
                }
                dnaVar.e(false, !uqaVar.U0);
            }
        } else if (!(view instanceof hna)) {
        } else {
            hna hnaVar = (hna) view;
            xa7 xa7Var2 = (xa7) arrayList.get(i - kqaVar.m);
            if (i != arrayList.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            hnaVar.c(xa7Var2, z);
            if (uqaVar.r1) {
                if (xa7.E0(xa7Var2.k) == j) {
                    c = 0;
                } else {
                    c = 1;
                }
                if (sparseArrayArr[c].indexOfKey(xa7Var2.j1()) >= 0) {
                    z3 = true;
                }
                hnaVar.b(z3, !uqaVar.U0);
                return;
            }
            hnaVar.b(false, !uqaVar.U0);
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        View pl4Var;
        uqa uqaVar = this.f;
        kp4 kp4Var = uqaVar.b;
        ArrayList arrayList = uqaVar.x0;
        wie wieVar = uqaVar.u1;
        Context context = this.c;
        if (i != 7) {
            byte b = this.d;
            if (i != 8) {
                if (i != 9) {
                    if (b == 4 && !arrayList.isEmpty()) {
                        View view2 = (View) arrayList.get(0);
                        arrayList.remove(0);
                        ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                        pl4Var = view2;
                        if (viewGroup2 != null) {
                            viewGroup2.removeView(view2);
                            pl4Var = view2;
                        }
                    } else {
                        pl4Var = new pl4(this, context, wieVar, (byte) 3);
                    }
                    dna dnaVar = (dna) pl4Var;
                    dnaVar.setGlobalGradientView(kp4Var);
                    view = pl4Var;
                    if (b == 4) {
                        uqaVar.y0.add(dnaVar);
                        view = pl4Var;
                    }
                } else {
                    nj G = uqa.G(b, uqaVar.c1, wieVar, context);
                    G.setLayoutParams(new wf9(-1, -1));
                    return new kg9(G);
                }
            } else {
                kp4 kp4Var2 = new kp4(context, wieVar);
                if (b == 2) {
                    kp4Var2.setViewType(4);
                } else {
                    kp4Var2.setViewType(3);
                }
                kp4Var2.x = false;
                kp4Var2.setIsSingleCell(true);
                kp4Var2.setGlobalGradientView(kp4Var);
                view = kp4Var2;
            }
        } else {
            hna hnaVar = new hna(0, wieVar, context);
            hnaVar.setGlobalGradientView(kp4Var);
            view = hnaVar;
        }
        return ss6.i(view, view, -1, -2);
    }
}
