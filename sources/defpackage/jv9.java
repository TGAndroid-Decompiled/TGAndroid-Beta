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
public final class jv9 implements nz0 {
    public final HandlerThread a;
    public final Handler b;
    public final j01 c;
    public final dv9 d;
    public final yz0 e;
    public d74 f;
    public iv9 g;
    public boolean h;
    public boolean l;
    public float i = 1.0f;
    public final ArrayDeque j = new ArrayDeque();
    public long k = -1;
    public int m = -1;
    public final yt9 n = new yt9(this, (byte) 2);
    public boolean o = true;
    public long p = -1;
    public long q = -1;

    public jv9(int i, TLRPC.InputGroupCall inputGroupCall, int i2, dv9 dv9Var) {
        this.d = dv9Var;
        HandlerThread handlerThread = new HandlerThread("RtmpStreamPlayer");
        this.a = handlerThread;
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
        this.c = new j01(i, inputGroupCall, i2, true, new ze2(this, (byte) 6), new pi9(this, (byte) 14));
        this.e = new yz0(this, false);
    }

    @Override
    public final void a(float f) {
        d74 d74Var = this.f;
        if (d74Var != null) {
            d74Var.c(new yi8(f));
        }
    }

    @Override
    public final void b(uz0 uz0Var) {
        int i;
        boolean z;
        ib3 ib3Var;
        gv6 gv6Var;
        ib3 ib3Var2;
        cs3 cs3Var;
        dv6 dv6Var;
        ArrayDeque arrayDeque = this.j;
        if (this.f != null) {
            byte[] bArr = uz0Var.c;
            int i2 = uz0Var.b;
            long j = uz0Var.a;
            rc0 a = rc0.a(uz0Var.d, bArr);
            if (a != null && (i = a.c) > 0) {
                byte[] bArr2 = uz0Var.c;
                int i3 = a.b;
                f51 f51Var = new f51(Arrays.copyOfRange(bArr2, i3, i + i3));
                o28 o28Var = new o28(new bv9((byte) 0), (byte) 21);
                Object obj = new Object();
                obf obfVar = new obf((byte) 17);
                Uri parse = Uri.parse("tgstream://part/" + j);
                lv6 lv6Var = lv6.g;
                zu6 zu6Var = new zu6();
                cv6 cv6Var = new cv6();
                List list = Collections.EMPTY_LIST;
                qq5 qq5Var = sq5.b;
                yc9 yc9Var = yc9.e;
                ev6 ev6Var = new ev6();
                hv6 hv6Var = hv6.d;
                if (cv6Var.b != null && cv6Var.a == null) {
                    z = false;
                } else {
                    z = true;
                }
                u0f.p(z);
                if (parse != null) {
                    if (cv6Var.a != null) {
                        dv6Var = new dv6(cv6Var);
                    } else {
                        dv6Var = null;
                    }
                    ib3Var = null;
                    gv6Var = new gv6(parse, null, dv6Var, null, list, null, yc9Var, -9223372036854775807L);
                } else {
                    ib3Var = null;
                    gv6Var = null;
                }
                lv6 lv6Var2 = new lv6("", new av6(zu6Var), gv6Var, new fv6(ev6Var), tv6.M, hv6Var);
                lv6Var2.b.getClass();
                lv6Var2.b.getClass();
                dv6 dv6Var2 = lv6Var2.b.c;
                if (dv6Var2 == null) {
                    cs3Var = cs3.u;
                } else {
                    synchronized (obj) {
                        if (!dv6Var2.equals(ib3Var)) {
                            ib3Var2 = wz6.y(dv6Var2);
                        } else {
                            ib3Var2 = ib3Var;
                        }
                        ib3Var2.getClass();
                    }
                    cs3Var = ib3Var2;
                }
                tz8 tz8Var = new tz8(lv6Var2, f51Var, o28Var, cs3Var, obfVar, 1048576, null);
                if (i2 != this.m) {
                    StringBuilder sb = new StringBuilder("quality ");
                    ls2.v(sb, this.m, " -> ", i2, " at ");
                    sb.append(j);
                    c(sb.toString());
                    this.m = i2;
                }
                boolean isEmpty = arrayDeque.isEmpty();
                d74 d74Var = this.f;
                d74Var.y1();
                List singletonList = Collections.singletonList(tz8Var);
                d74Var.y1();
                d74Var.Q0(d74Var.p.size(), singletonList);
                arrayDeque.addLast(Long.valueOf(j));
                long j2 = 0;
                if (isEmpty) {
                    long j3 = this.k;
                    if (j3 >= 0) {
                        j2 = Math.max(0L, j3 - j);
                    }
                    this.k = -1L;
                    this.f.j1(0, j2, false);
                    this.f.a();
                    return;
                } else if (this.l) {
                    this.l = false;
                    this.f.j1(arrayDeque.size() - 1, 0L, false);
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
        if (g11.a) {
            ed4.b("[RtmpStream] ".concat(str));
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
    public final void e(ez0 ez0Var) {
        this.c.b(ez0Var);
    }

    @Override
    public final void f() {
        dv9 dv9Var = this.d;
        if (dv9Var != null) {
            dv9Var.onRejoinRequested();
        }
    }

    @Override
    public final long h() {
        return SystemClock.elapsedRealtime();
    }

    @Override
    public final wg i(rz0 rz0Var, qz0 qz0Var) {
        return this.c.a(rz0Var, qz0Var);
    }

    @Override
    public final mz0 j(Runnable runnable, long j) {
        cv9 cv9Var = new cv9(this, runnable, (byte) 0);
        this.b.postDelayed(cv9Var, Math.max(0L, j));
        return new rb8(this, cv9Var, (byte) 27);
    }

    public final void k(boolean z) {
        this.b.post(new x68((byte) 9, this, z));
    }

    public final void l(iv9 iv9Var, Runnable runnable) {
        if (!this.b.post(new oq9(this, iv9Var, runnable, (byte) 6)) && runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void g(long j, int i, long j2) {
    }
}
