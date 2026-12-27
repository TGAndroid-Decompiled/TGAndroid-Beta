package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public class m1b extends wn9 {
    public final Context c;
    public boolean d;
    public iv2 e;
    public final s1b f;

    public m1b(s1b s1bVar, Context context) {
        this.f = s1bVar;
        this.c = context;
    }

    @Override
    public boolean D(pp9 pp9Var) {
        return false;
    }

    @Override
    public final boolean E(oo9 oo9Var) {
        int i;
        s1b s1bVar = this.f;
        if (!s1bVar.w0()) {
            int C1 = s1bVar.C1(this);
            int[] iArr = s1bVar.f1;
            if (C1 != -1) {
                i = iArr[1];
            } else {
                i = iArr[0];
            }
            int ceil = (int) Math.ceil(e() / i);
            if (oo9Var.getChildCount() != 0 && s1b.k1(oo9Var) * ceil > oo9Var.getMeasuredHeight()) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String F(int i) {
        ArrayList arrayList = this.f.i1[0].e;
        if (!arrayList.isEmpty()) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (i <= ((s0b) arrayList.get(i2)).b) {
                    return ((s0b) arrayList.get(i2)).a;
                }
            }
            return ((s0b) w50.g(1, arrayList)).a;
        }
        return "";
    }

    @Override
    public final void G(oo9 oo9Var, float f, int[] iArr) {
        int i;
        int k1 = s1b.k1(oo9Var);
        s1b s1bVar = this.f;
        int C1 = s1bVar.C1(this);
        int[] iArr2 = s1bVar.f1;
        if (C1 != -1) {
            i = iArr2[1];
        } else {
            i = iArr2[0];
        }
        int ceil = (int) (Math.ceil(e() / i) * k1);
        int measuredHeight = oo9Var.getMeasuredHeight() - oo9Var.getPaddingTop();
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
    public final float H(oo9 oo9Var) {
        int i;
        s1b s1bVar = this.f;
        int C1 = s1bVar.C1(this);
        int[] iArr = s1bVar.f1;
        if (C1 != -1) {
            i = iArr[1];
        } else {
            i = iArr[0];
        }
        int ceil = (int) Math.ceil(e() / i);
        if (oo9Var.getChildCount() != 0) {
            int k1 = s1b.k1(oo9Var);
            View childAt = oo9Var.getChildAt(0);
            int U = RecyclerView.U(childAt);
            if (U < 0) {
                return 0.0f;
            }
            return (((U / i) * k1) - (childAt.getTop() - oo9Var.getPaddingTop())) / ((ceil * k1) - (oo9Var.getMeasuredHeight() - oo9Var.getPaddingTop()));
        }
        return 0.0f;
    }

    @Override
    public void I() {
        this.f.t1(0, true);
    }

    @Override
    public final void J(oo9 oo9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < oo9Var.getChildCount(); i2++) {
                View childAt = oo9Var.getChildAt(i2);
                if (childAt instanceof v1b) {
                    i = ((v1b) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.N(0, oo9Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.d = true;
        o0b Q = this.f.Q(0);
        if (Q != null) {
            s1b.s1(Q, null, false);
        }
    }

    public int L(int i) {
        return this.f.i1[0].m + i;
    }

    @Override
    public int b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m1b.b():int");
    }

    @Override
    public int d(int i) {
        h1b[] h1bVarArr = this.f.i1;
        if (!this.d && h1bVarArr[0].a.size() == 0) {
            h1b h1bVar = h1bVarArr[0];
            if (!h1bVar.g && h1bVar.l) {
                return 2;
            }
        }
        h1b h1bVar2 = h1bVarArr[0];
        int i2 = h1bVar2.m;
        h1bVar2.a.size();
        int i3 = h1bVarArr[0].m;
        return 0;
    }

    @Override
    public int e() {
        return this.f.i1[0].c();
    }

    @Override
    public void t(pp9 pp9Var, int i) {
        int i2;
        boolean z;
        char c;
        if (pp9Var.f == 0) {
            s1b s1bVar = this.f;
            h1b h1bVar = s1bVar.i1[0];
            ArrayList arrayList = h1bVar.a;
            int i3 = i - h1bVar.m;
            View view = pp9Var.a;
            if (view instanceof v1b) {
                v1b v1bVar = (v1b) view;
                int messageId = v1bVar.getMessageId();
                int C1 = s1bVar.C1(this);
                int[] iArr = s1bVar.f1;
                boolean z2 = true;
                if (C1 != -1) {
                    i2 = iArr[1];
                } else {
                    i2 = iArr[0];
                }
                if (i3 >= 0 && i3 < arrayList.size()) {
                    vh7 vh7Var = (vh7) arrayList.get(i3);
                    if (vh7Var.i1() == messageId) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (s1bVar.r1) {
                        SparseArray[] sparseArrayArr = s1bVar.S0;
                        if (vh7.E0(vh7Var.k) == s1bVar.c1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(vh7Var.i1()) < 0) {
                            z2 = false;
                        }
                        v1bVar.j(z2, z);
                    } else {
                        v1bVar.j(false, z);
                    }
                    v1bVar.k(i2, vh7Var, false);
                    return;
                }
                v1bVar.k(i2, null, false);
                v1bVar.j(false, false);
            }
        }
    }

    @Override
    public pp9 x(ViewGroup viewGroup, int i) {
        s1b s1bVar = this.f;
        krd krdVar = s1bVar.u1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            wj G = s1b.G(0, s1bVar.c1, krdVar, context);
            G.setLayoutParams(new bp9(-1, -1));
            return new pp9(G);
        }
        if (this.e == null) {
            this.e = new iv2(viewGroup.getContext(), krdVar);
        }
        v1b v1bVar = new v1b(context, this.e, s1bVar.k1.getCurrentAccount());
        v1bVar.setSpaced(true);
        if (i == 19) {
            v1bVar.A0 = true;
        }
        v1bVar.setGradientView(s1bVar.b);
        if (s1bVar.C1(this) != -1) {
            v1bVar.h0 = true;
        }
        v1bVar.setLayoutParams(new bp9(-1, -2));
        return new pp9(v1bVar);
    }
}
