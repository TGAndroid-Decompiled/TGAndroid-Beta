package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public class u0b extends cn9 {
    public final Context c;
    public boolean d;
    public ov2 e;
    public final a1b f;

    public u0b(a1b a1bVar, Context context) {
        this.f = a1bVar;
        this.c = context;
    }

    @Override
    public boolean D(vo9 vo9Var) {
        return false;
    }

    @Override
    public final boolean E(un9 un9Var) {
        int i;
        a1b a1bVar = this.f;
        if (!a1bVar.w0()) {
            int C1 = a1bVar.C1(this);
            int[] iArr = a1bVar.f1;
            if (C1 != -1) {
                i = iArr[1];
            } else {
                i = iArr[0];
            }
            int ceil = (int) Math.ceil(e() / i);
            if (un9Var.getChildCount() != 0 && a1b.k1(un9Var) * ceil > un9Var.getMeasuredHeight()) {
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
        int i;
        int k1 = a1b.k1(un9Var);
        a1b a1bVar = this.f;
        int C1 = a1bVar.C1(this);
        int[] iArr2 = a1bVar.f1;
        if (C1 != -1) {
            i = iArr2[1];
        } else {
            i = iArr2[0];
        }
        int ceil = (int) (Math.ceil(e() / i) * k1);
        int measuredHeight = un9Var.getMeasuredHeight() - un9Var.getPaddingTop();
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
    public final float H(un9 un9Var) {
        int i;
        a1b a1bVar = this.f;
        int C1 = a1bVar.C1(this);
        int[] iArr = a1bVar.f1;
        if (C1 != -1) {
            i = iArr[1];
        } else {
            i = iArr[0];
        }
        int ceil = (int) Math.ceil(e() / i);
        if (un9Var.getChildCount() != 0) {
            int k1 = a1b.k1(un9Var);
            View childAt = un9Var.getChildAt(0);
            int U = RecyclerView.U(childAt);
            if (U < 0) {
                return 0.0f;
            }
            return (((U / i) * k1) - (childAt.getTop() - un9Var.getPaddingTop())) / ((ceil * k1) - (un9Var.getMeasuredHeight() - un9Var.getPaddingTop()));
        }
        return 0.0f;
    }

    @Override
    public void I() {
        this.f.t1(0, true);
    }

    @Override
    public final void J(un9 un9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < un9Var.getChildCount(); i2++) {
                View childAt = un9Var.getChildAt(i2);
                if (childAt instanceof d1b) {
                    i = ((d1b) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.N(0, un9Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.d = true;
        wza Q = this.f.Q(0);
        if (Q != null) {
            a1b.s1(Q, null, false);
        }
    }

    public int L(int i) {
        return this.f.i1[0].m + i;
    }

    @Override
    public int b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u0b.b():int");
    }

    @Override
    public int d(int i) {
        p0b[] p0bVarArr = this.f.i1;
        if (!this.d && p0bVarArr[0].a.size() == 0) {
            p0b p0bVar = p0bVarArr[0];
            if (!p0bVar.g && p0bVar.l) {
                return 2;
            }
        }
        p0b p0bVar2 = p0bVarArr[0];
        int i2 = p0bVar2.m;
        p0bVar2.a.size();
        int i3 = p0bVarArr[0].m;
        return 0;
    }

    @Override
    public int e() {
        return this.f.i1[0].c();
    }

    @Override
    public void t(vo9 vo9Var, int i) {
        int i2;
        boolean z;
        char c;
        if (vo9Var.f == 0) {
            a1b a1bVar = this.f;
            p0b p0bVar = a1bVar.i1[0];
            ArrayList arrayList = p0bVar.a;
            int i3 = i - p0bVar.m;
            View view = vo9Var.a;
            if (view instanceof d1b) {
                d1b d1bVar = (d1b) view;
                int messageId = d1bVar.getMessageId();
                int C1 = a1bVar.C1(this);
                int[] iArr = a1bVar.f1;
                boolean z2 = true;
                if (C1 != -1) {
                    i2 = iArr[1];
                } else {
                    i2 = iArr[0];
                }
                if (i3 >= 0 && i3 < arrayList.size()) {
                    qh7 qh7Var = (qh7) arrayList.get(i3);
                    if (qh7Var.i1() == messageId) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (a1bVar.r1) {
                        SparseArray[] sparseArrayArr = a1bVar.S0;
                        if (qh7.E0(qh7Var.k) == a1bVar.c1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(qh7Var.i1()) < 0) {
                            z2 = false;
                        }
                        d1bVar.j(z2, z);
                    } else {
                        d1bVar.j(false, z);
                    }
                    d1bVar.k(i2, qh7Var, false);
                    return;
                }
                d1bVar.k(i2, null, false);
                d1bVar.j(false, false);
            }
        }
    }

    @Override
    public vo9 x(ViewGroup viewGroup, int i) {
        a1b a1bVar = this.f;
        z6c z6cVar = a1bVar.u1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            xj G = a1b.G(0, a1bVar.c1, z6cVar, context);
            G.setLayoutParams(new ho9(-1, -1));
            return new vo9(G);
        }
        if (this.e == null) {
            this.e = new ov2(viewGroup.getContext(), z6cVar);
        }
        d1b d1bVar = new d1b(context, this.e, a1bVar.k1.getCurrentAccount());
        d1bVar.setSpaced(true);
        if (i == 19) {
            d1bVar.A0 = true;
        }
        d1bVar.setGradientView(a1bVar.b);
        if (a1bVar.C1(this) != -1) {
            d1bVar.h0 = true;
        }
        d1bVar.setLayoutParams(new ho9(-1, -2));
        return new vo9(d1bVar);
    }
}
