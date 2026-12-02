package defpackage;
public final class sr8 implements Runnable {
    public final byte a;
    public final tr8 b;

    public sr8(tr8 tr8Var, byte b) {
        this.a = b;
        this.b = tr8Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        tr8 tr8Var = this.b;
        switch (b) {
            case 0:
            case 5:
                tr8Var.r();
                return;
            case 1:
                tr8Var.m(0L);
                return;
            case 2:
                sr8 sr8Var = tr8Var.L;
                mlc mlcVar = tr8Var.e;
                if (mlcVar != null && tr8Var.G != null) {
                    long S = mlcVar.S();
                    if (tr8Var.getDuration() > 1) {
                        float duration = ((float) S) / ((float) tr8Var.getDuration());
                        if (!tr8Var.G.n1) {
                            wdb wdbVar = tr8Var.d;
                            if ((duration < wdbVar.Z || duration > wdbVar.a0) && System.currentTimeMillis() - tr8Var.K > 500) {
                                tr8Var.K = System.currentTimeMillis();
                                mlc mlcVar2 = tr8Var.e;
                                S = tr8Var.d.Z * ((float) tr8Var.getDuration());
                                mlcVar2.p0(S, false);
                                tr8Var.w(true);
                                tr8Var.y(true);
                                tr8Var.G.setProgress(tr8Var.e.S());
                            }
                        }
                        if (S < tr8Var.J) {
                            z = true;
                        } else {
                            z = false;
                        }
                        tr8Var.w(z);
                        if (S >= tr8Var.J) {
                            z2 = false;
                        }
                        tr8Var.y(z2);
                        tr8Var.G.setProgress(tr8Var.e.S());
                    } else {
                        tr8Var.G.setProgress(tr8Var.e.S());
                    }
                    if (tr8Var.e.c0()) {
                        ol.r(sr8Var);
                        ol.e3(sr8Var, 1000.0f / ol.r);
                    }
                    tr8Var.J = S;
                    return;
                }
                return;
            case 3:
                sr8 sr8Var2 = tr8Var.M;
                if (tr8Var.E != null && tr8Var.e == null && tr8Var.y == null && tr8Var.G != null && !tr8Var.i()) {
                    long S2 = tr8Var.E.S();
                    wdb wdbVar2 = tr8Var.d;
                    if (wdbVar2 != null) {
                        float f = (float) S2;
                        float f2 = wdbVar2.E;
                        float f3 = (float) wdbVar2.C;
                        if ((f < f2 * f3 || f > wdbVar2.F * f3) && System.currentTimeMillis() - tr8Var.K > 500) {
                            tr8Var.K = System.currentTimeMillis();
                            mlc mlcVar3 = tr8Var.E;
                            wdb wdbVar3 = tr8Var.d;
                            S2 = wdbVar3.E * ((float) wdbVar3.C);
                            mlcVar3.p0(S2, false);
                        }
                    }
                    tr8Var.G.setProgress(S2);
                    if (tr8Var.E.c0()) {
                        ol.r(sr8Var2);
                        ol.e3(sr8Var2, 1000.0f / ol.r);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                sr8 sr8Var3 = tr8Var.N;
                if (tr8Var.y != null && tr8Var.e == null && !tr8Var.i() && tr8Var.G != null) {
                    long S3 = tr8Var.y.S();
                    wdb wdbVar4 = tr8Var.d;
                    if (wdbVar4 != null) {
                        float f4 = (float) S3;
                        float f5 = wdbVar4.s0;
                        float f6 = (float) wdbVar4.q0;
                        if ((f4 < f5 * f6 || f4 > wdbVar4.t0 * f6) && System.currentTimeMillis() - tr8Var.K > 500) {
                            tr8Var.K = System.currentTimeMillis();
                            mlc mlcVar4 = tr8Var.y;
                            wdb wdbVar5 = tr8Var.d;
                            S3 = wdbVar5.s0 * ((float) wdbVar5.q0);
                            mlcVar4.p0(S3, false);
                            tr8Var.w(true);
                        }
                    }
                    tr8Var.G.setProgress(S3);
                    if (tr8Var.y.c0()) {
                        ol.r(sr8Var3);
                        ol.e3(sr8Var3, 1000.0f / ol.r);
                        return;
                    }
                    return;
                }
                return;
            default:
                lkc lkcVar = tr8Var.n;
                if (lkcVar != null) {
                    mi4 mi4Var = lkcVar.b;
                    if (mi4Var != null) {
                        mi4Var.postRunnable(new ki4(mi4Var, (byte) 0));
                    }
                    lkcVar.a = null;
                    tr8Var.removeView(tr8Var.n);
                    tr8Var.n = null;
                    return;
                }
                return;
        }
    }
}
