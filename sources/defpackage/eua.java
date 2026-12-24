package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public class eua extends jh9 {
    public final Context c;
    public boolean d;
    public gt2 e;
    public final kua f;

    public eua(kua kuaVar, Context context) {
        this.f = kuaVar;
        this.c = context;
    }

    @Override
    public boolean D(cj9 cj9Var) {
        return false;
    }

    @Override
    public final boolean E(bi9 bi9Var) {
        int i;
        kua kuaVar = this.f;
        if (!kuaVar.w0()) {
            int C1 = kuaVar.C1(this);
            int[] iArr = kuaVar.c1;
            if (C1 != -1) {
                i = iArr[1];
            } else {
                i = iArr[0];
            }
            int ceil = (int) Math.ceil(e() / i);
            if (bi9Var.getChildCount() != 0 && kua.k1(bi9Var) * ceil > bi9Var.getMeasuredHeight()) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String F(int i) {
        ArrayList arrayList = this.f.f1[0].e;
        if (!arrayList.isEmpty()) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (i <= ((kta) arrayList.get(i2)).b) {
                    return ((kta) arrayList.get(i2)).a;
                }
            }
            return ((kta) o40.h(1, arrayList)).a;
        }
        return "";
    }

    @Override
    public final void G(bi9 bi9Var, float f, int[] iArr) {
        int i;
        int k1 = kua.k1(bi9Var);
        kua kuaVar = this.f;
        int C1 = kuaVar.C1(this);
        int[] iArr2 = kuaVar.c1;
        if (C1 != -1) {
            i = iArr2[1];
        } else {
            i = iArr2[0];
        }
        int ceil = (int) (Math.ceil(e() / i) * k1);
        int measuredHeight = bi9Var.getMeasuredHeight() - bi9Var.getPaddingTop();
        if (k1 == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
            return;
        }
        float f2 = f * (ceil - measuredHeight);
        iArr[0] = ((int) (f2 / k1)) * i;
        iArr[1] = ((int) f2) % k1;
    }

    @Override
    public final float H(bi9 bi9Var) {
        int i;
        kua kuaVar = this.f;
        int C1 = kuaVar.C1(this);
        int[] iArr = kuaVar.c1;
        if (C1 != -1) {
            i = iArr[1];
        } else {
            i = iArr[0];
        }
        int ceil = (int) Math.ceil(e() / i);
        if (bi9Var.getChildCount() != 0) {
            int k1 = kua.k1(bi9Var);
            View childAt = bi9Var.getChildAt(0);
            int U = RecyclerView.U(childAt);
            if (U < 0) {
                return 0.0f;
            }
            return (((U / i) * k1) - (childAt.getTop() - bi9Var.getPaddingTop())) / ((ceil * k1) - (bi9Var.getMeasuredHeight() - bi9Var.getPaddingTop()));
        }
        return 0.0f;
    }

    @Override
    public void I() {
        this.f.t1(0, true);
    }

    @Override
    public final void J(bi9 bi9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < bi9Var.getChildCount(); i2++) {
                View childAt = bi9Var.getChildAt(i2);
                if (childAt instanceof nua) {
                    i = ((nua) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.N(0, bi9Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.d = true;
        gta Q = this.f.Q(0);
        if (Q != null) {
            kua.s1(Q, null, false);
        }
    }

    public int L(int i) {
        return this.f.f1[0].m + i;
    }

    @Override
    public int b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eua.b():int");
    }

    @Override
    public int d(int i) {
        zta[] ztaVarArr = this.f.f1;
        if (!this.d && ztaVarArr[0].a.size() == 0) {
            zta ztaVar = ztaVarArr[0];
            if (!ztaVar.g && ztaVar.l) {
                return 2;
            }
        }
        zta ztaVar2 = ztaVarArr[0];
        int i2 = ztaVar2.m;
        ztaVar2.a.size();
        int i3 = ztaVarArr[0].m;
        return 0;
    }

    @Override
    public int e() {
        return this.f.f1[0].c();
    }

    @Override
    public void t(cj9 cj9Var, int i) {
        int i2;
        boolean z;
        char c;
        if (cj9Var.f == 0) {
            kua kuaVar = this.f;
            zta ztaVar = kuaVar.f1[0];
            ArrayList arrayList = ztaVar.a;
            int i3 = i - ztaVar.m;
            View view = cj9Var.a;
            if (view instanceof nua) {
                nua nuaVar = (nua) view;
                int messageId = nuaVar.getMessageId();
                int C1 = kuaVar.C1(this);
                int[] iArr = kuaVar.c1;
                boolean z2 = true;
                if (C1 != -1) {
                    i2 = iArr[1];
                } else {
                    i2 = iArr[0];
                }
                if (i3 >= 0 && i3 < arrayList.size()) {
                    fc7 fc7Var = (fc7) arrayList.get(i3);
                    if (fc7Var.i1() == messageId) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (kuaVar.o1) {
                        SparseArray[] sparseArrayArr = kuaVar.P0;
                        if (fc7.E0(fc7Var.k) == kuaVar.Z0) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(fc7Var.i1()) < 0) {
                            z2 = false;
                        }
                        nuaVar.j(z2, z);
                    } else {
                        nuaVar.j(false, z);
                    }
                    nuaVar.k(i2, fc7Var, false);
                    return;
                }
                nuaVar.k(i2, null, false);
                nuaVar.j(false, false);
            }
        }
    }

    @Override
    public cj9 x(ViewGroup viewGroup, int i) {
        kua kuaVar = this.f;
        k0c k0cVar = kuaVar.r1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            wi G = kua.G(0, kuaVar.Z0, k0cVar, context);
            G.setLayoutParams(new oi9(-1, -1));
            return new cj9(G);
        }
        if (this.e == null) {
            this.e = new gt2(viewGroup.getContext(), k0cVar);
        }
        nua nuaVar = new nua(context, this.e, kuaVar.h1.getCurrentAccount());
        nuaVar.setSpaced(true);
        if (i == 19) {
            nuaVar.x0 = true;
        }
        nuaVar.setGradientView(kuaVar.b);
        if (kuaVar.C1(this) != -1) {
            nuaVar.e0 = true;
        }
        nuaVar.setLayoutParams(new oi9(-1, -2));
        return new cj9(nuaVar);
    }
}
