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
public final class bx9 implements k01 {
    public final HandlerThread a;
    public final Handler b;
    public final g11 c;
    public final vw9 d;
    public final v01 e;
    public t84 f;
    public ax9 g;
    public boolean h;
    public boolean l;
    public float i = 1.0f;
    public final ArrayDeque j = new ArrayDeque();
    public long k = -1;
    public int m = -1;
    public final rv9 n = new rv9(this, (byte) 2);
    public boolean o = true;
    public long p = -1;
    public long q = -1;

    public bx9(int i, TLRPC.InputGroupCall inputGroupCall, int i2, vw9 vw9Var) {
        this.d = vw9Var;
        HandlerThread handlerThread = new HandlerThread("RtmpStreamPlayer");
        this.a = handlerThread;
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
        this.c = new g11(i, inputGroupCall, i2, true, new fg2(this, (byte) 6), new jk9(this, (byte) 14));
        this.e = new v01(this, false);
    }

    @Override
    public final void a(float f) {
        t84 t84Var = this.f;
        if (t84Var != null) {
            t84Var.c(new uk8(f));
        }
    }

    @Override
    public final void b(r01 r01Var) {
        int i;
        boolean z;
        boolean z2;
        xw6 xw6Var;
        mpf mpfVar;
        uw6 uw6Var;
        ArrayDeque arrayDeque = this.j;
        if (this.f != null) {
            byte[] bArr = r01Var.c;
            int i2 = r01Var.b;
            long j = r01Var.a;
            od0 a = od0.a(r01Var.d, bArr);
            if (a != null && (i = a.c) > 0) {
                byte[] bArr2 = r01Var.c;
                int i3 = a.b;
                c61 c61Var = new c61(Arrays.copyOfRange(bArr2, i3, i + i3));
                i48 i48Var = new i48(new zf8((byte) 29), (byte) 21);
                Object obj = new Object();
                rdf rdfVar = new rdf((byte) 17);
                Uri parse = Uri.parse("tgstream://part/" + j);
                cx6 cx6Var = cx6.g;
                qw6 qw6Var = new qw6();
                tw6 tw6Var = new tw6();
                List list = Collections.EMPTY_LIST;
                hs5 hs5Var = js5.b;
                te9 te9Var = te9.e;
                vw6 vw6Var = new vw6();
                yw6 yw6Var = yw6.d;
                if (tw6Var.b != null && tw6Var.a == null) {
                    z = false;
                } else {
                    z = true;
                }
                w2f.p(z);
                qt3 qt3Var = null;
                if (parse != null) {
                    if (tw6Var.a != null) {
                        uw6Var = new uw6(tw6Var);
                    } else {
                        uw6Var = null;
                    }
                    z2 = false;
                    xw6Var = new xw6(parse, null, uw6Var, null, list, null, te9Var, -9223372036854775807L);
                } else {
                    z2 = false;
                    xw6Var = null;
                }
                cx6 cx6Var2 = new cx6("", new rw6(qw6Var), xw6Var, new ww6(vw6Var), kx6.M, yw6Var);
                cx6Var2.b.getClass();
                boolean z3 = z2;
                cx6Var2.b.getClass();
                uw6 uw6Var2 = cx6Var2.b.c;
                if (uw6Var2 == null) {
                    mpfVar = qt3.u;
                } else {
                    synchronized (obj) {
                        if (!uw6Var2.equals(null)) {
                            qt3Var = o17.A(uw6Var2);
                        }
                        qt3Var.getClass();
                        mpfVar = qt3Var;
                    }
                }
                o19 o19Var = new o19(cx6Var2, c61Var, i48Var, mpfVar, rdfVar, 1048576, null);
                if (i2 != this.m) {
                    StringBuilder sb = new StringBuilder("quality ");
                    wt2.w(sb, this.m, " -> ", i2, " at ");
                    sb.append(j);
                    c(sb.toString());
                    this.m = i2;
                }
                boolean isEmpty = arrayDeque.isEmpty();
                t84 t84Var = this.f;
                t84Var.y1();
                List singletonList = Collections.singletonList(o19Var);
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
            c("bad part " + j);
        }
    }

    @Override
    public final void c(String str) {
        if (d21.a) {
            ve4.b("[RtmpStream] ".concat(str));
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
    public final void e(b01 b01Var) {
        this.c.b(b01Var);
    }

    @Override
    public final void f() {
        vw9 vw9Var = this.d;
        if (vw9Var != null) {
            vw9Var.onRejoinRequested();
        }
    }

    @Override
    public final long h() {
        return SystemClock.elapsedRealtime();
    }

    @Override
    public final dh i(o01 o01Var, n01 n01Var) {
        return this.c.a(o01Var, n01Var);
    }

    @Override
    public final j01 j(Runnable runnable, long j) {
        uw9 uw9Var = new uw9(this, runnable, (byte) 0);
        this.b.postDelayed(uw9Var, Math.max(0L, j));
        return new md8(this, uw9Var, (byte) 27);
    }

    public final void k(boolean z) {
        this.b.post(new r88((byte) 9, this, z));
    }

    public final void l(ax9 ax9Var, Runnable runnable) {
        if (!this.b.post(new is9(this, ax9Var, runnable, (byte) 6)) && runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void g(long j, int i, long j2) {
    }
}
