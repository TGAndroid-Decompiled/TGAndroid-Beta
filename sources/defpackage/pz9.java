package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class pz9 implements v01 {
    public final HandlerThread a;
    public final Handler b;
    public final r11 c;
    public final jz9 d;
    public final g11 e;
    public b94 f;
    public oz9 g;
    public boolean h;
    public boolean l;
    public float i = 1.0f;
    public final ArrayDeque j = new ArrayDeque();
    public long k = -1;
    public int m = -1;
    public final gy9 n = new gy9(this, (byte) 2);
    public boolean o = true;
    public long p = -1;
    public long q = -1;

    public pz9(int i, TLRPC.InputGroupCall inputGroupCall, int i2, jz9 jz9Var) {
        this.d = jz9Var;
        HandlerThread handlerThread = new HandlerThread("RtmpStreamPlayer");
        this.a = handlerThread;
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
        this.c = new r11(i, inputGroupCall, i2, true, new og2(this, (byte) 6), new qj9(this, (byte) 15));
        this.e = new g11(this, false);
    }

    @Override
    public final void a(String str) {
        if (o21.a) {
            mf4.b("[RtmpStream] ".concat(str));
        }
    }

    @Override
    public final void b(float f) {
        b94 b94Var = this.f;
        if (b94Var != null) {
            b94Var.c(new pn8(f));
        }
    }

    @Override
    public final void c(c11 c11Var) {
        int i;
        boolean z;
        boolean z2;
        ty6 ty6Var;
        zrf zrfVar;
        qy6 qy6Var;
        ArrayDeque arrayDeque = this.j;
        if (this.f != null) {
            byte[] bArr = c11Var.c;
            int i2 = c11Var.b;
            long j = c11Var.a;
            zd0 a = zd0.a(c11Var.d, bArr);
            if (a != null && (i = a.c) > 0) {
                byte[] bArr2 = c11Var.c;
                int i3 = a.b;
                n61 n61Var = new n61(Arrays.copyOfRange(bArr2, i3, i + i3));
                p68 p68Var = new p68(new gx9((byte) 3), (byte) 22);
                Object obj = new Object();
                egf egfVar = new egf((byte) 17);
                Uri parse = Uri.parse("tgstream://part/" + j);
                yy6 yy6Var = yy6.g;
                my6 my6Var = new my6();
                py6 py6Var = new py6();
                List list = Collections.EMPTY_LIST;
                au5 au5Var = cu5.b;
                mh9 mh9Var = mh9.e;
                ry6 ry6Var = new ry6();
                uy6 uy6Var = uy6.d;
                if (py6Var.b != null && py6Var.a == null) {
                    z = false;
                } else {
                    z = true;
                }
                p5f.p(z);
                au3 au3Var = null;
                if (parse != null) {
                    if (py6Var.a != null) {
                        qy6Var = new qy6(py6Var);
                    } else {
                        qy6Var = null;
                    }
                    z2 = false;
                    ty6Var = new ty6(parse, null, qy6Var, null, list, null, mh9Var, -9223372036854775807L);
                } else {
                    z2 = false;
                    ty6Var = null;
                }
                yy6 yy6Var2 = new yy6("", new ny6(my6Var), ty6Var, new sy6(ry6Var), gz6.M, uy6Var);
                yy6Var2.b.getClass();
                boolean z3 = z2;
                yy6Var2.b.getClass();
                qy6 qy6Var2 = yy6Var2.b.c;
                if (qy6Var2 == null) {
                    zrfVar = au3.u;
                } else {
                    synchronized (obj) {
                        if (!qy6Var2.equals(null)) {
                            au3Var = j37.A(qy6Var2);
                        }
                        au3Var.getClass();
                        zrfVar = au3Var;
                    }
                }
                p49 p49Var = new p49(yy6Var2, n61Var, p68Var, zrfVar, egfVar, 1048576, null);
                if (i2 != this.m) {
                    StringBuilder sb = new StringBuilder("quality ");
                    lu2.v(sb, this.m, " -> ", i2, " at ");
                    sb.append(j);
                    a(sb.toString());
                    this.m = i2;
                }
                boolean isEmpty = arrayDeque.isEmpty();
                b94 b94Var = this.f;
                b94Var.y1();
                List singletonList = Collections.singletonList(p49Var);
                b94Var.y1();
                b94Var.Q0(b94Var.p.size(), singletonList);
                arrayDeque.addLast(Long.valueOf(j));
                long j2 = 0;
                if (isEmpty) {
                    long j3 = this.k;
                    if (j3 >= 0) {
                        j2 = Math.max(0L, j3 - j);
                    }
                    this.k = -1L;
                    this.f.j1(z3 ? 1 : 0, j2, z3);
                    this.f.a();
                    return;
                } else if (this.l) {
                    this.l = z3;
                    this.f.j1(arrayDeque.size() - 1, 0L, z3);
                    return;
                } else {
                    return;
                }
            }
            a("bad part " + j);
        }
    }

    @Override
    public final void d(long j) {
        if (this.f == null) {
            return;
        }
        this.j.clear();
        this.f.t();
        this.k = j;
    }

    @Override
    public final void e(m01 m01Var) {
        this.c.b(m01Var);
    }

    @Override
    public final void f() {
        jz9 jz9Var = this.d;
        if (jz9Var != null) {
            jz9Var.onRejoinRequested();
        }
    }

    @Override
    public final long h() {
        return SystemClock.elapsedRealtime();
    }

    @Override
    public final qh i(z01 z01Var, y01 y01Var) {
        return this.c.a(z01Var, y01Var);
    }

    @Override
    public final u01 j(Runnable runnable, long j) {
        iz9 iz9Var = new iz9(this, runnable, (byte) 0);
        this.b.postDelayed(iz9Var, Math.max(0L, j));
        return new gg8(this, iz9Var, (byte) 26);
    }

    public final void k(boolean z) {
        this.b.post(new lb8((byte) 9, this, z));
    }

    public final void l(oz9 oz9Var, Runnable runnable) {
        if (!this.b.post(new zt9(this, oz9Var, runnable, (byte) 7)) && runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void g(long j, int i, long j2) {
    }
}
