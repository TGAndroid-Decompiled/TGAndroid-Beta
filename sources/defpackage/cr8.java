package defpackage;
public final class cr8 implements Runnable {
    public final byte a;
    public final dr8 b;

    public cr8(dr8 dr8Var, byte b) {
        this.a = b;
        this.b = dr8Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        dr8 dr8Var = this.b;
        switch (b) {
            case 0:
                dr8Var.r();
                return;
            case 1:
                dr8Var.m(0L);
                return;
            case 2:
                cr8 cr8Var = dr8Var.L;
                okc okcVar = dr8Var.e;
                if (okcVar != null && dr8Var.G != null) {
                    long S = okcVar.S();
                    if (dr8Var.getDuration() > 1) {
                        float duration = ((float) S) / ((float) dr8Var.getDuration());
                        if (!dr8Var.G.n1) {
                            cdb cdbVar = dr8Var.d;
                            if ((duration < cdbVar.Z || duration > cdbVar.a0) && System.currentTimeMillis() - dr8Var.K > 500) {
                                dr8Var.K = System.currentTimeMillis();
                                okc okcVar2 = dr8Var.e;
                                S = dr8Var.d.Z * ((float) dr8Var.getDuration());
                                okcVar2.p0(S, false);
                                dr8Var.w(true);
                                dr8Var.y(true);
                                dr8Var.G.setProgress(dr8Var.e.S());
                            }
                        }
                        if (S < dr8Var.J) {
                            z = true;
                        } else {
                            z = false;
                        }
                        dr8Var.w(z);
                        if (S >= dr8Var.J) {
                            z2 = false;
                        }
                        dr8Var.y(z2);
                        dr8Var.G.setProgress(dr8Var.e.S());
                    } else {
                        dr8Var.G.setProgress(dr8Var.e.S());
                    }
                    if (dr8Var.e.c0()) {
                        gl.r(cr8Var);
                        gl.e3(cr8Var, 1000.0f / gl.r);
                    }
                    dr8Var.J = S;
                    return;
                }
                return;
            case 3:
                cr8 cr8Var2 = dr8Var.M;
                if (dr8Var.E != null && dr8Var.e == null && dr8Var.y == null && dr8Var.G != null && !dr8Var.i()) {
                    long S2 = dr8Var.E.S();
                    cdb cdbVar2 = dr8Var.d;
                    if (cdbVar2 != null) {
                        float f = (float) S2;
                        float f2 = cdbVar2.E;
                        float f3 = (float) cdbVar2.C;
                        if ((f < f2 * f3 || f > cdbVar2.F * f3) && System.currentTimeMillis() - dr8Var.K > 500) {
                            dr8Var.K = System.currentTimeMillis();
                            okc okcVar3 = dr8Var.E;
                            cdb cdbVar3 = dr8Var.d;
                            S2 = cdbVar3.E * ((float) cdbVar3.C);
                            okcVar3.p0(S2, false);
                        }
                    }
                    dr8Var.G.setProgress(S2);
                    if (dr8Var.E.c0()) {
                        gl.r(cr8Var2);
                        gl.e3(cr8Var2, 1000.0f / gl.r);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                cr8 cr8Var3 = dr8Var.N;
                if (dr8Var.y != null && dr8Var.e == null && !dr8Var.i() && dr8Var.G != null) {
                    long S3 = dr8Var.y.S();
                    cdb cdbVar4 = dr8Var.d;
                    if (cdbVar4 != null) {
                        float f4 = (float) S3;
                        float f5 = cdbVar4.s0;
                        float f6 = (float) cdbVar4.q0;
                        if ((f4 < f5 * f6 || f4 > cdbVar4.t0 * f6) && System.currentTimeMillis() - dr8Var.K > 500) {
                            dr8Var.K = System.currentTimeMillis();
                            okc okcVar4 = dr8Var.y;
                            cdb cdbVar5 = dr8Var.d;
                            S3 = cdbVar5.s0 * ((float) cdbVar5.q0);
                            okcVar4.p0(S3, false);
                            dr8Var.w(true);
                        }
                    }
                    dr8Var.G.setProgress(S3);
                    if (dr8Var.y.c0()) {
                        gl.r(cr8Var3);
                        gl.e3(cr8Var3, 1000.0f / gl.r);
                        return;
                    }
                    return;
                }
                return;
            default:
                ojc ojcVar = dr8Var.n;
                if (ojcVar != null) {
                    rh4 rh4Var = ojcVar.b;
                    if (rh4Var != null) {
                        rh4Var.postRunnable(new ph4(rh4Var, (byte) 0));
                    }
                    ojcVar.a = null;
                    dr8Var.removeView(dr8Var.n);
                    dr8Var.n = null;
                    return;
                }
                return;
        }
    }
}
