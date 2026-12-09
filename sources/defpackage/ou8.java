package defpackage;
public final class ou8 implements Runnable {
    public final byte a;
    public final pu8 b;

    public ou8(pu8 pu8Var, byte b) {
        this.a = b;
        this.b = pu8Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        pu8 pu8Var = this.b;
        switch (b) {
            case 0:
                pu8Var.r();
                return;
            case 1:
                pu8Var.m(0L);
                return;
            case 2:
                ou8 ou8Var = pu8Var.L;
                doc docVar = pu8Var.e;
                if (docVar != null && pu8Var.G != null) {
                    long S = docVar.S();
                    if (pu8Var.getDuration() > 1) {
                        float duration = ((float) S) / ((float) pu8Var.getDuration());
                        if (!pu8Var.G.n1) {
                            pgb pgbVar = pu8Var.d;
                            if ((duration < pgbVar.Z || duration > pgbVar.a0) && System.currentTimeMillis() - pu8Var.K > 500) {
                                pu8Var.K = System.currentTimeMillis();
                                doc docVar2 = pu8Var.e;
                                S = pu8Var.d.Z * ((float) pu8Var.getDuration());
                                docVar2.p0(S, false);
                                pu8Var.w(true);
                                pu8Var.y(true);
                                pu8Var.G.setProgress(pu8Var.e.S());
                            }
                        }
                        if (S < pu8Var.J) {
                            z = true;
                        } else {
                            z = false;
                        }
                        pu8Var.w(z);
                        if (S >= pu8Var.J) {
                            z2 = false;
                        }
                        pu8Var.y(z2);
                        pu8Var.G.setProgress(pu8Var.e.S());
                    } else {
                        pu8Var.G.setProgress(pu8Var.e.S());
                    }
                    if (pu8Var.e.c0()) {
                        bm.r(ou8Var);
                        bm.g3(ou8Var, 1000.0f / bm.r);
                    }
                    pu8Var.J = S;
                    return;
                }
                return;
            case 3:
                ou8 ou8Var2 = pu8Var.M;
                if (pu8Var.E != null && pu8Var.e == null && pu8Var.y == null && pu8Var.G != null && !pu8Var.i()) {
                    long S2 = pu8Var.E.S();
                    pgb pgbVar2 = pu8Var.d;
                    if (pgbVar2 != null) {
                        float f = (float) S2;
                        float f2 = pgbVar2.E;
                        float f3 = (float) pgbVar2.C;
                        if ((f < f2 * f3 || f > pgbVar2.F * f3) && System.currentTimeMillis() - pu8Var.K > 500) {
                            pu8Var.K = System.currentTimeMillis();
                            doc docVar3 = pu8Var.E;
                            pgb pgbVar3 = pu8Var.d;
                            S2 = pgbVar3.E * ((float) pgbVar3.C);
                            docVar3.p0(S2, false);
                        }
                    }
                    pu8Var.G.setProgress(S2);
                    if (pu8Var.E.c0()) {
                        bm.r(ou8Var2);
                        bm.g3(ou8Var2, 1000.0f / bm.r);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                ou8 ou8Var3 = pu8Var.N;
                if (pu8Var.y != null && pu8Var.e == null && !pu8Var.i() && pu8Var.G != null) {
                    long S3 = pu8Var.y.S();
                    pgb pgbVar4 = pu8Var.d;
                    if (pgbVar4 != null) {
                        float f4 = (float) S3;
                        float f5 = pgbVar4.s0;
                        float f6 = (float) pgbVar4.q0;
                        if ((f4 < f5 * f6 || f4 > pgbVar4.t0 * f6) && System.currentTimeMillis() - pu8Var.K > 500) {
                            pu8Var.K = System.currentTimeMillis();
                            doc docVar4 = pu8Var.y;
                            pgb pgbVar5 = pu8Var.d;
                            S3 = pgbVar5.s0 * ((float) pgbVar5.q0);
                            docVar4.p0(S3, false);
                            pu8Var.w(true);
                        }
                    }
                    pu8Var.G.setProgress(S3);
                    if (pu8Var.y.c0()) {
                        bm.r(ou8Var3);
                        bm.g3(ou8Var3, 1000.0f / bm.r);
                        return;
                    }
                    return;
                }
                return;
            default:
                cnc cncVar = pu8Var.n;
                if (cncVar != null) {
                    dj4 dj4Var = cncVar.b;
                    if (dj4Var != null) {
                        dj4Var.postRunnable(new bj4(dj4Var, (byte) 0));
                    }
                    cncVar.a = null;
                    pu8Var.removeView(pu8Var.n);
                    pu8Var.n = null;
                    return;
                }
                return;
        }
    }
}
