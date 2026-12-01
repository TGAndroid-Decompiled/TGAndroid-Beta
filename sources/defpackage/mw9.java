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
public final class mw9 implements yz0 {
    public final HandlerThread a;
    public final Handler b;
    public final u01 c;
    public final gw9 d;
    public final j01 e;
    public y74 f;
    public lw9 g;
    public boolean h;
    public boolean l;
    public float i = 1.0f;
    public final ArrayDeque j = new ArrayDeque();
    public long k = -1;
    public int m = -1;
    public final bv9 n = new bv9(this, (byte) 2);
    public boolean o = true;
    public long p = -1;
    public long q = -1;

    public mw9(int i, TLRPC.InputGroupCall inputGroupCall, int i2, gw9 gw9Var) {
        this.d = gw9Var;
        HandlerThread handlerThread = new HandlerThread("RtmpStreamPlayer");
        this.a = handlerThread;
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
        this.c = new u01(i, inputGroupCall, i2, true, new sf2(this, (byte) 6), new tj9(this, (byte) 14));
        this.e = new j01(this, false);
    }

    @Override
    public final void a(float f) {
        y74 y74Var = this.f;
        if (y74Var != null) {
            y74Var.c(new ek8(f));
        }
    }

    @Override
    public final void b(f01 f01Var) {
        int i;
        boolean z;
        cc3 cc3Var;
        dw6 dw6Var;
        cc3 cc3Var2;
        ws3 ws3Var;
        aw6 aw6Var;
        ArrayDeque arrayDeque = this.j;
        if (this.f != null) {
            byte[] bArr = f01Var.c;
            int i2 = f01Var.b;
            long j = f01Var.a;
            bd0 a = bd0.a(f01Var.d, bArr);
            if (a != null && (i = a.c) > 0) {
                byte[] bArr2 = f01Var.c;
                int i3 = a.b;
                q51 q51Var = new q51(Arrays.copyOfRange(bArr2, i3, i + i3));
                s38 s38Var = new s38(new ew9((byte) 0), (byte) 21);
                Object obj = new Object();
                rcf rcfVar = new rcf((byte) 17);
                Uri parse = Uri.parse("tgstream://part/" + j);
                iw6 iw6Var = iw6.g;
                wv6 wv6Var = new wv6();
                zv6 zv6Var = new zv6();
                List list = Collections.EMPTY_LIST;
                mr5 mr5Var = or5.b;
                de9 de9Var = de9.e;
                bw6 bw6Var = new bw6();
                ew6 ew6Var = ew6.d;
                if (zv6Var.b != null && zv6Var.a == null) {
                    z = false;
                } else {
                    z = true;
                }
                y1f.p(z);
                if (parse != null) {
                    if (zv6Var.a != null) {
                        aw6Var = new aw6(zv6Var);
                    } else {
                        aw6Var = null;
                    }
                    cc3Var = null;
                    dw6Var = new dw6(parse, null, aw6Var, null, list, null, de9Var, -9223372036854775807L);
                } else {
                    cc3Var = null;
                    dw6Var = null;
                }
                iw6 iw6Var2 = new iw6("", new xv6(wv6Var), dw6Var, new cw6(bw6Var), qw6.M, ew6Var);
                iw6Var2.b.getClass();
                iw6Var2.b.getClass();
                aw6 aw6Var2 = iw6Var2.b.c;
                if (aw6Var2 == null) {
                    ws3Var = ws3.u;
                } else {
                    synchronized (obj) {
                        if (!aw6Var2.equals(cc3Var)) {
                            cc3Var2 = u07.A(aw6Var2);
                        } else {
                            cc3Var2 = cc3Var;
                        }
                        cc3Var2.getClass();
                    }
                    ws3Var = cc3Var2;
                }
                x09 x09Var = new x09(iw6Var2, q51Var, s38Var, ws3Var, rcfVar, 1048576, null);
                if (i2 != this.m) {
                    StringBuilder sb = new StringBuilder("quality ");
                    et2.v(sb, this.m, " -> ", i2, " at ");
                    sb.append(j);
                    c(sb.toString());
                    this.m = i2;
                }
                boolean isEmpty = arrayDeque.isEmpty();
                y74 y74Var = this.f;
                y74Var.y1();
                List singletonList = Collections.singletonList(x09Var);
                y74Var.y1();
                y74Var.Q0(y74Var.p.size(), singletonList);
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
        if (r11.a) {
            zd4.b("[RtmpStream] ".concat(str));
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
    public final void e(pz0 pz0Var) {
        this.c.b(pz0Var);
    }

    @Override
    public final void f() {
        gw9 gw9Var = this.d;
        if (gw9Var != null) {
            gw9Var.onRejoinRequested();
        }
    }

    @Override
    public final long h() {
        return SystemClock.elapsedRealtime();
    }

    @Override
    public final vg i(c01 c01Var, b01 b01Var) {
        return this.c.a(c01Var, b01Var);
    }

    @Override
    public final xz0 j(Runnable runnable, long j) {
        fw9 fw9Var = new fw9(this, runnable, (byte) 0);
        this.b.postDelayed(fw9Var, Math.max(0L, j));
        return new wc8(this, fw9Var, (byte) 27);
    }

    public final void k(boolean z) {
        this.b.post(new b88((byte) 9, this, z));
    }

    public final void l(lw9 lw9Var, Runnable runnable) {
        if (!this.b.post(new sr9(this, lw9Var, runnable, (byte) 6)) && runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void g(long j, int i, long j2) {
    }
}
