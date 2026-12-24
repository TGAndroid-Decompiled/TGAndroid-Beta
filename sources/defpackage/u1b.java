package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public class u1b extends co9 {
    public final Context c;
    public boolean d;
    public qv2 e;
    public final a2b f;

    public u1b(a2b a2bVar, Context context) {
        this.f = a2bVar;
        this.c = context;
    }

    @Override
    public boolean D(vp9 vp9Var) {
        return false;
    }

    @Override
    public final boolean E(uo9 uo9Var) {
        int i;
        a2b a2bVar = this.f;
        if (!a2bVar.w0()) {
            int C1 = a2bVar.C1(this);
            int[] iArr = a2bVar.f1;
            if (C1 != -1) {
                i = iArr[1];
            } else {
                i = iArr[0];
            }
            int ceil = (int) Math.ceil(e() / i);
            if (uo9Var.getChildCount() != 0 && a2b.k1(uo9Var) * ceil > uo9Var.getMeasuredHeight()) {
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
        int i;
        int k1 = a2b.k1(uo9Var);
        a2b a2bVar = this.f;
        int C1 = a2bVar.C1(this);
        int[] iArr2 = a2bVar.f1;
        if (C1 != -1) {
            i = iArr2[1];
        } else {
            i = iArr2[0];
        }
        int ceil = (int) (Math.ceil(e() / i) * k1);
        int measuredHeight = uo9Var.getMeasuredHeight() - uo9Var.getPaddingTop();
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
    public final float H(uo9 uo9Var) {
        int i;
        a2b a2bVar = this.f;
        int C1 = a2bVar.C1(this);
        int[] iArr = a2bVar.f1;
        if (C1 != -1) {
            i = iArr[1];
        } else {
            i = iArr[0];
        }
        int ceil = (int) Math.ceil(e() / i);
        if (uo9Var.getChildCount() != 0) {
            int k1 = a2b.k1(uo9Var);
            View childAt = uo9Var.getChildAt(0);
            int U = RecyclerView.U(childAt);
            if (U < 0) {
                return 0.0f;
            }
            return (((U / i) * k1) - (childAt.getTop() - uo9Var.getPaddingTop())) / ((ceil * k1) - (uo9Var.getMeasuredHeight() - uo9Var.getPaddingTop()));
        }
        return 0.0f;
    }

    @Override
    public void I() {
        this.f.t1(0, true);
    }

    @Override
    public final void J(uo9 uo9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < uo9Var.getChildCount(); i2++) {
                View childAt = uo9Var.getChildAt(i2);
                if (childAt instanceof d2b) {
                    i = ((d2b) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.N(0, uo9Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.d = true;
        w0b Q = this.f.Q(0);
        if (Q != null) {
            a2b.s1(Q, null, false);
        }
    }

    public int L(int i) {
        return this.f.i1[0].m + i;
    }

    @Override
    public int b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u1b.b():int");
    }

    @Override
    public int d(int i) {
        p1b[] p1bVarArr = this.f.i1;
        if (!this.d && p1bVarArr[0].a.size() == 0) {
            p1b p1bVar = p1bVarArr[0];
            if (!p1bVar.g && p1bVar.l) {
                return 2;
            }
        }
        p1b p1bVar2 = p1bVarArr[0];
        int i2 = p1bVar2.m;
        p1bVar2.a.size();
        int i3 = p1bVarArr[0].m;
        return 0;
    }

    @Override
    public int e() {
        return this.f.i1[0].c();
    }

    @Override
    public void t(vp9 vp9Var, int i) {
        int i2;
        boolean z;
        char c;
        if (vp9Var.f == 0) {
            a2b a2bVar = this.f;
            p1b p1bVar = a2bVar.i1[0];
            ArrayList arrayList = p1bVar.a;
            int i3 = i - p1bVar.m;
            View view = vp9Var.a;
            if (view instanceof d2b) {
                d2b d2bVar = (d2b) view;
                int messageId = d2bVar.getMessageId();
                int C1 = a2bVar.C1(this);
                int[] iArr = a2bVar.f1;
                boolean z2 = true;
                if (C1 != -1) {
                    i2 = iArr[1];
                } else {
                    i2 = iArr[0];
                }
                if (i3 >= 0 && i3 < arrayList.size()) {
                    fi7 fi7Var = (fi7) arrayList.get(i3);
                    if (fi7Var.i1() == messageId) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (a2bVar.r1) {
                        SparseArray[] sparseArrayArr = a2bVar.S0;
                        if (fi7.E0(fi7Var.k) == a2bVar.c1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(fi7Var.i1()) < 0) {
                            z2 = false;
                        }
                        d2bVar.j(z2, z);
                    } else {
                        d2bVar.j(false, z);
                    }
                    d2bVar.k(i2, fi7Var, false);
                    return;
                }
                d2bVar.k(i2, null, false);
                d2bVar.j(false, false);
            }
        }
    }

    @Override
    public vp9 x(ViewGroup viewGroup, int i) {
        a2b a2bVar = this.f;
        h8c h8cVar = a2bVar.u1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            xj G = a2b.G(0, a2bVar.c1, h8cVar, context);
            G.setLayoutParams(new hp9(-1, -1));
            return new vp9(G);
        }
        if (this.e == null) {
            this.e = new qv2(viewGroup.getContext(), h8cVar);
        }
        d2b d2bVar = new d2b(context, this.e, a2bVar.k1.getCurrentAccount());
        d2bVar.setSpaced(true);
        if (i == 19) {
            d2bVar.A0 = true;
        }
        d2bVar.setGradientView(a2bVar.b);
        if (a2bVar.C1(this) != -1) {
            d2bVar.h0 = true;
        }
        d2bVar.setLayoutParams(new hp9(-1, -2));
        return new vp9(d2bVar);
    }
}
