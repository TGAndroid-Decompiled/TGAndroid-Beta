package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public class tla extends c99 {
    public final Context c;
    public boolean d;
    public je4 e;
    public final zla f;

    public tla(zla zlaVar, Context context) {
        this.f = zlaVar;
        this.c = context;
    }

    @Override
    public boolean D(xa9 xa9Var) {
        return false;
    }

    @Override
    public final boolean E(u99 u99Var) {
        int i;
        zla zlaVar = this.f;
        if (!zlaVar.q0()) {
            if (this != zlaVar.K && zlaVar.x1(this) == -1) {
                i = zlaVar.t1;
            } else {
                i = zlaVar.p1[0];
            }
            int ceil = (int) Math.ceil(e() / i);
            if (u99Var.getChildCount() != 0 && u99Var.getChildAt(0).getMeasuredHeight() * ceil > u99Var.getMeasuredHeight()) {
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
                if (i <= ((zka) arrayList.get(i2)).b) {
                    return ((zka) arrayList.get(i2)).a;
                }
            }
            return ((zka) b10.g(1, arrayList)).a;
        }
        return "";
    }

    @Override
    public final void G(u99 u99Var, float f, int[] iArr) {
        int i;
        int measuredHeight = u99Var.getChildAt(0).getMeasuredHeight();
        zla zlaVar = this.f;
        if (zlaVar.y1(this) == -1 && this != zlaVar.L) {
            int x1 = zlaVar.x1(this);
            int[] iArr2 = zlaVar.p1;
            if (x1 != -1) {
                i = iArr2[1];
            } else {
                i = iArr2[0];
            }
        } else {
            i = zlaVar.t1;
        }
        int ceil = (int) (Math.ceil(e() / i) * measuredHeight);
        int measuredHeight2 = u99Var.getMeasuredHeight() - u99Var.getPaddingTop();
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
    public final float H(u99 u99Var) {
        int i;
        zla zlaVar = this.f;
        if (this != zlaVar.L && zlaVar.y1(this) == -1) {
            int x1 = zlaVar.x1(this);
            int[] iArr = zlaVar.p1;
            if (x1 != -1) {
                i = iArr[1];
            } else {
                i = iArr[0];
            }
        } else {
            i = zlaVar.t1;
        }
        int ceil = (int) Math.ceil(e() / i);
        if (u99Var.getChildCount() != 0) {
            int measuredHeight = u99Var.getChildAt(0).getMeasuredHeight();
            View childAt = u99Var.getChildAt(0);
            int S = RecyclerView.S(childAt);
            if (S < 0) {
                return 0.0f;
            }
            return (((S / i) * measuredHeight) - (childAt.getTop() - u99Var.getPaddingTop())) / ((ceil * measuredHeight) - (u99Var.getMeasuredHeight() - u99Var.getPaddingTop()));
        }
        return 0.0f;
    }

    @Override
    public void I() {
        this.f.n1(0, true);
    }

    @Override
    public final void J(u99 u99Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < u99Var.getChildCount(); i2++) {
                View childAt = u99Var.getChildAt(i2);
                if (childAt instanceof dma) {
                    i = ((dma) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.L(0, u99Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.d = true;
        uka P = this.f.P(0);
        if (P != null) {
            zla.m1(P, null, false);
        }
    }

    public int L(int i) {
        return this.f.w1[0].m + i;
    }

    @Override
    public int b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tla.b():int");
    }

    @Override
    public int d(int i) {
        ola[] olaVarArr = this.f.w1;
        if (!this.d && olaVarArr[0].c().size() == 0) {
            ola olaVar = olaVarArr[0];
            if (!olaVar.g && olaVar.l) {
                return 2;
            }
        }
        olaVarArr[0].getClass();
        olaVarArr[0].c().size();
        olaVarArr[0].getClass();
        return 0;
    }

    @Override
    public int e() {
        return this.f.w1[0].e();
    }

    @Override
    public void t(xa9 xa9Var, int i) {
        int i2;
        boolean z;
        char c;
        zla zlaVar = this.f;
        int[] iArr = zlaVar.p1;
        ola[] olaVarArr = zlaVar.w1;
        if (xa9Var.f == 0) {
            ArrayList c2 = olaVarArr[0].c();
            int d = i - olaVarArr[0].d();
            View view = xa9Var.a;
            if (view instanceof dma) {
                dma dmaVar = (dma) view;
                int messageId = dmaVar.getMessageId();
                boolean z2 = true;
                if (this == zlaVar.K) {
                    i2 = iArr[0];
                } else if (zlaVar.x1(this) != -1) {
                    i2 = iArr[1];
                } else {
                    i2 = zlaVar.t1;
                }
                if (d >= 0 && d < c2.size()) {
                    s67 s67Var = (s67) c2.get(d);
                    if (s67Var.e1() == messageId) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (zlaVar.F1) {
                        SparseArray[] sparseArrayArr = zlaVar.c1;
                        if (s67.B0(s67Var.k) == zlaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(s67Var.e1()) < 0) {
                            z2 = false;
                        }
                        dmaVar.i(z2, z);
                    } else {
                        dmaVar.i(false, z);
                    }
                    dmaVar.k(i2, s67Var, false);
                    return;
                }
                dmaVar.k(i2, null, false);
                dmaVar.i(false, false);
            }
        }
    }

    @Override
    public xa9 x(ViewGroup viewGroup, int i) {
        zla zlaVar = this.f;
        wqb wqbVar = zlaVar.I1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            cj G = zla.G(0, zlaVar.m1, wqbVar, context);
            G.setLayoutParams(new ja9(-1, -1));
            return new xa9(G);
        }
        if (this.e == null) {
            this.e = new je4(viewGroup.getContext(), wqbVar);
        }
        dma dmaVar = new dma(context, this.e, zlaVar.y1.getCurrentAccount());
        if (i == 19) {
            dmaVar.x0 = true;
        }
        dmaVar.setGradientView(zlaVar.E);
        if (zlaVar.x1(this) != -1) {
            dmaVar.e0 = true;
        }
        dmaVar.setLayoutParams(new ja9(-1, -2));
        return new xa9(dmaVar);
    }
}
