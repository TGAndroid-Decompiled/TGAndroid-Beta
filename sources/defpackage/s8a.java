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
public final class s8a implements j21 {
    public final HandlerThread a;
    public final Handler b;
    public final g31 c;
    public final m8a d;
    public final u21 e;
    public yd4 f;
    public r8a g;
    public boolean h;
    public boolean l;
    public float i = 1.0f;
    public final ArrayDeque j = new ArrayDeque();
    public long k = -1;
    public int m = -1;
    public final i7a n = new i7a(this, (byte) 2);
    public boolean o = true;
    public long p = -1;
    public long q = -1;

    public s8a(int i, TLRPC.InputGroupCall inputGroupCall, int i2, m8a m8aVar) {
        this.d = m8aVar;
        HandlerThread handlerThread = new HandlerThread("RtmpStreamPlayer");
        this.a = handlerThread;
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
        this.c = new g31(i, inputGroupCall, i2, true, new bj2(this, (byte) 5), new zj9(this, (byte) 18));
        this.e = new u21(this, false);
    }

    @Override
    public final void a(String str) {
        if (e41.a) {
            rk4.b("[RtmpStream] ".concat(str));
        }
    }

    @Override
    public final void b(float f) {
        yd4 yd4Var = this.f;
        if (yd4Var != null) {
            yd4Var.b(new ov8(f));
        }
    }

    @Override
    public final void c(q21 q21Var) {
        int i;
        boolean z;
        boolean z2;
        y57 y57Var;
        ntf ntfVar;
        v57 v57Var;
        ArrayDeque arrayDeque = this.j;
        if (this.f != null) {
            byte[] bArr = q21Var.c;
            int i2 = q21Var.b;
            long j = q21Var.a;
            lf0 a = lf0.a(q21Var.d, bArr);
            if (a != null && (i = a.c) > 0) {
                byte[] bArr2 = q21Var.c;
                int i3 = a.b;
                f81 f81Var = new f81(Arrays.copyOfRange(bArr2, i3, i + i3));
                dc8 dc8Var = new dc8(new ou9((byte) 9), (byte) 25);
                Object obj = new Object();
                ?? obj2 = new Object();
                Uri parse = Uri.parse("tgstream://part/" + j);
                d67 d67Var = d67.g;
                r57 r57Var = new r57();
                u57 u57Var = new u57();
                List list = Collections.EMPTY_LIST;
                zv4 zv4Var = x06.b;
                zp9 zp9Var = zp9.e;
                w57 w57Var = new w57();
                z57 z57Var = z57.d;
                if (u57Var.b != null && u57Var.a == null) {
                    z = false;
                } else {
                    z = true;
                }
                tjf.q(z);
                jy3 jy3Var = null;
                if (parse != null) {
                    if (u57Var.a != null) {
                        v57Var = new v57(u57Var);
                    } else {
                        v57Var = null;
                    }
                    z2 = false;
                    y57Var = new y57(parse, null, v57Var, null, list, null, zp9Var, -9223372036854775807L);
                } else {
                    z2 = false;
                    y57Var = null;
                }
                d67 d67Var2 = new d67("", new s57(r57Var), y57Var, new x57(w57Var), l67.M, z57Var);
                d67Var2.b.getClass();
                boolean z3 = z2;
                d67Var2.b.getClass();
                v57 v57Var2 = d67Var2.b.c;
                if (v57Var2 == null) {
                    ntfVar = jy3.u;
                } else {
                    synchronized (obj) {
                        if (!v57Var2.equals(null)) {
                            jy3Var = z63.j(v57Var2);
                        }
                        jy3Var.getClass();
                        ntfVar = jy3Var;
                    }
                }
                wc9 wc9Var = new wc9(d67Var2, f81Var, dc8Var, ntfVar, obj2, 1048576, null);
                if (i2 != this.m) {
                    StringBuilder sb = new StringBuilder("quality ");
                    yw2.w(sb, this.m, " -> ", i2, " at ");
                    sb.append(j);
                    a(sb.toString());
                    this.m = i2;
                }
                boolean isEmpty = arrayDeque.isEmpty();
                yd4 yd4Var = this.f;
                yd4Var.B1();
                List singletonList = Collections.singletonList(wc9Var);
                yd4Var.B1();
                yd4Var.Q0(yd4Var.p.size(), singletonList);
                arrayDeque.addLast(Long.valueOf(j));
                long j2 = 0;
                if (isEmpty) {
                    long j3 = this.k;
                    if (j3 >= 0) {
                        j2 = Math.max(0L, j3 - j);
                    }
                    this.k = -1L;
                    this.f.k1(z3 ? 1 : 0, j2, z3);
                    this.f.d();
                    return;
                } else if (this.l) {
                    this.l = z3;
                    this.f.k1(arrayDeque.size() - 1, 0L, z3);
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
    public final void e(a21 a21Var) {
        this.c.b(a21Var);
    }

    @Override
    public final void f() {
        m8a m8aVar = this.d;
        if (m8aVar != null) {
            m8aVar.onRejoinRequested();
        }
    }

    @Override
    public final long h() {
        return SystemClock.elapsedRealtime();
    }

    @Override
    public final ri i(n21 n21Var, m21 m21Var) {
        return this.c.a(n21Var, m21Var);
    }

    @Override
    public final i21 j(Runnable runnable, long j) {
        k8a k8aVar = new k8a(this, runnable, (byte) 0);
        this.b.postDelayed(k8aVar, Math.max(0L, j));
        return new l8a(this, k8aVar, (byte) 0);
    }

    public final void k(boolean z) {
        this.b.post(new mj8((byte) 8, this, z));
    }

    public final void l(r8a r8aVar, Runnable runnable) {
        if (!this.b.post(new ig9(this, r8aVar, runnable, (byte) 17)) && runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void g(long j, int i, long j2) {
    }
}
