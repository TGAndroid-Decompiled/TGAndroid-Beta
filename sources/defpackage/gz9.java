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
public final class gz9 implements v01 {
    public final HandlerThread a;
    public final Handler b;
    public final r11 c;
    public final az9 d;
    public final g11 e;
    public a94 f;
    public fz9 g;
    public boolean h;
    public boolean l;
    public float i = 1.0f;
    public final ArrayDeque j = new ArrayDeque();
    public long k = -1;
    public int m = -1;
    public final xx9 n = new xx9(this, (byte) 2);
    public boolean o = true;
    public long p = -1;
    public long q = -1;

    public gz9(int i, TLRPC.InputGroupCall inputGroupCall, int i2, az9 az9Var) {
        this.d = az9Var;
        HandlerThread handlerThread = new HandlerThread("RtmpStreamPlayer");
        this.a = handlerThread;
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
        this.c = new r11(i, inputGroupCall, i2, true, new ng2(this, (byte) 6), new hj9(this, (byte) 15));
        this.e = new g11(this, false);
    }

    @Override
    public final void a(String str) {
        if (o21.a) {
            lf4.b("[RtmpStream] ".concat(str));
        }
    }

    @Override
    public final void b(float f) {
        a94 a94Var = this.f;
        if (a94Var != null) {
            a94Var.c(new fn8(f));
        }
    }

    @Override
    public final void c(c11 c11Var) {
        int i;
        boolean z;
        boolean z2;
        hy6 hy6Var;
        rrf rrfVar;
        ey6 ey6Var;
        ArrayDeque arrayDeque = this.j;
        if (this.f != null) {
            byte[] bArr = c11Var.c;
            int i2 = c11Var.b;
            long j = c11Var.a;
            zd0 a = zd0.a(c11Var.d, bArr);
            if (a != null && (i = a.c) > 0) {
                byte[] bArr2 = c11Var.c;
                int i3 = a.b;
                n61 n61Var = new n61(Arrays.copyOfRange(bArr2, i3, i + i3));
                e68 e68Var = new e68(new xw9((byte) 3), (byte) 22);
                Object obj = new Object();
                wff wffVar = new wff((byte) 17);
                Uri parse = Uri.parse("tgstream://part/" + j);
                my6 my6Var = my6.g;
                ay6 ay6Var = new ay6();
                dy6 dy6Var = new dy6();
                List list = Collections.EMPTY_LIST;
                zt5 zt5Var = bu5.b;
                dh9 dh9Var = dh9.e;
                fy6 fy6Var = new fy6();
                iy6 iy6Var = iy6.d;
                if (dy6Var.b != null && dy6Var.a == null) {
                    z = false;
                } else {
                    z = true;
                }
                g5f.p(z);
                yt3 yt3Var = null;
                if (parse != null) {
                    if (dy6Var.a != null) {
                        ey6Var = new ey6(dy6Var);
                    } else {
                        ey6Var = null;
                    }
                    z2 = false;
                    hy6Var = new hy6(parse, null, ey6Var, null, list, null, dh9Var, -9223372036854775807L);
                } else {
                    z2 = false;
                    hy6Var = null;
                }
                my6 my6Var2 = new my6("", new by6(ay6Var), hy6Var, new gy6(fy6Var), uy6.M, iy6Var);
                my6Var2.b.getClass();
                boolean z3 = z2;
                my6Var2.b.getClass();
                ey6 ey6Var2 = my6Var2.b.c;
                if (ey6Var2 == null) {
                    rrfVar = yt3.u;
                } else {
                    synchronized (obj) {
                        if (!ey6Var2.equals(null)) {
                            yt3Var = x27.A(ey6Var2);
                        }
                        yt3Var.getClass();
                        rrfVar = yt3Var;
                    }
                }
                e49 e49Var = new e49(my6Var2, n61Var, e68Var, rrfVar, wffVar, 1048576, null);
                if (i2 != this.m) {
                    StringBuilder sb = new StringBuilder("quality ");
                    ku2.v(sb, this.m, " -> ", i2, " at ");
                    sb.append(j);
                    a(sb.toString());
                    this.m = i2;
                }
                boolean isEmpty = arrayDeque.isEmpty();
                a94 a94Var = this.f;
                a94Var.y1();
                List singletonList = Collections.singletonList(e49Var);
                a94Var.y1();
                a94Var.Q0(a94Var.p.size(), singletonList);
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
        az9 az9Var = this.d;
        if (az9Var != null) {
            az9Var.onRejoinRequested();
        }
    }

    @Override
    public final long h() {
        return SystemClock.elapsedRealtime();
    }

    @Override
    public final ph i(z01 z01Var, y01 y01Var) {
        return this.c.a(z01Var, y01Var);
    }

    @Override
    public final u01 j(Runnable runnable, long j) {
        zy9 zy9Var = new zy9(this, runnable, (byte) 0);
        this.b.postDelayed(zy9Var, Math.max(0L, j));
        return new ld8(this, zy9Var, (byte) 27);
    }

    public final void k(boolean z) {
        this.b.post(new cb8((byte) 9, this, z));
    }

    public final void l(fz9 fz9Var, Runnable runnable) {
        if (!this.b.post(new ep9(this, fz9Var, runnable, (byte) 8)) && runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void g(long j, int i, long j2) {
    }
}
