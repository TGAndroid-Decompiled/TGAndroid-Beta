package defpackage;
public final class sw8 implements Runnable {
    public final byte a;
    public final tw8 b;

    public sw8(tw8 tw8Var, byte b) {
        this.a = b;
        this.b = tw8Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        tw8 tw8Var = this.b;
        switch (b) {
            case 0:
                tw8Var.r();
                return;
            case 1:
                tw8Var.m(0L);
                return;
            case 2:
                sw8 sw8Var = tw8Var.O;
                yff yffVar = tw8Var.e;
                if (yffVar != null && tw8Var.J != null) {
                    long S = yffVar.S();
                    if (tw8Var.getDuration() > 1) {
                        float duration = ((float) S) / ((float) tw8Var.getDuration());
                        if (!tw8Var.J.s1) {
                            fib fibVar = tw8Var.d;
                            if ((duration < fibVar.Z || duration > fibVar.a0) && System.currentTimeMillis() - tw8Var.N > 500) {
                                tw8Var.N = System.currentTimeMillis();
                                yff yffVar2 = tw8Var.e;
                                S = tw8Var.d.Z * ((float) tw8Var.getDuration());
                                yffVar2.p0(S, false);
                                tw8Var.w(true);
                                tw8Var.y(true);
                                tw8Var.J.setProgress(tw8Var.e.S());
                            }
                        }
                        if (S < tw8Var.M) {
                            z = true;
                        } else {
                            z = false;
                        }
                        tw8Var.w(z);
                        if (S >= tw8Var.M) {
                            z2 = false;
                        }
                        tw8Var.y(z2);
                        tw8Var.J.setProgress(tw8Var.e.S());
                    } else {
                        tw8Var.J.setProgress(tw8Var.e.S());
                    }
                    if (tw8Var.e.c0()) {
                        nm.r(sw8Var);
                        nm.i3(sw8Var, 1000.0f / nm.r);
                    }
                    tw8Var.M = S;
                    return;
                }
                return;
            case 3:
                sw8 sw8Var2 = tw8Var.P;
                if (tw8Var.H != null && tw8Var.e == null && tw8Var.y == null && tw8Var.J != null && !tw8Var.i()) {
                    long S2 = tw8Var.H.S();
                    fib fibVar2 = tw8Var.d;
                    if (fibVar2 != null) {
                        float f = (float) S2;
                        float f2 = fibVar2.E;
                        float f3 = (float) fibVar2.C;
                        if ((f < f2 * f3 || f > fibVar2.F * f3) && System.currentTimeMillis() - tw8Var.N > 500) {
                            tw8Var.N = System.currentTimeMillis();
                            yff yffVar3 = tw8Var.H;
                            fib fibVar3 = tw8Var.d;
                            S2 = fibVar3.E * ((float) fibVar3.C);
                            yffVar3.p0(S2, false);
                        }
                    }
                    tw8Var.J.setProgress(S2);
                    if (tw8Var.H.c0()) {
                        nm.r(sw8Var2);
                        nm.i3(sw8Var2, 1000.0f / nm.r);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                sw8 sw8Var3 = tw8Var.Q;
                if (tw8Var.y != null && tw8Var.e == null && !tw8Var.i() && tw8Var.J != null) {
                    long S3 = tw8Var.y.S();
                    fib fibVar4 = tw8Var.d;
                    if (fibVar4 != null) {
                        float f4 = (float) S3;
                        float f5 = fibVar4.s0;
                        float f6 = (float) fibVar4.q0;
                        if ((f4 < f5 * f6 || f4 > fibVar4.t0 * f6) && System.currentTimeMillis() - tw8Var.N > 500) {
                            tw8Var.N = System.currentTimeMillis();
                            yff yffVar4 = tw8Var.y;
                            fib fibVar5 = tw8Var.d;
                            S3 = fibVar5.s0 * ((float) fibVar5.q0);
                            yffVar4.p0(S3, false);
                            tw8Var.w(true);
                        }
                    }
                    tw8Var.J.setProgress(S3);
                    if (tw8Var.y.c0()) {
                        nm.r(sw8Var3);
                        nm.i3(sw8Var3, 1000.0f / nm.r);
                        return;
                    }
                    return;
                }
                return;
            default:
                udf udfVar = tw8Var.n;
                if (udfVar != null) {
                    mk4 mk4Var = udfVar.b;
                    if (mk4Var != null) {
                        mk4Var.postRunnable(new kk4(mk4Var, (byte) 0));
                    }
                    udfVar.a = null;
                    tw8Var.removeView(tw8Var.n);
                    tw8Var.n = null;
                    return;
                }
                return;
        }
    }
}
