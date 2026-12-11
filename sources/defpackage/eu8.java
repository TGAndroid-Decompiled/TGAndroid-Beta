package defpackage;
public final class eu8 implements Runnable {
    public final byte a;
    public final gu8 b;

    public eu8(gu8 gu8Var, byte b) {
        this.a = b;
        this.b = gu8Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        gu8 gu8Var = this.b;
        switch (b) {
            case 0:
                gu8Var.r();
                return;
            case 1:
                gu8Var.m(0L);
                return;
            case 2:
                eu8 eu8Var = gu8Var.L;
                tnc tncVar = gu8Var.e;
                if (tncVar != null && gu8Var.G != null) {
                    long S = tncVar.S();
                    if (gu8Var.getDuration() > 1) {
                        float duration = ((float) S) / ((float) gu8Var.getDuration());
                        if (!gu8Var.G.n1) {
                            kgb kgbVar = gu8Var.d;
                            if ((duration < kgbVar.Z || duration > kgbVar.a0) && System.currentTimeMillis() - gu8Var.K > 500) {
                                gu8Var.K = System.currentTimeMillis();
                                tnc tncVar2 = gu8Var.e;
                                S = gu8Var.d.Z * ((float) gu8Var.getDuration());
                                tncVar2.p0(S, false);
                                gu8Var.w(true);
                                gu8Var.y(true);
                                gu8Var.G.setProgress(gu8Var.e.S());
                            }
                        }
                        if (S < gu8Var.J) {
                            z = true;
                        } else {
                            z = false;
                        }
                        gu8Var.w(z);
                        if (S >= gu8Var.J) {
                            z2 = false;
                        }
                        gu8Var.y(z2);
                        gu8Var.G.setProgress(gu8Var.e.S());
                    } else {
                        gu8Var.G.setProgress(gu8Var.e.S());
                    }
                    if (gu8Var.e.c0()) {
                        am.r(eu8Var);
                        am.g3(eu8Var, 1000.0f / am.r);
                    }
                    gu8Var.J = S;
                    return;
                }
                return;
            case 3:
                eu8 eu8Var2 = gu8Var.M;
                if (gu8Var.E != null && gu8Var.e == null && gu8Var.y == null && gu8Var.G != null && !gu8Var.i()) {
                    long S2 = gu8Var.E.S();
                    kgb kgbVar2 = gu8Var.d;
                    if (kgbVar2 != null) {
                        float f = (float) S2;
                        float f2 = kgbVar2.E;
                        float f3 = (float) kgbVar2.C;
                        if ((f < f2 * f3 || f > kgbVar2.F * f3) && System.currentTimeMillis() - gu8Var.K > 500) {
                            gu8Var.K = System.currentTimeMillis();
                            tnc tncVar3 = gu8Var.E;
                            kgb kgbVar3 = gu8Var.d;
                            S2 = kgbVar3.E * ((float) kgbVar3.C);
                            tncVar3.p0(S2, false);
                        }
                    }
                    gu8Var.G.setProgress(S2);
                    if (gu8Var.E.c0()) {
                        am.r(eu8Var2);
                        am.g3(eu8Var2, 1000.0f / am.r);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                eu8 eu8Var3 = gu8Var.N;
                if (gu8Var.y != null && gu8Var.e == null && !gu8Var.i() && gu8Var.G != null) {
                    long S3 = gu8Var.y.S();
                    kgb kgbVar4 = gu8Var.d;
                    if (kgbVar4 != null) {
                        float f4 = (float) S3;
                        float f5 = kgbVar4.s0;
                        float f6 = (float) kgbVar4.q0;
                        if ((f4 < f5 * f6 || f4 > kgbVar4.t0 * f6) && System.currentTimeMillis() - gu8Var.K > 500) {
                            gu8Var.K = System.currentTimeMillis();
                            tnc tncVar4 = gu8Var.y;
                            kgb kgbVar5 = gu8Var.d;
                            S3 = kgbVar5.s0 * ((float) kgbVar5.q0);
                            tncVar4.p0(S3, false);
                            gu8Var.w(true);
                        }
                    }
                    gu8Var.G.setProgress(S3);
                    if (gu8Var.y.c0()) {
                        am.r(eu8Var3);
                        am.g3(eu8Var3, 1000.0f / am.r);
                        return;
                    }
                    return;
                }
                return;
            default:
                smc smcVar = gu8Var.n;
                if (smcVar != null) {
                    cj4 cj4Var = smcVar.b;
                    if (cj4Var != null) {
                        cj4Var.postRunnable(new aj4(cj4Var, (byte) 0));
                    }
                    smcVar.a = null;
                    gu8Var.removeView(gu8Var.n);
                    gu8Var.n = null;
                    return;
                }
                return;
        }
    }
}
