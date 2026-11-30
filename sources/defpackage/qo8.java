package defpackage;
public final class qo8 implements Runnable {
    public final byte a;
    public final ro8 b;

    public qo8(ro8 ro8Var, byte b) {
        this.a = b;
        this.b = ro8Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        ro8 ro8Var = this.b;
        switch (b) {
            case 0:
                ro8Var.r();
                return;
            case 1:
                ro8Var.m(0L);
                return;
            case 2:
                qo8 qo8Var = ro8Var.L;
                bic bicVar = ro8Var.e;
                if (bicVar != null && ro8Var.G != null) {
                    long S = bicVar.S();
                    if (ro8Var.getDuration() > 1) {
                        float duration = ((float) S) / ((float) ro8Var.getDuration());
                        if (!ro8Var.G.n1) {
                            rab rabVar = ro8Var.d;
                            if ((duration < rabVar.Z || duration > rabVar.a0) && System.currentTimeMillis() - ro8Var.K > 500) {
                                ro8Var.K = System.currentTimeMillis();
                                bic bicVar2 = ro8Var.e;
                                S = ro8Var.d.Z * ((float) ro8Var.getDuration());
                                bicVar2.p0(S, false);
                                ro8Var.w(true);
                                ro8Var.y(true);
                                ro8Var.G.setProgress(ro8Var.e.S());
                            }
                        }
                        if (S < ro8Var.J) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ro8Var.w(z);
                        if (S >= ro8Var.J) {
                            z2 = false;
                        }
                        ro8Var.y(z2);
                        ro8Var.G.setProgress(ro8Var.e.S());
                    } else {
                        ro8Var.G.setProgress(ro8Var.e.S());
                    }
                    if (ro8Var.e.c0()) {
                        gl.r(qo8Var);
                        gl.e3(qo8Var, 1000.0f / gl.r);
                    }
                    ro8Var.J = S;
                    return;
                }
                return;
            case 3:
                qo8 qo8Var2 = ro8Var.M;
                if (ro8Var.E != null && ro8Var.e == null && ro8Var.y == null && ro8Var.G != null && !ro8Var.i()) {
                    long S2 = ro8Var.E.S();
                    rab rabVar2 = ro8Var.d;
                    if (rabVar2 != null) {
                        float f = (float) S2;
                        float f2 = rabVar2.E;
                        float f3 = (float) rabVar2.C;
                        if ((f < f2 * f3 || f > rabVar2.F * f3) && System.currentTimeMillis() - ro8Var.K > 500) {
                            ro8Var.K = System.currentTimeMillis();
                            bic bicVar3 = ro8Var.E;
                            rab rabVar3 = ro8Var.d;
                            S2 = rabVar3.E * ((float) rabVar3.C);
                            bicVar3.p0(S2, false);
                        }
                    }
                    ro8Var.G.setProgress(S2);
                    if (ro8Var.E.c0()) {
                        gl.r(qo8Var2);
                        gl.e3(qo8Var2, 1000.0f / gl.r);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                qo8 qo8Var3 = ro8Var.N;
                if (ro8Var.y != null && ro8Var.e == null && !ro8Var.i() && ro8Var.G != null) {
                    long S3 = ro8Var.y.S();
                    rab rabVar4 = ro8Var.d;
                    if (rabVar4 != null) {
                        float f4 = (float) S3;
                        float f5 = rabVar4.s0;
                        float f6 = (float) rabVar4.q0;
                        if ((f4 < f5 * f6 || f4 > rabVar4.t0 * f6) && System.currentTimeMillis() - ro8Var.K > 500) {
                            ro8Var.K = System.currentTimeMillis();
                            bic bicVar4 = ro8Var.y;
                            rab rabVar5 = ro8Var.d;
                            S3 = rabVar5.s0 * ((float) rabVar5.q0);
                            bicVar4.p0(S3, false);
                            ro8Var.w(true);
                        }
                    }
                    ro8Var.G.setProgress(S3);
                    if (ro8Var.y.c0()) {
                        gl.r(qo8Var3);
                        gl.e3(qo8Var3, 1000.0f / gl.r);
                        return;
                    }
                    return;
                }
                return;
            default:
                bhc bhcVar = ro8Var.n;
                if (bhcVar != null) {
                    og4 og4Var = bhcVar.b;
                    if (og4Var != null) {
                        og4Var.postRunnable(new mg4(og4Var, (byte) 0));
                    }
                    bhcVar.a = null;
                    ro8Var.removeView(ro8Var.n);
                    ro8Var.n = null;
                    return;
                }
                return;
        }
    }
}
