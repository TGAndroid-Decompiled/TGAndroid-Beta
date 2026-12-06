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
public final class uy9 implements q01 {
    public final HandlerThread a;
    public final Handler b;
    public final m11 c;
    public final oy9 d;
    public final b11 e;
    public x84 f;
    public ty9 g;
    public boolean h;
    public boolean l;
    public float i = 1.0f;
    public final ArrayDeque j = new ArrayDeque();
    public long k = -1;
    public int m = -1;
    public final jx9 n = new jx9(this, (byte) 2);
    public boolean o = true;
    public long p = -1;
    public long q = -1;

    public uy9(int i, TLRPC.InputGroupCall inputGroupCall, int i2, oy9 oy9Var) {
        this.d = oy9Var;
        HandlerThread handlerThread = new HandlerThread("RtmpStreamPlayer");
        this.a = handlerThread;
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
        this.c = new m11(i, inputGroupCall, i2, true, new kg2(this, (byte) 6), new am9(this, (byte) 14));
        this.e = new b11(this, false);
    }

    @Override
    public final void a(String str) {
        if (j21.a) {
            if4.b("[RtmpStream] ".concat(str));
        }
    }

    @Override
    public final void b(float f) {
        x84 x84Var = this.f;
        if (x84Var != null) {
            x84Var.c(new im8(f));
        }
    }

    @Override
    public final void c(x01 x01Var) {
        int i;
        boolean z;
        boolean z2;
        ox6 ox6Var;
        grf grfVar;
        lx6 lx6Var;
        ArrayDeque arrayDeque = this.j;
        if (this.f != null) {
            byte[] bArr = x01Var.c;
            int i2 = x01Var.b;
            long j = x01Var.a;
            ud0 a = ud0.a(x01Var.d, bArr);
            if (a != null && (i = a.c) > 0) {
                byte[] bArr2 = x01Var.c;
                int i3 = a.b;
                i61 i61Var = new i61(Arrays.copyOfRange(bArr2, i3, i + i3));
                z58 z58Var = new z58(new kw9((byte) 3), (byte) 21);
                Object obj = new Object();
                lff lffVar = new lff((byte) 17);
                Uri parse = Uri.parse("tgstream://part/" + j);
                tx6 tx6Var = tx6.g;
                hx6 hx6Var = new hx6();
                kx6 kx6Var = new kx6();
                List list = Collections.EMPTY_LIST;
                ws5 ws5Var = ys5.b;
                ig9 ig9Var = ig9.e;
                mx6 mx6Var = new mx6();
                px6 px6Var = px6.d;
                if (kx6Var.b != null && kx6Var.a == null) {
                    z = false;
                } else {
                    z = true;
                }
                u4f.p(z);
                wt3 wt3Var = null;
                if (parse != null) {
                    if (kx6Var.a != null) {
                        lx6Var = new lx6(kx6Var);
                    } else {
                        lx6Var = null;
                    }
                    z2 = false;
                    ox6Var = new ox6(parse, null, lx6Var, null, list, null, ig9Var, -9223372036854775807L);
                } else {
                    z2 = false;
                    ox6Var = null;
                }
                tx6 tx6Var2 = new tx6("", new ix6(hx6Var), ox6Var, new nx6(mx6Var), by6.M, px6Var);
                tx6Var2.b.getClass();
                boolean z3 = z2;
                tx6Var2.b.getClass();
                lx6 lx6Var2 = tx6Var2.b.c;
                if (lx6Var2 == null) {
                    grfVar = wt3.u;
                } else {
                    synchronized (obj) {
                        if (!lx6Var2.equals(null)) {
                            wt3Var = f27.y(lx6Var2);
                        }
                        wt3Var.getClass();
                        grfVar = wt3Var;
                    }
                }
                e39 e39Var = new e39(tx6Var2, i61Var, z58Var, grfVar, lffVar, 1048576, null);
                if (i2 != this.m) {
                    StringBuilder sb = new StringBuilder("quality ");
                    gu2.v(sb, this.m, " -> ", i2, " at ");
                    sb.append(j);
                    a(sb.toString());
                    this.m = i2;
                }
                boolean isEmpty = arrayDeque.isEmpty();
                x84 x84Var = this.f;
                x84Var.y1();
                List singletonList = Collections.singletonList(e39Var);
                x84Var.y1();
                x84Var.Q0(x84Var.p.size(), singletonList);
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
    public final void e(h01 h01Var) {
        this.c.b(h01Var);
    }

    @Override
    public final void f() {
        oy9 oy9Var = this.d;
        if (oy9Var != null) {
            oy9Var.onRejoinRequested();
        }
    }

    @Override
    public final long h() {
        return SystemClock.elapsedRealtime();
    }

    @Override
    public final kh i(u01 u01Var, t01 t01Var) {
        return this.c.a(u01Var, t01Var);
    }

    @Override
    public final p01 j(Runnable runnable, long j) {
        ny9 ny9Var = new ny9(this, runnable, (byte) 0);
        this.b.postDelayed(ny9Var, Math.max(0L, j));
        return new bf8(this, ny9Var, (byte) 26);
    }

    public final void k(boolean z) {
        this.b.post(new ga8((byte) 9, this, z));
    }

    public final void l(ty9 ty9Var, Runnable runnable) {
        if (!this.b.post(new et9(this, ty9Var, runnable, (byte) 7)) && runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void g(long j, int i, long j2) {
    }
}
