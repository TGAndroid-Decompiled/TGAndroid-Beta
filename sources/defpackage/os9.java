package defpackage;

import android.net.Uri;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.ui.Components.r;
public final class os9 implements Runnable {
    public final byte a;
    public final at9 b;
    public final long c;

    public os9(at9 at9Var, long j, byte b) {
        this.a = b;
        this.b = at9Var;
        this.c = j;
    }

    @Override
    public final void run() {
        boolean z;
        long j;
        ev6 ev6Var;
        ?? r3;
        char c;
        gv6 gv6Var;
        File file;
        long j2;
        long j3;
        pr1 pr1Var;
        pkc pkcVar;
        dv6 dv6Var;
        switch (this.a) {
            case 0:
                at9 at9Var = this.b;
                long j4 = this.c;
                if (at9Var.b0 == 6) {
                    at9Var.J = j4;
                    at9Var.P = 0L;
                    at9Var.L = 0L;
                    at9Var.M = j4;
                    at9Var.x(2);
                    at9Var.l.V(at9Var.V, at9Var.J * 1000, at9Var.s);
                    return;
                }
                return;
            default:
                at9 at9Var2 = this.b;
                long j5 = this.c;
                if (at9Var2.b0 == 4) {
                    at9Var2.P = j5;
                    long min = Math.min(at9Var2.r, j5);
                    at9Var2.J = min;
                    at9Var2.L = 0L;
                    at9Var2.M = min;
                    at9Var2.b.setSurfaceTextureListener(null);
                    at9Var2.b.setTransform(at9Var2.h);
                    d74 a = new q64(at9Var2.a).a();
                    at9Var2.X = a;
                    a.s1(at9Var2.b);
                    d74 d74Var = at9Var2.X;
                    Uri fromFile = Uri.fromFile(at9Var2.W);
                    zu6 zu6Var = new zu6();
                    cv6 cv6Var = new cv6();
                    List list = Collections.EMPTY_LIST;
                    qq5 qq5Var = sq5.b;
                    yc9 yc9Var = yc9.e;
                    ev6 ev6Var2 = new ev6();
                    hv6 hv6Var = hv6.d;
                    if (cv6Var.b != null && cv6Var.a == null) {
                        z = false;
                    } else {
                        z = true;
                    }
                    u0f.p(z);
                    if (fromFile != null) {
                        if (cv6Var.a != null) {
                            dv6Var = new dv6(cv6Var);
                        } else {
                            dv6Var = null;
                        }
                        j = 0;
                        ev6Var = ev6Var2;
                        r3 = 0;
                        c = 2;
                        gv6Var = new gv6(fromFile, null, dv6Var, null, list, null, yc9Var, -9223372036854775807L);
                    } else {
                        j = 0;
                        ev6Var = ev6Var2;
                        r3 = 0;
                        c = 2;
                        gv6Var = null;
                    }
                    d74Var.q0(new lv6("", new av6(zu6Var), gv6Var, new fv6(ev6Var), tv6.M, hv6Var));
                    at9Var2.X.n0(r3);
                    at9Var2.X.R(1.0f);
                    at9Var2.X.y(at9Var2.a0);
                    at9Var2.X.a();
                    at9Var2.X.k1(at9Var2.L);
                    at9Var2.m.b("preview player prepared: durationMs=" + at9Var2.J + ", trim=" + at9Var2.L + ".." + at9Var2.M);
                    at9Var2.x(5);
                    bj4 bj4Var = at9Var2.d;
                    long j6 = at9Var2.J;
                    long j7 = at9Var2.L;
                    long j8 = at9Var2.M;
                    ((r) bj4Var.b).x.setProgress(((float) j6) / 60000.0f);
                    r rVar = (r) bj4Var.b;
                    rVar.l0 = r3;
                    rVar.J.setAlpha(0.0f);
                    r rVar2 = (r) bj4Var.b;
                    if (rVar2.W == null) {
                        at9 at9Var3 = rVar2.Q;
                        if (at9Var3 == null) {
                            file = null;
                        } else {
                            at9.v();
                            file = at9Var3.W;
                        }
                        if (file != null) {
                            r rVar3 = (r) bj4Var.b;
                            rVar3.V = rVar3.i(file, j6, null);
                            r rVar4 = (r) bj4Var.b;
                            nic nicVar = rVar4.V;
                            char c2 = r3;
                            File file2 = file;
                            if (j7 > j) {
                                j2 = j7;
                            } else {
                                j2 = -1;
                            }
                            nicVar.a = j2;
                            if (j8 < j6) {
                                j3 = j8;
                            } else {
                                j3 = -1;
                            }
                            nicVar.b = j3;
                            lq7 f = lq7.f(rVar4.h);
                            Integer valueOf = Integer.valueOf(((r) bj4Var.b).n);
                            nic nicVar2 = ((r) bj4Var.b).V;
                            String absolutePath = file2.getAbsolutePath();
                            ArrayList arrayList = new ArrayList();
                            Object[] objArr = new Object[4];
                            objArr[c2] = valueOf;
                            objArr[1] = nicVar2;
                            objArr[c] = absolutePath;
                            objArr[3] = arrayList;
                            f.k(162, objArr);
                            float max = (float) Math.max(1L, j6);
                            float f2 = ((float) j7) / max;
                            float f3 = ((float) j8) / max;
                            et5 et5Var = ((r) bj4Var.b).b;
                            if (et5Var != null && (pr1Var = ((gl1) et5Var).b.a0) != null && (pkcVar = pr1Var.g1) != null) {
                                float max2 = Math.max(0.0f, Math.min(1.0f, f2));
                                pkcVar.b = max2;
                                pkcVar.c = Math.max(max2, Math.min(1.0f, f3));
                                pkcVar.invalidate();
                            }
                        }
                    }
                    at9Var2.r();
                    return;
                }
                return;
        }
    }
}
