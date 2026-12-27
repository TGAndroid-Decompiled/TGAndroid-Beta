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
public final class l9a implements f21 {
    public final HandlerThread a;
    public final Handler b;
    public final c31 c;
    public final e9a d;
    public final q21 e;
    public td4 f;
    public k9a g;
    public boolean h;
    public boolean l;
    public float i = 1.0f;
    public final ArrayDeque j = new ArrayDeque();
    public long k = -1;
    public int m = -1;
    public final b8a n = new b8a(this, (byte) 2);
    public boolean o = true;
    public long p = -1;
    public long q = -1;

    public l9a(int i, TLRPC.InputGroupCall inputGroupCall, int i2, e9a e9aVar) {
        this.d = e9aVar;
        HandlerThread handlerThread = new HandlerThread("RtmpStreamPlayer");
        this.a = handlerThread;
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
        this.c = new c31(i, inputGroupCall, i2, true, new ui2(this, (byte) 5), new ui9(this, (byte) 20));
        this.e = new q21(this, false);
    }

    @Override
    public final void a(String str) {
        if (a41.a) {
            mk4.b("[RtmpStream] ".concat(str));
        }
    }

    @Override
    public final void b(float f) {
        td4 td4Var = this.f;
        if (td4Var != null) {
            td4Var.a(new jw8(f));
        }
    }

    @Override
    public final void c(m21 m21Var) {
        int i;
        boolean z;
        boolean z2;
        g67 g67Var;
        ceh cehVar;
        d67 d67Var;
        ArrayDeque arrayDeque = this.j;
        if (this.f != null) {
            byte[] bArr = m21Var.c;
            int i2 = m21Var.b;
            long j = m21Var.a;
            jf0 a = jf0.a(m21Var.d, bArr);
            if (a != null && (i = a.c) > 0) {
                byte[] bArr2 = m21Var.c;
                int i3 = a.b;
                b81 b81Var = new b81(Arrays.copyOfRange(bArr2, i3, i + i3));
                ha8 ha8Var = new ha8(new jv9((byte) 9), (byte) 27);
                Object obj = new Object();
                ?? obj2 = new Object();
                Uri parse = Uri.parse("tgstream://part/" + j);
                l67 l67Var = l67.g;
                z57 z57Var = new z57();
                c67 c67Var = new c67();
                List list = Collections.EMPTY_LIST;
                vv4 vv4Var = t06.b;
                tq9 tq9Var = tq9.e;
                e67 e67Var = new e67();
                h67 h67Var = h67.d;
                if (c67Var.b != null && c67Var.a == null) {
                    z = false;
                } else {
                    z = true;
                }
                i4h.q(z);
                fy3 fy3Var = null;
                if (parse != null) {
                    if (c67Var.a != null) {
                        d67Var = new d67(c67Var);
                    } else {
                        d67Var = null;
                    }
                    z2 = false;
                    g67Var = new g67(parse, null, d67Var, null, list, null, tq9Var, -9223372036854775807L);
                } else {
                    z2 = false;
                    g67Var = null;
                }
                l67 l67Var2 = new l67("", new a67(z57Var), g67Var, new f67(e67Var), t67.M, h67Var);
                l67Var2.b.getClass();
                boolean z3 = z2;
                l67Var2.b.getClass();
                d67 d67Var2 = l67Var2.b.c;
                if (d67Var2 == null) {
                    cehVar = fy3.u;
                } else {
                    synchronized (obj) {
                        if (!d67Var2.equals(null)) {
                            fy3Var = t63.j(d67Var2);
                        }
                        fy3Var.getClass();
                        cehVar = fy3Var;
                    }
                }
                sd9 sd9Var = new sd9(l67Var2, b81Var, ha8Var, cehVar, obj2, 1048576, null);
                if (i2 != this.m) {
                    StringBuilder sb = new StringBuilder("quality ");
                    sw2.w(sb, this.m, " -> ", i2, " at ");
                    sb.append(j);
                    a(sb.toString());
                    this.m = i2;
                }
                boolean isEmpty = arrayDeque.isEmpty();
                td4 td4Var = this.f;
                td4Var.B1();
                List singletonList = Collections.singletonList(sd9Var);
                td4Var.B1();
                td4Var.Q0(td4Var.p.size(), singletonList);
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
    public final void e(w11 w11Var) {
        this.c.b(w11Var);
    }

    @Override
    public final void f() {
        e9a e9aVar = this.d;
        if (e9aVar != null) {
            e9aVar.onRejoinRequested();
        }
    }

    @Override
    public final long h() {
        return SystemClock.elapsedRealtime();
    }

    @Override
    public final qi i(j21 j21Var, i21 i21Var) {
        return this.c.a(j21Var, i21Var);
    }

    @Override
    public final e21 j(Runnable runnable, long j) {
        d9a d9aVar = new d9a(this, runnable, (byte) 0);
        this.b.postDelayed(d9aVar, Math.max(0L, j));
        return new m6a(this, d9aVar, (byte) 1);
    }

    public final void k(boolean z) {
        this.b.post(new vc8((byte) 9, this, z));
    }

    public final void l(k9a k9aVar, Runnable runnable) {
        if (!this.b.post(new zc9(this, k9aVar, runnable, (byte) 18)) && runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void g(long j, int i, long j2) {
    }
}
