package defpackage;
public final class hv8 implements Runnable {
    public final byte a;
    public final jv8 b;

    public hv8(jv8 jv8Var, byte b) {
        this.a = b;
        this.b = jv8Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        jv8 jv8Var = this.b;
        switch (b) {
            case 0:
                jv8Var.r();
                return;
            case 1:
                jv8Var.m(0L);
                return;
            case 2:
                hv8 hv8Var = jv8Var.L;
                tpc tpcVar = jv8Var.e;
                if (tpcVar != null && jv8Var.G != null) {
                    long S = tpcVar.S();
                    if (jv8Var.getDuration() > 1) {
                        float duration = ((float) S) / ((float) jv8Var.getDuration());
                        if (!jv8Var.G.n1) {
                            dib dibVar = jv8Var.d;
                            if ((duration < dibVar.Z || duration > dibVar.a0) && System.currentTimeMillis() - jv8Var.K > 500) {
                                jv8Var.K = System.currentTimeMillis();
                                tpc tpcVar2 = jv8Var.e;
                                S = jv8Var.d.Z * ((float) jv8Var.getDuration());
                                tpcVar2.p0(S, false);
                                jv8Var.w(true);
                                jv8Var.y(true);
                                jv8Var.G.setProgress(jv8Var.e.S());
                            }
                        }
                        if (S < jv8Var.J) {
                            z = true;
                        } else {
                            z = false;
                        }
                        jv8Var.w(z);
                        if (S >= jv8Var.J) {
                            z2 = false;
                        }
                        jv8Var.y(z2);
                        jv8Var.G.setProgress(jv8Var.e.S());
                    } else {
                        jv8Var.G.setProgress(jv8Var.e.S());
                    }
                    if (jv8Var.e.c0()) {
                        bm.r(hv8Var);
                        bm.g3(hv8Var, 1000.0f / bm.r);
                    }
                    jv8Var.J = S;
                    return;
                }
                return;
            case 3:
                hv8 hv8Var2 = jv8Var.M;
                if (jv8Var.E != null && jv8Var.e == null && jv8Var.y == null && jv8Var.G != null && !jv8Var.i()) {
                    long S2 = jv8Var.E.S();
                    dib dibVar2 = jv8Var.d;
                    if (dibVar2 != null) {
                        float f = (float) S2;
                        float f2 = dibVar2.E;
                        float f3 = (float) dibVar2.C;
                        if ((f < f2 * f3 || f > dibVar2.F * f3) && System.currentTimeMillis() - jv8Var.K > 500) {
                            jv8Var.K = System.currentTimeMillis();
                            tpc tpcVar3 = jv8Var.E;
                            dib dibVar3 = jv8Var.d;
                            S2 = dibVar3.E * ((float) dibVar3.C);
                            tpcVar3.p0(S2, false);
                        }
                    }
                    jv8Var.G.setProgress(S2);
                    if (jv8Var.E.c0()) {
                        bm.r(hv8Var2);
                        bm.g3(hv8Var2, 1000.0f / bm.r);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                hv8 hv8Var3 = jv8Var.N;
                if (jv8Var.y != null && jv8Var.e == null && !jv8Var.i() && jv8Var.G != null) {
                    long S3 = jv8Var.y.S();
                    dib dibVar4 = jv8Var.d;
                    if (dibVar4 != null) {
                        float f4 = (float) S3;
                        float f5 = dibVar4.s0;
                        float f6 = (float) dibVar4.q0;
                        if ((f4 < f5 * f6 || f4 > dibVar4.t0 * f6) && System.currentTimeMillis() - jv8Var.K > 500) {
                            jv8Var.K = System.currentTimeMillis();
                            tpc tpcVar4 = jv8Var.y;
                            dib dibVar5 = jv8Var.d;
                            S3 = dibVar5.s0 * ((float) dibVar5.q0);
                            tpcVar4.p0(S3, false);
                            jv8Var.w(true);
                        }
                    }
                    jv8Var.G.setProgress(S3);
                    if (jv8Var.y.c0()) {
                        bm.r(hv8Var3);
                        bm.g3(hv8Var3, 1000.0f / bm.r);
                        return;
                    }
                    return;
                }
                return;
            default:
                toc tocVar = jv8Var.n;
                if (tocVar != null) {
                    rj4 rj4Var = tocVar.b;
                    if (rj4Var != null) {
                        rj4Var.postRunnable(new pj4(rj4Var, (byte) 0));
                    }
                    tocVar.a = null;
                    jv8Var.removeView(jv8Var.n);
                    jv8Var.n = null;
                    return;
                }
                return;
        }
    }
}
