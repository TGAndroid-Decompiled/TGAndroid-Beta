package defpackage;
public final class m39 implements Runnable {
    public final byte a;
    public final n39 b;

    public m39(n39 n39Var, byte b) {
        this.a = b;
        this.b = n39Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        n39 n39Var = this.b;
        switch (b) {
            case 0:
            case 5:
                n39Var.r();
                return;
            case 1:
                n39Var.m(0L);
                return;
            case 2:
                m39 m39Var = n39Var.O;
                rle rleVar = n39Var.e;
                if (rleVar != null && n39Var.J != null) {
                    long S = rleVar.S();
                    if (n39Var.getDuration() > 1) {
                        float duration = ((float) S) / ((float) n39Var.getDuration());
                        if (!n39Var.J.s1) {
                            urb urbVar = n39Var.d;
                            if ((duration < urbVar.Z || duration > urbVar.a0) && System.currentTimeMillis() - n39Var.N > 500) {
                                n39Var.N = System.currentTimeMillis();
                                rle rleVar2 = n39Var.e;
                                S = n39Var.d.Z * ((float) n39Var.getDuration());
                                rleVar2.p0(S, false);
                                n39Var.w(true);
                                n39Var.y(true);
                                n39Var.J.setProgress(n39Var.e.S());
                            }
                        }
                        if (S < n39Var.M) {
                            z = true;
                        } else {
                            z = false;
                        }
                        n39Var.w(z);
                        if (S >= n39Var.M) {
                            z2 = false;
                        }
                        n39Var.y(z2);
                        n39Var.J.setProgress(n39Var.e.S());
                    } else {
                        n39Var.J.setProgress(n39Var.e.S());
                    }
                    if (n39Var.e.c0()) {
                        an.r(m39Var);
                        an.i3(m39Var, 1000.0f / an.r);
                    }
                    n39Var.M = S;
                    return;
                }
                return;
            case 3:
                m39 m39Var2 = n39Var.P;
                if (n39Var.H != null && n39Var.e == null && n39Var.y == null && n39Var.J != null && !n39Var.i()) {
                    long S2 = n39Var.H.S();
                    urb urbVar2 = n39Var.d;
                    if (urbVar2 != null) {
                        float f = (float) S2;
                        float f2 = urbVar2.E;
                        float f3 = (float) urbVar2.C;
                        if ((f < f2 * f3 || f > urbVar2.F * f3) && System.currentTimeMillis() - n39Var.N > 500) {
                            n39Var.N = System.currentTimeMillis();
                            rle rleVar3 = n39Var.H;
                            urb urbVar3 = n39Var.d;
                            S2 = urbVar3.E * ((float) urbVar3.C);
                            rleVar3.p0(S2, false);
                        }
                    }
                    n39Var.J.setProgress(S2);
                    if (n39Var.H.c0()) {
                        an.r(m39Var2);
                        an.i3(m39Var2, 1000.0f / an.r);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                m39 m39Var3 = n39Var.Q;
                if (n39Var.y != null && n39Var.e == null && !n39Var.i() && n39Var.J != null) {
                    long S3 = n39Var.y.S();
                    urb urbVar4 = n39Var.d;
                    if (urbVar4 != null) {
                        float f4 = (float) S3;
                        float f5 = urbVar4.s0;
                        float f6 = (float) urbVar4.q0;
                        if ((f4 < f5 * f6 || f4 > urbVar4.t0 * f6) && System.currentTimeMillis() - n39Var.N > 500) {
                            n39Var.N = System.currentTimeMillis();
                            rle rleVar4 = n39Var.y;
                            urb urbVar5 = n39Var.d;
                            S3 = urbVar5.s0 * ((float) urbVar5.q0);
                            rleVar4.p0(S3, false);
                            n39Var.w(true);
                        }
                    }
                    n39Var.J.setProgress(S3);
                    if (n39Var.y.c0()) {
                        an.r(m39Var3);
                        an.i3(m39Var3, 1000.0f / an.r);
                        return;
                    }
                    return;
                }
                return;
            default:
                oje ojeVar = n39Var.n;
                if (ojeVar != null) {
                    do4 do4Var = ojeVar.b;
                    if (do4Var != null) {
                        do4Var.postRunnable(new bo4(do4Var, (byte) 0));
                    }
                    ojeVar.a = null;
                    n39Var.removeView(n39Var.n);
                    n39Var.n = null;
                    return;
                }
                return;
        }
    }
}
