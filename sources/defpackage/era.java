package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public class era extends pe9 {
    public final Context c;
    public boolean d;
    public xs2 e;
    public final kra f;

    public era(kra kraVar, Context context) {
        this.f = kraVar;
        this.c = context;
    }

    @Override
    public boolean D(ig9 ig9Var) {
        return false;
    }

    @Override
    public final boolean E(hf9 hf9Var) {
        int i;
        kra kraVar = this.f;
        if (!kraVar.u0()) {
            if (this != kraVar.K && kraVar.C1(this) == -1) {
                i = kraVar.t1;
            } else {
                i = kraVar.p1[0];
            }
            int ceil = (int) Math.ceil(e() / i);
            if (hf9Var.getChildCount() != 0 && hf9Var.getChildAt(0).getMeasuredHeight() * ceil > hf9Var.getMeasuredHeight()) {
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
                if (i <= ((kqa) arrayList.get(i2)).b) {
                    return ((kqa) arrayList.get(i2)).a;
                }
            }
            return ((kqa) k10.g(1, arrayList)).a;
        }
        return "";
    }

    @Override
    public final void G(hf9 hf9Var, float f, int[] iArr) {
        int i;
        int measuredHeight = hf9Var.getChildAt(0).getMeasuredHeight();
        kra kraVar = this.f;
        if (kraVar.D1(this) == -1 && this != kraVar.L) {
            int C1 = kraVar.C1(this);
            int[] iArr2 = kraVar.p1;
            if (C1 != -1) {
                i = iArr2[1];
            } else {
                i = iArr2[0];
            }
        } else {
            i = kraVar.t1;
        }
        int ceil = (int) (Math.ceil(e() / i) * measuredHeight);
        int measuredHeight2 = hf9Var.getMeasuredHeight() - hf9Var.getPaddingTop();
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
    public final float H(hf9 hf9Var) {
        int i;
        kra kraVar = this.f;
        if (this != kraVar.L && kraVar.D1(this) == -1) {
            int C1 = kraVar.C1(this);
            int[] iArr = kraVar.p1;
            if (C1 != -1) {
                i = iArr[1];
            } else {
                i = iArr[0];
            }
        } else {
            i = kraVar.t1;
        }
        int ceil = (int) Math.ceil(e() / i);
        if (hf9Var.getChildCount() != 0) {
            int measuredHeight = hf9Var.getChildAt(0).getMeasuredHeight();
            View childAt = hf9Var.getChildAt(0);
            int S = RecyclerView.S(childAt);
            if (S < 0) {
                return 0.0f;
            }
            return (((S / i) * measuredHeight) - (childAt.getTop() - hf9Var.getPaddingTop())) / ((ceil * measuredHeight) - (hf9Var.getMeasuredHeight() - hf9Var.getPaddingTop()));
        }
        return 0.0f;
    }

    @Override
    public void I() {
        this.f.r1(0, true);
    }

    @Override
    public final void J(hf9 hf9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < hf9Var.getChildCount(); i2++) {
                View childAt = hf9Var.getChildAt(i2);
                if (childAt instanceof ora) {
                    i = ((ora) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.N(0, hf9Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.d = true;
        eqa R = this.f.R(0);
        if (R != null) {
            kra.q1(R, null, false);
        }
    }

    @Override
    public int b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.era.b():int");
    }

    @Override
    public int d(int i) {
        zqa[] zqaVarArr = this.f.w1;
        if (!this.d && zqaVarArr[0].c().size() == 0) {
            zqa zqaVar = zqaVarArr[0];
            if (!zqaVar.g && zqaVar.l) {
                return 2;
            }
        }
        zqaVarArr[0].getClass();
        zqaVarArr[0].c().size();
        zqaVarArr[0].getClass();
        return 0;
    }

    @Override
    public int e() {
        return this.f.w1[0].e();
    }

    @Override
    public void t(ig9 ig9Var, int i) {
        int i2;
        boolean z;
        char c;
        kra kraVar = this.f;
        int[] iArr = kraVar.p1;
        zqa[] zqaVarArr = kraVar.w1;
        if (ig9Var.f == 0) {
            ArrayList c2 = zqaVarArr[0].c();
            int d = i - zqaVarArr[0].d();
            View view = ig9Var.a;
            if (view instanceof ora) {
                ora oraVar = (ora) view;
                int messageId = oraVar.getMessageId();
                boolean z2 = true;
                if (this == kraVar.K) {
                    i2 = iArr[0];
                } else if (kraVar.C1(this) != -1) {
                    i2 = iArr[1];
                } else {
                    i2 = kraVar.t1;
                }
                if (d >= 0 && d < c2.size()) {
                    pa7 pa7Var = (pa7) c2.get(d);
                    if (pa7Var.f1() == messageId) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (kraVar.F1) {
                        SparseArray[] sparseArrayArr = kraVar.c1;
                        if (pa7.B0(pa7Var.k) == kraVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(pa7Var.f1()) < 0) {
                            z2 = false;
                        }
                        oraVar.i(z2, z);
                    } else {
                        oraVar.i(false, z);
                    }
                    oraVar.k(i2, pa7Var, false);
                    return;
                }
                oraVar.k(i2, null, false);
                oraVar.i(false, false);
            }
        }
    }

    @Override
    public ig9 x(ViewGroup viewGroup, int i) {
        kra kraVar = this.f;
        iwb iwbVar = kraVar.I1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            wi H = kra.H(0, kraVar.m1, iwbVar, context);
            H.setLayoutParams(new uf9(-1, -1));
            return new ig9(H);
        }
        if (this.e == null) {
            this.e = new xs2(viewGroup.getContext(), iwbVar);
        }
        ora oraVar = new ora(context, this.e, kraVar.y1.getCurrentAccount());
        if (i == 19) {
            oraVar.x0 = true;
        }
        oraVar.setGradientView(kraVar.E);
        if (kraVar.C1(this) != -1) {
            oraVar.e0 = true;
        }
        oraVar.setLayoutParams(new uf9(-1, -2));
        return new ig9(oraVar);
    }
}
