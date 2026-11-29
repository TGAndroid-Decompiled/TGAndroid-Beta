package defpackage;

import android.net.Uri;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.ui.Components.r;
public final class pr9 implements Runnable {
    public final byte a;
    public final bs9 b;
    public final long c;

    public pr9(bs9 bs9Var, long j, byte b) {
        this.a = b;
        this.b = bs9Var;
        this.c = j;
    }

    @Override
    public final void run() {
        boolean z;
        long j;
        wu6 wu6Var;
        ?? r3;
        char c;
        yu6 yu6Var;
        File file;
        long j2;
        long j3;
        ns1 ns1Var;
        sjc sjcVar;
        vu6 vu6Var;
        switch (this.a) {
            case 0:
                bs9 bs9Var = this.b;
                long j4 = this.c;
                if (bs9Var.b0 == 6) {
                    bs9Var.J = j4;
                    bs9Var.P = 0L;
                    bs9Var.L = 0L;
                    bs9Var.M = j4;
                    bs9Var.x(2);
                    bs9Var.l.V(bs9Var.V, bs9Var.J * 1000, bs9Var.s);
                    return;
                }
                return;
            default:
                bs9 bs9Var2 = this.b;
                long j5 = this.c;
                if (bs9Var2.b0 == 4) {
                    bs9Var2.P = j5;
                    long min = Math.min(bs9Var2.r, j5);
                    bs9Var2.J = min;
                    bs9Var2.L = 0L;
                    bs9Var2.M = min;
                    bs9Var2.b.setSurfaceTextureListener(null);
                    bs9Var2.b.setTransform(bs9Var2.h);
                    v74 a = new j74(bs9Var2.a).a();
                    bs9Var2.X = a;
                    a.s1(bs9Var2.b);
                    v74 v74Var = bs9Var2.X;
                    Uri fromFile = Uri.fromFile(bs9Var2.W);
                    ru6 ru6Var = new ru6();
                    uu6 uu6Var = new uu6();
                    List list = Collections.EMPTY_LIST;
                    iq5 iq5Var = kq5.b;
                    bc9 bc9Var = bc9.e;
                    wu6 wu6Var2 = new wu6();
                    zu6 zu6Var = zu6.d;
                    if (uu6Var.b != null && uu6Var.a == null) {
                        z = false;
                    } else {
                        z = true;
                    }
                    kze.p(z);
                    if (fromFile != null) {
                        if (uu6Var.a != null) {
                            vu6Var = new vu6(uu6Var);
                        } else {
                            vu6Var = null;
                        }
                        j = 0;
                        wu6Var = wu6Var2;
                        r3 = 0;
                        c = 2;
                        yu6Var = new yu6(fromFile, null, vu6Var, null, list, null, bc9Var, -9223372036854775807L);
                    } else {
                        j = 0;
                        wu6Var = wu6Var2;
                        r3 = 0;
                        c = 2;
                        yu6Var = null;
                    }
                    v74Var.q0(new dv6("", new su6(ru6Var), yu6Var, new xu6(wu6Var), lv6.M, zu6Var));
                    bs9Var2.X.n0(r3);
                    bs9Var2.X.R(1.0f);
                    bs9Var2.X.y(bs9Var2.a0);
                    bs9Var2.X.a();
                    bs9Var2.X.k1(bs9Var2.L);
                    bs9Var2.m.b("preview player prepared: durationMs=" + bs9Var2.J + ", trim=" + bs9Var2.L + ".." + bs9Var2.M);
                    bs9Var2.x(5);
                    dj4 dj4Var = bs9Var2.d;
                    long j6 = bs9Var2.J;
                    long j7 = bs9Var2.L;
                    long j8 = bs9Var2.M;
                    ((r) dj4Var.b).x.setProgress(((float) j6) / 60000.0f);
                    r rVar = (r) dj4Var.b;
                    rVar.l0 = r3;
                    rVar.J.setAlpha(0.0f);
                    r rVar2 = (r) dj4Var.b;
                    if (rVar2.W == null) {
                        bs9 bs9Var3 = rVar2.Q;
                        if (bs9Var3 == null) {
                            file = null;
                        } else {
                            bs9.v();
                            file = bs9Var3.W;
                        }
                        if (file != null) {
                            r rVar3 = (r) dj4Var.b;
                            rVar3.V = rVar3.i(file, j6, null);
                            r rVar4 = (r) dj4Var.b;
                            qhc qhcVar = rVar4.V;
                            char c2 = r3;
                            File file2 = file;
                            if (j7 > j) {
                                j2 = j7;
                            } else {
                                j2 = -1;
                            }
                            qhcVar.a = j2;
                            if (j8 < j6) {
                                j3 = j8;
                            } else {
                                j3 = -1;
                            }
                            qhcVar.b = j3;
                            op7 f = op7.f(rVar4.h);
                            Integer valueOf = Integer.valueOf(((r) dj4Var.b).n);
                            qhc qhcVar2 = ((r) dj4Var.b).V;
                            String absolutePath = file2.getAbsolutePath();
                            ArrayList arrayList = new ArrayList();
                            Object[] objArr = new Object[4];
                            objArr[c2] = valueOf;
                            objArr[1] = qhcVar2;
                            objArr[c] = absolutePath;
                            objArr[3] = arrayList;
                            f.k(162, objArr);
                            float max = (float) Math.max(1L, j6);
                            float f2 = ((float) j7) / max;
                            float f3 = ((float) j8) / max;
                            ws5 ws5Var = ((r) dj4Var.b).b;
                            if (ws5Var != null && (ns1Var = ((em1) ws5Var).b.a0) != null && (sjcVar = ns1Var.g1) != null) {
                                float max2 = Math.max(0.0f, Math.min(1.0f, f2));
                                sjcVar.b = max2;
                                sjcVar.c = Math.max(max2, Math.min(1.0f, f3));
                                sjcVar.invalidate();
                            }
                        }
                    }
                    bs9Var2.r();
                    return;
                }
                return;
        }
    }
}
