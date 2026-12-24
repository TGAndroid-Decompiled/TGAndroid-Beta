package defpackage;
public final class q39 implements Runnable {
    public final byte a;
    public final s39 b;

    public q39(s39 s39Var, byte b) {
        this.a = b;
        this.b = s39Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        s39 s39Var = this.b;
        switch (b) {
            case 0:
            case 5:
                s39Var.r();
                return;
            case 1:
                s39Var.m(0L);
                return;
            case 2:
                q39 q39Var = s39Var.O;
                m2d m2dVar = s39Var.e;
                if (m2dVar != null && s39Var.J != null) {
                    long S = m2dVar.S();
                    if (s39Var.getDuration() > 1) {
                        float duration = ((float) S) / ((float) s39Var.getDuration());
                        if (!s39Var.J.s1) {
                            bsb bsbVar = s39Var.d;
                            if ((duration < bsbVar.Z || duration > bsbVar.a0) && System.currentTimeMillis() - s39Var.N > 500) {
                                s39Var.N = System.currentTimeMillis();
                                m2d m2dVar2 = s39Var.e;
                                S = s39Var.d.Z * ((float) s39Var.getDuration());
                                m2dVar2.p0(S, false);
                                s39Var.w(true);
                                s39Var.y(true);
                                s39Var.J.setProgress(s39Var.e.S());
                            }
                        }
                        if (S < s39Var.M) {
                            z = true;
                        } else {
                            z = false;
                        }
                        s39Var.w(z);
                        if (S >= s39Var.M) {
                            z2 = false;
                        }
                        s39Var.y(z2);
                        s39Var.J.setProgress(s39Var.e.S());
                    } else {
                        s39Var.J.setProgress(s39Var.e.S());
                    }
                    if (s39Var.e.c0()) {
                        cn.r(q39Var);
                        cn.h3(q39Var, 1000.0f / cn.r);
                    }
                    s39Var.M = S;
                    return;
                }
                return;
            case 3:
                q39 q39Var2 = s39Var.P;
                if (s39Var.H != null && s39Var.e == null && s39Var.y == null && s39Var.J != null && !s39Var.i()) {
                    long S2 = s39Var.H.S();
                    bsb bsbVar2 = s39Var.d;
                    if (bsbVar2 != null) {
                        float f = (float) S2;
                        float f2 = bsbVar2.E;
                        float f3 = (float) bsbVar2.C;
                        if ((f < f2 * f3 || f > bsbVar2.F * f3) && System.currentTimeMillis() - s39Var.N > 500) {
                            s39Var.N = System.currentTimeMillis();
                            m2d m2dVar3 = s39Var.H;
                            bsb bsbVar3 = s39Var.d;
                            S2 = bsbVar3.E * ((float) bsbVar3.C);
                            m2dVar3.p0(S2, false);
                        }
                    }
                    s39Var.J.setProgress(S2);
                    if (s39Var.H.c0()) {
                        cn.r(q39Var2);
                        cn.h3(q39Var2, 1000.0f / cn.r);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                q39 q39Var3 = s39Var.Q;
                if (s39Var.y != null && s39Var.e == null && !s39Var.i() && s39Var.J != null) {
                    long S3 = s39Var.y.S();
                    bsb bsbVar4 = s39Var.d;
                    if (bsbVar4 != null) {
                        float f4 = (float) S3;
                        float f5 = bsbVar4.s0;
                        float f6 = (float) bsbVar4.q0;
                        if ((f4 < f5 * f6 || f4 > bsbVar4.t0 * f6) && System.currentTimeMillis() - s39Var.N > 500) {
                            s39Var.N = System.currentTimeMillis();
                            m2d m2dVar4 = s39Var.y;
                            bsb bsbVar5 = s39Var.d;
                            S3 = bsbVar5.s0 * ((float) bsbVar5.q0);
                            m2dVar4.p0(S3, false);
                            s39Var.w(true);
                        }
                    }
                    s39Var.J.setProgress(S3);
                    if (s39Var.y.c0()) {
                        cn.r(q39Var3);
                        cn.h3(q39Var3, 1000.0f / cn.r);
                        return;
                    }
                    return;
                }
                return;
            default:
                j0d j0dVar = s39Var.n;
                if (j0dVar != null) {
                    ko4 ko4Var = j0dVar.b;
                    if (ko4Var != null) {
                        ko4Var.postRunnable(new io4(ko4Var, (byte) 0));
                    }
                    j0dVar.a = null;
                    s39Var.removeView(s39Var.n);
                    s39Var.n = null;
                    return;
                }
                return;
        }
    }
}
