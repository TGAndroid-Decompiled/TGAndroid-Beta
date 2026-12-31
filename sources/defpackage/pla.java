package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public class pla extends za9 {
    public final Context c;
    public boolean d;
    public er2 e;
    public final tla f;

    public pla(tla tlaVar, Context context) {
        this.f = tlaVar;
        this.c = context;
    }

    @Override
    public boolean D(rc9 rc9Var) {
        return false;
    }

    @Override
    public final boolean E(rb9 rb9Var) {
        int i;
        tla tlaVar = this.f;
        if (!tlaVar.x0()) {
            int D1 = tlaVar.D1(this);
            int[] iArr = tlaVar.f1;
            if (D1 != -1) {
                i = iArr[1];
            } else {
                i = iArr[0];
            }
            int ceil = (int) Math.ceil(e() / i);
            if (rb9Var.getChildCount() != 0 && tla.l1(rb9Var) * ceil > rb9Var.getMeasuredHeight()) {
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
        int i;
        int l1 = tla.l1(rb9Var);
        tla tlaVar = this.f;
        int D1 = tlaVar.D1(this);
        int[] iArr2 = tlaVar.f1;
        if (D1 != -1) {
            i = iArr2[1];
        } else {
            i = iArr2[0];
        }
        int ceil = (int) (Math.ceil(e() / i) * l1);
        int measuredHeight = rb9Var.getMeasuredHeight() - rb9Var.getPaddingTop();
        if (l1 == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
            return;
        }
        float f2 = f * (ceil - measuredHeight);
        iArr[0] = ((int) (f2 / l1)) * i;
        iArr[1] = ((int) f2) % l1;
    }

    @Override
    public final float H(rb9 rb9Var) {
        int i;
        tla tlaVar = this.f;
        int D1 = tlaVar.D1(this);
        int[] iArr = tlaVar.f1;
        if (D1 != -1) {
            i = iArr[1];
        } else {
            i = iArr[0];
        }
        int ceil = (int) Math.ceil(e() / i);
        if (rb9Var.getChildCount() != 0) {
            int l1 = tla.l1(rb9Var);
            View childAt = rb9Var.getChildAt(0);
            int U = RecyclerView.U(childAt);
            if (U < 0) {
                return 0.0f;
            }
            return (((U / i) * l1) - (childAt.getTop() - rb9Var.getPaddingTop())) / ((ceil * l1) - (rb9Var.getMeasuredHeight() - rb9Var.getPaddingTop()));
        }
        return 0.0f;
    }

    @Override
    public void I() {
        this.f.u1(0, true);
    }

    @Override
    public final void J(rb9 rb9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < rb9Var.getChildCount(); i2++) {
                View childAt = rb9Var.getChildAt(i2);
                if (childAt instanceof wla) {
                    i = ((wla) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.N(0, rb9Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.d = true;
        wka R = this.f.R(0);
        if (R != null) {
            tla.t1(R, null, false);
        }
    }

    public int L(int i) {
        return this.f.i1[0].m + i;
    }

    @Override
    public int b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pla.b():int");
    }

    @Override
    public int d(int i) {
        kla[] klaVarArr = this.f.i1;
        if (!this.d && klaVarArr[0].a.size() == 0) {
            kla klaVar = klaVarArr[0];
            if (!klaVar.g && klaVar.l) {
                return 2;
            }
        }
        kla klaVar2 = klaVarArr[0];
        int i2 = klaVar2.m;
        klaVar2.a.size();
        int i3 = klaVarArr[0].m;
        return 0;
    }

    @Override
    public int e() {
        return this.f.i1[0].c();
    }

    @Override
    public void t(rc9 rc9Var, int i) {
        int i2;
        boolean z;
        char c;
        if (rc9Var.f == 0) {
            tla tlaVar = this.f;
            kla klaVar = tlaVar.i1[0];
            ArrayList arrayList = klaVar.a;
            int i3 = i - klaVar.m;
            View view = rc9Var.a;
            if (view instanceof wla) {
                wla wlaVar = (wla) view;
                int messageId = wlaVar.getMessageId();
                int D1 = tlaVar.D1(this);
                int[] iArr = tlaVar.f1;
                boolean z2 = true;
                if (D1 != -1) {
                    i2 = iArr[1];
                } else {
                    i2 = iArr[0];
                }
                if (i3 >= 0 && i3 < arrayList.size()) {
                    z77 z77Var = (z77) arrayList.get(i3);
                    if (z77Var.j1() == messageId) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (tlaVar.r1) {
                        SparseArray[] sparseArrayArr = tlaVar.S0;
                        if (z77.E0(z77Var.k) == tlaVar.c1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(z77Var.j1()) < 0) {
                            z2 = false;
                        }
                        wlaVar.j(z2, z);
                    } else {
                        wlaVar.j(false, z);
                    }
                    wlaVar.k(i2, z77Var, false);
                    return;
                }
                wlaVar.k(i2, null, false);
                wlaVar.j(false, false);
            }
        }
    }

    @Override
    public rc9 x(ViewGroup viewGroup, int i) {
        tla tlaVar = this.f;
        wue wueVar = tlaVar.u1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            pj G = tla.G(0, tlaVar.c1, wueVar, context);
            G.setLayoutParams(new dc9(-1, -1));
            return new rc9(G);
        }
        if (this.e == null) {
            this.e = new er2(viewGroup.getContext(), wueVar);
        }
        wla wlaVar = new wla(context, this.e, tlaVar.k1.getCurrentAccount());
        wlaVar.setSpaced(true);
        if (i == 19) {
            wlaVar.A0 = true;
        }
        wlaVar.setGradientView(tlaVar.b);
        if (tlaVar.D1(this) != -1) {
            wlaVar.h0 = true;
        }
        wlaVar.setLayoutParams(new dc9(-1, -2));
        return new rc9(wlaVar);
    }
}
