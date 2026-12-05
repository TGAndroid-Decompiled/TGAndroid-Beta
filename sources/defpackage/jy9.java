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
public final class jy9 implements l01 {
    public final HandlerThread a;
    public final Handler b;
    public final h11 c;
    public final dy9 d;
    public final w01 e;
    public t84 f;
    public iy9 g;
    public boolean h;
    public boolean l;
    public float i = 1.0f;
    public final ArrayDeque j = new ArrayDeque();
    public long k = -1;
    public int m = -1;
    public final yw9 n = new yw9(this, (byte) 2);
    public boolean o = true;
    public long p = -1;
    public long q = -1;

    public jy9(int i, TLRPC.InputGroupCall inputGroupCall, int i2, dy9 dy9Var) {
        this.d = dy9Var;
        HandlerThread handlerThread = new HandlerThread("RtmpStreamPlayer");
        this.a = handlerThread;
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
        this.c = new h11(i, inputGroupCall, i2, true, new fg2(this, (byte) 6), new pl9(this, (byte) 14));
        this.e = new w01(this, false);
    }

    @Override
    public final void a(String str) {
        if (e21.a) {
            ef4.b("[RtmpStream] ".concat(str));
        }
    }

    @Override
    public final void b(float f) {
        t84 t84Var = this.f;
        if (t84Var != null) {
            t84Var.c(new bm8(f));
        }
    }

    @Override
    public final void c(s01 s01Var) {
        int i;
        boolean z;
        boolean z2;
        ix6 ix6Var;
        arf arfVar;
        fx6 fx6Var;
        ArrayDeque arrayDeque = this.j;
        if (this.f != null) {
            byte[] bArr = s01Var.c;
            int i2 = s01Var.b;
            long j = s01Var.a;
            pd0 a = pd0.a(s01Var.d, bArr);
            if (a != null && (i = a.c) > 0) {
                byte[] bArr2 = s01Var.c;
                int i3 = a.b;
                d61 d61Var = new d61(Arrays.copyOfRange(bArr2, i3, i + i3));
                r58 r58Var = new r58(new zv9((byte) 4), (byte) 21);
                Object obj = new Object();
                fff fffVar = new fff((byte) 17);
                Uri parse = Uri.parse("tgstream://part/" + j);
                nx6 nx6Var = nx6.g;
                bx6 bx6Var = new bx6();
                ex6 ex6Var = new ex6();
                List list = Collections.EMPTY_LIST;
                ps5 ps5Var = rs5.b;
                yf9 yf9Var = yf9.e;
                gx6 gx6Var = new gx6();
                jx6 jx6Var = jx6.d;
                if (ex6Var.b != null && ex6Var.a == null) {
                    z = false;
                } else {
                    z = true;
                }
                q4f.p(z);
                st3 st3Var = null;
                if (parse != null) {
                    if (ex6Var.a != null) {
                        fx6Var = new fx6(ex6Var);
                    } else {
                        fx6Var = null;
                    }
                    z2 = false;
                    ix6Var = new ix6(parse, null, fx6Var, null, list, null, yf9Var, -9223372036854775807L);
                } else {
                    z2 = false;
                    ix6Var = null;
                }
                nx6 nx6Var2 = new nx6("", new cx6(bx6Var), ix6Var, new hx6(gx6Var), vx6.M, jx6Var);
                nx6Var2.b.getClass();
                boolean z3 = z2;
                nx6Var2.b.getClass();
                fx6 fx6Var2 = nx6Var2.b.c;
                if (fx6Var2 == null) {
                    arfVar = st3.u;
                } else {
                    synchronized (obj) {
                        if (!fx6Var2.equals(null)) {
                            st3Var = z17.A(fx6Var2);
                        }
                        st3Var.getClass();
                        arfVar = st3Var;
                    }
                }
                v29 v29Var = new v29(nx6Var2, d61Var, r58Var, arfVar, fffVar, 1048576, null);
                if (i2 != this.m) {
                    StringBuilder sb = new StringBuilder("quality ");
                    zt2.v(sb, this.m, " -> ", i2, " at ");
                    sb.append(j);
                    a(sb.toString());
                    this.m = i2;
                }
                boolean isEmpty = arrayDeque.isEmpty();
                t84 t84Var = this.f;
                t84Var.y1();
                List singletonList = Collections.singletonList(v29Var);
                t84Var.y1();
                t84Var.Q0(t84Var.p.size(), singletonList);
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
    public final void e(c01 c01Var) {
        this.c.b(c01Var);
    }

    @Override
    public final void f() {
        dy9 dy9Var = this.d;
        if (dy9Var != null) {
            dy9Var.onRejoinRequested();
        }
    }

    @Override
    public final long h() {
        return SystemClock.elapsedRealtime();
    }

    @Override
    public final eh i(p01 p01Var, o01 o01Var) {
        return this.c.a(p01Var, o01Var);
    }

    @Override
    public final k01 j(Runnable runnable, long j) {
        cy9 cy9Var = new cy9(this, runnable, (byte) 0);
        this.b.postDelayed(cy9Var, Math.max(0L, j));
        return new ue8(this, cy9Var, (byte) 27);
    }

    public final void k(boolean z) {
        this.b.post(new z98((byte) 9, this, z));
    }

    public final void l(iy9 iy9Var, Runnable runnable) {
        if (!this.b.post(new ts9(this, iy9Var, runnable, (byte) 7)) && runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void g(long j, int i, long j2) {
    }
}
