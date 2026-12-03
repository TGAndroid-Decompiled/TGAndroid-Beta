package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public class noa extends tb9 {
    public final Context c;
    public boolean d;
    public ns2 e;
    public final toa f;

    public noa(toa toaVar, Context context) {
        this.f = toaVar;
        this.c = context;
    }

    @Override
    public boolean D(od9 od9Var) {
        return false;
    }

    @Override
    public final boolean E(lc9 lc9Var) {
        int i;
        toa toaVar = this.f;
        if (!toaVar.q0()) {
            if (this != toaVar.K && toaVar.x1(this) == -1) {
                i = toaVar.t1;
            } else {
                i = toaVar.p1[0];
            }
            int ceil = (int) Math.ceil(e() / i);
            if (lc9Var.getChildCount() != 0 && lc9Var.getChildAt(0).getMeasuredHeight() * ceil > lc9Var.getMeasuredHeight()) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String F(int i) {
        ArrayList arrayList = this.f.w1[0].e;
        if (!arrayList.isEmpty()) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (i <= ((sna) arrayList.get(i2)).b) {
                    return ((sna) arrayList.get(i2)).a;
                }
            }
            return ((sna) z00.g(1, arrayList)).a;
        }
        return "";
    }

    @Override
    public final void G(lc9 lc9Var, float f, int[] iArr) {
        int i;
        int measuredHeight = lc9Var.getChildAt(0).getMeasuredHeight();
        toa toaVar = this.f;
        if (toaVar.y1(this) == -1 && this != toaVar.L) {
            int x1 = toaVar.x1(this);
            int[] iArr2 = toaVar.p1;
            if (x1 != -1) {
                i = iArr2[1];
            } else {
                i = iArr2[0];
            }
        } else {
            i = toaVar.t1;
        }
        int ceil = (int) (Math.ceil(e() / i) * measuredHeight);
        int measuredHeight2 = lc9Var.getMeasuredHeight() - lc9Var.getPaddingTop();
        if (measuredHeight == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
            return;
        }
        float f2 = f * (ceil - measuredHeight2);
        iArr[0] = ((int) (f2 / measuredHeight)) * i;
        iArr[1] = ((int) f2) % measuredHeight;
    }

    @Override
    public final float H(lc9 lc9Var) {
        int i;
        toa toaVar = this.f;
        if (this != toaVar.L && toaVar.y1(this) == -1) {
            int x1 = toaVar.x1(this);
            int[] iArr = toaVar.p1;
            if (x1 != -1) {
                i = iArr[1];
            } else {
                i = iArr[0];
            }
        } else {
            i = toaVar.t1;
        }
        int ceil = (int) Math.ceil(e() / i);
        if (lc9Var.getChildCount() != 0) {
            int measuredHeight = lc9Var.getChildAt(0).getMeasuredHeight();
            View childAt = lc9Var.getChildAt(0);
            int S = RecyclerView.S(childAt);
            if (S < 0) {
                return 0.0f;
            }
            return (((S / i) * measuredHeight) - (childAt.getTop() - lc9Var.getPaddingTop())) / ((ceil * measuredHeight) - (lc9Var.getMeasuredHeight() - lc9Var.getPaddingTop()));
        }
        return 0.0f;
    }

    @Override
    public void I() {
        this.f.n1(0, true);
    }

    @Override
    public final void J(lc9 lc9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < lc9Var.getChildCount(); i2++) {
                View childAt = lc9Var.getChildAt(i2);
                if (childAt instanceof xoa) {
                    i = ((xoa) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.L(0, lc9Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.d = true;
        nna P = this.f.P(0);
        if (P != null) {
            toa.m1(P, null, false);
        }
    }

    public int L(int i) {
        return this.f.w1[0].m + i;
    }

    @Override
    public int b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.noa.b():int");
    }

    @Override
    public int d(int i) {
        ioa[] ioaVarArr = this.f.w1;
        if (!this.d && ioaVarArr[0].c().size() == 0) {
            ioa ioaVar = ioaVarArr[0];
            if (!ioaVar.g && ioaVar.l) {
                return 2;
            }
        }
        ioaVarArr[0].getClass();
        ioaVarArr[0].c().size();
        ioaVarArr[0].getClass();
        return 0;
    }

    @Override
    public int e() {
        return this.f.w1[0].e();
    }

    @Override
    public void t(od9 od9Var, int i) {
        int i2;
        boolean z;
        char c;
        toa toaVar = this.f;
        int[] iArr = toaVar.p1;
        ioa[] ioaVarArr = toaVar.w1;
        if (od9Var.f == 0) {
            ArrayList c2 = ioaVarArr[0].c();
            int d = i - ioaVarArr[0].d();
            View view = od9Var.a;
            if (view instanceof xoa) {
                xoa xoaVar = (xoa) view;
                int messageId = xoaVar.getMessageId();
                boolean z2 = true;
                if (this == toaVar.K) {
                    i2 = iArr[0];
                } else if (toaVar.x1(this) != -1) {
                    i2 = iArr[1];
                } else {
                    i2 = toaVar.t1;
                }
                if (d >= 0 && d < c2.size()) {
                    s87 s87Var = (s87) c2.get(d);
                    if (s87Var.e1() == messageId) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (toaVar.F1) {
                        SparseArray[] sparseArrayArr = toaVar.c1;
                        if (s87.B0(s87Var.k) == toaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(s87Var.e1()) < 0) {
                            z2 = false;
                        }
                        xoaVar.i(z2, z);
                    } else {
                        xoaVar.i(false, z);
                    }
                    xoaVar.k(i2, s87Var, false);
                    return;
                }
                xoaVar.k(i2, null, false);
                xoaVar.i(false, false);
            }
        }
    }

    @Override
    public od9 x(ViewGroup viewGroup, int i) {
        toa toaVar = this.f;
        rtb rtbVar = toaVar.I1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            ji G = toa.G(0, toaVar.m1, rtbVar, context);
            G.setLayoutParams(new ad9(-1, -1));
            return new od9(G);
        }
        if (this.e == null) {
            this.e = new ns2(viewGroup.getContext(), rtbVar);
        }
        xoa xoaVar = new xoa(context, this.e, toaVar.y1.getCurrentAccount());
        if (i == 19) {
            xoaVar.x0 = true;
        }
        xoaVar.setGradientView(toaVar.E);
        if (toaVar.x1(this) != -1) {
            xoaVar.e0 = true;
        }
        xoaVar.setLayoutParams(new ad9(-1, -2));
        return new od9(xoaVar);
    }
}
