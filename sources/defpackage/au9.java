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
public final class au9 implements nz0 {
    public final HandlerThread a;
    public final Handler b;
    public final j01 c;
    public final ut9 d;
    public final yz0 e;
    public b74 f;
    public zt9 g;
    public boolean h;
    public boolean l;
    public float i = 1.0f;
    public final ArrayDeque j = new ArrayDeque();
    public long k = -1;
    public int m = -1;
    public final rs9 n = new rs9(this, (byte) 2);
    public boolean o = true;
    public long p = -1;
    public long q = -1;

    public au9(int i, TLRPC.InputGroupCall inputGroupCall, int i2, ut9 ut9Var) {
        this.d = ut9Var;
        HandlerThread handlerThread = new HandlerThread("RtmpStreamPlayer");
        this.a = handlerThread;
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
        this.c = new j01(i, inputGroupCall, i2, true, new ye2(this, (byte) 6), new ud9(this, (byte) 15));
        this.e = new yz0(this, false);
    }

    @Override
    public final void a(float f) {
        b74 b74Var = this.f;
        if (b74Var != null) {
            b74Var.c(new qh8(f));
        }
    }

    @Override
    public final void b(uz0 uz0Var) {
        int i;
        boolean z;
        boolean z2;
        eu6 eu6Var;
        rlf rlfVar;
        bu6 bu6Var;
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
                t08 t08Var = new t08(new q09((byte) 19), (byte) 22);
                Object obj = new Object();
                w9f w9fVar = new w9f((byte) 17);
                Uri parse = Uri.parse("tgstream://part/" + j);
                ju6 ju6Var = ju6.g;
                xt6 xt6Var = new xt6();
                au6 au6Var = new au6();
                List list = Collections.EMPTY_LIST;
                mp5 mp5Var = op5.b;
                rb9 rb9Var = rb9.e;
                cu6 cu6Var = new cu6();
                fu6 fu6Var = fu6.d;
                if (au6Var.b != null && au6Var.a == null) {
                    z = false;
                } else {
                    z = true;
                }
                yye.p(z);
                zr3 zr3Var = null;
                if (parse != null) {
                    if (au6Var.a != null) {
                        bu6Var = new bu6(au6Var);
                    } else {
                        bu6Var = null;
                    }
                    z2 = false;
                    eu6Var = new eu6(parse, null, bu6Var, null, list, null, rb9Var, -9223372036854775807L);
                } else {
                    z2 = false;
                    eu6Var = null;
                }
                ju6 ju6Var2 = new ju6("", new yt6(xt6Var), eu6Var, new du6(cu6Var), ru6.M, fu6Var);
                ju6Var2.b.getClass();
                boolean z3 = z2;
                ju6Var2.b.getClass();
                bu6 bu6Var2 = ju6Var2.b.c;
                if (bu6Var2 == null) {
                    rlfVar = zr3.u;
                } else {
                    synchronized (obj) {
                        if (!bu6Var2.equals(null)) {
                            zr3Var = vy6.x(bu6Var2);
                        }
                        zr3Var.getClass();
                        rlfVar = zr3Var;
                    }
                }
                ky8 ky8Var = new ky8(ju6Var2, f51Var, t08Var, rlfVar, w9fVar, 1048576, null);
                if (i2 != this.m) {
                    StringBuilder sb = new StringBuilder("quality ");
                    ks2.w(sb, this.m, " -> ", i2, " at ");
                    sb.append(j);
                    c(sb.toString());
                    this.m = i2;
                }
                boolean isEmpty = arrayDeque.isEmpty();
                b74 b74Var = this.f;
                b74Var.y1();
                List singletonList = Collections.singletonList(ky8Var);
                b74Var.y1();
                b74Var.Q0(b74Var.p.size(), singletonList);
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
        if (g11.a) {
            yc4.b("[RtmpStream] ".concat(str));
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
        ut9 ut9Var = this.d;
        if (ut9Var != null) {
            ut9Var.onRejoinRequested();
        }
    }

    @Override
    public final long h() {
        return SystemClock.elapsedRealtime();
    }

    @Override
    public final vg i(rz0 rz0Var, qz0 qz0Var) {
        return this.c.a(rz0Var, qz0Var);
    }

    @Override
    public final mz0 j(Runnable runnable, long j) {
        tt9 tt9Var = new tt9(this, runnable, (byte) 0);
        this.b.postDelayed(tt9Var, Math.max(0L, j));
        return new ka8(this, tt9Var, (byte) 27);
    }

    public final void k(boolean z) {
        this.b.post(new q58((byte) 9, this, z));
    }

    public final void l(zt9 zt9Var, Runnable runnable) {
        if (!this.b.post(new hp9(this, zt9Var, runnable, (byte) 6)) && runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void g(long j, int i, long j2) {
    }
}
