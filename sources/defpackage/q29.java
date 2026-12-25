package defpackage;
public final class q29 implements Runnable {
    public final byte a;
    public final s29 b;

    public q29(s29 s29Var, byte b) {
        this.a = b;
        this.b = s29Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        s29 s29Var = this.b;
        switch (b) {
            case 0:
            case 5:
                s29Var.r();
                return;
            case 1:
                s29Var.m(0L);
                return;
            case 2:
                q29 q29Var = s29Var.O;
                a1d a1dVar = s29Var.e;
                if (a1dVar != null && s29Var.J != null) {
                    long S = a1dVar.S();
                    if (s29Var.getDuration() > 1) {
                        float duration = ((float) S) / ((float) s29Var.getDuration());
                        if (!s29Var.J.s1) {
                            crb crbVar = s29Var.d;
                            if ((duration < crbVar.Z || duration > crbVar.a0) && System.currentTimeMillis() - s29Var.N > 500) {
                                s29Var.N = System.currentTimeMillis();
                                a1d a1dVar2 = s29Var.e;
                                S = s29Var.d.Z * ((float) s29Var.getDuration());
                                a1dVar2.p0(S, false);
                                s29Var.w(true);
                                s29Var.y(true);
                                s29Var.J.setProgress(s29Var.e.S());
                            }
                        }
                        if (S < s29Var.M) {
                            z = true;
                        } else {
                            z = false;
                        }
                        s29Var.w(z);
                        if (S >= s29Var.M) {
                            z2 = false;
                        }
                        s29Var.y(z2);
                        s29Var.J.setProgress(s29Var.e.S());
                    } else {
                        s29Var.J.setProgress(s29Var.e.S());
                    }
                    if (s29Var.e.c0()) {
                        cn.r(q29Var);
                        cn.h3(q29Var, 1000.0f / cn.r);
                    }
                    s29Var.M = S;
                    return;
                }
                return;
            case 3:
                q29 q29Var2 = s29Var.P;
                if (s29Var.H != null && s29Var.e == null && s29Var.y == null && s29Var.J != null && !s29Var.i()) {
                    long S2 = s29Var.H.S();
                    crb crbVar2 = s29Var.d;
                    if (crbVar2 != null) {
                        float f = (float) S2;
                        float f2 = crbVar2.E;
                        float f3 = (float) crbVar2.C;
                        if ((f < f2 * f3 || f > crbVar2.F * f3) && System.currentTimeMillis() - s29Var.N > 500) {
                            s29Var.N = System.currentTimeMillis();
                            a1d a1dVar3 = s29Var.H;
                            crb crbVar3 = s29Var.d;
                            S2 = crbVar3.E * ((float) crbVar3.C);
                            a1dVar3.p0(S2, false);
                        }
                    }
                    s29Var.J.setProgress(S2);
                    if (s29Var.H.c0()) {
                        cn.r(q29Var2);
                        cn.h3(q29Var2, 1000.0f / cn.r);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                q29 q29Var3 = s29Var.Q;
                if (s29Var.y != null && s29Var.e == null && !s29Var.i() && s29Var.J != null) {
                    long S3 = s29Var.y.S();
                    crb crbVar4 = s29Var.d;
                    if (crbVar4 != null) {
                        float f4 = (float) S3;
                        float f5 = crbVar4.s0;
                        float f6 = (float) crbVar4.q0;
                        if ((f4 < f5 * f6 || f4 > crbVar4.t0 * f6) && System.currentTimeMillis() - s29Var.N > 500) {
                            s29Var.N = System.currentTimeMillis();
                            a1d a1dVar4 = s29Var.y;
                            crb crbVar5 = s29Var.d;
                            S3 = crbVar5.s0 * ((float) crbVar5.q0);
                            a1dVar4.p0(S3, false);
                            s29Var.w(true);
                        }
                    }
                    s29Var.J.setProgress(S3);
                    if (s29Var.y.c0()) {
                        cn.r(q29Var3);
                        cn.h3(q29Var3, 1000.0f / cn.r);
                        return;
                    }
                    return;
                }
                return;
            default:
                xyc xycVar = s29Var.n;
                if (xycVar != null) {
                    io4 io4Var = xycVar.b;
                    if (io4Var != null) {
                        io4Var.postRunnable(new go4(io4Var, (byte) 0));
                    }
                    xycVar.a = null;
                    s29Var.removeView(s29Var.n);
                    s29Var.n = null;
                    return;
                }
                return;
        }
    }
}
