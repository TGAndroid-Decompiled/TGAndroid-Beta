package defpackage;
public final class d29 implements Runnable {
    public final byte a;
    public final f29 b;

    public d29(f29 f29Var, byte b) {
        this.a = b;
        this.b = f29Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        f29 f29Var = this.b;
        switch (b) {
            case 0:
                f29Var.r();
                return;
            case 1:
                f29Var.m(0L);
                return;
            case 2:
                d29 d29Var = f29Var.O;
                b0d b0dVar = f29Var.e;
                if (b0dVar != null && f29Var.J != null) {
                    long S = b0dVar.S();
                    if (f29Var.getDuration() > 1) {
                        float duration = ((float) S) / ((float) f29Var.getDuration());
                        if (!f29Var.J.q1) {
                            aqb aqbVar = f29Var.d;
                            if ((duration < aqbVar.Z || duration > aqbVar.a0) && System.currentTimeMillis() - f29Var.N > 500) {
                                f29Var.N = System.currentTimeMillis();
                                b0d b0dVar2 = f29Var.e;
                                S = f29Var.d.Z * ((float) f29Var.getDuration());
                                b0dVar2.p0(S, false);
                                f29Var.w(true);
                                f29Var.y(true);
                                f29Var.J.setProgress(f29Var.e.S());
                            }
                        }
                        if (S < f29Var.M) {
                            z = true;
                        } else {
                            z = false;
                        }
                        f29Var.w(z);
                        if (S >= f29Var.M) {
                            z2 = false;
                        }
                        f29Var.y(z2);
                        f29Var.J.setProgress(f29Var.e.S());
                    } else {
                        f29Var.J.setProgress(f29Var.e.S());
                    }
                    if (f29Var.e.c0()) {
                        cm.r(d29Var);
                        cm.g3(d29Var, 1000.0f / cm.r);
                    }
                    f29Var.M = S;
                    return;
                }
                return;
            case 3:
                d29 d29Var2 = f29Var.P;
                if (f29Var.H != null && f29Var.e == null && f29Var.y == null && f29Var.J != null && !f29Var.i()) {
                    long S2 = f29Var.H.S();
                    aqb aqbVar2 = f29Var.d;
                    if (aqbVar2 != null) {
                        float f = (float) S2;
                        float f2 = aqbVar2.E;
                        float f3 = (float) aqbVar2.C;
                        if ((f < f2 * f3 || f > aqbVar2.F * f3) && System.currentTimeMillis() - f29Var.N > 500) {
                            f29Var.N = System.currentTimeMillis();
                            b0d b0dVar3 = f29Var.H;
                            aqb aqbVar3 = f29Var.d;
                            S2 = aqbVar3.E * ((float) aqbVar3.C);
                            b0dVar3.p0(S2, false);
                        }
                    }
                    f29Var.J.setProgress(S2);
                    if (f29Var.H.c0()) {
                        cm.r(d29Var2);
                        cm.g3(d29Var2, 1000.0f / cm.r);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                d29 d29Var3 = f29Var.Q;
                if (f29Var.y != null && f29Var.e == null && !f29Var.i() && f29Var.J != null) {
                    long S3 = f29Var.y.S();
                    aqb aqbVar4 = f29Var.d;
                    if (aqbVar4 != null) {
                        float f4 = (float) S3;
                        float f5 = aqbVar4.s0;
                        float f6 = (float) aqbVar4.q0;
                        if ((f4 < f5 * f6 || f4 > aqbVar4.t0 * f6) && System.currentTimeMillis() - f29Var.N > 500) {
                            f29Var.N = System.currentTimeMillis();
                            b0d b0dVar4 = f29Var.y;
                            aqb aqbVar5 = f29Var.d;
                            S3 = aqbVar5.s0 * ((float) aqbVar5.q0);
                            b0dVar4.p0(S3, false);
                            f29Var.w(true);
                        }
                    }
                    f29Var.J.setProgress(S3);
                    if (f29Var.y.c0()) {
                        cm.r(d29Var3);
                        cm.g3(d29Var3, 1000.0f / cm.r);
                        return;
                    }
                    return;
                }
                return;
            default:
                xxc xxcVar = f29Var.n;
                if (xxcVar != null) {
                    gn4 gn4Var = xxcVar.b;
                    if (gn4Var != null) {
                        gn4Var.postRunnable(new en4(gn4Var, (byte) 0));
                    }
                    xxcVar.a = null;
                    f29Var.removeView(f29Var.n);
                    f29Var.n = null;
                    return;
                }
                return;
        }
    }
}
