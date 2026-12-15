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
public final class p0a implements v01 {
    public final HandlerThread a;
    public final Handler b;
    public final r11 c;
    public final j0a d;
    public final g11 e;
    public r94 f;
    public o0a g;
    public boolean h;
    public boolean l;
    public float i = 1.0f;
    public final ArrayDeque j = new ArrayDeque();
    public long k = -1;
    public int m = -1;
    public final gz9 n = new gz9(this, (byte) 2);
    public boolean o = true;
    public long p = -1;
    public long q = -1;

    public p0a(int i, TLRPC.InputGroupCall inputGroupCall, int i2, j0a j0aVar) {
        this.d = j0aVar;
        HandlerThread handlerThread = new HandlerThread("RtmpStreamPlayer");
        this.a = handlerThread;
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
        this.c = new r11(i, inputGroupCall, i2, true, new wg2(this, (byte) 6), new un9(this, (byte) 14));
        this.e = new g11(this, false);
    }

    @Override
    public final void a(String str) {
        if (o21.a) {
            cg4.b("[RtmpStream] ".concat(str));
        }
    }

    @Override
    public final void b(float f) {
        r94 r94Var = this.f;
        if (r94Var != null) {
            r94Var.b(new jo8(f));
        }
    }

    @Override
    public final void c(c11 c11Var) {
        int i;
        boolean z;
        boolean z2;
        gz6 gz6Var;
        wtf wtfVar;
        dz6 dz6Var;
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
                y78 y78Var = new y78(new hy9((byte) 4), (byte) 21);
                Object obj = new Object();
                aif aifVar = new aif((byte) 17);
                Uri parse = Uri.parse("tgstream://part/" + j);
                lz6 lz6Var = lz6.g;
                zy6 zy6Var = new zy6();
                cz6 cz6Var = new cz6();
                List list = Collections.EMPTY_LIST;
                xu5 xu5Var = zu5.b;
                ji9 ji9Var = ji9.e;
                ez6 ez6Var = new ez6();
                hz6 hz6Var = hz6.d;
                if (cz6Var.b != null && cz6Var.a == null) {
                    z = false;
                } else {
                    z = true;
                }
                m7f.p(z);
                pu3 pu3Var = null;
                if (parse != null) {
                    if (cz6Var.a != null) {
                        dz6Var = new dz6(cz6Var);
                    } else {
                        dz6Var = null;
                    }
                    z2 = false;
                    gz6Var = new gz6(parse, null, dz6Var, null, list, null, ji9Var, -9223372036854775807L);
                } else {
                    z2 = false;
                    gz6Var = null;
                }
                lz6 lz6Var2 = new lz6("", new az6(zy6Var), gz6Var, new fz6(ez6Var), tz6.M, hz6Var);
                lz6Var2.b.getClass();
                boolean z3 = z2;
                lz6Var2.b.getClass();
                dz6 dz6Var2 = lz6Var2.b.c;
                if (dz6Var2 == null) {
                    wtfVar = pu3.u;
                } else {
                    synchronized (obj) {
                        if (!dz6Var2.equals(null)) {
                            pu3Var = w37.x(dz6Var2);
                        }
                        pu3Var.getClass();
                        wtfVar = pu3Var;
                    }
                }
                k59 k59Var = new k59(lz6Var2, q61Var, y78Var, wtfVar, aifVar, 1048576, null);
                if (i2 != this.m) {
                    StringBuilder sb = new StringBuilder("quality ");
                    zu2.v(sb, this.m, " -> ", i2, " at ");
                    sb.append(j);
                    a(sb.toString());
                    this.m = i2;
                }
                boolean isEmpty = arrayDeque.isEmpty();
                r94 r94Var = this.f;
                r94Var.y1();
                List singletonList = Collections.singletonList(k59Var);
                r94Var.y1();
                r94Var.Q0(r94Var.p.size(), singletonList);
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
        j0a j0aVar = this.d;
        if (j0aVar != null) {
            j0aVar.onRejoinRequested();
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
        i0a i0aVar = new i0a(this, runnable, (byte) 0);
        this.b.postDelayed(i0aVar, Math.max(0L, j));
        return new qe8(this, i0aVar, (byte) 28);
    }

    public final void k(boolean z) {
        this.b.post(new ic8((byte) 9, this, z));
    }

    public final void l(o0a o0aVar, Runnable runnable) {
        if (!this.b.post(new fq9(this, o0aVar, runnable, (byte) 10)) && runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void g(long j, int i, long j2) {
    }
}
