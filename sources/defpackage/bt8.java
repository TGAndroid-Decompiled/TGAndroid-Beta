package defpackage;
public final class bt8 implements Runnable {
    public final byte a;
    public final dt8 b;

    public bt8(dt8 dt8Var, byte b) {
        this.a = b;
        this.b = dt8Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        dt8 dt8Var = this.b;
        switch (b) {
            case 0:
                dt8Var.r();
                return;
            case 1:
                dt8Var.m(0L);
                return;
            case 2:
                bt8 bt8Var = dt8Var.L;
                bnc bncVar = dt8Var.e;
                if (bncVar != null && dt8Var.G != null) {
                    long S = bncVar.S();
                    if (dt8Var.getDuration() > 1) {
                        float duration = ((float) S) / ((float) dt8Var.getDuration());
                        if (!dt8Var.G.n1) {
                            lfb lfbVar = dt8Var.d;
                            if ((duration < lfbVar.Z || duration > lfbVar.a0) && System.currentTimeMillis() - dt8Var.K > 500) {
                                dt8Var.K = System.currentTimeMillis();
                                bnc bncVar2 = dt8Var.e;
                                S = dt8Var.d.Z * ((float) dt8Var.getDuration());
                                bncVar2.p0(S, false);
                                dt8Var.w(true);
                                dt8Var.y(true);
                                dt8Var.G.setProgress(dt8Var.e.S());
                            }
                        }
                        if (S < dt8Var.J) {
                            z = true;
                        } else {
                            z = false;
                        }
                        dt8Var.w(z);
                        if (S >= dt8Var.J) {
                            z2 = false;
                        }
                        dt8Var.y(z2);
                        dt8Var.G.setProgress(dt8Var.e.S());
                    } else {
                        dt8Var.G.setProgress(dt8Var.e.S());
                    }
                    if (dt8Var.e.c0()) {
                        pl.r(bt8Var);
                        pl.f3(bt8Var, 1000.0f / pl.r);
                    }
                    dt8Var.J = S;
                    return;
                }
                return;
            case 3:
                bt8 bt8Var2 = dt8Var.M;
                if (dt8Var.E != null && dt8Var.e == null && dt8Var.y == null && dt8Var.G != null && !dt8Var.i()) {
                    long S2 = dt8Var.E.S();
                    lfb lfbVar2 = dt8Var.d;
                    if (lfbVar2 != null) {
                        float f = (float) S2;
                        float f2 = lfbVar2.E;
                        float f3 = (float) lfbVar2.C;
                        if ((f < f2 * f3 || f > lfbVar2.F * f3) && System.currentTimeMillis() - dt8Var.K > 500) {
                            dt8Var.K = System.currentTimeMillis();
                            bnc bncVar3 = dt8Var.E;
                            lfb lfbVar3 = dt8Var.d;
                            S2 = lfbVar3.E * ((float) lfbVar3.C);
                            bncVar3.p0(S2, false);
                        }
                    }
                    dt8Var.G.setProgress(S2);
                    if (dt8Var.E.c0()) {
                        pl.r(bt8Var2);
                        pl.f3(bt8Var2, 1000.0f / pl.r);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                bt8 bt8Var3 = dt8Var.N;
                if (dt8Var.y != null && dt8Var.e == null && !dt8Var.i() && dt8Var.G != null) {
                    long S3 = dt8Var.y.S();
                    lfb lfbVar4 = dt8Var.d;
                    if (lfbVar4 != null) {
                        float f4 = (float) S3;
                        float f5 = lfbVar4.s0;
                        float f6 = (float) lfbVar4.q0;
                        if ((f4 < f5 * f6 || f4 > lfbVar4.t0 * f6) && System.currentTimeMillis() - dt8Var.K > 500) {
                            dt8Var.K = System.currentTimeMillis();
                            bnc bncVar4 = dt8Var.y;
                            lfb lfbVar5 = dt8Var.d;
                            S3 = lfbVar5.s0 * ((float) lfbVar5.q0);
                            bncVar4.p0(S3, false);
                            dt8Var.w(true);
                        }
                    }
                    dt8Var.G.setProgress(S3);
                    if (dt8Var.y.c0()) {
                        pl.r(bt8Var3);
                        pl.f3(bt8Var3, 1000.0f / pl.r);
                        return;
                    }
                    return;
                }
                return;
            default:
                amc amcVar = dt8Var.n;
                if (amcVar != null) {
                    vi4 vi4Var = amcVar.b;
                    if (vi4Var != null) {
                        vi4Var.postRunnable(new ti4(vi4Var, (byte) 0));
                    }
                    amcVar.a = null;
                    dt8Var.removeView(dt8Var.n);
                    dt8Var.n = null;
                    return;
                }
                return;
        }
    }
}
