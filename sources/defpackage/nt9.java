package defpackage;

import android.net.Uri;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.ui.Components.r;
public final class nt9 implements Runnable {
    public final byte a;
    public final zt9 b;
    public final long c;

    public nt9(zt9 zt9Var, long j, byte b) {
        this.a = b;
        this.b = zt9Var;
        this.c = j;
    }

    @Override
    public final void run() {
        boolean z;
        long j;
        bw6 bw6Var;
        ?? r3;
        char c;
        dw6 dw6Var;
        File file;
        long j2;
        long j3;
        as1 as1Var;
        rlc rlcVar;
        aw6 aw6Var;
        switch (this.a) {
            case 0:
                zt9 zt9Var = this.b;
                long j4 = this.c;
                if (zt9Var.b0 == 6) {
                    zt9Var.J = j4;
                    zt9Var.P = 0L;
                    zt9Var.L = 0L;
                    zt9Var.M = j4;
                    zt9Var.x(2);
                    zt9Var.l.V(zt9Var.V, zt9Var.J * 1000, zt9Var.s);
                    return;
                }
                return;
            default:
                zt9 zt9Var2 = this.b;
                long j5 = this.c;
                if (zt9Var2.b0 == 4) {
                    zt9Var2.P = j5;
                    long min = Math.min(zt9Var2.r, j5);
                    zt9Var2.J = min;
                    zt9Var2.L = 0L;
                    zt9Var2.M = min;
                    zt9Var2.b.setSurfaceTextureListener(null);
                    zt9Var2.b.setTransform(zt9Var2.h);
                    y74 a = new l74(zt9Var2.a).a();
                    zt9Var2.X = a;
                    a.s1(zt9Var2.b);
                    y74 y74Var = zt9Var2.X;
                    Uri fromFile = Uri.fromFile(zt9Var2.W);
                    wv6 wv6Var = new wv6();
                    zv6 zv6Var = new zv6();
                    List list = Collections.EMPTY_LIST;
                    mr5 mr5Var = or5.b;
                    zd9 zd9Var = zd9.e;
                    bw6 bw6Var2 = new bw6();
                    ew6 ew6Var = ew6.d;
                    if (zv6Var.b != null && zv6Var.a == null) {
                        z = false;
                    } else {
                        z = true;
                    }
                    u1f.p(z);
                    if (fromFile != null) {
                        if (zv6Var.a != null) {
                            aw6Var = new aw6(zv6Var);
                        } else {
                            aw6Var = null;
                        }
                        j = 0;
                        bw6Var = bw6Var2;
                        r3 = 0;
                        c = 2;
                        dw6Var = new dw6(fromFile, null, aw6Var, null, list, null, zd9Var, -9223372036854775807L);
                    } else {
                        j = 0;
                        bw6Var = bw6Var2;
                        r3 = 0;
                        c = 2;
                        dw6Var = null;
                    }
                    y74Var.q0(new iw6("", new xv6(wv6Var), dw6Var, new cw6(bw6Var), qw6.M, ew6Var));
                    zt9Var2.X.n0(r3);
                    zt9Var2.X.R(1.0f);
                    zt9Var2.X.y(zt9Var2.a0);
                    zt9Var2.X.a();
                    zt9Var2.X.k1(zt9Var2.L);
                    zt9Var2.m.b("preview player prepared: durationMs=" + zt9Var2.J + ", trim=" + zt9Var2.L + ".." + zt9Var2.M);
                    zt9Var2.x(5);
                    th4 th4Var = zt9Var2.d;
                    long j6 = zt9Var2.J;
                    long j7 = zt9Var2.L;
                    long j8 = zt9Var2.M;
                    ((r) th4Var.b).x.setProgress(((float) j6) / 60000.0f);
                    r rVar = (r) th4Var.b;
                    rVar.l0 = r3;
                    rVar.J.setAlpha(0.0f);
                    r rVar2 = (r) th4Var.b;
                    if (rVar2.W == null) {
                        zt9 zt9Var3 = rVar2.Q;
                        if (zt9Var3 == null) {
                            file = null;
                        } else {
                            zt9.v();
                            file = zt9Var3.W;
                        }
                        if (file != null) {
                            r rVar3 = (r) th4Var.b;
                            rVar3.V = rVar3.i(file, j6, null);
                            r rVar4 = (r) th4Var.b;
                            pjc pjcVar = rVar4.V;
                            char c2 = r3;
                            File file2 = file;
                            if (j7 > j) {
                                j2 = j7;
                            } else {
                                j2 = -1;
                            }
                            pjcVar.a = j2;
                            if (j8 < j6) {
                                j3 = j8;
                            } else {
                                j3 = -1;
                            }
                            pjcVar.b = j3;
                            kr7 f = kr7.f(rVar4.h);
                            Integer valueOf = Integer.valueOf(((r) th4Var.b).n);
                            pjc pjcVar2 = ((r) th4Var.b).V;
                            String absolutePath = file2.getAbsolutePath();
                            ArrayList arrayList = new ArrayList();
                            Object[] objArr = new Object[4];
                            objArr[c2] = valueOf;
                            objArr[1] = pjcVar2;
                            objArr[c] = absolutePath;
                            objArr[3] = arrayList;
                            f.k(162, objArr);
                            float max = (float) Math.max(1L, j6);
                            float f2 = ((float) j7) / max;
                            float f3 = ((float) j8) / max;
                            bu5 bu5Var = ((r) th4Var.b).b;
                            if (bu5Var != null && (as1Var = ((sl1) bu5Var).b.a0) != null && (rlcVar = as1Var.g1) != null) {
                                float max2 = Math.max(0.0f, Math.min(1.0f, f2));
                                rlcVar.b = max2;
                                rlcVar.c = Math.max(max2, Math.min(1.0f, f3));
                                rlcVar.invalidate();
                            }
                        }
                    }
                    zt9Var2.r();
                    return;
                }
                return;
        }
    }
}
