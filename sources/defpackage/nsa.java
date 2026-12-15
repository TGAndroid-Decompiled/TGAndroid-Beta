package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public class nsa extends of9 {
    public final Context c;
    public boolean d;
    public it2 e;
    public final tsa f;

    public nsa(tsa tsaVar, Context context) {
        this.f = tsaVar;
        this.c = context;
    }

    @Override
    public boolean D(hh9 hh9Var) {
        return false;
    }

    @Override
    public final boolean E(gg9 gg9Var) {
        int i;
        tsa tsaVar = this.f;
        if (!tsaVar.u0()) {
            if (this != tsaVar.K && tsaVar.C1(this) == -1) {
                i = tsaVar.t1;
            } else {
                i = tsaVar.p1[0];
            }
            int ceil = (int) Math.ceil(e() / i);
            if (gg9Var.getChildCount() != 0 && gg9Var.getChildAt(0).getMeasuredHeight() * ceil > gg9Var.getMeasuredHeight()) {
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
                if (i <= ((tra) arrayList.get(i2)).b) {
                    return ((tra) arrayList.get(i2)).a;
                }
            }
            return ((tra) o40.h(1, arrayList)).a;
        }
        return "";
    }

    @Override
    public final void G(gg9 gg9Var, float f, int[] iArr) {
        int i;
        int measuredHeight = gg9Var.getChildAt(0).getMeasuredHeight();
        tsa tsaVar = this.f;
        if (tsaVar.D1(this) == -1 && this != tsaVar.L) {
            int C1 = tsaVar.C1(this);
            int[] iArr2 = tsaVar.p1;
            if (C1 != -1) {
                i = iArr2[1];
            } else {
                i = iArr2[0];
            }
        } else {
            i = tsaVar.t1;
        }
        int ceil = (int) (Math.ceil(e() / i) * measuredHeight);
        int measuredHeight2 = gg9Var.getMeasuredHeight() - gg9Var.getPaddingTop();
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
    public final float H(gg9 gg9Var) {
        int i;
        tsa tsaVar = this.f;
        if (this != tsaVar.L && tsaVar.D1(this) == -1) {
            int C1 = tsaVar.C1(this);
            int[] iArr = tsaVar.p1;
            if (C1 != -1) {
                i = iArr[1];
            } else {
                i = iArr[0];
            }
        } else {
            i = tsaVar.t1;
        }
        int ceil = (int) Math.ceil(e() / i);
        if (gg9Var.getChildCount() != 0) {
            int measuredHeight = gg9Var.getChildAt(0).getMeasuredHeight();
            View childAt = gg9Var.getChildAt(0);
            int T = RecyclerView.T(childAt);
            if (T < 0) {
                return 0.0f;
            }
            return (((T / i) * measuredHeight) - (childAt.getTop() - gg9Var.getPaddingTop())) / ((ceil * measuredHeight) - (gg9Var.getMeasuredHeight() - gg9Var.getPaddingTop()));
        }
        return 0.0f;
    }

    @Override
    public void I() {
        this.f.r1(0, true);
    }

    @Override
    public final void J(gg9 gg9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < gg9Var.getChildCount(); i2++) {
                View childAt = gg9Var.getChildAt(i2);
                if (childAt instanceof wsa) {
                    i = ((wsa) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.N(0, gg9Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.d = true;
        nra R = this.f.R(0);
        if (R != null) {
            tsa.q1(R, null, false);
        }
    }

    public int L(int i) {
        return this.f.w1[0].m + i;
    }

    @Override
    public int b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nsa.b():int");
    }

    @Override
    public int d(int i) {
        isa[] isaVarArr = this.f.w1;
        if (!this.d && isaVarArr[0].c().size() == 0) {
            isa isaVar = isaVarArr[0];
            if (!isaVar.g && isaVar.l) {
                return 2;
            }
        }
        isaVarArr[0].getClass();
        isaVarArr[0].c().size();
        isaVarArr[0].getClass();
        return 0;
    }

    @Override
    public int e() {
        return this.f.w1[0].e();
    }

    @Override
    public void t(hh9 hh9Var, int i) {
        int i2;
        boolean z;
        char c;
        tsa tsaVar = this.f;
        int[] iArr = tsaVar.p1;
        isa[] isaVarArr = tsaVar.w1;
        if (hh9Var.f == 0) {
            ArrayList c2 = isaVarArr[0].c();
            int d = i - isaVarArr[0].d();
            View view = hh9Var.a;
            if (view instanceof wsa) {
                wsa wsaVar = (wsa) view;
                int messageId = wsaVar.getMessageId();
                boolean z2 = true;
                if (this == tsaVar.K) {
                    i2 = iArr[0];
                } else if (tsaVar.C1(this) != -1) {
                    i2 = iArr[1];
                } else {
                    i2 = tsaVar.t1;
                }
                if (d >= 0 && d < c2.size()) {
                    db7 db7Var = (db7) c2.get(d);
                    if (db7Var.f1() == messageId) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (tsaVar.F1) {
                        SparseArray[] sparseArrayArr = tsaVar.c1;
                        if (db7.B0(db7Var.k) == tsaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(db7Var.f1()) < 0) {
                            z2 = false;
                        }
                        wsaVar.i(z2, z);
                    } else {
                        wsaVar.i(false, z);
                    }
                    wsaVar.k(i2, db7Var, false);
                    return;
                }
                wsaVar.k(i2, null, false);
                wsaVar.i(false, false);
            }
        }
    }

    @Override
    public hh9 x(ViewGroup viewGroup, int i) {
        tsa tsaVar = this.f;
        cyb cybVar = tsaVar.I1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            wi H = tsa.H(0, tsaVar.m1, cybVar, context);
            H.setLayoutParams(new tg9(-1, -1));
            return new hh9(H);
        }
        if (this.e == null) {
            this.e = new it2(viewGroup.getContext(), cybVar);
        }
        wsa wsaVar = new wsa(context, this.e, tsaVar.y1.getCurrentAccount());
        if (i == 19) {
            wsaVar.x0 = true;
        }
        wsaVar.setGradientView(tsaVar.E);
        if (tsaVar.C1(this) != -1) {
            wsaVar.e0 = true;
        }
        wsaVar.setLayoutParams(new tg9(-1, -2));
        return new hh9(wsaVar);
    }
}
