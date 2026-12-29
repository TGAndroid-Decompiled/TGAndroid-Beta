package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
public final class p1a implements e11 {
    public final HandlerThread a;
    public final Handler b;
    public final b21 c;
    public final j1a d;
    public final p11 e;
    public fa4 f;
    public o1a g;
    public boolean h;
    public boolean l;
    public float i = 1.0f;
    public final ArrayDeque j = new ArrayDeque();
    public long k = -1;
    public int m = -1;
    public final k0a n = new k0a(this, (byte) 2);
    public boolean o = true;
    public long p = -1;
    public long q = -1;

    public p1a(int i, y6c y6cVar, int i2, j1a j1aVar) {
        this.d = j1aVar;
        HandlerThread handlerThread = new HandlerThread("RtmpStreamPlayer");
        this.a = handlerThread;
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
        this.c = new b21(i, y6cVar, i2, true, new jg2(this, (byte) 5), new o79(this, (byte) 22));
        this.e = new p11(this, false);
    }

    @Override
    public final void a(String str) {
        if (z21.a) {
            ug4.b("[RtmpStream] ".concat(str));
        }
    }

    @Override
    public final void b(float f) {
        fa4 fa4Var = this.f;
        if (fa4Var != null) {
            fa4Var.c(new rp8(f));
        }
    }

    @Override
    public final void c(l11 l11Var) {
        int i;
        boolean z;
        boolean z2;
        p07 p07Var;
        yji yjiVar;
        m07 m07Var;
        ArrayDeque arrayDeque = this.j;
        if (this.f != null) {
            byte[] bArr = l11Var.c;
            int i2 = l11Var.b;
            long j = l11Var.a;
            qe0 a = qe0.a(l11Var.d, bArr);
            if (a != null && (i = a.c) > 0) {
                byte[] bArr2 = l11Var.c;
                int i3 = a.b;
                y61 y61Var = new y61(Arrays.copyOfRange(bArr2, i3, i + i3));
                c18 c18Var = new c18(new yu9((byte) 8), (byte) 29);
                Object obj = new Object();
                d8i d8iVar = new d8i((byte) 18);
                Uri parse = Uri.parse("tgstream://part/" + j);
                u07 u07Var = u07.g;
                i07 i07Var = new i07();
                l07 l07Var = new l07();
                List list = Collections.EMPTY_LIST;
                yr4 yr4Var = fv5.b;
                gj9 gj9Var = gj9.e;
                n07 n07Var = new n07();
                q07 q07Var = q07.d;
                if (l07Var.b != null && l07Var.a == null) {
                    z = false;
                } else {
                    z = true;
                }
                wyh.q(z);
                fv3 fv3Var = null;
                if (parse != null) {
                    if (l07Var.a != null) {
                        m07Var = new m07(l07Var);
                    } else {
                        m07Var = null;
                    }
                    z2 = false;
                    p07Var = new p07(parse, null, m07Var, null, list, null, gj9Var, -9223372036854775807L);
                } else {
                    z2 = false;
                    p07Var = null;
                }
                u07 u07Var2 = new u07("", new j07(i07Var), p07Var, new o07(n07Var), c17.M, q07Var);
                u07Var2.b.getClass();
                boolean z3 = z2;
                u07Var2.b.getClass();
                m07 m07Var2 = u07Var2.b.c;
                if (m07Var2 == null) {
                    yjiVar = fv3.u;
                } else {
                    synchronized (obj) {
                        if (!m07Var2.equals(null)) {
                            fv3Var = cl2.j(m07Var2);
                        }
                        fv3Var.getClass();
                        yjiVar = fv3Var;
                    }
                }
                n69 n69Var = new n69(u07Var2, y61Var, c18Var, yjiVar, d8iVar, 1048576, null);
                if (i2 != this.m) {
                    StringBuilder sb = new StringBuilder("quality ");
                    eu2.w(sb, this.m, " -> ", i2, " at ");
                    sb.append(j);
                    a(sb.toString());
                    this.m = i2;
                }
                boolean isEmpty = arrayDeque.isEmpty();
                fa4 fa4Var = this.f;
                fa4Var.B1();
                List singletonList = Collections.singletonList(n69Var);
                fa4Var.B1();
                fa4Var.Q0(fa4Var.p.size(), singletonList);
                arrayDeque.addLast(Long.valueOf(j));
                long j2 = 0;
                if (isEmpty) {
                    long j3 = this.k;
                    if (j3 >= 0) {
                        j2 = Math.max(0L, j3 - j);
                    }
                    this.k = -1L;
                    this.f.k1(z3 ? 1 : 0, j2, z3);
                    this.f.a();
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
    public final void e(v01 v01Var) {
        this.c.b(v01Var);
    }

    @Override
    public final void f() {
        j1a j1aVar = this.d;
        if (j1aVar != null) {
            j1aVar.onRejoinRequested();
        }
    }

    @Override
    public final long h() {
        return SystemClock.elapsedRealtime();
    }

    @Override
    public final oi i(i11 i11Var, h11 h11Var) {
        return this.c.a(i11Var, h11Var);
    }

    @Override
    public final d11 j(Runnable runnable, long j) {
        i1a i1aVar = new i1a(this, runnable, (byte) 0);
        this.b.postDelayed(i1aVar, Math.max(0L, j));
        return new hv9(this, i1aVar, (byte) 2);
    }

    public final void k(boolean z) {
        this.b.post(new f18(this, z, (byte) 10));
    }

    public final void l(o1a o1aVar, Runnable runnable) {
        if (!this.b.post(new e49(this, o1aVar, runnable, (byte) 19)) && runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void g(long j, int i, long j2) {
    }
}
