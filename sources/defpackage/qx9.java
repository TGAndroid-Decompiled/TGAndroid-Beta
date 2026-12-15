package defpackage;

import android.net.Uri;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.ui.Components.r;
public final class qx9 implements Runnable {
    public final byte a;
    public final cy9 b;
    public final long c;

    public qx9(cy9 cy9Var, long j, byte b) {
        this.a = b;
        this.b = cy9Var;
        this.c = j;
    }

    @Override
    public final void run() {
        boolean z;
        char c;
        az6 az6Var;
        cz6 cz6Var;
        File file;
        long j;
        long j2;
        ws1 ws1Var;
        sqc sqcVar;
        zy6 zy6Var;
        switch (this.a) {
            case 0:
                cy9 cy9Var = this.b;
                long j3 = this.c;
                if (cy9Var.b0 == 6) {
                    cy9Var.J = j3;
                    cy9Var.P = 0L;
                    cy9Var.L = 0L;
                    cy9Var.M = j3;
                    cy9Var.x(2);
                    cy9Var.l.X(cy9Var.V, cy9Var.J * 1000, cy9Var.s);
                    return;
                }
                return;
            default:
                cy9 cy9Var2 = this.b;
                long j4 = this.c;
                if (cy9Var2.b0 == 4) {
                    cy9Var2.P = j4;
                    long min = Math.min(cy9Var2.r, j4);
                    cy9Var2.J = min;
                    cy9Var2.L = 0L;
                    cy9Var2.M = min;
                    cy9Var2.b.setSurfaceTextureListener(null);
                    cy9Var2.b.setTransform(cy9Var2.h);
                    b94 b94Var = new b94(cy9Var2.a);
                    int i = mpc.m0;
                    a7f.p(!b94Var.A);
                    b94Var.C = false;
                    o94 a = b94Var.a();
                    cy9Var2.X = a;
                    a.s1(cy9Var2.b);
                    o94 o94Var = cy9Var2.X;
                    Uri fromFile = Uri.fromFile(cy9Var2.W);
                    vy6 vy6Var = new vy6();
                    yy6 yy6Var = new yy6();
                    List list = Collections.EMPTY_LIST;
                    uu5 uu5Var = wu5.b;
                    fi9 fi9Var = fi9.e;
                    az6 az6Var2 = new az6();
                    dz6 dz6Var = dz6.d;
                    if (yy6Var.b != null && yy6Var.a == null) {
                        z = false;
                    } else {
                        z = true;
                    }
                    a7f.p(z);
                    if (fromFile != null) {
                        if (yy6Var.a != null) {
                            zy6Var = new zy6(yy6Var);
                        } else {
                            zy6Var = null;
                        }
                        c = 1;
                        az6Var = az6Var2;
                        cz6Var = new cz6(fromFile, null, zy6Var, null, list, null, fi9Var, -9223372036854775807L);
                    } else {
                        c = 1;
                        az6Var = az6Var2;
                        cz6Var = null;
                    }
                    o94Var.q0(new hz6("", new wy6(vy6Var), cz6Var, new bz6(az6Var), pz6.M, dz6Var));
                    cy9Var2.X.n0(0);
                    cy9Var2.X.R(1.0f);
                    cy9Var2.X.y(cy9Var2.a0);
                    cy9Var2.X.a();
                    cy9Var2.X.k1(cy9Var2.L);
                    cy9Var2.m.b("preview player prepared: durationMs=" + cy9Var2.J + ", trim=" + cy9Var2.L + ".." + cy9Var2.M);
                    cy9Var2.x(5);
                    ul4 ul4Var = cy9Var2.d;
                    long j5 = cy9Var2.J;
                    long j6 = cy9Var2.L;
                    long j7 = cy9Var2.M;
                    ((r) ul4Var.b).x.setProgress(((float) j5) / 60000.0f);
                    r rVar = (r) ul4Var.b;
                    rVar.l0 = false;
                    rVar.J.setAlpha(0.0f);
                    r rVar2 = (r) ul4Var.b;
                    if (rVar2.W == null) {
                        cy9 cy9Var3 = rVar2.Q;
                        if (cy9Var3 == null) {
                            file = null;
                        } else {
                            cy9.v();
                            file = cy9Var3.W;
                        }
                        if (file != null) {
                            r rVar3 = (r) ul4Var.b;
                            rVar3.V = rVar3.i(file, j5, null);
                            r rVar4 = (r) ul4Var.b;
                            qoc qocVar = rVar4.V;
                            if (j6 > 0) {
                                j = j6;
                            } else {
                                j = -1;
                            }
                            qocVar.a = j;
                            if (j7 < j5) {
                                j2 = j7;
                            } else {
                                j2 = -1;
                            }
                            qocVar.b = j2;
                            ov7 f = ov7.f(rVar4.h);
                            Integer valueOf = Integer.valueOf(((r) ul4Var.b).n);
                            qoc qocVar2 = ((r) ul4Var.b).V;
                            String absolutePath = file.getAbsolutePath();
                            ArrayList arrayList = new ArrayList();
                            Object[] objArr = new Object[4];
                            objArr[0] = valueOf;
                            objArr[c] = qocVar2;
                            objArr[2] = absolutePath;
                            objArr[3] = arrayList;
                            f.k(164, objArr);
                            float max = (float) Math.max(1L, j5);
                            float f2 = ((float) j6) / max;
                            float f3 = ((float) j7) / max;
                            ix5 ix5Var = ((r) ul4Var.b).b;
                            if (ix5Var != null && (ws1Var = ((om1) ix5Var).b.a0) != null && (sqcVar = ws1Var.g1) != null) {
                                float max2 = Math.max(0.0f, Math.min(1.0f, f2));
                                sqcVar.b = max2;
                                sqcVar.c = Math.max(max2, Math.min(1.0f, f3));
                                sqcVar.invalidate();
                            }
                        }
                    }
                    cy9Var2.r();
                    return;
                }
                return;
        }
    }
}
