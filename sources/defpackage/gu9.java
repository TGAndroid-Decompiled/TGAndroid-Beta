package defpackage;

import android.net.Uri;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.ui.Components.r;
public final class gu9 implements Runnable {
    public final byte a;
    public final su9 b;
    public final long c;

    public gu9(su9 su9Var, long j, byte b) {
        this.a = b;
        this.b = su9Var;
        this.c = j;
    }

    @Override
    public final void run() {
        boolean z;
        char c;
        uw6 uw6Var;
        ww6 ww6Var;
        File file;
        long j;
        long j2;
        ns1 ns1Var;
        smc smcVar;
        tw6 tw6Var;
        switch (this.a) {
            case 0:
                su9 su9Var = this.b;
                long j3 = this.c;
                if (su9Var.b0 == 6) {
                    su9Var.J = j3;
                    su9Var.P = 0L;
                    su9Var.L = 0L;
                    su9Var.M = j3;
                    su9Var.x(2);
                    su9Var.l.V(su9Var.V, su9Var.J * 1000, su9Var.s);
                    return;
                }
                return;
            default:
                su9 su9Var2 = this.b;
                long j4 = this.c;
                if (su9Var2.b0 == 4) {
                    su9Var2.P = j4;
                    long min = Math.min(su9Var2.r, j4);
                    su9Var2.J = min;
                    su9Var2.L = 0L;
                    su9Var2.M = min;
                    su9Var2.b.setSurfaceTextureListener(null);
                    su9Var2.b.setTransform(su9Var2.h);
                    g84 g84Var = new g84(su9Var2.a);
                    int i = llc.l0;
                    v2f.p(!g84Var.A);
                    g84Var.C = false;
                    t84 a = g84Var.a();
                    su9Var2.X = a;
                    a.s1(su9Var2.b);
                    t84 t84Var = su9Var2.X;
                    Uri fromFile = Uri.fromFile(su9Var2.W);
                    pw6 pw6Var = new pw6();
                    sw6 sw6Var = new sw6();
                    List list = Collections.EMPTY_LIST;
                    gs5 gs5Var = is5.b;
                    se9 se9Var = se9.e;
                    uw6 uw6Var2 = new uw6();
                    xw6 xw6Var = xw6.d;
                    if (sw6Var.b != null && sw6Var.a == null) {
                        z = false;
                    } else {
                        z = true;
                    }
                    v2f.p(z);
                    if (fromFile != null) {
                        if (sw6Var.a != null) {
                            tw6Var = new tw6(sw6Var);
                        } else {
                            tw6Var = null;
                        }
                        c = 1;
                        uw6Var = uw6Var2;
                        ww6Var = new ww6(fromFile, null, tw6Var, null, list, null, se9Var, -9223372036854775807L);
                    } else {
                        c = 1;
                        uw6Var = uw6Var2;
                        ww6Var = null;
                    }
                    t84Var.q0(new bx6("", new qw6(pw6Var), ww6Var, new vw6(uw6Var), jx6.M, xw6Var));
                    su9Var2.X.n0(0);
                    su9Var2.X.R(1.0f);
                    su9Var2.X.y(su9Var2.a0);
                    su9Var2.X.a();
                    su9Var2.X.k1(su9Var2.L);
                    su9Var2.m.b("preview player prepared: durationMs=" + su9Var2.J + ", trim=" + su9Var2.L + ".." + su9Var2.M);
                    su9Var2.x(5);
                    bo4 bo4Var = su9Var2.d;
                    long j5 = su9Var2.J;
                    long j6 = su9Var2.L;
                    long j7 = su9Var2.M;
                    ((r) bo4Var.b).x.setProgress(((float) j5) / 60000.0f);
                    r rVar = (r) bo4Var.b;
                    rVar.l0 = false;
                    rVar.J.setAlpha(0.0f);
                    r rVar2 = (r) bo4Var.b;
                    if (rVar2.W == null) {
                        su9 su9Var3 = rVar2.Q;
                        if (su9Var3 == null) {
                            file = null;
                        } else {
                            su9.v();
                            file = su9Var3.W;
                        }
                        if (file != null) {
                            r rVar3 = (r) bo4Var.b;
                            rVar3.V = rVar3.i(file, j5, null);
                            r rVar4 = (r) bo4Var.b;
                            okc okcVar = rVar4.V;
                            if (j6 > 0) {
                                j = j6;
                            } else {
                                j = -1;
                            }
                            okcVar.a = j;
                            if (j7 < j5) {
                                j2 = j7;
                            } else {
                                j2 = -1;
                            }
                            okcVar.b = j2;
                            ds7 f = ds7.f(rVar4.h);
                            Integer valueOf = Integer.valueOf(((r) bo4Var.b).n);
                            okc okcVar2 = ((r) bo4Var.b).V;
                            String absolutePath = file.getAbsolutePath();
                            ArrayList arrayList = new ArrayList();
                            Object[] objArr = new Object[4];
                            objArr[0] = valueOf;
                            objArr[c] = okcVar2;
                            objArr[2] = absolutePath;
                            objArr[3] = arrayList;
                            f.k(162, objArr);
                            float max = (float) Math.max(1L, j5);
                            float f2 = ((float) j6) / max;
                            float f3 = ((float) j7) / max;
                            vu5 vu5Var = ((r) bo4Var.b).b;
                            if (vu5Var != null && (ns1Var = ((fm1) vu5Var).b.a0) != null && (smcVar = ns1Var.g1) != null) {
                                float max2 = Math.max(0.0f, Math.min(1.0f, f2));
                                smcVar.b = max2;
                                smcVar.c = Math.max(max2, Math.min(1.0f, f3));
                                smcVar.invalidate();
                            }
                        }
                    }
                    su9Var2.r();
                    return;
                }
                return;
        }
    }
}
