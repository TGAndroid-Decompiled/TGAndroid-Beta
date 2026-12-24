package defpackage;
public final class bx8 implements Runnable {
    public final byte a;
    public final cx8 b;

    public bx8(cx8 cx8Var, byte b) {
        this.a = b;
        this.b = cx8Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        cx8 cx8Var = this.b;
        switch (b) {
            case 0:
                cx8Var.r();
                return;
            case 1:
                cx8Var.m(0L);
                return;
            case 2:
                bx8 bx8Var = cx8Var.L;
                ctc ctcVar = cx8Var.e;
                if (ctcVar != null && cx8Var.G != null) {
                    long S = ctcVar.S();
                    if (cx8Var.getDuration() > 1) {
                        float duration = ((float) S) / ((float) cx8Var.getDuration());
                        if (!cx8Var.G.p1) {
                            hkb hkbVar = cx8Var.d;
                            if ((duration < hkbVar.Z || duration > hkbVar.a0) && System.currentTimeMillis() - cx8Var.K > 500) {
                                cx8Var.K = System.currentTimeMillis();
                                ctc ctcVar2 = cx8Var.e;
                                S = cx8Var.d.Z * ((float) cx8Var.getDuration());
                                ctcVar2.p0(S, false);
                                cx8Var.w(true);
                                cx8Var.y(true);
                                cx8Var.G.setProgress(cx8Var.e.S());
                            }
                        }
                        if (S < cx8Var.J) {
                            z = true;
                        } else {
                            z = false;
                        }
                        cx8Var.w(z);
                        if (S >= cx8Var.J) {
                            z2 = false;
                        }
                        cx8Var.y(z2);
                        cx8Var.G.setProgress(cx8Var.e.S());
                    } else {
                        cx8Var.G.setProgress(cx8Var.e.S());
                    }
                    if (cx8Var.e.c0()) {
                        bm.r(bx8Var);
                        bm.h3(bx8Var, 1000.0f / bm.r);
                    }
                    cx8Var.J = S;
                    return;
                }
                return;
            case 3:
                bx8 bx8Var2 = cx8Var.M;
                if (cx8Var.E != null && cx8Var.e == null && cx8Var.y == null && cx8Var.G != null && !cx8Var.i()) {
                    long S2 = cx8Var.E.S();
                    hkb hkbVar2 = cx8Var.d;
                    if (hkbVar2 != null) {
                        float f = (float) S2;
                        float f2 = hkbVar2.E;
                        float f3 = (float) hkbVar2.C;
                        if ((f < f2 * f3 || f > hkbVar2.F * f3) && System.currentTimeMillis() - cx8Var.K > 500) {
                            cx8Var.K = System.currentTimeMillis();
                            ctc ctcVar3 = cx8Var.E;
                            hkb hkbVar3 = cx8Var.d;
                            S2 = hkbVar3.E * ((float) hkbVar3.C);
                            ctcVar3.p0(S2, false);
                        }
                    }
                    cx8Var.G.setProgress(S2);
                    if (cx8Var.E.c0()) {
                        bm.r(bx8Var2);
                        bm.h3(bx8Var2, 1000.0f / bm.r);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                bx8 bx8Var3 = cx8Var.N;
                if (cx8Var.y != null && cx8Var.e == null && !cx8Var.i() && cx8Var.G != null) {
                    long S3 = cx8Var.y.S();
                    hkb hkbVar4 = cx8Var.d;
                    if (hkbVar4 != null) {
                        float f4 = (float) S3;
                        float f5 = hkbVar4.s0;
                        float f6 = (float) hkbVar4.q0;
                        if ((f4 < f5 * f6 || f4 > hkbVar4.t0 * f6) && System.currentTimeMillis() - cx8Var.K > 500) {
                            cx8Var.K = System.currentTimeMillis();
                            ctc ctcVar4 = cx8Var.y;
                            hkb hkbVar5 = cx8Var.d;
                            S3 = hkbVar5.s0 * ((float) hkbVar5.q0);
                            ctcVar4.p0(S3, false);
                            cx8Var.w(true);
                        }
                    }
                    cx8Var.G.setProgress(S3);
                    if (cx8Var.y.c0()) {
                        bm.r(bx8Var3);
                        bm.h3(bx8Var3, 1000.0f / bm.r);
                        return;
                    }
                    return;
                }
                return;
            default:
                bsc bscVar = cx8Var.n;
                if (bscVar != null) {
                    oj4 oj4Var = bscVar.b;
                    if (oj4Var != null) {
                        oj4Var.postRunnable(new mj4(oj4Var, (byte) 0));
                    }
                    bscVar.a = null;
                    cx8Var.removeView(cx8Var.n);
                    cx8Var.n = null;
                    return;
                }
                return;
        }
    }
}
