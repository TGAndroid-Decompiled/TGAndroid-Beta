package defpackage;

import android.net.Uri;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.ui.Components.r;
public final class hr9 implements Runnable {
    public final byte a;
    public final tr9 b;
    public final long c;

    public hr9(tr9 tr9Var, long j, byte b) {
        this.a = b;
        this.b = tr9Var;
        this.c = j;
    }

    @Override
    public final void run() {
        boolean z;
        long j;
        cu6 cu6Var;
        ?? r3;
        char c;
        eu6 eu6Var;
        File file;
        long j2;
        long j3;
        pr1 pr1Var;
        hjc hjcVar;
        bu6 bu6Var;
        switch (this.a) {
            case 0:
                tr9 tr9Var = this.b;
                long j4 = this.c;
                if (tr9Var.b0 == 6) {
                    tr9Var.J = j4;
                    tr9Var.P = 0L;
                    tr9Var.L = 0L;
                    tr9Var.M = j4;
                    tr9Var.x(2);
                    tr9Var.l.V(tr9Var.V, tr9Var.J * 1000, tr9Var.s);
                    return;
                }
                return;
            default:
                tr9 tr9Var2 = this.b;
                long j5 = this.c;
                if (tr9Var2.b0 == 4) {
                    tr9Var2.P = j5;
                    long min = Math.min(tr9Var2.r, j5);
                    tr9Var2.J = min;
                    tr9Var2.L = 0L;
                    tr9Var2.M = min;
                    tr9Var2.b.setSurfaceTextureListener(null);
                    tr9Var2.b.setTransform(tr9Var2.h);
                    b74 a = new o64(tr9Var2.a).a();
                    tr9Var2.X = a;
                    a.s1(tr9Var2.b);
                    b74 b74Var = tr9Var2.X;
                    Uri fromFile = Uri.fromFile(tr9Var2.W);
                    xt6 xt6Var = new xt6();
                    au6 au6Var = new au6();
                    List list = Collections.EMPTY_LIST;
                    mp5 mp5Var = op5.b;
                    rb9 rb9Var = rb9.e;
                    cu6 cu6Var2 = new cu6();
                    fu6 fu6Var = fu6.d;
                    if (au6Var.b != null && au6Var.a == null) {
                        z = false;
                    } else {
                        z = true;
                    }
                    yye.p(z);
                    if (fromFile != null) {
                        if (au6Var.a != null) {
                            bu6Var = new bu6(au6Var);
                        } else {
                            bu6Var = null;
                        }
                        j = 0;
                        cu6Var = cu6Var2;
                        r3 = 0;
                        c = 2;
                        eu6Var = new eu6(fromFile, null, bu6Var, null, list, null, rb9Var, -9223372036854775807L);
                    } else {
                        j = 0;
                        cu6Var = cu6Var2;
                        r3 = 0;
                        c = 2;
                        eu6Var = null;
                    }
                    b74Var.q0(new ju6("", new yt6(xt6Var), eu6Var, new du6(cu6Var), ru6.M, fu6Var));
                    tr9Var2.X.n0(r3);
                    tr9Var2.X.R(1.0f);
                    tr9Var2.X.y(tr9Var2.a0);
                    tr9Var2.X.a();
                    tr9Var2.X.k1(tr9Var2.L);
                    tr9Var2.m.b("preview player prepared: durationMs=" + tr9Var2.J + ", trim=" + tr9Var2.L + ".." + tr9Var2.M);
                    tr9Var2.x(5);
                    hk4 hk4Var = tr9Var2.d;
                    long j6 = tr9Var2.J;
                    long j7 = tr9Var2.L;
                    long j8 = tr9Var2.M;
                    ((r) hk4Var.b).x.setProgress(((float) j6) / 60000.0f);
                    r rVar = (r) hk4Var.b;
                    rVar.l0 = r3;
                    rVar.J.setAlpha(0.0f);
                    r rVar2 = (r) hk4Var.b;
                    if (rVar2.W == null) {
                        tr9 tr9Var3 = rVar2.Q;
                        if (tr9Var3 == null) {
                            file = null;
                        } else {
                            tr9.v();
                            file = tr9Var3.W;
                        }
                        if (file != null) {
                            r rVar3 = (r) hk4Var.b;
                            rVar3.V = rVar3.i(file, j6, null);
                            r rVar4 = (r) hk4Var.b;
                            fhc fhcVar = rVar4.V;
                            char c2 = r3;
                            File file2 = file;
                            if (j7 > j) {
                                j2 = j7;
                            } else {
                                j2 = -1;
                            }
                            fhcVar.a = j2;
                            if (j8 < j6) {
                                j3 = j8;
                            } else {
                                j3 = -1;
                            }
                            fhcVar.b = j3;
                            ep7 f = ep7.f(rVar4.h);
                            Integer valueOf = Integer.valueOf(((r) hk4Var.b).n);
                            fhc fhcVar2 = ((r) hk4Var.b).V;
                            String absolutePath = file2.getAbsolutePath();
                            ArrayList arrayList = new ArrayList();
                            Object[] objArr = new Object[4];
                            objArr[c2] = valueOf;
                            objArr[1] = fhcVar2;
                            objArr[c] = absolutePath;
                            objArr[3] = arrayList;
                            f.k(163, objArr);
                            float max = (float) Math.max(1L, j6);
                            float f2 = ((float) j7) / max;
                            float f3 = ((float) j8) / max;
                            bs5 bs5Var = ((r) hk4Var.b).b;
                            if (bs5Var != null && (pr1Var = ((gl1) bs5Var).b.a0) != null && (hjcVar = pr1Var.g1) != null) {
                                float max2 = Math.max(0.0f, Math.min(1.0f, f2));
                                hjcVar.b = max2;
                                hjcVar.c = Math.max(max2, Math.min(1.0f, f3));
                                hjcVar.invalidate();
                            }
                        }
                    }
                    tr9Var2.r();
                    return;
                }
                return;
        }
    }
}
