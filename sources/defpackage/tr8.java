package defpackage;
public final class tr8 implements Runnable {
    public final byte a;
    public final ur8 b;

    public tr8(ur8 ur8Var, byte b) {
        this.a = b;
        this.b = ur8Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        ur8 ur8Var = this.b;
        switch (b) {
            case 0:
                ur8Var.r();
                return;
            case 1:
                ur8Var.m(0L);
                return;
            case 2:
                tr8 tr8Var = ur8Var.O;
                bof bofVar = ur8Var.e;
                if (bofVar != null && ur8Var.J != null) {
                    long S = bofVar.S();
                    if (ur8Var.getDuration() > 1) {
                        float duration = ((float) S) / ((float) ur8Var.getDuration());
                        if (!ur8Var.J.s1) {
                            bbb bbbVar = ur8Var.d;
                            if ((duration < bbbVar.Z || duration > bbbVar.a0) && System.currentTimeMillis() - ur8Var.N > 500) {
                                ur8Var.N = System.currentTimeMillis();
                                bof bofVar2 = ur8Var.e;
                                S = ur8Var.d.Z * ((float) ur8Var.getDuration());
                                bofVar2.p0(S, false);
                                ur8Var.w(true);
                                ur8Var.y(true);
                                ur8Var.J.setProgress(ur8Var.e.S());
                            }
                        }
                        if (S < ur8Var.M) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ur8Var.w(z);
                        if (S >= ur8Var.M) {
                            z2 = false;
                        }
                        ur8Var.y(z2);
                        ur8Var.J.setProgress(ur8Var.e.S());
                    } else {
                        ur8Var.J.setProgress(ur8Var.e.S());
                    }
                    if (ur8Var.e.c0()) {
                        pm.r(tr8Var);
                        pm.i3(tr8Var, 1000.0f / pm.r);
                    }
                    ur8Var.M = S;
                    return;
                }
                return;
            case 3:
                tr8 tr8Var2 = ur8Var.P;
                if (ur8Var.H != null && ur8Var.e == null && ur8Var.y == null && ur8Var.J != null && !ur8Var.i()) {
                    long S2 = ur8Var.H.S();
                    bbb bbbVar2 = ur8Var.d;
                    if (bbbVar2 != null) {
                        float f = (float) S2;
                        float f2 = bbbVar2.E;
                        float f3 = (float) bbbVar2.C;
                        if ((f < f2 * f3 || f > bbbVar2.F * f3) && System.currentTimeMillis() - ur8Var.N > 500) {
                            ur8Var.N = System.currentTimeMillis();
                            bof bofVar3 = ur8Var.H;
                            bbb bbbVar3 = ur8Var.d;
                            S2 = bbbVar3.E * ((float) bbbVar3.C);
                            bofVar3.p0(S2, false);
                        }
                    }
                    ur8Var.J.setProgress(S2);
                    if (ur8Var.H.c0()) {
                        pm.r(tr8Var2);
                        pm.i3(tr8Var2, 1000.0f / pm.r);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                tr8 tr8Var3 = ur8Var.Q;
                if (ur8Var.y != null && ur8Var.e == null && !ur8Var.i() && ur8Var.J != null) {
                    long S3 = ur8Var.y.S();
                    bbb bbbVar4 = ur8Var.d;
                    if (bbbVar4 != null) {
                        float f4 = (float) S3;
                        float f5 = bbbVar4.s0;
                        float f6 = (float) bbbVar4.q0;
                        if ((f4 < f5 * f6 || f4 > bbbVar4.t0 * f6) && System.currentTimeMillis() - ur8Var.N > 500) {
                            ur8Var.N = System.currentTimeMillis();
                            bof bofVar4 = ur8Var.y;
                            bbb bbbVar5 = ur8Var.d;
                            S3 = bbbVar5.s0 * ((float) bbbVar5.q0);
                            bofVar4.p0(S3, false);
                            ur8Var.w(true);
                        }
                    }
                    ur8Var.J.setProgress(S3);
                    if (ur8Var.y.c0()) {
                        pm.r(tr8Var3);
                        pm.i3(tr8Var3, 1000.0f / pm.r);
                        return;
                    }
                    return;
                }
                return;
            default:
                xlf xlfVar = ur8Var.n;
                if (xlfVar != null) {
                    ci4 ci4Var = xlfVar.b;
                    if (ci4Var != null) {
                        ci4Var.postRunnable(new ai4(ci4Var, (byte) 0));
                    }
                    xlfVar.a = null;
                    ur8Var.removeView(ur8Var.n);
                    ur8Var.n = null;
                    return;
                }
                return;
        }
    }
}
