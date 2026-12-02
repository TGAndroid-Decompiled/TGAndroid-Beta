package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public class ooa extends ub9 {
    public final Context c;
    public boolean d;
    public ns2 e;
    public final uoa f;

    public ooa(uoa uoaVar, Context context) {
        this.f = uoaVar;
        this.c = context;
    }

    @Override
    public boolean D(pd9 pd9Var) {
        return false;
    }

    @Override
    public final boolean E(mc9 mc9Var) {
        int i;
        uoa uoaVar = this.f;
        if (!uoaVar.q0()) {
            if (this != uoaVar.K && uoaVar.x1(this) == -1) {
                i = uoaVar.t1;
            } else {
                i = uoaVar.p1[0];
            }
            int ceil = (int) Math.ceil(e() / i);
            if (mc9Var.getChildCount() != 0 && mc9Var.getChildAt(0).getMeasuredHeight() * ceil > mc9Var.getMeasuredHeight()) {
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
                if (i <= ((tna) arrayList.get(i2)).b) {
                    return ((tna) arrayList.get(i2)).a;
                }
            }
            return ((tna) z00.g(1, arrayList)).a;
        }
        return "";
    }

    @Override
    public final void G(mc9 mc9Var, float f, int[] iArr) {
        int i;
        int measuredHeight = mc9Var.getChildAt(0).getMeasuredHeight();
        uoa uoaVar = this.f;
        if (uoaVar.y1(this) == -1 && this != uoaVar.L) {
            int x1 = uoaVar.x1(this);
            int[] iArr2 = uoaVar.p1;
            if (x1 != -1) {
                i = iArr2[1];
            } else {
                i = iArr2[0];
            }
        } else {
            i = uoaVar.t1;
        }
        int ceil = (int) (Math.ceil(e() / i) * measuredHeight);
        int measuredHeight2 = mc9Var.getMeasuredHeight() - mc9Var.getPaddingTop();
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
    public final float H(mc9 mc9Var) {
        int i;
        uoa uoaVar = this.f;
        if (this != uoaVar.L && uoaVar.y1(this) == -1) {
            int x1 = uoaVar.x1(this);
            int[] iArr = uoaVar.p1;
            if (x1 != -1) {
                i = iArr[1];
            } else {
                i = iArr[0];
            }
        } else {
            i = uoaVar.t1;
        }
        int ceil = (int) Math.ceil(e() / i);
        if (mc9Var.getChildCount() != 0) {
            int measuredHeight = mc9Var.getChildAt(0).getMeasuredHeight();
            View childAt = mc9Var.getChildAt(0);
            int S = RecyclerView.S(childAt);
            if (S < 0) {
                return 0.0f;
            }
            return (((S / i) * measuredHeight) - (childAt.getTop() - mc9Var.getPaddingTop())) / ((ceil * measuredHeight) - (mc9Var.getMeasuredHeight() - mc9Var.getPaddingTop()));
        }
        return 0.0f;
    }

    @Override
    public void I() {
        this.f.n1(0, true);
    }

    @Override
    public final void J(mc9 mc9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < mc9Var.getChildCount(); i2++) {
                View childAt = mc9Var.getChildAt(i2);
                if (childAt instanceof yoa) {
                    i = ((yoa) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.L(0, mc9Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.d = true;
        ona P = this.f.P(0);
        if (P != null) {
            uoa.m1(P, null, false);
        }
    }

    public int L(int i) {
        return this.f.w1[0].m + i;
    }

    @Override
    public int b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ooa.b():int");
    }

    @Override
    public int d(int i) {
        joa[] joaVarArr = this.f.w1;
        if (!this.d && joaVarArr[0].c().size() == 0) {
            joa joaVar = joaVarArr[0];
            if (!joaVar.g && joaVar.l) {
                return 2;
            }
        }
        joaVarArr[0].getClass();
        joaVarArr[0].c().size();
        joaVarArr[0].getClass();
        return 0;
    }

    @Override
    public int e() {
        return this.f.w1[0].e();
    }

    @Override
    public void t(pd9 pd9Var, int i) {
        int i2;
        boolean z;
        char c;
        uoa uoaVar = this.f;
        int[] iArr = uoaVar.p1;
        joa[] joaVarArr = uoaVar.w1;
        if (pd9Var.f == 0) {
            ArrayList c2 = joaVarArr[0].c();
            int d = i - joaVarArr[0].d();
            View view = pd9Var.a;
            if (view instanceof yoa) {
                yoa yoaVar = (yoa) view;
                int messageId = yoaVar.getMessageId();
                boolean z2 = true;
                if (this == uoaVar.K) {
                    i2 = iArr[0];
                } else if (uoaVar.x1(this) != -1) {
                    i2 = iArr[1];
                } else {
                    i2 = uoaVar.t1;
                }
                if (d >= 0 && d < c2.size()) {
                    t87 t87Var = (t87) c2.get(d);
                    if (t87Var.e1() == messageId) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (uoaVar.F1) {
                        SparseArray[] sparseArrayArr = uoaVar.c1;
                        if (t87.B0(t87Var.k) == uoaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(t87Var.e1()) < 0) {
                            z2 = false;
                        }
                        yoaVar.i(z2, z);
                    } else {
                        yoaVar.i(false, z);
                    }
                    yoaVar.k(i2, t87Var, false);
                    return;
                }
                yoaVar.k(i2, null, false);
                yoaVar.i(false, false);
            }
        }
    }

    @Override
    public pd9 x(ViewGroup viewGroup, int i) {
        uoa uoaVar = this.f;
        stb stbVar = uoaVar.I1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            ji G = uoa.G(0, uoaVar.m1, stbVar, context);
            G.setLayoutParams(new bd9(-1, -1));
            return new pd9(G);
        }
        if (this.e == null) {
            this.e = new ns2(viewGroup.getContext(), stbVar);
        }
        yoa yoaVar = new yoa(context, this.e, uoaVar.y1.getCurrentAccount());
        if (i == 19) {
            yoaVar.x0 = true;
        }
        yoaVar.setGradientView(uoaVar.E);
        if (uoaVar.x1(this) != -1) {
            yoaVar.e0 = true;
        }
        yoaVar.setLayoutParams(new bd9(-1, -2));
        return new pd9(yoaVar);
    }
}
