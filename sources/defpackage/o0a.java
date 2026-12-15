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
public final class o0a implements v01 {
    public final HandlerThread a;
    public final Handler b;
    public final r11 c;
    public final i0a d;
    public final g11 e;
    public q94 f;
    public n0a g;
    public boolean h;
    public boolean l;
    public float i = 1.0f;
    public final ArrayDeque j = new ArrayDeque();
    public long k = -1;
    public int m = -1;
    public final fz9 n = new fz9(this, (byte) 2);
    public boolean o = true;
    public long p = -1;
    public long q = -1;

    public o0a(int i, TLRPC.InputGroupCall inputGroupCall, int i2, i0a i0aVar) {
        this.d = i0aVar;
        HandlerThread handlerThread = new HandlerThread("RtmpStreamPlayer");
        this.a = handlerThread;
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
        this.c = new r11(i, inputGroupCall, i2, true, new wg2(this, (byte) 6), new tn9(this, (byte) 14));
        this.e = new g11(this, false);
    }

    @Override
    public final void a(String str) {
        if (o21.a) {
            bg4.b("[RtmpStream] ".concat(str));
        }
    }

    @Override
    public final void b(float f) {
        q94 q94Var = this.f;
        if (q94Var != null) {
            q94Var.b(new io8(f));
        }
    }

    @Override
    public final void c(c11 c11Var) {
        int i;
        boolean z;
        boolean z2;
        fz6 fz6Var;
        utf utfVar;
        cz6 cz6Var;
        ArrayDeque arrayDeque = this.j;
        if (this.f != null) {
            byte[] bArr = c11Var.c;
            int i2 = c11Var.b;
            long j = c11Var.a;
            ae0 a = ae0.a(c11Var.d, bArr);
            if (a != null && (i = a.c) > 0) {
                byte[] bArr2 = c11Var.c;
                int i3 = a.b;
                q61 q61Var = new q61(Arrays.copyOfRange(bArr2, i3, i + i3));
                x78 x78Var = new x78(new gy9((byte) 4), (byte) 21);
                Object obj = new Object();
                yhf yhfVar = new yhf((byte) 17);
                Uri parse = Uri.parse("tgstream://part/" + j);
                kz6 kz6Var = kz6.g;
                yy6 yy6Var = new yy6();
                bz6 bz6Var = new bz6();
                List list = Collections.EMPTY_LIST;
                wu5 wu5Var = yu5.b;
                ii9 ii9Var = ii9.e;
                dz6 dz6Var = new dz6();
                gz6 gz6Var = gz6.d;
                if (bz6Var.b != null && bz6Var.a == null) {
                    z = false;
                } else {
                    z = true;
                }
                k7f.p(z);
                ou3 ou3Var = null;
                if (parse != null) {
                    if (bz6Var.a != null) {
                        cz6Var = new cz6(bz6Var);
                    } else {
                        cz6Var = null;
                    }
                    z2 = false;
                    fz6Var = new fz6(parse, null, cz6Var, null, list, null, ii9Var, -9223372036854775807L);
                } else {
                    z2 = false;
                    fz6Var = null;
                }
                kz6 kz6Var2 = new kz6("", new zy6(yy6Var), fz6Var, new ez6(dz6Var), sz6.M, gz6Var);
                kz6Var2.b.getClass();
                boolean z3 = z2;
                kz6Var2.b.getClass();
                cz6 cz6Var2 = kz6Var2.b.c;
                if (cz6Var2 == null) {
                    utfVar = ou3.u;
                } else {
                    synchronized (obj) {
                        if (!cz6Var2.equals(null)) {
                            ou3Var = v37.x(cz6Var2);
                        }
                        ou3Var.getClass();
                        utfVar = ou3Var;
                    }
                }
                j59 j59Var = new j59(kz6Var2, q61Var, x78Var, utfVar, yhfVar, 1048576, null);
                if (i2 != this.m) {
                    StringBuilder sb = new StringBuilder("quality ");
                    zu2.v(sb, this.m, " -> ", i2, " at ");
                    sb.append(j);
                    a(sb.toString());
                    this.m = i2;
                }
                boolean isEmpty = arrayDeque.isEmpty();
                q94 q94Var = this.f;
                q94Var.y1();
                List singletonList = Collections.singletonList(j59Var);
                q94Var.y1();
                q94Var.Q0(q94Var.p.size(), singletonList);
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
    public final void e(m01 m01Var) {
        this.c.b(m01Var);
    }

    @Override
    public final void f() {
        i0a i0aVar = this.d;
        if (i0aVar != null) {
            i0aVar.onRejoinRequested();
        }
    }

    @Override
    public final long h() {
        return SystemClock.elapsedRealtime();
    }

    @Override
    public final qh i(z01 z01Var, y01 y01Var) {
        return this.c.a(z01Var, y01Var);
    }

    @Override
    public final u01 j(Runnable runnable, long j) {
        h0a h0aVar = new h0a(this, runnable, (byte) 0);
        this.b.postDelayed(h0aVar, Math.max(0L, j));
        return new pe8(this, h0aVar, (byte) 28);
    }

    public final void k(boolean z) {
        this.b.post(new hc8((byte) 9, this, z));
    }

    public final void l(n0a n0aVar, Runnable runnable) {
        if (!this.b.post(new eq9(this, n0aVar, runnable, (byte) 10)) && runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void g(long j, int i, long j2) {
    }
}
