package defpackage;
public final class dr8 implements Runnable {
    public final byte a;
    public final er8 b;

    public dr8(er8 er8Var, byte b) {
        this.a = b;
        this.b = er8Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        er8 er8Var = this.b;
        switch (b) {
            case 0:
            case 5:
                er8Var.r();
                return;
            case 1:
                er8Var.m(0L);
                return;
            case 2:
                dr8 dr8Var = er8Var.L;
                rkc rkcVar = er8Var.e;
                if (rkcVar != null && er8Var.G != null) {
                    long S = rkcVar.S();
                    if (er8Var.getDuration() > 1) {
                        float duration = ((float) S) / ((float) er8Var.getDuration());
                        if (!er8Var.G.n1) {
                            ddb ddbVar = er8Var.d;
                            if ((duration < ddbVar.Z || duration > ddbVar.a0) && System.currentTimeMillis() - er8Var.K > 500) {
                                er8Var.K = System.currentTimeMillis();
                                rkc rkcVar2 = er8Var.e;
                                S = er8Var.d.Z * ((float) er8Var.getDuration());
                                rkcVar2.p0(S, false);
                                er8Var.w(true);
                                er8Var.y(true);
                                er8Var.G.setProgress(er8Var.e.S());
                            }
                        }
                        if (S < er8Var.J) {
                            z = true;
                        } else {
                            z = false;
                        }
                        er8Var.w(z);
                        if (S >= er8Var.J) {
                            z2 = false;
                        }
                        er8Var.y(z2);
                        er8Var.G.setProgress(er8Var.e.S());
                    } else {
                        er8Var.G.setProgress(er8Var.e.S());
                    }
                    if (er8Var.e.c0()) {
                        gl.r(dr8Var);
                        gl.e3(dr8Var, 1000.0f / gl.r);
                    }
                    er8Var.J = S;
                    return;
                }
                return;
            case 3:
                dr8 dr8Var2 = er8Var.M;
                if (er8Var.E != null && er8Var.e == null && er8Var.y == null && er8Var.G != null && !er8Var.i()) {
                    long S2 = er8Var.E.S();
                    ddb ddbVar2 = er8Var.d;
                    if (ddbVar2 != null) {
                        float f = (float) S2;
                        float f2 = ddbVar2.E;
                        float f3 = (float) ddbVar2.C;
                        if ((f < f2 * f3 || f > ddbVar2.F * f3) && System.currentTimeMillis() - er8Var.K > 500) {
                            er8Var.K = System.currentTimeMillis();
                            rkc rkcVar3 = er8Var.E;
                            ddb ddbVar3 = er8Var.d;
                            S2 = ddbVar3.E * ((float) ddbVar3.C);
                            rkcVar3.p0(S2, false);
                        }
                    }
                    er8Var.G.setProgress(S2);
                    if (er8Var.E.c0()) {
                        gl.r(dr8Var2);
                        gl.e3(dr8Var2, 1000.0f / gl.r);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                dr8 dr8Var3 = er8Var.N;
                if (er8Var.y != null && er8Var.e == null && !er8Var.i() && er8Var.G != null) {
                    long S3 = er8Var.y.S();
                    ddb ddbVar4 = er8Var.d;
                    if (ddbVar4 != null) {
                        float f4 = (float) S3;
                        float f5 = ddbVar4.s0;
                        float f6 = (float) ddbVar4.q0;
                        if ((f4 < f5 * f6 || f4 > ddbVar4.t0 * f6) && System.currentTimeMillis() - er8Var.K > 500) {
                            er8Var.K = System.currentTimeMillis();
                            rkc rkcVar4 = er8Var.y;
                            ddb ddbVar5 = er8Var.d;
                            S3 = ddbVar5.s0 * ((float) ddbVar5.q0);
                            rkcVar4.p0(S3, false);
                            er8Var.w(true);
                        }
                    }
                    er8Var.G.setProgress(S3);
                    if (er8Var.y.c0()) {
                        gl.r(dr8Var3);
                        gl.e3(dr8Var3, 1000.0f / gl.r);
                        return;
                    }
                    return;
                }
                return;
            default:
                rjc rjcVar = er8Var.n;
                if (rjcVar != null) {
                    qh4 qh4Var = rjcVar.b;
                    if (qh4Var != null) {
                        qh4Var.postRunnable(new oh4(qh4Var, (byte) 0));
                    }
                    rjcVar.a = null;
                    er8Var.removeView(er8Var.n);
                    er8Var.n = null;
                    return;
                }
                return;
        }
    }
}
