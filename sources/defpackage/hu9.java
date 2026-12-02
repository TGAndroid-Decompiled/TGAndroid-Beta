package defpackage;

import android.net.Uri;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.ui.Components.r;
public final class hu9 implements Runnable {
    public final byte a;
    public final tu9 b;
    public final long c;

    public hu9(tu9 tu9Var, long j, byte b) {
        this.a = b;
        this.b = tu9Var;
        this.c = j;
    }

    @Override
    public final void run() {
        boolean z;
        char c;
        vw6 vw6Var;
        xw6 xw6Var;
        File file;
        long j;
        long j2;
        ns1 ns1Var;
        tmc tmcVar;
        uw6 uw6Var;
        switch (this.a) {
            case 0:
                tu9 tu9Var = this.b;
                long j3 = this.c;
                if (tu9Var.b0 == 6) {
                    tu9Var.J = j3;
                    tu9Var.P = 0L;
                    tu9Var.L = 0L;
                    tu9Var.M = j3;
                    tu9Var.x(2);
                    tu9Var.l.V(tu9Var.V, tu9Var.J * 1000, tu9Var.s);
                    return;
                }
                return;
            default:
                tu9 tu9Var2 = this.b;
                long j4 = this.c;
                if (tu9Var2.b0 == 4) {
                    tu9Var2.P = j4;
                    long min = Math.min(tu9Var2.r, j4);
                    tu9Var2.J = min;
                    tu9Var2.L = 0L;
                    tu9Var2.M = min;
                    tu9Var2.b.setSurfaceTextureListener(null);
                    tu9Var2.b.setTransform(tu9Var2.h);
                    g84 g84Var = new g84(tu9Var2.a);
                    int i = mlc.l0;
                    w2f.p(!g84Var.A);
                    g84Var.C = false;
                    t84 a = g84Var.a();
                    tu9Var2.X = a;
                    a.s1(tu9Var2.b);
                    t84 t84Var = tu9Var2.X;
                    Uri fromFile = Uri.fromFile(tu9Var2.W);
                    qw6 qw6Var = new qw6();
                    tw6 tw6Var = new tw6();
                    List list = Collections.EMPTY_LIST;
                    hs5 hs5Var = js5.b;
                    te9 te9Var = te9.e;
                    vw6 vw6Var2 = new vw6();
                    yw6 yw6Var = yw6.d;
                    if (tw6Var.b != null && tw6Var.a == null) {
                        z = false;
                    } else {
                        z = true;
                    }
                    w2f.p(z);
                    if (fromFile != null) {
                        if (tw6Var.a != null) {
                            uw6Var = new uw6(tw6Var);
                        } else {
                            uw6Var = null;
                        }
                        c = 1;
                        vw6Var = vw6Var2;
                        xw6Var = new xw6(fromFile, null, uw6Var, null, list, null, te9Var, -9223372036854775807L);
                    } else {
                        c = 1;
                        vw6Var = vw6Var2;
                        xw6Var = null;
                    }
                    t84Var.q0(new cx6("", new rw6(qw6Var), xw6Var, new ww6(vw6Var), kx6.M, yw6Var));
                    tu9Var2.X.n0(0);
                    tu9Var2.X.R(1.0f);
                    tu9Var2.X.y(tu9Var2.a0);
                    tu9Var2.X.a();
                    tu9Var2.X.k1(tu9Var2.L);
                    tu9Var2.m.b("preview player prepared: durationMs=" + tu9Var2.J + ", trim=" + tu9Var2.L + ".." + tu9Var2.M);
                    tu9Var2.x(5);
                    co4 co4Var = tu9Var2.d;
                    long j5 = tu9Var2.J;
                    long j6 = tu9Var2.L;
                    long j7 = tu9Var2.M;
                    ((r) co4Var.b).x.setProgress(((float) j5) / 60000.0f);
                    r rVar = (r) co4Var.b;
                    rVar.l0 = false;
                    rVar.J.setAlpha(0.0f);
                    r rVar2 = (r) co4Var.b;
                    if (rVar2.W == null) {
                        tu9 tu9Var3 = rVar2.Q;
                        if (tu9Var3 == null) {
                            file = null;
                        } else {
                            tu9.v();
                            file = tu9Var3.W;
                        }
                        if (file != null) {
                            r rVar3 = (r) co4Var.b;
                            rVar3.V = rVar3.i(file, j5, null);
                            r rVar4 = (r) co4Var.b;
                            pkc pkcVar = rVar4.V;
                            if (j6 > 0) {
                                j = j6;
                            } else {
                                j = -1;
                            }
                            pkcVar.a = j;
                            if (j7 < j5) {
                                j2 = j7;
                            } else {
                                j2 = -1;
                            }
                            pkcVar.b = j2;
                            es7 f = es7.f(rVar4.h);
                            Integer valueOf = Integer.valueOf(((r) co4Var.b).n);
                            pkc pkcVar2 = ((r) co4Var.b).V;
                            String absolutePath = file.getAbsolutePath();
                            ArrayList arrayList = new ArrayList();
                            Object[] objArr = new Object[4];
                            objArr[0] = valueOf;
                            objArr[c] = pkcVar2;
                            objArr[2] = absolutePath;
                            objArr[3] = arrayList;
                            f.k(162, objArr);
                            float max = (float) Math.max(1L, j5);
                            float f2 = ((float) j6) / max;
                            float f3 = ((float) j7) / max;
                            wu5 wu5Var = ((r) co4Var.b).b;
                            if (wu5Var != null && (ns1Var = ((fm1) wu5Var).b.a0) != null && (tmcVar = ns1Var.g1) != null) {
                                float max2 = Math.max(0.0f, Math.min(1.0f, f2));
                                tmcVar.b = max2;
                                tmcVar.c = Math.max(max2, Math.min(1.0f, f3));
                                tmcVar.invalidate();
                            }
                        }
                    }
                    tu9Var2.r();
                    return;
                }
                return;
        }
    }
}
