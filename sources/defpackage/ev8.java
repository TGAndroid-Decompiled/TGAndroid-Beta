package defpackage;
public final class ev8 implements Runnable {
    public final byte a;
    public final gv8 b;

    public ev8(gv8 gv8Var, byte b) {
        this.a = b;
        this.b = gv8Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        gv8 gv8Var = this.b;
        switch (b) {
            case 0:
                gv8Var.r();
                return;
            case 1:
                gv8Var.m(0L);
                return;
            case 2:
                ev8 ev8Var = gv8Var.L;
                mpc mpcVar = gv8Var.e;
                if (mpcVar != null && gv8Var.G != null) {
                    long S = mpcVar.S();
                    if (gv8Var.getDuration() > 1) {
                        float duration = ((float) S) / ((float) gv8Var.getDuration());
                        if (!gv8Var.G.n1) {
                            whb whbVar = gv8Var.d;
                            if ((duration < whbVar.Z || duration > whbVar.a0) && System.currentTimeMillis() - gv8Var.K > 500) {
                                gv8Var.K = System.currentTimeMillis();
                                mpc mpcVar2 = gv8Var.e;
                                S = gv8Var.d.Z * ((float) gv8Var.getDuration());
                                mpcVar2.p0(S, false);
                                gv8Var.w(true);
                                gv8Var.y(true);
                                gv8Var.G.setProgress(gv8Var.e.S());
                            }
                        }
                        if (S < gv8Var.J) {
                            z = true;
                        } else {
                            z = false;
                        }
                        gv8Var.w(z);
                        if (S >= gv8Var.J) {
                            z2 = false;
                        }
                        gv8Var.y(z2);
                        gv8Var.G.setProgress(gv8Var.e.S());
                    } else {
                        gv8Var.G.setProgress(gv8Var.e.S());
                    }
                    if (gv8Var.e.c0()) {
                        bm.r(ev8Var);
                        bm.g3(ev8Var, 1000.0f / bm.r);
                    }
                    gv8Var.J = S;
                    return;
                }
                return;
            case 3:
                ev8 ev8Var2 = gv8Var.M;
                if (gv8Var.E != null && gv8Var.e == null && gv8Var.y == null && gv8Var.G != null && !gv8Var.i()) {
                    long S2 = gv8Var.E.S();
                    whb whbVar2 = gv8Var.d;
                    if (whbVar2 != null) {
                        float f = (float) S2;
                        float f2 = whbVar2.E;
                        float f3 = (float) whbVar2.C;
                        if ((f < f2 * f3 || f > whbVar2.F * f3) && System.currentTimeMillis() - gv8Var.K > 500) {
                            gv8Var.K = System.currentTimeMillis();
                            mpc mpcVar3 = gv8Var.E;
                            whb whbVar3 = gv8Var.d;
                            S2 = whbVar3.E * ((float) whbVar3.C);
                            mpcVar3.p0(S2, false);
                        }
                    }
                    gv8Var.G.setProgress(S2);
                    if (gv8Var.E.c0()) {
                        bm.r(ev8Var2);
                        bm.g3(ev8Var2, 1000.0f / bm.r);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                ev8 ev8Var3 = gv8Var.N;
                if (gv8Var.y != null && gv8Var.e == null && !gv8Var.i() && gv8Var.G != null) {
                    long S3 = gv8Var.y.S();
                    whb whbVar4 = gv8Var.d;
                    if (whbVar4 != null) {
                        float f4 = (float) S3;
                        float f5 = whbVar4.s0;
                        float f6 = (float) whbVar4.q0;
                        if ((f4 < f5 * f6 || f4 > whbVar4.t0 * f6) && System.currentTimeMillis() - gv8Var.K > 500) {
                            gv8Var.K = System.currentTimeMillis();
                            mpc mpcVar4 = gv8Var.y;
                            whb whbVar5 = gv8Var.d;
                            S3 = whbVar5.s0 * ((float) whbVar5.q0);
                            mpcVar4.p0(S3, false);
                            gv8Var.w(true);
                        }
                    }
                    gv8Var.G.setProgress(S3);
                    if (gv8Var.y.c0()) {
                        bm.r(ev8Var3);
                        bm.g3(ev8Var3, 1000.0f / bm.r);
                        return;
                    }
                    return;
                }
                return;
            default:
                moc mocVar = gv8Var.n;
                if (mocVar != null) {
                    pj4 pj4Var = mocVar.b;
                    if (pj4Var != null) {
                        pj4Var.postRunnable(new nj4(pj4Var, (byte) 0));
                    }
                    mocVar.a = null;
                    gv8Var.removeView(gv8Var.n);
                    gv8Var.n = null;
                    return;
                }
                return;
        }
    }
}
