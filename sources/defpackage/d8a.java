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
public final class d8a implements l11 {
    public final HandlerThread a;
    public final Handler b;
    public final h21 c;
    public final x7a d;
    public final w11 e;
    public vc4 f;
    public c8a g;
    public boolean h;
    public boolean l;
    public float i = 1.0f;
    public final ArrayDeque j = new ArrayDeque();
    public long k = -1;
    public int m = -1;
    public final u6a n = new u6a(this, (byte) 2);
    public boolean o = true;
    public long p = -1;
    public long q = -1;

    public d8a(int i, TLRPC.InputGroupCall inputGroupCall, int i2, x7a x7aVar) {
        this.d = x7aVar;
        HandlerThread handlerThread = new HandlerThread("RtmpStreamPlayer");
        this.a = handlerThread;
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
        this.c = new h21(i, inputGroupCall, i2, true, new zh2(this, (byte) 5), new dp9(this, (byte) 16));
        this.e = new w11(this, false);
    }

    @Override
    public final void a(String str) {
        if (g31.a) {
            pj4.b("[RtmpStream] ".concat(str));
        }
    }

    @Override
    public final void b(float f) {
        vc4 vc4Var = this.f;
        if (vc4Var != null) {
            vc4Var.b(new bv8(f));
        }
    }

    @Override
    public final void c(s11 s11Var) {
        int i;
        boolean z;
        boolean z2;
        b57 b57Var;
        jsf jsfVar;
        y47 y47Var;
        ArrayDeque arrayDeque = this.j;
        if (this.f != null) {
            byte[] bArr = s11Var.c;
            int i2 = s11Var.b;
            long j = s11Var.a;
            le0 a = le0.a(s11Var.d, bArr);
            if (a != null && (i = a.c) > 0) {
                byte[] bArr2 = s11Var.c;
                int i3 = a.b;
                h71 h71Var = new h71(Arrays.copyOfRange(bArr2, i3, i + i3));
                td8 td8Var = new td8(new xt9((byte) 9), (byte) 23);
                Object obj = new Object();
                ?? obj2 = new Object();
                Uri parse = Uri.parse("tgstream://part/" + j);
                g57 g57Var = g57.g;
                u47 u47Var = new u47();
                x47 x47Var = new x47();
                List list = Collections.EMPTY_LIST;
                xu4 xu4Var = uz5.b;
                hp9 hp9Var = hp9.e;
                z47 z47Var = new z47();
                c57 c57Var = c57.d;
                if (x47Var.b != null && x47Var.a == null) {
                    z = false;
                } else {
                    z = true;
                }
                nif.q(z);
                dx3 dx3Var = null;
                if (parse != null) {
                    if (x47Var.a != null) {
                        y47Var = new y47(x47Var);
                    } else {
                        y47Var = null;
                    }
                    z2 = false;
                    b57Var = new b57(parse, null, y47Var, null, list, null, hp9Var, -9223372036854775807L);
                } else {
                    z2 = false;
                    b57Var = null;
                }
                g57 g57Var2 = new g57("", new v47(u47Var), b57Var, new a57(z47Var), o57.M, c57Var);
                g57Var2.b.getClass();
                boolean z3 = z2;
                g57Var2.b.getClass();
                y47 y47Var2 = g57Var2.b.c;
                if (y47Var2 == null) {
                    jsfVar = dx3.u;
                } else {
                    synchronized (obj) {
                        if (!y47Var2.equals(null)) {
                            dx3Var = re3.l(y47Var2);
                        }
                        dx3Var.getClass();
                        jsfVar = dx3Var;
                    }
                }
                ec9 ec9Var = new ec9(g57Var2, h71Var, td8Var, jsfVar, obj2, 1048576, null);
                if (i2 != this.m) {
                    StringBuilder sb = new StringBuilder("quality ");
                    xv2.w(sb, this.m, " -> ", i2, " at ");
                    sb.append(j);
                    a(sb.toString());
                    this.m = i2;
                }
                boolean isEmpty = arrayDeque.isEmpty();
                vc4 vc4Var = this.f;
                vc4Var.B1();
                List singletonList = Collections.singletonList(ec9Var);
                vc4Var.B1();
                vc4Var.Q0(vc4Var.p.size(), singletonList);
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
    public final void e(c11 c11Var) {
        this.c.b(c11Var);
    }

    @Override
    public final void f() {
        x7a x7aVar = this.d;
        if (x7aVar != null) {
            x7aVar.onRejoinRequested();
        }
    }

    @Override
    public final long h() {
        return SystemClock.elapsedRealtime();
    }

    @Override
    public final rh i(p11 p11Var, o11 o11Var) {
        return this.c.a(p11Var, o11Var);
    }

    @Override
    public final k11 j(Runnable runnable, long j) {
        w7a w7aVar = new w7a(this, runnable, (byte) 0);
        this.b.postDelayed(w7aVar, Math.max(0L, j));
        return new kk8(this, w7aVar, (byte) 29);
    }

    public final void k(boolean z) {
        this.b.post(new lb8((byte) 9, this, z));
    }

    public final void l(c8a c8aVar, Runnable runnable) {
        if (!this.b.post(new es9(this, c8aVar, runnable, (byte) 13)) && runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void g(long j, int i, long j2) {
    }
}
