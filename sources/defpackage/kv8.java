package defpackage;
public final class kv8 implements Runnable {
    public final byte a;
    public final mv8 b;

    public kv8(mv8 mv8Var, byte b) {
        this.a = b;
        this.b = mv8Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        mv8 mv8Var = this.b;
        switch (b) {
            case 0:
                mv8Var.r();
                return;
            case 1:
                mv8Var.m(0L);
                return;
            case 2:
                kv8 kv8Var = mv8Var.L;
                xpc xpcVar = mv8Var.e;
                if (xpcVar != null && mv8Var.G != null) {
                    long S = xpcVar.S();
                    if (mv8Var.getDuration() > 1) {
                        float duration = ((float) S) / ((float) mv8Var.getDuration());
                        if (!mv8Var.G.n1) {
                            iib iibVar = mv8Var.d;
                            if ((duration < iibVar.Z || duration > iibVar.a0) && System.currentTimeMillis() - mv8Var.K > 500) {
                                mv8Var.K = System.currentTimeMillis();
                                xpc xpcVar2 = mv8Var.e;
                                S = mv8Var.d.Z * ((float) mv8Var.getDuration());
                                xpcVar2.p0(S, false);
                                mv8Var.w(true);
                                mv8Var.y(true);
                                mv8Var.G.setProgress(mv8Var.e.S());
                            }
                        }
                        if (S < mv8Var.J) {
                            z = true;
                        } else {
                            z = false;
                        }
                        mv8Var.w(z);
                        if (S >= mv8Var.J) {
                            z2 = false;
                        }
                        mv8Var.y(z2);
                        mv8Var.G.setProgress(mv8Var.e.S());
                    } else {
                        mv8Var.G.setProgress(mv8Var.e.S());
                    }
                    if (mv8Var.e.c0()) {
                        bm.r(kv8Var);
                        bm.g3(kv8Var, 1000.0f / bm.r);
                    }
                    mv8Var.J = S;
                    return;
                }
                return;
            case 3:
                kv8 kv8Var2 = mv8Var.M;
                if (mv8Var.E != null && mv8Var.e == null && mv8Var.y == null && mv8Var.G != null && !mv8Var.i()) {
                    long S2 = mv8Var.E.S();
                    iib iibVar2 = mv8Var.d;
                    if (iibVar2 != null) {
                        float f = (float) S2;
                        float f2 = iibVar2.E;
                        float f3 = (float) iibVar2.C;
                        if ((f < f2 * f3 || f > iibVar2.F * f3) && System.currentTimeMillis() - mv8Var.K > 500) {
                            mv8Var.K = System.currentTimeMillis();
                            xpc xpcVar3 = mv8Var.E;
                            iib iibVar3 = mv8Var.d;
                            S2 = iibVar3.E * ((float) iibVar3.C);
                            xpcVar3.p0(S2, false);
                        }
                    }
                    mv8Var.G.setProgress(S2);
                    if (mv8Var.E.c0()) {
                        bm.r(kv8Var2);
                        bm.g3(kv8Var2, 1000.0f / bm.r);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                kv8 kv8Var3 = mv8Var.N;
                if (mv8Var.y != null && mv8Var.e == null && !mv8Var.i() && mv8Var.G != null) {
                    long S3 = mv8Var.y.S();
                    iib iibVar4 = mv8Var.d;
                    if (iibVar4 != null) {
                        float f4 = (float) S3;
                        float f5 = iibVar4.s0;
                        float f6 = (float) iibVar4.q0;
                        if ((f4 < f5 * f6 || f4 > iibVar4.t0 * f6) && System.currentTimeMillis() - mv8Var.K > 500) {
                            mv8Var.K = System.currentTimeMillis();
                            xpc xpcVar4 = mv8Var.y;
                            iib iibVar5 = mv8Var.d;
                            S3 = iibVar5.s0 * ((float) iibVar5.q0);
                            xpcVar4.p0(S3, false);
                            mv8Var.w(true);
                        }
                    }
                    mv8Var.G.setProgress(S3);
                    if (mv8Var.y.c0()) {
                        bm.r(kv8Var3);
                        bm.g3(kv8Var3, 1000.0f / bm.r);
                        return;
                    }
                    return;
                }
                return;
            default:
                xoc xocVar = mv8Var.n;
                if (xocVar != null) {
                    sj4 sj4Var = xocVar.b;
                    if (sj4Var != null) {
                        sj4Var.postRunnable(new qj4(sj4Var, (byte) 0));
                    }
                    xocVar.a = null;
                    mv8Var.removeView(mv8Var.n);
                    mv8Var.n = null;
                    return;
                }
                return;
        }
    }
}
