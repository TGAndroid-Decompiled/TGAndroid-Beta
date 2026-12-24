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
public final class k2a implements s01 {
    public final HandlerThread a;
    public final Handler b;
    public final o11 c;
    public final e2a d;
    public final d11 e;
    public o94 f;
    public j2a g;
    public boolean h;
    public boolean l;
    public float i = 1.0f;
    public final ArrayDeque j = new ArrayDeque();
    public long k = -1;
    public int m = -1;
    public final b1a n = new b1a(this, (byte) 2);
    public boolean o = true;
    public long p = -1;
    public long q = -1;

    public k2a(int i, TLRPC.InputGroupCall inputGroupCall, int i2, e2a e2aVar) {
        this.d = e2aVar;
        HandlerThread handlerThread = new HandlerThread("RtmpStreamPlayer");
        this.a = handlerThread;
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
        this.c = new o11(i, inputGroupCall, i2, true, new wg2(this, (byte) 6), new gh9(this, (byte) 17));
        this.e = new d11(this, false);
    }

    @Override
    public final void a(String str) {
        if (l21.a) {
            zf4.b("[RtmpStream] ".concat(str));
        }
    }

    @Override
    public final void b(float f) {
        o94 o94Var = this.f;
        if (o94Var != null) {
            o94Var.b(new bq8(f));
        }
    }

    @Override
    public final void c(z01 z01Var) {
        int i;
        boolean z;
        boolean z2;
        k07 k07Var;
        gxf gxfVar;
        h07 h07Var;
        ArrayDeque arrayDeque = this.j;
        if (this.f != null) {
            byte[] bArr = z01Var.c;
            int i2 = z01Var.b;
            long j = z01Var.a;
            ae0 a = ae0.a(z01Var.d, bArr);
            if (a != null && (i = a.c) > 0) {
                byte[] bArr2 = z01Var.c;
                int i3 = a.b;
                n61 n61Var = new n61(Arrays.copyOfRange(bArr2, i3, i + i3));
                e78 e78Var = new e78(new d0a((byte) 4), (byte) 24);
                Object obj = new Object();
                llf llfVar = new llf((byte) 17);
                Uri parse = Uri.parse("tgstream://part/" + j);
                p07 p07Var = p07.g;
                d07 d07Var = new d07();
                g07 g07Var = new g07();
                List list = Collections.EMPTY_LIST;
                jv5 jv5Var = lv5.b;
                gk9 gk9Var = gk9.e;
                i07 i07Var = new i07();
                l07 l07Var = l07.d;
                if (g07Var.b != null && g07Var.a == null) {
                    z = false;
                } else {
                    z = true;
                }
                vaf.p(z);
                qu3 qu3Var = null;
                if (parse != null) {
                    if (g07Var.a != null) {
                        h07Var = new h07(g07Var);
                    } else {
                        h07Var = null;
                    }
                    z2 = false;
                    k07Var = new k07(parse, null, h07Var, null, list, null, gk9Var, -9223372036854775807L);
                } else {
                    z2 = false;
                    k07Var = null;
                }
                p07 p07Var2 = new p07("", new e07(d07Var), k07Var, new j07(i07Var), x07.M, l07Var);
                p07Var2.b.getClass();
                boolean z3 = z2;
                p07Var2.b.getClass();
                h07 h07Var2 = p07Var2.b.c;
                if (h07Var2 == null) {
                    gxfVar = qu3.u;
                } else {
                    synchronized (obj) {
                        if (!h07Var2.equals(null)) {
                            qu3Var = b57.x(h07Var2);
                        }
                        qu3Var.getClass();
                        gxfVar = qu3Var;
                    }
                }
                g79 g79Var = new g79(p07Var2, n61Var, e78Var, gxfVar, llfVar, 1048576, null);
                if (i2 != this.m) {
                    StringBuilder sb = new StringBuilder("quality ");
                    xu2.v(sb, this.m, " -> ", i2, " at ");
                    sb.append(j);
                    a(sb.toString());
                    this.m = i2;
                }
                boolean isEmpty = arrayDeque.isEmpty();
                o94 o94Var = this.f;
                o94Var.y1();
                List singletonList = Collections.singletonList(g79Var);
                o94Var.y1();
                o94Var.Q0(o94Var.p.size(), singletonList);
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
    public final void e(j01 j01Var) {
        this.c.b(j01Var);
    }

    @Override
    public final void f() {
        e2a e2aVar = this.d;
        if (e2aVar != null) {
            e2aVar.onRejoinRequested();
        }
    }

    @Override
    public final long h() {
        return SystemClock.elapsedRealtime();
    }

    @Override
    public final qh i(w01 w01Var, v01 v01Var) {
        return this.c.a(w01Var, v01Var);
    }

    @Override
    public final r01 j(Runnable runnable, long j) {
        d2a d2aVar = new d2a(this, runnable, (byte) 0);
        this.b.postDelayed(d2aVar, Math.max(0L, j));
        return new if8(this, d2aVar, (byte) 29);
    }

    public final void k(boolean z) {
        this.b.post(new n68((byte) 10, this, z));
    }

    public final void l(j2a j2aVar, Runnable runnable) {
        if (!this.b.post(new za9(this, j2aVar, runnable, (byte) 16)) && runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void g(long j, int i, long j2) {
    }
}
