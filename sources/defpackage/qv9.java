package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
public final class qv9 implements t01 {
    public final HandlerThread a;
    public final Handler b;
    public final q11 c;
    public final kv9 d;
    public final e11 e;
    public e84 f;
    public pv9 g;
    public boolean h;
    public boolean l;
    public float i = 1.0f;
    public final ArrayDeque j = new ArrayDeque();
    public long k = -1;
    public int m = -1;
    public final mu9 n = new mu9(this, (byte) 2);
    public boolean o = true;
    public long p = -1;
    public long q = -1;

    public qv9(int i, c2c c2cVar, int i2, kv9 kv9Var) {
        this.d = kv9Var;
        HandlerThread handlerThread = new HandlerThread("RtmpStreamPlayer");
        this.a = handlerThread;
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
        this.c = new q11(i, c2cVar, i2, true, new xe2(this, (byte) 5), new s09(this, (byte) 24));
        this.e = new e11(this, false);
    }

    @Override
    public final void a(float f) {
        e84 e84Var = this.f;
        if (e84Var != null) {
            e84Var.b(new xk8(f));
        }
    }

    @Override
    public final void b(a11 a11Var) {
        int i;
        boolean z;
        sb3 sb3Var;
        boolean z2;
        sw6 sw6Var;
        sb3 sb3Var2;
        pt3 pt3Var;
        pw6 pw6Var;
        ArrayDeque arrayDeque = this.j;
        if (this.f != null) {
            byte[] bArr = a11Var.c;
            int i2 = a11Var.b;
            long j = a11Var.a;
            le0 a = le0.a(a11Var.d, bArr);
            if (a != null && (i = a.c) > 0) {
                byte[] bArr2 = a11Var.c;
                int i3 = a.b;
                m61 m61Var = new m61(Arrays.copyOfRange(bArr2, i3, i + i3));
                s09 s09Var = new s09(new gp9((byte) 8), (byte) 1);
                Object obj = new Object();
                ?? obj2 = new Object();
                Uri parse = Uri.parse("tgstream://part/" + j);
                ww6 ww6Var = ww6.g;
                lw6 lw6Var = new lw6();
                ow6 ow6Var = new ow6();
                List list = Collections.EMPTY_LIST;
                mp4 mp4Var = vr5.b;
                wd9 wd9Var = wd9.e;
                qw6 qw6Var = new qw6();
                tw6 tw6Var = tw6.d;
                if (ow6Var.b != null && ow6Var.a == null) {
                    z = false;
                } else {
                    z = true;
                }
                a7i.q(z);
                if (parse != null) {
                    if (ow6Var.a != null) {
                        pw6Var = new pw6(ow6Var);
                    } else {
                        pw6Var = null;
                    }
                    z2 = false;
                    pw6 pw6Var2 = pw6Var;
                    sb3Var = null;
                    sw6Var = new sw6(parse, null, pw6Var2, null, list, null, wd9Var, -9223372036854775807L);
                } else {
                    sb3Var = null;
                    z2 = false;
                    sw6Var = null;
                }
                ww6 ww6Var2 = new ww6("", new mw6(lw6Var), sw6Var, new rw6(qw6Var), ex6.M, tw6Var);
                ww6Var2.b.getClass();
                ww6Var2.b.getClass();
                pw6 pw6Var3 = ww6Var2.b.c;
                if (pw6Var3 == null) {
                    pt3Var = pt3.u;
                } else {
                    synchronized (obj) {
                        if (!pw6Var3.equals(sb3Var)) {
                            sb3Var2 = oh2.j(pw6Var3);
                        } else {
                            sb3Var2 = sb3Var;
                        }
                        sb3Var2.getClass();
                    }
                    pt3Var = sb3Var2;
                }
                pt3 pt3Var2 = pt3Var;
                boolean z3 = z2;
                g19 g19Var = new g19(ww6Var2, m61Var, s09Var, pt3Var2, obj2, 1048576, null);
                if (i2 != this.m) {
                    StringBuilder sb = new StringBuilder("quality ");
                    os2.w(sb, this.m, " -> ", i2, " at ");
                    sb.append(j);
                    d(sb.toString());
                    this.m = i2;
                }
                boolean isEmpty = arrayDeque.isEmpty();
                e84 e84Var = this.f;
                e84Var.B1();
                List singletonList = Collections.singletonList(g19Var);
                e84Var.B1();
                e84Var.Q0(e84Var.p.size(), singletonList);
                arrayDeque.addLast(Long.valueOf(j));
                long j2 = 0;
                if (isEmpty) {
                    long j3 = this.k;
                    if (j3 >= 0) {
                        j2 = Math.max(0L, j3 - j);
                    }
                    this.k = -1L;
                    this.f.k1(z3 ? 1 : 0, j2, z3);
                    this.f.a();
                    return;
                } else if (this.l) {
                    this.l = z3;
                    this.f.k1(arrayDeque.size() - 1, 0L, z3);
                    return;
                } else {
                    return;
                }
            }
            d("bad part " + j);
        }
    }

    @Override
    public final void c(long j) {
        if (this.f == null) {
            return;
        }
        this.j.clear();
        this.f.t();
        this.k = j;
    }

    @Override
    public final void d(String str) {
        if (n21.a) {
            qe4.b("[RtmpStream] ".concat(str));
        }
    }

    @Override
    public final void e(k01 k01Var) {
        this.c.b(k01Var);
    }

    @Override
    public final void f() {
        kv9 kv9Var = this.d;
        if (kv9Var != null) {
            kv9Var.onRejoinRequested();
        }
    }

    @Override
    public final long h() {
        return SystemClock.elapsedRealtime();
    }

    @Override
    public final qi i(x01 x01Var, w01 w01Var) {
        return this.c.a(x01Var, w01Var);
    }

    @Override
    public final s01 j(Runnable runnable, long j) {
        jv9 jv9Var = new jv9(this, runnable, (byte) 0);
        this.b.postDelayed(jv9Var, Math.max(0L, j));
        return new zs9(this, jv9Var, (byte) 1);
    }

    public final void k(boolean z) {
        this.b.post(new xw7(this, z, (byte) 10));
    }

    public final void l(pv9 pv9Var, Runnable runnable) {
        if (!this.b.post(new yy8(this, pv9Var, runnable, (byte) 19)) && runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void g(long j, int i, long j2) {
    }
}
