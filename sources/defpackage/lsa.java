package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public class lsa extends mf9 {
    public final Context c;
    public boolean d;
    public it2 e;
    public final rsa f;

    public lsa(rsa rsaVar, Context context) {
        this.f = rsaVar;
        this.c = context;
    }

    @Override
    public boolean D(fh9 fh9Var) {
        return false;
    }

    @Override
    public final boolean E(eg9 eg9Var) {
        int i;
        rsa rsaVar = this.f;
        if (!rsaVar.u0()) {
            if (this != rsaVar.K && rsaVar.C1(this) == -1) {
                i = rsaVar.t1;
            } else {
                i = rsaVar.p1[0];
            }
            int ceil = (int) Math.ceil(e() / i);
            if (eg9Var.getChildCount() != 0 && eg9Var.getChildAt(0).getMeasuredHeight() * ceil > eg9Var.getMeasuredHeight()) {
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
                if (i <= ((rra) arrayList.get(i2)).b) {
                    return ((rra) arrayList.get(i2)).a;
                }
            }
            return ((rra) o40.h(1, arrayList)).a;
        }
        return "";
    }

    @Override
    public final void G(eg9 eg9Var, float f, int[] iArr) {
        int i;
        int measuredHeight = eg9Var.getChildAt(0).getMeasuredHeight();
        rsa rsaVar = this.f;
        if (rsaVar.D1(this) == -1 && this != rsaVar.L) {
            int C1 = rsaVar.C1(this);
            int[] iArr2 = rsaVar.p1;
            if (C1 != -1) {
                i = iArr2[1];
            } else {
                i = iArr2[0];
            }
        } else {
            i = rsaVar.t1;
        }
        int ceil = (int) (Math.ceil(e() / i) * measuredHeight);
        int measuredHeight2 = eg9Var.getMeasuredHeight() - eg9Var.getPaddingTop();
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
    public final float H(eg9 eg9Var) {
        int i;
        rsa rsaVar = this.f;
        if (this != rsaVar.L && rsaVar.D1(this) == -1) {
            int C1 = rsaVar.C1(this);
            int[] iArr = rsaVar.p1;
            if (C1 != -1) {
                i = iArr[1];
            } else {
                i = iArr[0];
            }
        } else {
            i = rsaVar.t1;
        }
        int ceil = (int) Math.ceil(e() / i);
        if (eg9Var.getChildCount() != 0) {
            int measuredHeight = eg9Var.getChildAt(0).getMeasuredHeight();
            View childAt = eg9Var.getChildAt(0);
            int T = RecyclerView.T(childAt);
            if (T < 0) {
                return 0.0f;
            }
            return (((T / i) * measuredHeight) - (childAt.getTop() - eg9Var.getPaddingTop())) / ((ceil * measuredHeight) - (eg9Var.getMeasuredHeight() - eg9Var.getPaddingTop()));
        }
        return 0.0f;
    }

    @Override
    public void I() {
        this.f.r1(0, true);
    }

    @Override
    public final void J(eg9 eg9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < eg9Var.getChildCount(); i2++) {
                View childAt = eg9Var.getChildAt(i2);
                if (childAt instanceof usa) {
                    i = ((usa) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.N(0, eg9Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.d = true;
        lra R = this.f.R(0);
        if (R != null) {
            rsa.q1(R, null, false);
        }
    }

    public int L(int i) {
        return this.f.w1[0].m + i;
    }

    @Override
    public int b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lsa.b():int");
    }

    @Override
    public int d(int i) {
        gsa[] gsaVarArr = this.f.w1;
        if (!this.d && gsaVarArr[0].c().size() == 0) {
            gsa gsaVar = gsaVarArr[0];
            if (!gsaVar.g && gsaVar.l) {
                return 2;
            }
        }
        gsaVarArr[0].getClass();
        gsaVarArr[0].c().size();
        gsaVarArr[0].getClass();
        return 0;
    }

    @Override
    public int e() {
        return this.f.w1[0].e();
    }

    @Override
    public void t(fh9 fh9Var, int i) {
        int i2;
        boolean z;
        char c;
        rsa rsaVar = this.f;
        int[] iArr = rsaVar.p1;
        gsa[] gsaVarArr = rsaVar.w1;
        if (fh9Var.f == 0) {
            ArrayList c2 = gsaVarArr[0].c();
            int d = i - gsaVarArr[0].d();
            View view = fh9Var.a;
            if (view instanceof usa) {
                usa usaVar = (usa) view;
                int messageId = usaVar.getMessageId();
                boolean z2 = true;
                if (this == rsaVar.K) {
                    i2 = iArr[0];
                } else if (rsaVar.C1(this) != -1) {
                    i2 = iArr[1];
                } else {
                    i2 = rsaVar.t1;
                }
                if (d >= 0 && d < c2.size()) {
                    bb7 bb7Var = (bb7) c2.get(d);
                    if (bb7Var.f1() == messageId) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (rsaVar.F1) {
                        SparseArray[] sparseArrayArr = rsaVar.c1;
                        if (bb7.B0(bb7Var.k) == rsaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(bb7Var.f1()) < 0) {
                            z2 = false;
                        }
                        usaVar.i(z2, z);
                    } else {
                        usaVar.i(false, z);
                    }
                    usaVar.k(i2, bb7Var, false);
                    return;
                }
                usaVar.k(i2, null, false);
                usaVar.i(false, false);
            }
        }
    }

    @Override
    public fh9 x(ViewGroup viewGroup, int i) {
        rsa rsaVar = this.f;
        ayb aybVar = rsaVar.I1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            wi H = rsa.H(0, rsaVar.m1, aybVar, context);
            H.setLayoutParams(new rg9(-1, -1));
            return new fh9(H);
        }
        if (this.e == null) {
            this.e = new it2(viewGroup.getContext(), aybVar);
        }
        usa usaVar = new usa(context, this.e, rsaVar.y1.getCurrentAccount());
        if (i == 19) {
            usaVar.x0 = true;
        }
        usaVar.setGradientView(rsaVar.E);
        if (rsaVar.C1(this) != -1) {
            usaVar.e0 = true;
        }
        usaVar.setLayoutParams(new rg9(-1, -2));
        return new fh9(usaVar);
    }
}
