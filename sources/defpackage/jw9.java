package defpackage;

import android.net.Uri;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.ui.Components.r;
public final class jw9 implements Runnable {
    public final byte a;
    public final ww9 b;
    public final long c;

    public jw9(ww9 ww9Var, long j, byte b) {
        this.a = b;
        this.b = ww9Var;
        this.c = j;
    }

    @Override
    public final void run() {
        boolean z;
        char c;
        fy6 fy6Var;
        hy6 hy6Var;
        File file;
        long j;
        long j2;
        ws1 ws1Var;
        zoc zocVar;
        ey6 ey6Var;
        switch (this.a) {
            case 0:
                ww9 ww9Var = this.b;
                long j3 = this.c;
                if (ww9Var.b0 == 6) {
                    ww9Var.J = j3;
                    ww9Var.P = 0L;
                    ww9Var.L = 0L;
                    ww9Var.M = j3;
                    ww9Var.x(2);
                    ww9Var.l.X(ww9Var.V, ww9Var.J * 1000, ww9Var.s);
                    return;
                }
                return;
            default:
                ww9 ww9Var2 = this.b;
                long j4 = this.c;
                if (ww9Var2.b0 == 4) {
                    ww9Var2.P = j4;
                    long min = Math.min(ww9Var2.r, j4);
                    ww9Var2.J = min;
                    ww9Var2.L = 0L;
                    ww9Var2.M = min;
                    ww9Var2.b.setSurfaceTextureListener(null);
                    ww9Var2.b.setTransform(ww9Var2.h);
                    n84 n84Var = new n84(ww9Var2.a);
                    int i = tnc.m0;
                    g5f.p(!n84Var.A);
                    n84Var.C = false;
                    a94 a = n84Var.a();
                    ww9Var2.X = a;
                    a.s1(ww9Var2.b);
                    a94 a94Var = ww9Var2.X;
                    Uri fromFile = Uri.fromFile(ww9Var2.W);
                    ay6 ay6Var = new ay6();
                    dy6 dy6Var = new dy6();
                    List list = Collections.EMPTY_LIST;
                    zt5 zt5Var = bu5.b;
                    dh9 dh9Var = dh9.e;
                    fy6 fy6Var2 = new fy6();
                    iy6 iy6Var = iy6.d;
                    if (dy6Var.b != null && dy6Var.a == null) {
                        z = false;
                    } else {
                        z = true;
                    }
                    g5f.p(z);
                    if (fromFile != null) {
                        if (dy6Var.a != null) {
                            ey6Var = new ey6(dy6Var);
                        } else {
                            ey6Var = null;
                        }
                        c = 1;
                        fy6Var = fy6Var2;
                        hy6Var = new hy6(fromFile, null, ey6Var, null, list, null, dh9Var, -9223372036854775807L);
                    } else {
                        c = 1;
                        fy6Var = fy6Var2;
                        hy6Var = null;
                    }
                    a94Var.q0(new my6("", new by6(ay6Var), hy6Var, new gy6(fy6Var), uy6.M, iy6Var));
                    ww9Var2.X.n0(0);
                    ww9Var2.X.R(1.0f);
                    ww9Var2.X.y(ww9Var2.a0);
                    ww9Var2.X.a();
                    ww9Var2.X.k1(ww9Var2.L);
                    ww9Var2.m.b("preview player prepared: durationMs=" + ww9Var2.J + ", trim=" + ww9Var2.L + ".." + ww9Var2.M);
                    ww9Var2.x(5);
                    dd3 dd3Var = ww9Var2.d;
                    long j5 = ww9Var2.J;
                    long j6 = ww9Var2.L;
                    long j7 = ww9Var2.M;
                    ((r) dd3Var.b).x.setProgress(((float) j5) / 60000.0f);
                    r rVar = (r) dd3Var.b;
                    rVar.l0 = false;
                    rVar.J.setAlpha(0.0f);
                    r rVar2 = (r) dd3Var.b;
                    if (rVar2.W == null) {
                        ww9 ww9Var3 = rVar2.Q;
                        if (ww9Var3 == null) {
                            file = null;
                        } else {
                            ww9.v();
                            file = ww9Var3.W;
                        }
                        if (file != null) {
                            r rVar3 = (r) dd3Var.b;
                            rVar3.V = rVar3.i(file, j5, null);
                            r rVar4 = (r) dd3Var.b;
                            wmc wmcVar = rVar4.V;
                            if (j6 > 0) {
                                j = j6;
                            } else {
                                j = -1;
                            }
                            wmcVar.a = j;
                            if (j7 < j5) {
                                j2 = j7;
                            } else {
                                j2 = -1;
                            }
                            wmcVar.b = j2;
                            ru7 f = ru7.f(rVar4.h);
                            Integer valueOf = Integer.valueOf(((r) dd3Var.b).n);
                            wmc wmcVar2 = ((r) dd3Var.b).V;
                            String absolutePath = file.getAbsolutePath();
                            ArrayList arrayList = new ArrayList();
                            Object[] objArr = new Object[4];
                            objArr[0] = valueOf;
                            objArr[c] = wmcVar2;
                            objArr[2] = absolutePath;
                            objArr[3] = arrayList;
                            f.k(164, objArr);
                            float max = (float) Math.max(1L, j5);
                            float f2 = ((float) j6) / max;
                            float f3 = ((float) j7) / max;
                            mw5 mw5Var = ((r) dd3Var.b).b;
                            if (mw5Var != null && (ws1Var = ((pm1) mw5Var).b.a0) != null && (zocVar = ws1Var.g1) != null) {
                                float max2 = Math.max(0.0f, Math.min(1.0f, f2));
                                zocVar.b = max2;
                                zocVar.c = Math.max(max2, Math.min(1.0f, f3));
                                zocVar.invalidate();
                            }
                        }
                    }
                    ww9Var2.r();
                    return;
                }
                return;
        }
    }
}
