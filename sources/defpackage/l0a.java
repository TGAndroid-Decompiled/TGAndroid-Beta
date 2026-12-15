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
public final class l0a implements v01 {
    public final HandlerThread a;
    public final Handler b;
    public final r11 c;
    public final f0a d;
    public final g11 e;
    public o94 f;
    public k0a g;
    public boolean h;
    public boolean l;
    public float i = 1.0f;
    public final ArrayDeque j = new ArrayDeque();
    public long k = -1;
    public int m = -1;
    public final cz9 n = new cz9(this, (byte) 2);
    public boolean o = true;
    public long p = -1;
    public long q = -1;

    public l0a(int i, TLRPC.InputGroupCall inputGroupCall, int i2, f0a f0aVar) {
        this.d = f0aVar;
        HandlerThread handlerThread = new HandlerThread("RtmpStreamPlayer");
        this.a = handlerThread;
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
        this.c = new r11(i, inputGroupCall, i2, true, new wg2(this, (byte) 6), new qn9(this, (byte) 14));
        this.e = new g11(this, false);
    }

    @Override
    public final void a(String str) {
        if (o21.a) {
            zf4.b("[RtmpStream] ".concat(str));
        }
    }

    @Override
    public final void b(float f) {
        o94 o94Var = this.f;
        if (o94Var != null) {
            o94Var.b(new fo8(f));
        }
    }

    @Override
    public final void c(c11 c11Var) {
        int i;
        boolean z;
        boolean z2;
        cz6 cz6Var;
        ktf ktfVar;
        zy6 zy6Var;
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
                u78 u78Var = new u78(new dy9((byte) 4), (byte) 21);
                Object obj = new Object();
                ohf ohfVar = new ohf((byte) 17);
                Uri parse = Uri.parse("tgstream://part/" + j);
                hz6 hz6Var = hz6.g;
                vy6 vy6Var = new vy6();
                yy6 yy6Var = new yy6();
                List list = Collections.EMPTY_LIST;
                uu5 uu5Var = wu5.b;
                fi9 fi9Var = fi9.e;
                az6 az6Var = new az6();
                dz6 dz6Var = dz6.d;
                if (yy6Var.b != null && yy6Var.a == null) {
                    z = false;
                } else {
                    z = true;
                }
                a7f.p(z);
                mu3 mu3Var = null;
                if (parse != null) {
                    if (yy6Var.a != null) {
                        zy6Var = new zy6(yy6Var);
                    } else {
                        zy6Var = null;
                    }
                    z2 = false;
                    cz6Var = new cz6(parse, null, zy6Var, null, list, null, fi9Var, -9223372036854775807L);
                } else {
                    z2 = false;
                    cz6Var = null;
                }
                hz6 hz6Var2 = new hz6("", new wy6(vy6Var), cz6Var, new bz6(az6Var), pz6.M, dz6Var);
                hz6Var2.b.getClass();
                boolean z3 = z2;
                hz6Var2.b.getClass();
                zy6 zy6Var2 = hz6Var2.b.c;
                if (zy6Var2 == null) {
                    ktfVar = mu3.u;
                } else {
                    synchronized (obj) {
                        if (!zy6Var2.equals(null)) {
                            mu3Var = s37.y(zy6Var2);
                        }
                        mu3Var.getClass();
                        ktfVar = mu3Var;
                    }
                }
                g59 g59Var = new g59(hz6Var2, q61Var, u78Var, ktfVar, ohfVar, 1048576, null);
                if (i2 != this.m) {
                    StringBuilder sb = new StringBuilder("quality ");
                    zu2.v(sb, this.m, " -> ", i2, " at ");
                    sb.append(j);
                    a(sb.toString());
                    this.m = i2;
                }
                boolean isEmpty = arrayDeque.isEmpty();
                o94 o94Var = this.f;
                o94Var.y1();
                List singletonList = Collections.singletonList(g59Var);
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
    public final void e(m01 m01Var) {
        this.c.b(m01Var);
    }

    @Override
    public final void f() {
        f0a f0aVar = this.d;
        if (f0aVar != null) {
            f0aVar.onRejoinRequested();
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
        e0a e0aVar = new e0a(this, runnable, (byte) 0);
        this.b.postDelayed(e0aVar, Math.max(0L, j));
        return new me8(this, e0aVar, (byte) 28);
    }

    public final void k(boolean z) {
        this.b.post(new ec8((byte) 9, this, z));
    }

    public final void l(k0a k0aVar, Runnable runnable) {
        if (!this.b.post(new aq9(this, k0aVar, runnable, (byte) 10)) && runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void g(long j, int i, long j2) {
    }
}
