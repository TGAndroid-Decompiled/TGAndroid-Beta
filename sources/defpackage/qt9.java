package defpackage;

import android.net.Uri;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.ui.Components.r;
public final class qt9 implements Runnable {
    public final byte a;
    public final cu9 b;
    public final long c;

    public qt9(cu9 cu9Var, long j, byte b) {
        this.a = b;
        this.b = cu9Var;
        this.c = j;
    }

    @Override
    public final void run() {
        boolean z;
        long j;
        cw6 cw6Var;
        ?? r3;
        char c;
        ew6 ew6Var;
        File file;
        long j2;
        long j3;
        as1 as1Var;
        ulc ulcVar;
        bw6 bw6Var;
        switch (this.a) {
            case 0:
                cu9 cu9Var = this.b;
                long j4 = this.c;
                if (cu9Var.b0 == 6) {
                    cu9Var.J = j4;
                    cu9Var.P = 0L;
                    cu9Var.L = 0L;
                    cu9Var.M = j4;
                    cu9Var.x(2);
                    cu9Var.l.V(cu9Var.V, cu9Var.J * 1000, cu9Var.s);
                    return;
                }
                return;
            default:
                cu9 cu9Var2 = this.b;
                long j5 = this.c;
                if (cu9Var2.b0 == 4) {
                    cu9Var2.P = j5;
                    long min = Math.min(cu9Var2.r, j5);
                    cu9Var2.J = min;
                    cu9Var2.L = 0L;
                    cu9Var2.M = min;
                    cu9Var2.b.setSurfaceTextureListener(null);
                    cu9Var2.b.setTransform(cu9Var2.h);
                    z74 a = new m74(cu9Var2.a).a();
                    cu9Var2.X = a;
                    a.s1(cu9Var2.b);
                    z74 z74Var = cu9Var2.X;
                    Uri fromFile = Uri.fromFile(cu9Var2.W);
                    xv6 xv6Var = new xv6();
                    aw6 aw6Var = new aw6();
                    List list = Collections.EMPTY_LIST;
                    nr5 nr5Var = pr5.b;
                    ce9 ce9Var = ce9.e;
                    cw6 cw6Var2 = new cw6();
                    fw6 fw6Var = fw6.d;
                    if (aw6Var.b != null && aw6Var.a == null) {
                        z = false;
                    } else {
                        z = true;
                    }
                    x1f.p(z);
                    if (fromFile != null) {
                        if (aw6Var.a != null) {
                            bw6Var = new bw6(aw6Var);
                        } else {
                            bw6Var = null;
                        }
                        j = 0;
                        cw6Var = cw6Var2;
                        r3 = 0;
                        c = 2;
                        ew6Var = new ew6(fromFile, null, bw6Var, null, list, null, ce9Var, -9223372036854775807L);
                    } else {
                        j = 0;
                        cw6Var = cw6Var2;
                        r3 = 0;
                        c = 2;
                        ew6Var = null;
                    }
                    z74Var.q0(new jw6("", new yv6(xv6Var), ew6Var, new dw6(cw6Var), rw6.M, fw6Var));
                    cu9Var2.X.n0(r3);
                    cu9Var2.X.R(1.0f);
                    cu9Var2.X.y(cu9Var2.a0);
                    cu9Var2.X.a();
                    cu9Var2.X.k1(cu9Var2.L);
                    cu9Var2.m.b("preview player prepared: durationMs=" + cu9Var2.J + ", trim=" + cu9Var2.L + ".." + cu9Var2.M);
                    cu9Var2.x(5);
                    uh4 uh4Var = cu9Var2.d;
                    long j6 = cu9Var2.J;
                    long j7 = cu9Var2.L;
                    long j8 = cu9Var2.M;
                    ((r) uh4Var.b).x.setProgress(((float) j6) / 60000.0f);
                    r rVar = (r) uh4Var.b;
                    rVar.l0 = r3;
                    rVar.J.setAlpha(0.0f);
                    r rVar2 = (r) uh4Var.b;
                    if (rVar2.W == null) {
                        cu9 cu9Var3 = rVar2.Q;
                        if (cu9Var3 == null) {
                            file = null;
                        } else {
                            cu9.v();
                            file = cu9Var3.W;
                        }
                        if (file != null) {
                            r rVar3 = (r) uh4Var.b;
                            rVar3.V = rVar3.i(file, j6, null);
                            r rVar4 = (r) uh4Var.b;
                            sjc sjcVar = rVar4.V;
                            char c2 = r3;
                            File file2 = file;
                            if (j7 > j) {
                                j2 = j7;
                            } else {
                                j2 = -1;
                            }
                            sjcVar.a = j2;
                            if (j8 < j6) {
                                j3 = j8;
                            } else {
                                j3 = -1;
                            }
                            sjcVar.b = j3;
                            nr7 f = nr7.f(rVar4.h);
                            Integer valueOf = Integer.valueOf(((r) uh4Var.b).n);
                            sjc sjcVar2 = ((r) uh4Var.b).V;
                            String absolutePath = file2.getAbsolutePath();
                            ArrayList arrayList = new ArrayList();
                            Object[] objArr = new Object[4];
                            objArr[c2] = valueOf;
                            objArr[1] = sjcVar2;
                            objArr[c] = absolutePath;
                            objArr[3] = arrayList;
                            f.k(162, objArr);
                            float max = (float) Math.max(1L, j6);
                            float f2 = ((float) j7) / max;
                            float f3 = ((float) j8) / max;
                            cu5 cu5Var = ((r) uh4Var.b).b;
                            if (cu5Var != null && (as1Var = ((sl1) cu5Var).b.a0) != null && (ulcVar = as1Var.g1) != null) {
                                float max2 = Math.max(0.0f, Math.min(1.0f, f2));
                                ulcVar.b = max2;
                                ulcVar.c = Math.max(max2, Math.min(1.0f, f3));
                                ulcVar.invalidate();
                            }
                        }
                    }
                    cu9Var2.r();
                    return;
                }
                return;
        }
    }
}
