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
public final class ku9 implements m01 {
    public final HandlerThread a;
    public final Handler b;
    public final i11 c;
    public final eu9 d;
    public final x01 e;
    public v74 f;
    public ju9 g;
    public boolean h;
    public boolean l;
    public float i = 1.0f;
    public final ArrayDeque j = new ArrayDeque();
    public long k = -1;
    public int m = -1;
    public final zs9 n = new zs9(this, (byte) 2);
    public boolean o = true;
    public long p = -1;
    public long q = -1;

    public ku9(int i, TLRPC.InputGroupCall inputGroupCall, int i2, eu9 eu9Var) {
        this.d = eu9Var;
        HandlerThread handlerThread = new HandlerThread("RtmpStreamPlayer");
        this.a = handlerThread;
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
        this.c = new i11(i, inputGroupCall, i2, true, new vf2(this, (byte) 6), new y89(this, (byte) 17));
        this.e = new x01(this, false);
    }

    @Override
    public final void a(float f) {
        v74 v74Var = this.f;
        if (v74Var != null) {
            v74Var.c(new zh8(f));
        }
    }

    @Override
    public final void b(t01 t01Var) {
        int i;
        boolean z;
        boolean z2;
        yu6 yu6Var;
        dmf dmfVar;
        vu6 vu6Var;
        ArrayDeque arrayDeque = this.j;
        if (this.f != null) {
            byte[] bArr = t01Var.c;
            int i2 = t01Var.b;
            long j = t01Var.a;
            rd0 a = rd0.a(t01Var.d, bArr);
            if (a != null && (i = a.c) > 0) {
                byte[] bArr2 = t01Var.c;
                int i3 = a.b;
                e61 e61Var = new e61(Arrays.copyOfRange(bArr2, i3, i + i3));
                ez7 ez7Var = new ez7(new vr8((byte) 25), (byte) 24);
                Object obj = new Object();
                iaf iafVar = new iaf((byte) 17);
                Uri parse = Uri.parse("tgstream://part/" + j);
                dv6 dv6Var = dv6.g;
                ru6 ru6Var = new ru6();
                uu6 uu6Var = new uu6();
                List list = Collections.EMPTY_LIST;
                iq5 iq5Var = kq5.b;
                bc9 bc9Var = bc9.e;
                wu6 wu6Var = new wu6();
                zu6 zu6Var = zu6.d;
                if (uu6Var.b != null && uu6Var.a == null) {
                    z = false;
                } else {
                    z = true;
                }
                kze.p(z);
                xs3 xs3Var = null;
                if (parse != null) {
                    if (uu6Var.a != null) {
                        vu6Var = new vu6(uu6Var);
                    } else {
                        vu6Var = null;
                    }
                    z2 = false;
                    yu6Var = new yu6(parse, null, vu6Var, null, list, null, bc9Var, -9223372036854775807L);
                } else {
                    z2 = false;
                    yu6Var = null;
                }
                dv6 dv6Var2 = new dv6("", new su6(ru6Var), yu6Var, new xu6(wu6Var), lv6.M, zu6Var);
                dv6Var2.b.getClass();
                boolean z3 = z2;
                dv6Var2.b.getClass();
                vu6 vu6Var2 = dv6Var2.b.c;
                if (vu6Var2 == null) {
                    dmfVar = xs3.u;
                } else {
                    synchronized (obj) {
                        if (!vu6Var2.equals(null)) {
                            xs3Var = oz6.y(vu6Var2);
                        }
                        xs3Var.getClass();
                        dmfVar = xs3Var;
                    }
                }
                ty8 ty8Var = new ty8(dv6Var2, e61Var, ez7Var, dmfVar, iafVar, 1048576, null);
                if (i2 != this.m) {
                    StringBuilder sb = new StringBuilder("quality ");
                    ht2.w(sb, this.m, " -> ", i2, " at ");
                    sb.append(j);
                    c(sb.toString());
                    this.m = i2;
                }
                boolean isEmpty = arrayDeque.isEmpty();
                v74 v74Var = this.f;
                v74Var.y1();
                List singletonList = Collections.singletonList(ty8Var);
                v74Var.y1();
                v74Var.Q0(v74Var.p.size(), singletonList);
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
        if (f21.a) {
            fd4.b("[RtmpStream] ".concat(str));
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
    public final void e(d01 d01Var) {
        this.c.b(d01Var);
    }

    @Override
    public final void f() {
        eu9 eu9Var = this.d;
        if (eu9Var != null) {
            eu9Var.onRejoinRequested();
        }
    }

    @Override
    public final long h() {
        return SystemClock.elapsedRealtime();
    }

    @Override
    public final wh i(q01 q01Var, p01 p01Var) {
        return this.c.a(q01Var, p01Var);
    }

    @Override
    public final l01 j(Runnable runnable, long j) {
        du9 du9Var = new du9(this, runnable, (byte) 0);
        this.b.postDelayed(du9Var, Math.max(0L, j));
        return new va8(this, du9Var, (byte) 27);
    }

    public final void k(boolean z) {
        this.b.post(new z58((byte) 9, this, z));
    }

    public final void l(ju9 ju9Var, Runnable runnable) {
        if (!this.b.post(new cu9(this, ju9Var, runnable, (byte) 0)) && runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void g(long j, int i, long j2) {
    }
}
