package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public class pqa extends se9 {
    public final Context c;
    public boolean d;
    public ts2 e;
    public final uqa f;

    public pqa(uqa uqaVar, Context context) {
        this.f = uqaVar;
        this.c = context;
    }

    @Override
    public boolean D(kg9 kg9Var) {
        return false;
    }

    @Override
    public final boolean E(kf9 kf9Var) {
        int i;
        uqa uqaVar = this.f;
        if (!uqaVar.x0()) {
            int D1 = uqaVar.D1(this);
            int[] iArr = uqaVar.f1;
            if (D1 != -1) {
                i = iArr[1];
            } else {
                i = iArr[0];
            }
            int ceil = (int) Math.ceil(e() / i);
            if (kf9Var.getChildCount() != 0 && uqa.l1(kf9Var) * ceil > kf9Var.getMeasuredHeight()) {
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
        int i;
        int l1 = uqa.l1(kf9Var);
        uqa uqaVar = this.f;
        int D1 = uqaVar.D1(this);
        int[] iArr2 = uqaVar.f1;
        if (D1 != -1) {
            i = iArr2[1];
        } else {
            i = iArr2[0];
        }
        int ceil = (int) (Math.ceil(e() / i) * l1);
        int measuredHeight = kf9Var.getMeasuredHeight() - kf9Var.getPaddingTop();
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
    public final float H(kf9 kf9Var) {
        int i;
        uqa uqaVar = this.f;
        int D1 = uqaVar.D1(this);
        int[] iArr = uqaVar.f1;
        if (D1 != -1) {
            i = iArr[1];
        } else {
            i = iArr[0];
        }
        int ceil = (int) Math.ceil(e() / i);
        if (kf9Var.getChildCount() != 0) {
            int l1 = uqa.l1(kf9Var);
            View childAt = kf9Var.getChildAt(0);
            int U = RecyclerView.U(childAt);
            if (U < 0) {
                return 0.0f;
            }
            return (((U / i) * l1) - (childAt.getTop() - kf9Var.getPaddingTop())) / ((ceil * l1) - (kf9Var.getMeasuredHeight() - kf9Var.getPaddingTop()));
        }
        return 0.0f;
    }

    @Override
    public void I() {
        this.f.u1(0, true);
    }

    @Override
    public final void J(kf9 kf9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < kf9Var.getChildCount(); i2++) {
                View childAt = kf9Var.getChildAt(i2);
                if (childAt instanceof xqa) {
                    i = ((xqa) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.N(0, kf9Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.d = true;
        spa R = this.f.R(0);
        if (R != null) {
            uqa.t1(R, null, false);
        }
    }

    public int L(int i) {
        return this.f.i1[0].m + i;
    }

    @Override
    public int b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pqa.b():int");
    }

    @Override
    public int d(int i) {
        kqa[] kqaVarArr = this.f.i1;
        if (!this.d && kqaVarArr[0].a.size() == 0) {
            kqa kqaVar = kqaVarArr[0];
            if (!kqaVar.g && kqaVar.l) {
                return 2;
            }
        }
        kqa kqaVar2 = kqaVarArr[0];
        int i2 = kqaVar2.m;
        kqaVar2.a.size();
        int i3 = kqaVarArr[0].m;
        return 0;
    }

    @Override
    public int e() {
        return this.f.i1[0].c();
    }

    @Override
    public void t(kg9 kg9Var, int i) {
        int i2;
        boolean z;
        char c;
        if (kg9Var.f == 0) {
            uqa uqaVar = this.f;
            kqa kqaVar = uqaVar.i1[0];
            ArrayList arrayList = kqaVar.a;
            int i3 = i - kqaVar.m;
            View view = kg9Var.a;
            if (view instanceof xqa) {
                xqa xqaVar = (xqa) view;
                int messageId = xqaVar.getMessageId();
                int D1 = uqaVar.D1(this);
                int[] iArr = uqaVar.f1;
                boolean z2 = true;
                if (D1 != -1) {
                    i2 = iArr[1];
                } else {
                    i2 = iArr[0];
                }
                if (i3 >= 0 && i3 < arrayList.size()) {
                    xa7 xa7Var = (xa7) arrayList.get(i3);
                    if (xa7Var.j1() == messageId) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (uqaVar.r1) {
                        SparseArray[] sparseArrayArr = uqaVar.S0;
                        if (xa7.E0(xa7Var.k) == uqaVar.c1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(xa7Var.j1()) < 0) {
                            z2 = false;
                        }
                        xqaVar.j(z2, z);
                    } else {
                        xqaVar.j(false, z);
                    }
                    xqaVar.k(i2, xa7Var, false);
                    return;
                }
                xqaVar.k(i2, null, false);
                xqaVar.j(false, false);
            }
        }
    }

    @Override
    public kg9 x(ViewGroup viewGroup, int i) {
        uqa uqaVar = this.f;
        wie wieVar = uqaVar.u1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            nj G = uqa.G(0, uqaVar.c1, wieVar, context);
            G.setLayoutParams(new wf9(-1, -1));
            return new kg9(G);
        }
        if (this.e == null) {
            this.e = new ts2(viewGroup.getContext(), wieVar);
        }
        xqa xqaVar = new xqa(context, this.e, uqaVar.k1.getCurrentAccount());
        xqaVar.setSpaced(true);
        if (i == 19) {
            xqaVar.A0 = true;
        }
        xqaVar.setGradientView(uqaVar.b);
        if (uqaVar.D1(this) != -1) {
            xqaVar.h0 = true;
        }
        xqaVar.setLayoutParams(new wf9(-1, -2));
        return new kg9(xqaVar);
    }
}
