package defpackage;

import android.net.Uri;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.ui.Components.r;
public final class mv9 implements Runnable {
    public final byte a;
    public final yv9 b;
    public final long c;

    public mv9(yv9 yv9Var, long j, byte b) {
        this.a = b;
        this.b = yv9Var;
        this.c = j;
    }

    @Override
    public final void run() {
        boolean z;
        char c;
        gx6 gx6Var;
        ix6 ix6Var;
        File file;
        long j;
        long j2;
        ns1 ns1Var;
        ioc iocVar;
        fx6 fx6Var;
        switch (this.a) {
            case 0:
                yv9 yv9Var = this.b;
                long j3 = this.c;
                if (yv9Var.b0 == 6) {
                    yv9Var.J = j3;
                    yv9Var.P = 0L;
                    yv9Var.L = 0L;
                    yv9Var.M = j3;
                    yv9Var.x(2);
                    yv9Var.l.X(yv9Var.V, yv9Var.J * 1000, yv9Var.s);
                    return;
                }
                return;
            default:
                yv9 yv9Var2 = this.b;
                long j4 = this.c;
                if (yv9Var2.b0 == 4) {
                    yv9Var2.P = j4;
                    long min = Math.min(yv9Var2.r, j4);
                    yv9Var2.J = min;
                    yv9Var2.L = 0L;
                    yv9Var2.M = min;
                    yv9Var2.b.setSurfaceTextureListener(null);
                    yv9Var2.b.setTransform(yv9Var2.h);
                    g84 g84Var = new g84(yv9Var2.a);
                    int i = bnc.l0;
                    q4f.p(!g84Var.A);
                    g84Var.C = false;
                    t84 a = g84Var.a();
                    yv9Var2.X = a;
                    a.s1(yv9Var2.b);
                    t84 t84Var = yv9Var2.X;
                    Uri fromFile = Uri.fromFile(yv9Var2.W);
                    bx6 bx6Var = new bx6();
                    ex6 ex6Var = new ex6();
                    List list = Collections.EMPTY_LIST;
                    ps5 ps5Var = rs5.b;
                    yf9 yf9Var = yf9.e;
                    gx6 gx6Var2 = new gx6();
                    jx6 jx6Var = jx6.d;
                    if (ex6Var.b != null && ex6Var.a == null) {
                        z = false;
                    } else {
                        z = true;
                    }
                    q4f.p(z);
                    if (fromFile != null) {
                        if (ex6Var.a != null) {
                            fx6Var = new fx6(ex6Var);
                        } else {
                            fx6Var = null;
                        }
                        c = 1;
                        gx6Var = gx6Var2;
                        ix6Var = new ix6(fromFile, null, fx6Var, null, list, null, yf9Var, -9223372036854775807L);
                    } else {
                        c = 1;
                        gx6Var = gx6Var2;
                        ix6Var = null;
                    }
                    t84Var.q0(new nx6("", new cx6(bx6Var), ix6Var, new hx6(gx6Var), vx6.M, jx6Var));
                    yv9Var2.X.n0(0);
                    yv9Var2.X.R(1.0f);
                    yv9Var2.X.y(yv9Var2.a0);
                    yv9Var2.X.a();
                    yv9Var2.X.k1(yv9Var2.L);
                    yv9Var2.m.b("preview player prepared: durationMs=" + yv9Var2.J + ", trim=" + yv9Var2.L + ".." + yv9Var2.M);
                    yv9Var2.x(5);
                    yi4 yi4Var = yv9Var2.d;
                    long j5 = yv9Var2.J;
                    long j6 = yv9Var2.L;
                    long j7 = yv9Var2.M;
                    ((r) yi4Var.b).x.setProgress(((float) j5) / 60000.0f);
                    r rVar = (r) yi4Var.b;
                    rVar.l0 = false;
                    rVar.J.setAlpha(0.0f);
                    r rVar2 = (r) yi4Var.b;
                    if (rVar2.W == null) {
                        yv9 yv9Var3 = rVar2.Q;
                        if (yv9Var3 == null) {
                            file = null;
                        } else {
                            yv9.v();
                            file = yv9Var3.W;
                        }
                        if (file != null) {
                            r rVar3 = (r) yi4Var.b;
                            rVar3.V = rVar3.i(file, j5, null);
                            r rVar4 = (r) yi4Var.b;
                            emc emcVar = rVar4.V;
                            if (j6 > 0) {
                                j = j6;
                            } else {
                                j = -1;
                            }
                            emcVar.a = j;
                            if (j7 < j5) {
                                j2 = j7;
                            } else {
                                j2 = -1;
                            }
                            emcVar.b = j2;
                            rt7 f = rt7.f(rVar4.h);
                            Integer valueOf = Integer.valueOf(((r) yi4Var.b).n);
                            emc emcVar2 = ((r) yi4Var.b).V;
                            String absolutePath = file.getAbsolutePath();
                            ArrayList arrayList = new ArrayList();
                            Object[] objArr = new Object[4];
                            objArr[0] = valueOf;
                            objArr[c] = emcVar2;
                            objArr[2] = absolutePath;
                            objArr[3] = arrayList;
                            f.k(164, objArr);
                            float max = (float) Math.max(1L, j5);
                            float f2 = ((float) j6) / max;
                            float f3 = ((float) j7) / max;
                            fv5 fv5Var = ((r) yi4Var.b).b;
                            if (fv5Var != null && (ns1Var = ((hm1) fv5Var).b.a0) != null && (iocVar = ns1Var.g1) != null) {
                                float max2 = Math.max(0.0f, Math.min(1.0f, f2));
                                iocVar.b = max2;
                                iocVar.c = Math.max(max2, Math.min(1.0f, f3));
                                iocVar.invalidate();
                            }
                        }
                    }
                    yv9Var2.r();
                    return;
                }
                return;
        }
    }
}
