package defpackage;

import android.app.Activity;
import android.content.Context;
public final class va extends hcc {
    public final byte n3 = 3;
    public final Object o3;

    public va(Context context, int i, jl8 jl8Var, bw8 bw8Var, bw8 bw8Var2, kqb kqbVar, pia piaVar) {
        super(context, i, 0, false, jl8Var, bw8Var, bw8Var2, kqbVar, 3, 1);
        this.o3 = piaVar;
    }

    @Override
    public final boolean H0(float f) {
        int i;
        switch (this.n3) {
            case 1:
                s12 s12Var = ((c22) this.o3).b;
                int M = gl.M(30.0f) + s12Var.Y3[0];
                if (!s12Var.a2) {
                    i = gl.m;
                } else {
                    i = 0;
                }
                if (f < M + i) {
                    return false;
                }
                return true;
            default:
                return super.H0(f);
        }
    }

    @Override
    public final void I1() {
        switch (this.n3) {
            case 1:
                c22 c22Var = (c22) this.o3;
                c22Var.b.I1(c22Var, 0);
                return;
            default:
                return;
        }
    }

    @Override
    public final void N1() {
        switch (this.n3) {
            case 2:
                gl.e0(((fdb) this.o3).b, new sj7(this, (byte) 2));
                return;
            default:
                return;
        }
    }

    @Override
    public final Integer Z0(int i) {
        switch (this.n3) {
            case 2:
                return 0;
            default:
                return super.Z0(i);
        }
    }

    @Override
    public final void o0(int i) {
        cb cbVar;
        switch (this.n3) {
            case 0:
                if (!canScrollVertically(1) && (cbVar = ((eb) this.o3).E) != null && cbVar.h) {
                    cbVar.d();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.n3;
        Object obj = this.o3;
        switch (b) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                c22 c22Var = (c22) obj;
                c22Var.b.I1(c22Var, 0);
                return;
            case 2:
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                ((pia) obj).p();
                return;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                ((ecc) obj).c = -1;
                return;
        }
    }

    public va(fdb fdbVar, Activity activity, int i, rk7 rk7Var, gn6 gn6Var, g63 g63Var) {
        super(activity, i, 0, false, rk7Var, gn6Var, null, g63Var, -1, 0);
        this.o3 = fdbVar;
    }

    public va(eb ebVar, Activity activity, int i, c cVar, ta taVar, tl5 tl5Var) {
        super(activity, i, 0, false, cVar, taVar, null, tl5Var);
        this.o3 = ebVar;
    }

    public va(c22 c22Var, Context context, int i, c cVar, w12 w12Var, w12 w12Var2, kqb kqbVar) {
        super(context, i, 0, false, cVar, w12Var, w12Var2, kqbVar);
        this.o3 = c22Var;
    }

    public va(ecc eccVar, ecc eccVar2, bbb bbbVar, dcc dccVar, dcc dccVar2) {
        super(eccVar2, bbbVar, dccVar, dccVar2);
        this.o3 = eccVar;
    }
}
