package defpackage;
public final class rr8 implements Runnable {
    public final byte a;
    public final sr8 b;

    public rr8(sr8 sr8Var, byte b) {
        this.a = b;
        this.b = sr8Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        sr8 sr8Var = this.b;
        switch (b) {
            case 0:
            case 5:
                sr8Var.r();
                return;
            case 1:
                sr8Var.m(0L);
                return;
            case 2:
                rr8 rr8Var = sr8Var.L;
                llc llcVar = sr8Var.e;
                if (llcVar != null && sr8Var.G != null) {
                    long S = llcVar.S();
                    if (sr8Var.getDuration() > 1) {
                        float duration = ((float) S) / ((float) sr8Var.getDuration());
                        if (!sr8Var.G.n1) {
                            vdb vdbVar = sr8Var.d;
                            if ((duration < vdbVar.Z || duration > vdbVar.a0) && System.currentTimeMillis() - sr8Var.K > 500) {
                                sr8Var.K = System.currentTimeMillis();
                                llc llcVar2 = sr8Var.e;
                                S = sr8Var.d.Z * ((float) sr8Var.getDuration());
                                llcVar2.p0(S, false);
                                sr8Var.w(true);
                                sr8Var.y(true);
                                sr8Var.G.setProgress(sr8Var.e.S());
                            }
                        }
                        if (S < sr8Var.J) {
                            z = true;
                        } else {
                            z = false;
                        }
                        sr8Var.w(z);
                        if (S >= sr8Var.J) {
                            z2 = false;
                        }
                        sr8Var.y(z2);
                        sr8Var.G.setProgress(sr8Var.e.S());
                    } else {
                        sr8Var.G.setProgress(sr8Var.e.S());
                    }
                    if (sr8Var.e.c0()) {
                        ol.r(rr8Var);
                        ol.e3(rr8Var, 1000.0f / ol.r);
                    }
                    sr8Var.J = S;
                    return;
                }
                return;
            case 3:
                rr8 rr8Var2 = sr8Var.M;
                if (sr8Var.E != null && sr8Var.e == null && sr8Var.y == null && sr8Var.G != null && !sr8Var.i()) {
                    long S2 = sr8Var.E.S();
                    vdb vdbVar2 = sr8Var.d;
                    if (vdbVar2 != null) {
                        float f = (float) S2;
                        float f2 = vdbVar2.E;
                        float f3 = (float) vdbVar2.C;
                        if ((f < f2 * f3 || f > vdbVar2.F * f3) && System.currentTimeMillis() - sr8Var.K > 500) {
                            sr8Var.K = System.currentTimeMillis();
                            llc llcVar3 = sr8Var.E;
                            vdb vdbVar3 = sr8Var.d;
                            S2 = vdbVar3.E * ((float) vdbVar3.C);
                            llcVar3.p0(S2, false);
                        }
                    }
                    sr8Var.G.setProgress(S2);
                    if (sr8Var.E.c0()) {
                        ol.r(rr8Var2);
                        ol.e3(rr8Var2, 1000.0f / ol.r);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                rr8 rr8Var3 = sr8Var.N;
                if (sr8Var.y != null && sr8Var.e == null && !sr8Var.i() && sr8Var.G != null) {
                    long S3 = sr8Var.y.S();
                    vdb vdbVar4 = sr8Var.d;
                    if (vdbVar4 != null) {
                        float f4 = (float) S3;
                        float f5 = vdbVar4.s0;
                        float f6 = (float) vdbVar4.q0;
                        if ((f4 < f5 * f6 || f4 > vdbVar4.t0 * f6) && System.currentTimeMillis() - sr8Var.K > 500) {
                            sr8Var.K = System.currentTimeMillis();
                            llc llcVar4 = sr8Var.y;
                            vdb vdbVar5 = sr8Var.d;
                            S3 = vdbVar5.s0 * ((float) vdbVar5.q0);
                            llcVar4.p0(S3, false);
                            sr8Var.w(true);
                        }
                    }
                    sr8Var.G.setProgress(S3);
                    if (sr8Var.y.c0()) {
                        ol.r(rr8Var3);
                        ol.e3(rr8Var3, 1000.0f / ol.r);
                        return;
                    }
                    return;
                }
                return;
            default:
                kkc kkcVar = sr8Var.n;
                if (kkcVar != null) {
                    li4 li4Var = kkcVar.b;
                    if (li4Var != null) {
                        li4Var.postRunnable(new ji4(li4Var, (byte) 0));
                    }
                    kkcVar.a = null;
                    sr8Var.removeView(sr8Var.n);
                    sr8Var.n = null;
                    return;
                }
                return;
        }
    }
}
