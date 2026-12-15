package defpackage;
public final class iv8 implements Runnable {
    public final byte a;
    public final kv8 b;

    public iv8(kv8 kv8Var, byte b) {
        this.a = b;
        this.b = kv8Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        kv8 kv8Var = this.b;
        switch (b) {
            case 0:
                kv8Var.r();
                return;
            case 1:
                kv8Var.m(0L);
                return;
            case 2:
                iv8 iv8Var = kv8Var.L;
                vpc vpcVar = kv8Var.e;
                if (vpcVar != null && kv8Var.G != null) {
                    long S = vpcVar.S();
                    if (kv8Var.getDuration() > 1) {
                        float duration = ((float) S) / ((float) kv8Var.getDuration());
                        if (!kv8Var.G.n1) {
                            gib gibVar = kv8Var.d;
                            if ((duration < gibVar.Z || duration > gibVar.a0) && System.currentTimeMillis() - kv8Var.K > 500) {
                                kv8Var.K = System.currentTimeMillis();
                                vpc vpcVar2 = kv8Var.e;
                                S = kv8Var.d.Z * ((float) kv8Var.getDuration());
                                vpcVar2.p0(S, false);
                                kv8Var.w(true);
                                kv8Var.y(true);
                                kv8Var.G.setProgress(kv8Var.e.S());
                            }
                        }
                        if (S < kv8Var.J) {
                            z = true;
                        } else {
                            z = false;
                        }
                        kv8Var.w(z);
                        if (S >= kv8Var.J) {
                            z2 = false;
                        }
                        kv8Var.y(z2);
                        kv8Var.G.setProgress(kv8Var.e.S());
                    } else {
                        kv8Var.G.setProgress(kv8Var.e.S());
                    }
                    if (kv8Var.e.c0()) {
                        bm.r(iv8Var);
                        bm.g3(iv8Var, 1000.0f / bm.r);
                    }
                    kv8Var.J = S;
                    return;
                }
                return;
            case 3:
                iv8 iv8Var2 = kv8Var.M;
                if (kv8Var.E != null && kv8Var.e == null && kv8Var.y == null && kv8Var.G != null && !kv8Var.i()) {
                    long S2 = kv8Var.E.S();
                    gib gibVar2 = kv8Var.d;
                    if (gibVar2 != null) {
                        float f = (float) S2;
                        float f2 = gibVar2.E;
                        float f3 = (float) gibVar2.C;
                        if ((f < f2 * f3 || f > gibVar2.F * f3) && System.currentTimeMillis() - kv8Var.K > 500) {
                            kv8Var.K = System.currentTimeMillis();
                            vpc vpcVar3 = kv8Var.E;
                            gib gibVar3 = kv8Var.d;
                            S2 = gibVar3.E * ((float) gibVar3.C);
                            vpcVar3.p0(S2, false);
                        }
                    }
                    kv8Var.G.setProgress(S2);
                    if (kv8Var.E.c0()) {
                        bm.r(iv8Var2);
                        bm.g3(iv8Var2, 1000.0f / bm.r);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                iv8 iv8Var3 = kv8Var.N;
                if (kv8Var.y != null && kv8Var.e == null && !kv8Var.i() && kv8Var.G != null) {
                    long S3 = kv8Var.y.S();
                    gib gibVar4 = kv8Var.d;
                    if (gibVar4 != null) {
                        float f4 = (float) S3;
                        float f5 = gibVar4.s0;
                        float f6 = (float) gibVar4.q0;
                        if ((f4 < f5 * f6 || f4 > gibVar4.t0 * f6) && System.currentTimeMillis() - kv8Var.K > 500) {
                            kv8Var.K = System.currentTimeMillis();
                            vpc vpcVar4 = kv8Var.y;
                            gib gibVar5 = kv8Var.d;
                            S3 = gibVar5.s0 * ((float) gibVar5.q0);
                            vpcVar4.p0(S3, false);
                            kv8Var.w(true);
                        }
                    }
                    kv8Var.G.setProgress(S3);
                    if (kv8Var.y.c0()) {
                        bm.r(iv8Var3);
                        bm.g3(iv8Var3, 1000.0f / bm.r);
                        return;
                    }
                    return;
                }
                return;
            default:
                voc vocVar = kv8Var.n;
                if (vocVar != null) {
                    sj4 sj4Var = vocVar.b;
                    if (sj4Var != null) {
                        sj4Var.postRunnable(new qj4(sj4Var, (byte) 0));
                    }
                    vocVar.a = null;
                    kv8Var.removeView(kv8Var.n);
                    kv8Var.n = null;
                    return;
                }
                return;
        }
    }
}
