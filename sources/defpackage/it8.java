package defpackage;
public final class it8 implements Runnable {
    public final byte a;
    public final jt8 b;

    public it8(jt8 jt8Var, byte b) {
        this.a = b;
        this.b = jt8Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        jt8 jt8Var = this.b;
        switch (b) {
            case 0:
            case 5:
                jt8Var.r();
                return;
            case 1:
                jt8Var.m(0L);
                return;
            case 2:
                it8 it8Var = jt8Var.L;
                inc incVar = jt8Var.e;
                if (incVar != null && jt8Var.G != null) {
                    long S = incVar.S();
                    if (jt8Var.getDuration() > 1) {
                        float duration = ((float) S) / ((float) jt8Var.getDuration());
                        if (!jt8Var.G.n1) {
                            ufb ufbVar = jt8Var.d;
                            if ((duration < ufbVar.Z || duration > ufbVar.a0) && System.currentTimeMillis() - jt8Var.K > 500) {
                                jt8Var.K = System.currentTimeMillis();
                                inc incVar2 = jt8Var.e;
                                S = jt8Var.d.Z * ((float) jt8Var.getDuration());
                                incVar2.p0(S, false);
                                jt8Var.w(true);
                                jt8Var.y(true);
                                jt8Var.G.setProgress(jt8Var.e.S());
                            }
                        }
                        if (S < jt8Var.J) {
                            z = true;
                        } else {
                            z = false;
                        }
                        jt8Var.w(z);
                        if (S >= jt8Var.J) {
                            z2 = false;
                        }
                        jt8Var.y(z2);
                        jt8Var.G.setProgress(jt8Var.e.S());
                    } else {
                        jt8Var.G.setProgress(jt8Var.e.S());
                    }
                    if (jt8Var.e.c0()) {
                        ul.r(it8Var);
                        ul.f3(it8Var, 1000.0f / ul.r);
                    }
                    jt8Var.J = S;
                    return;
                }
                return;
            case 3:
                it8 it8Var2 = jt8Var.M;
                if (jt8Var.E != null && jt8Var.e == null && jt8Var.y == null && jt8Var.G != null && !jt8Var.i()) {
                    long S2 = jt8Var.E.S();
                    ufb ufbVar2 = jt8Var.d;
                    if (ufbVar2 != null) {
                        float f = (float) S2;
                        float f2 = ufbVar2.E;
                        float f3 = (float) ufbVar2.C;
                        if ((f < f2 * f3 || f > ufbVar2.F * f3) && System.currentTimeMillis() - jt8Var.K > 500) {
                            jt8Var.K = System.currentTimeMillis();
                            inc incVar3 = jt8Var.E;
                            ufb ufbVar3 = jt8Var.d;
                            S2 = ufbVar3.E * ((float) ufbVar3.C);
                            incVar3.p0(S2, false);
                        }
                    }
                    jt8Var.G.setProgress(S2);
                    if (jt8Var.E.c0()) {
                        ul.r(it8Var2);
                        ul.f3(it8Var2, 1000.0f / ul.r);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                it8 it8Var3 = jt8Var.N;
                if (jt8Var.y != null && jt8Var.e == null && !jt8Var.i() && jt8Var.G != null) {
                    long S3 = jt8Var.y.S();
                    ufb ufbVar4 = jt8Var.d;
                    if (ufbVar4 != null) {
                        float f4 = (float) S3;
                        float f5 = ufbVar4.s0;
                        float f6 = (float) ufbVar4.q0;
                        if ((f4 < f5 * f6 || f4 > ufbVar4.t0 * f6) && System.currentTimeMillis() - jt8Var.K > 500) {
                            jt8Var.K = System.currentTimeMillis();
                            inc incVar4 = jt8Var.y;
                            ufb ufbVar5 = jt8Var.d;
                            S3 = ufbVar5.s0 * ((float) ufbVar5.q0);
                            incVar4.p0(S3, false);
                            jt8Var.w(true);
                        }
                    }
                    jt8Var.G.setProgress(S3);
                    if (jt8Var.y.c0()) {
                        ul.r(it8Var3);
                        ul.f3(it8Var3, 1000.0f / ul.r);
                        return;
                    }
                    return;
                }
                return;
            default:
                hmc hmcVar = jt8Var.n;
                if (hmcVar != null) {
                    zi4 zi4Var = hmcVar.b;
                    if (zi4Var != null) {
                        zi4Var.postRunnable(new xi4(zi4Var, (byte) 0));
                    }
                    hmcVar.a = null;
                    jt8Var.removeView(jt8Var.n);
                    jt8Var.n = null;
                    return;
                }
                return;
        }
    }
}
