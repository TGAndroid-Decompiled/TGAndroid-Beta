package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public class g0b extends jm9 {
    public final Context c;
    public boolean d;
    public nu2 e;
    public final m0b f;

    public g0b(m0b m0bVar, Context context) {
        this.f = m0bVar;
        this.c = context;
    }

    @Override
    public boolean D(co9 co9Var) {
        return false;
    }

    @Override
    public final boolean E(bn9 bn9Var) {
        int i;
        m0b m0bVar = this.f;
        if (!m0bVar.v0()) {
            int B1 = m0bVar.B1(this);
            int[] iArr = m0bVar.d1;
            if (B1 != -1) {
                i = iArr[1];
            } else {
                i = iArr[0];
            }
            int ceil = (int) Math.ceil(e() / i);
            if (bn9Var.getChildCount() != 0 && m0b.j1(bn9Var) * ceil > bn9Var.getMeasuredHeight()) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String F(int i) {
        ArrayList arrayList = this.f.g1[0].e;
        if (!arrayList.isEmpty()) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (i <= ((mza) arrayList.get(i2)).b) {
                    return ((mza) arrayList.get(i2)).a;
                }
            }
            return ((mza) y40.g(1, arrayList)).a;
        }
        return "";
    }

    @Override
    public final void G(bn9 bn9Var, float f, int[] iArr) {
        int i;
        int j1 = m0b.j1(bn9Var);
        m0b m0bVar = this.f;
        int B1 = m0bVar.B1(this);
        int[] iArr2 = m0bVar.d1;
        if (B1 != -1) {
            i = iArr2[1];
        } else {
            i = iArr2[0];
        }
        int ceil = (int) (Math.ceil(e() / i) * j1);
        int measuredHeight = bn9Var.getMeasuredHeight() - bn9Var.getPaddingTop();
        if (j1 == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
            return;
        }
        float f2 = f * (ceil - measuredHeight);
        iArr[0] = ((int) (f2 / j1)) * i;
        iArr[1] = ((int) f2) % j1;
    }

    @Override
    public final float H(bn9 bn9Var) {
        int i;
        m0b m0bVar = this.f;
        int B1 = m0bVar.B1(this);
        int[] iArr = m0bVar.d1;
        if (B1 != -1) {
            i = iArr[1];
        } else {
            i = iArr[0];
        }
        int ceil = (int) Math.ceil(e() / i);
        if (bn9Var.getChildCount() != 0) {
            int j1 = m0b.j1(bn9Var);
            View childAt = bn9Var.getChildAt(0);
            int U = RecyclerView.U(childAt);
            if (U < 0) {
                return 0.0f;
            }
            return (((U / i) * j1) - (childAt.getTop() - bn9Var.getPaddingTop())) / ((ceil * j1) - (bn9Var.getMeasuredHeight() - bn9Var.getPaddingTop()));
        }
        return 0.0f;
    }

    @Override
    public void I() {
        this.f.s1(0, true);
    }

    @Override
    public final void J(bn9 bn9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < bn9Var.getChildCount(); i2++) {
                View childAt = bn9Var.getChildAt(i2);
                if (childAt instanceof p0b) {
                    i = ((p0b) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.M(0, bn9Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.d = true;
        hza P = this.f.P(0);
        if (P != null) {
            m0b.r1(P, null, false);
        }
    }

    public int L(int i) {
        return this.f.g1[0].m + i;
    }

    @Override
    public int b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g0b.b():int");
    }

    @Override
    public int d(int i) {
        b0b[] b0bVarArr = this.f.g1;
        if (!this.d && b0bVarArr[0].a.size() == 0) {
            b0b b0bVar = b0bVarArr[0];
            if (!b0bVar.g && b0bVar.l) {
                return 2;
            }
        }
        b0b b0bVar2 = b0bVarArr[0];
        int i2 = b0bVar2.m;
        b0bVar2.a.size();
        int i3 = b0bVarArr[0].m;
        return 0;
    }

    @Override
    public int e() {
        return this.f.g1[0].c();
    }

    @Override
    public void t(co9 co9Var, int i) {
        int i2;
        boolean z;
        char c;
        if (co9Var.f == 0) {
            m0b m0bVar = this.f;
            b0b b0bVar = m0bVar.g1[0];
            ArrayList arrayList = b0bVar.a;
            int i3 = i - b0bVar.m;
            View view = co9Var.a;
            if (view instanceof p0b) {
                p0b p0bVar = (p0b) view;
                int messageId = p0bVar.getMessageId();
                int B1 = m0bVar.B1(this);
                int[] iArr = m0bVar.d1;
                boolean z2 = true;
                if (B1 != -1) {
                    i2 = iArr[1];
                } else {
                    i2 = iArr[0];
                }
                if (i3 >= 0 && i3 < arrayList.size()) {
                    ug7 ug7Var = (ug7) arrayList.get(i3);
                    if (ug7Var.f1() == messageId) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (m0bVar.p1) {
                        SparseArray[] sparseArrayArr = m0bVar.Q0;
                        if (ug7.B0(ug7Var.k) == m0bVar.a1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(ug7Var.f1()) < 0) {
                            z2 = false;
                        }
                        p0bVar.j(z2, z);
                    } else {
                        p0bVar.j(false, z);
                    }
                    p0bVar.k(i2, ug7Var, false);
                    return;
                }
                p0bVar.k(i2, null, false);
                p0bVar.j(false, false);
            }
        }
    }

    @Override
    public co9 x(ViewGroup viewGroup, int i) {
        m0b m0bVar = this.f;
        f6c f6cVar = m0bVar.s1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            xi G = m0b.G(0, m0bVar.a1, f6cVar, context);
            G.setLayoutParams(new on9(-1, -1));
            return new co9(G);
        }
        if (this.e == null) {
            this.e = new nu2(viewGroup.getContext(), f6cVar);
        }
        p0b p0bVar = new p0b(context, this.e, m0bVar.i1.getCurrentAccount());
        p0bVar.setSpaced(true);
        if (i == 19) {
            p0bVar.A0 = true;
        }
        p0bVar.setGradientView(m0bVar.b);
        if (m0bVar.B1(this) != -1) {
            p0bVar.h0 = true;
        }
        p0bVar.setLayoutParams(new on9(-1, -2));
        return new co9(p0bVar);
    }
}
