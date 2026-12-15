package defpackage;

import android.net.Uri;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.ui.Components.r;
public final class ux9 implements Runnable {
    public final byte a;
    public final gy9 b;
    public final long c;

    public ux9(gy9 gy9Var, long j, byte b) {
        this.a = b;
        this.b = gy9Var;
        this.c = j;
    }

    @Override
    public final void run() {
        boolean z;
        char c;
        ez6 ez6Var;
        gz6 gz6Var;
        File file;
        long j;
        long j2;
        ws1 ws1Var;
        crc crcVar;
        dz6 dz6Var;
        switch (this.a) {
            case 0:
                gy9 gy9Var = this.b;
                long j3 = this.c;
                if (gy9Var.b0 == 6) {
                    gy9Var.J = j3;
                    gy9Var.P = 0L;
                    gy9Var.L = 0L;
                    gy9Var.M = j3;
                    gy9Var.x(2);
                    gy9Var.l.X(gy9Var.V, gy9Var.J * 1000, gy9Var.s);
                    return;
                }
                return;
            default:
                gy9 gy9Var2 = this.b;
                long j4 = this.c;
                if (gy9Var2.b0 == 4) {
                    gy9Var2.P = j4;
                    long min = Math.min(gy9Var2.r, j4);
                    gy9Var2.J = min;
                    gy9Var2.L = 0L;
                    gy9Var2.M = min;
                    gy9Var2.b.setSurfaceTextureListener(null);
                    gy9Var2.b.setTransform(gy9Var2.h);
                    e94 e94Var = new e94(gy9Var2.a);
                    int i = vpc.m0;
                    m7f.p(!e94Var.A);
                    e94Var.C = false;
                    r94 a = e94Var.a();
                    gy9Var2.X = a;
                    a.s1(gy9Var2.b);
                    r94 r94Var = gy9Var2.X;
                    Uri fromFile = Uri.fromFile(gy9Var2.W);
                    zy6 zy6Var = new zy6();
                    cz6 cz6Var = new cz6();
                    List list = Collections.EMPTY_LIST;
                    xu5 xu5Var = zu5.b;
                    ji9 ji9Var = ji9.e;
                    ez6 ez6Var2 = new ez6();
                    hz6 hz6Var = hz6.d;
                    if (cz6Var.b != null && cz6Var.a == null) {
                        z = false;
                    } else {
                        z = true;
                    }
                    m7f.p(z);
                    if (fromFile != null) {
                        if (cz6Var.a != null) {
                            dz6Var = new dz6(cz6Var);
                        } else {
                            dz6Var = null;
                        }
                        c = 1;
                        ez6Var = ez6Var2;
                        gz6Var = new gz6(fromFile, null, dz6Var, null, list, null, ji9Var, -9223372036854775807L);
                    } else {
                        c = 1;
                        ez6Var = ez6Var2;
                        gz6Var = null;
                    }
                    r94Var.q0(new lz6("", new az6(zy6Var), gz6Var, new fz6(ez6Var), tz6.M, hz6Var));
                    gy9Var2.X.n0(0);
                    gy9Var2.X.R(1.0f);
                    gy9Var2.X.y(gy9Var2.a0);
                    gy9Var2.X.a();
                    gy9Var2.X.k1(gy9Var2.L);
                    gy9Var2.m.b("preview player prepared: durationMs=" + gy9Var2.J + ", trim=" + gy9Var2.L + ".." + gy9Var2.M);
                    gy9Var2.x(5);
                    xl4 xl4Var = gy9Var2.d;
                    long j5 = gy9Var2.J;
                    long j6 = gy9Var2.L;
                    long j7 = gy9Var2.M;
                    ((r) xl4Var.b).x.setProgress(((float) j5) / 60000.0f);
                    r rVar = (r) xl4Var.b;
                    rVar.l0 = false;
                    rVar.J.setAlpha(0.0f);
                    r rVar2 = (r) xl4Var.b;
                    if (rVar2.W == null) {
                        gy9 gy9Var3 = rVar2.Q;
                        if (gy9Var3 == null) {
                            file = null;
                        } else {
                            gy9.v();
                            file = gy9Var3.W;
                        }
                        if (file != null) {
                            r rVar3 = (r) xl4Var.b;
                            rVar3.V = rVar3.i(file, j5, null);
                            r rVar4 = (r) xl4Var.b;
                            zoc zocVar = rVar4.V;
                            if (j6 > 0) {
                                j = j6;
                            } else {
                                j = -1;
                            }
                            zocVar.a = j;
                            if (j7 < j5) {
                                j2 = j7;
                            } else {
                                j2 = -1;
                            }
                            zocVar.b = j2;
                            sv7 f = sv7.f(rVar4.h);
                            Integer valueOf = Integer.valueOf(((r) xl4Var.b).n);
                            zoc zocVar2 = ((r) xl4Var.b).V;
                            String absolutePath = file.getAbsolutePath();
                            ArrayList arrayList = new ArrayList();
                            Object[] objArr = new Object[4];
                            objArr[0] = valueOf;
                            objArr[c] = zocVar2;
                            objArr[2] = absolutePath;
                            objArr[3] = arrayList;
                            f.k(164, objArr);
                            float max = (float) Math.max(1L, j5);
                            float f2 = ((float) j6) / max;
                            float f3 = ((float) j7) / max;
                            lx5 lx5Var = ((r) xl4Var.b).b;
                            if (lx5Var != null && (ws1Var = ((om1) lx5Var).b.a0) != null && (crcVar = ws1Var.g1) != null) {
                                float max2 = Math.max(0.0f, Math.min(1.0f, f2));
                                crcVar.b = max2;
                                crcVar.c = Math.max(max2, Math.min(1.0f, f3));
                                crcVar.invalidate();
                            }
                        }
                    }
                    gy9Var2.r();
                    return;
                }
                return;
        }
    }
}
