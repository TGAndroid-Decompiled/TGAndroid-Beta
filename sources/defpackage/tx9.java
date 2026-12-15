package defpackage;

import android.net.Uri;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.ui.Components.r;
public final class tx9 implements Runnable {
    public final byte a;
    public final fy9 b;
    public final long c;

    public tx9(fy9 fy9Var, long j, byte b) {
        this.a = b;
        this.b = fy9Var;
        this.c = j;
    }

    @Override
    public final void run() {
        boolean z;
        char c;
        dz6 dz6Var;
        fz6 fz6Var;
        File file;
        long j;
        long j2;
        ws1 ws1Var;
        arc arcVar;
        cz6 cz6Var;
        switch (this.a) {
            case 0:
                fy9 fy9Var = this.b;
                long j3 = this.c;
                if (fy9Var.b0 == 6) {
                    fy9Var.J = j3;
                    fy9Var.P = 0L;
                    fy9Var.L = 0L;
                    fy9Var.M = j3;
                    fy9Var.x(2);
                    fy9Var.l.X(fy9Var.V, fy9Var.J * 1000, fy9Var.s);
                    return;
                }
                return;
            default:
                fy9 fy9Var2 = this.b;
                long j4 = this.c;
                if (fy9Var2.b0 == 4) {
                    fy9Var2.P = j4;
                    long min = Math.min(fy9Var2.r, j4);
                    fy9Var2.J = min;
                    fy9Var2.L = 0L;
                    fy9Var2.M = min;
                    fy9Var2.b.setSurfaceTextureListener(null);
                    fy9Var2.b.setTransform(fy9Var2.h);
                    d94 d94Var = new d94(fy9Var2.a);
                    int i = tpc.m0;
                    k7f.p(!d94Var.A);
                    d94Var.C = false;
                    q94 a = d94Var.a();
                    fy9Var2.X = a;
                    a.s1(fy9Var2.b);
                    q94 q94Var = fy9Var2.X;
                    Uri fromFile = Uri.fromFile(fy9Var2.W);
                    yy6 yy6Var = new yy6();
                    bz6 bz6Var = new bz6();
                    List list = Collections.EMPTY_LIST;
                    wu5 wu5Var = yu5.b;
                    ii9 ii9Var = ii9.e;
                    dz6 dz6Var2 = new dz6();
                    gz6 gz6Var = gz6.d;
                    if (bz6Var.b != null && bz6Var.a == null) {
                        z = false;
                    } else {
                        z = true;
                    }
                    k7f.p(z);
                    if (fromFile != null) {
                        if (bz6Var.a != null) {
                            cz6Var = new cz6(bz6Var);
                        } else {
                            cz6Var = null;
                        }
                        c = 1;
                        dz6Var = dz6Var2;
                        fz6Var = new fz6(fromFile, null, cz6Var, null, list, null, ii9Var, -9223372036854775807L);
                    } else {
                        c = 1;
                        dz6Var = dz6Var2;
                        fz6Var = null;
                    }
                    q94Var.q0(new kz6("", new zy6(yy6Var), fz6Var, new ez6(dz6Var), sz6.M, gz6Var));
                    fy9Var2.X.n0(0);
                    fy9Var2.X.R(1.0f);
                    fy9Var2.X.y(fy9Var2.a0);
                    fy9Var2.X.a();
                    fy9Var2.X.k1(fy9Var2.L);
                    fy9Var2.m.b("preview player prepared: durationMs=" + fy9Var2.J + ", trim=" + fy9Var2.L + ".." + fy9Var2.M);
                    fy9Var2.x(5);
                    wl4 wl4Var = fy9Var2.d;
                    long j5 = fy9Var2.J;
                    long j6 = fy9Var2.L;
                    long j7 = fy9Var2.M;
                    ((r) wl4Var.b).x.setProgress(((float) j5) / 60000.0f);
                    r rVar = (r) wl4Var.b;
                    rVar.l0 = false;
                    rVar.J.setAlpha(0.0f);
                    r rVar2 = (r) wl4Var.b;
                    if (rVar2.W == null) {
                        fy9 fy9Var3 = rVar2.Q;
                        if (fy9Var3 == null) {
                            file = null;
                        } else {
                            fy9.v();
                            file = fy9Var3.W;
                        }
                        if (file != null) {
                            r rVar3 = (r) wl4Var.b;
                            rVar3.V = rVar3.i(file, j5, null);
                            r rVar4 = (r) wl4Var.b;
                            xoc xocVar = rVar4.V;
                            if (j6 > 0) {
                                j = j6;
                            } else {
                                j = -1;
                            }
                            xocVar.a = j;
                            if (j7 < j5) {
                                j2 = j7;
                            } else {
                                j2 = -1;
                            }
                            xocVar.b = j2;
                            rv7 f = rv7.f(rVar4.h);
                            Integer valueOf = Integer.valueOf(((r) wl4Var.b).n);
                            xoc xocVar2 = ((r) wl4Var.b).V;
                            String absolutePath = file.getAbsolutePath();
                            ArrayList arrayList = new ArrayList();
                            Object[] objArr = new Object[4];
                            objArr[0] = valueOf;
                            objArr[c] = xocVar2;
                            objArr[2] = absolutePath;
                            objArr[3] = arrayList;
                            f.k(164, objArr);
                            float max = (float) Math.max(1L, j5);
                            float f2 = ((float) j6) / max;
                            float f3 = ((float) j7) / max;
                            kx5 kx5Var = ((r) wl4Var.b).b;
                            if (kx5Var != null && (ws1Var = ((om1) kx5Var).b.a0) != null && (arcVar = ws1Var.g1) != null) {
                                float max2 = Math.max(0.0f, Math.min(1.0f, f2));
                                arcVar.b = max2;
                                arcVar.c = Math.max(max2, Math.min(1.0f, f3));
                                arcVar.invalidate();
                            }
                        }
                    }
                    fy9Var2.r();
                    return;
                }
                return;
        }
    }
}
