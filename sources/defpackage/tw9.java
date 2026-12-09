package defpackage;

import android.net.Uri;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.ui.Components.r;
public final class tw9 implements Runnable {
    public final byte a;
    public final fx9 b;
    public final long c;

    public tw9(fx9 fx9Var, long j, byte b) {
        this.a = b;
        this.b = fx9Var;
        this.c = j;
    }

    @Override
    public final void run() {
        boolean z;
        char c;
        ry6 ry6Var;
        ty6 ty6Var;
        File file;
        long j;
        long j2;
        ys1 ys1Var;
        jpc jpcVar;
        qy6 qy6Var;
        switch (this.a) {
            case 0:
                fx9 fx9Var = this.b;
                long j3 = this.c;
                if (fx9Var.b0 == 6) {
                    fx9Var.J = j3;
                    fx9Var.P = 0L;
                    fx9Var.L = 0L;
                    fx9Var.M = j3;
                    fx9Var.x(2);
                    fx9Var.l.X(fx9Var.V, fx9Var.J * 1000, fx9Var.s);
                    return;
                }
                return;
            default:
                fx9 fx9Var2 = this.b;
                long j4 = this.c;
                if (fx9Var2.b0 == 4) {
                    fx9Var2.P = j4;
                    long min = Math.min(fx9Var2.r, j4);
                    fx9Var2.J = min;
                    fx9Var2.L = 0L;
                    fx9Var2.M = min;
                    fx9Var2.b.setSurfaceTextureListener(null);
                    fx9Var2.b.setTransform(fx9Var2.h);
                    o84 o84Var = new o84(fx9Var2.a);
                    int i = doc.m0;
                    p5f.p(!o84Var.A);
                    o84Var.C = false;
                    b94 a = o84Var.a();
                    fx9Var2.X = a;
                    a.s1(fx9Var2.b);
                    b94 b94Var = fx9Var2.X;
                    Uri fromFile = Uri.fromFile(fx9Var2.W);
                    my6 my6Var = new my6();
                    py6 py6Var = new py6();
                    List list = Collections.EMPTY_LIST;
                    au5 au5Var = cu5.b;
                    mh9 mh9Var = mh9.e;
                    ry6 ry6Var2 = new ry6();
                    uy6 uy6Var = uy6.d;
                    if (py6Var.b != null && py6Var.a == null) {
                        z = false;
                    } else {
                        z = true;
                    }
                    p5f.p(z);
                    if (fromFile != null) {
                        if (py6Var.a != null) {
                            qy6Var = new qy6(py6Var);
                        } else {
                            qy6Var = null;
                        }
                        c = 1;
                        ry6Var = ry6Var2;
                        ty6Var = new ty6(fromFile, null, qy6Var, null, list, null, mh9Var, -9223372036854775807L);
                    } else {
                        c = 1;
                        ry6Var = ry6Var2;
                        ty6Var = null;
                    }
                    b94Var.q0(new yy6("", new ny6(my6Var), ty6Var, new sy6(ry6Var), gz6.M, uy6Var));
                    fx9Var2.X.n0(0);
                    fx9Var2.X.R(1.0f);
                    fx9Var2.X.y(fx9Var2.a0);
                    fx9Var2.X.a();
                    fx9Var2.X.k1(fx9Var2.L);
                    fx9Var2.m.b("preview player prepared: durationMs=" + fx9Var2.J + ", trim=" + fx9Var2.L + ".." + fx9Var2.M);
                    fx9Var2.x(5);
                    wr3 wr3Var = fx9Var2.d;
                    long j5 = fx9Var2.J;
                    long j6 = fx9Var2.L;
                    long j7 = fx9Var2.M;
                    ((r) wr3Var.b).x.setProgress(((float) j5) / 60000.0f);
                    r rVar = (r) wr3Var.b;
                    rVar.l0 = false;
                    rVar.J.setAlpha(0.0f);
                    r rVar2 = (r) wr3Var.b;
                    if (rVar2.W == null) {
                        fx9 fx9Var3 = rVar2.Q;
                        if (fx9Var3 == null) {
                            file = null;
                        } else {
                            fx9.v();
                            file = fx9Var3.W;
                        }
                        if (file != null) {
                            r rVar3 = (r) wr3Var.b;
                            rVar3.V = rVar3.i(file, j5, null);
                            r rVar4 = (r) wr3Var.b;
                            gnc gncVar = rVar4.V;
                            if (j6 > 0) {
                                j = j6;
                            } else {
                                j = -1;
                            }
                            gncVar.a = j;
                            if (j7 < j5) {
                                j2 = j7;
                            } else {
                                j2 = -1;
                            }
                            gncVar.b = j2;
                            dv7 f = dv7.f(rVar4.h);
                            Integer valueOf = Integer.valueOf(((r) wr3Var.b).n);
                            gnc gncVar2 = ((r) wr3Var.b).V;
                            String absolutePath = file.getAbsolutePath();
                            ArrayList arrayList = new ArrayList();
                            Object[] objArr = new Object[4];
                            objArr[0] = valueOf;
                            objArr[c] = gncVar2;
                            objArr[2] = absolutePath;
                            objArr[3] = arrayList;
                            f.k(164, objArr);
                            float max = (float) Math.max(1L, j5);
                            float f2 = ((float) j6) / max;
                            float f3 = ((float) j7) / max;
                            ow5 ow5Var = ((r) wr3Var.b).b;
                            if (ow5Var != null && (ys1Var = ((sm1) ow5Var).b.a0) != null && (jpcVar = ys1Var.g1) != null) {
                                float max2 = Math.max(0.0f, Math.min(1.0f, f2));
                                jpcVar.b = max2;
                                jpcVar.c = Math.max(max2, Math.min(1.0f, f3));
                                jpcVar.invalidate();
                            }
                        }
                    }
                    fx9Var2.r();
                    return;
                }
                return;
        }
    }
}
