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
public final class ax9 implements k01 {
    public final HandlerThread a;
    public final Handler b;
    public final g11 c;
    public final uw9 d;
    public final v01 e;
    public t84 f;
    public zw9 g;
    public boolean h;
    public boolean l;
    public float i = 1.0f;
    public final ArrayDeque j = new ArrayDeque();
    public long k = -1;
    public int m = -1;
    public final qv9 n = new qv9(this, (byte) 2);
    public boolean o = true;
    public long p = -1;
    public long q = -1;

    public ax9(int i, TLRPC.InputGroupCall inputGroupCall, int i2, uw9 uw9Var) {
        this.d = uw9Var;
        HandlerThread handlerThread = new HandlerThread("RtmpStreamPlayer");
        this.a = handlerThread;
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
        this.c = new g11(i, inputGroupCall, i2, true, new fg2(this, (byte) 6), new ik9(this, (byte) 14));
        this.e = new v01(this, false);
    }

    @Override
    public final void a(float f) {
        t84 t84Var = this.f;
        if (t84Var != null) {
            t84Var.c(new tk8(f));
        }
    }

    @Override
    public final void b(r01 r01Var) {
        int i;
        boolean z;
        boolean z2;
        ww6 ww6Var;
        lpf lpfVar;
        tw6 tw6Var;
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
                h48 h48Var = new h48(new yf8((byte) 29), (byte) 21);
                Object obj = new Object();
                qdf qdfVar = new qdf((byte) 17);
                Uri parse = Uri.parse("tgstream://part/" + j);
                bx6 bx6Var = bx6.g;
                pw6 pw6Var = new pw6();
                sw6 sw6Var = new sw6();
                List list = Collections.EMPTY_LIST;
                gs5 gs5Var = is5.b;
                se9 se9Var = se9.e;
                uw6 uw6Var = new uw6();
                xw6 xw6Var = xw6.d;
                if (sw6Var.b != null && sw6Var.a == null) {
                    z = false;
                } else {
                    z = true;
                }
                v2f.p(z);
                qt3 qt3Var = null;
                if (parse != null) {
                    if (sw6Var.a != null) {
                        tw6Var = new tw6(sw6Var);
                    } else {
                        tw6Var = null;
                    }
                    z2 = false;
                    ww6Var = new ww6(parse, null, tw6Var, null, list, null, se9Var, -9223372036854775807L);
                } else {
                    z2 = false;
                    ww6Var = null;
                }
                bx6 bx6Var2 = new bx6("", new qw6(pw6Var), ww6Var, new vw6(uw6Var), jx6.M, xw6Var);
                bx6Var2.b.getClass();
                boolean z3 = z2;
                bx6Var2.b.getClass();
                tw6 tw6Var2 = bx6Var2.b.c;
                if (tw6Var2 == null) {
                    lpfVar = qt3.u;
                } else {
                    synchronized (obj) {
                        if (!tw6Var2.equals(null)) {
                            qt3Var = n17.A(tw6Var2);
                        }
                        qt3Var.getClass();
                        lpfVar = qt3Var;
                    }
                }
                n19 n19Var = new n19(bx6Var2, c61Var, h48Var, lpfVar, qdfVar, 1048576, null);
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
                List singletonList = Collections.singletonList(n19Var);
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
            ue4.b("[RtmpStream] ".concat(str));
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
        uw9 uw9Var = this.d;
        if (uw9Var != null) {
            uw9Var.onRejoinRequested();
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
        tw9 tw9Var = new tw9(this, runnable, (byte) 0);
        this.b.postDelayed(tw9Var, Math.max(0L, j));
        return new ld8(this, tw9Var, (byte) 27);
    }

    public final void k(boolean z) {
        this.b.post(new q88((byte) 9, this, z));
    }

    public final void l(zw9 zw9Var, Runnable runnable) {
        if (!this.b.post(new hs9(this, zw9Var, runnable, (byte) 6)) && runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void g(long j, int i, long j2) {
    }
}
