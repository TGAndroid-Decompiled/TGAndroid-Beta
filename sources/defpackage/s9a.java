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
public final class s9a implements l21 {
    public final HandlerThread a;
    public final Handler b;
    public final i31 c;
    public final m9a d;
    public final w21 e;
    public ae4 f;
    public r9a g;
    public boolean h;
    public boolean l;
    public float i = 1.0f;
    public final ArrayDeque j = new ArrayDeque();
    public long k = -1;
    public int m = -1;
    public final i8a n = new i8a(this, (byte) 2);
    public boolean o = true;
    public long p = -1;
    public long q = -1;

    public s9a(int i, TLRPC.InputGroupCall inputGroupCall, int i2, m9a m9aVar) {
        this.d = m9aVar;
        HandlerThread handlerThread = new HandlerThread("RtmpStreamPlayer");
        this.a = handlerThread;
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
        this.c = new i31(i, inputGroupCall, i2, true, new dj2(this, (byte) 5), new jk9(this, (byte) 19));
        this.e = new w21(this, false);
    }

    @Override
    public final void a(String str) {
        if (g41.a) {
            tk4.b("[RtmpStream] ".concat(str));
        }
    }

    @Override
    public final void b(float f) {
        ae4 ae4Var = this.f;
        if (ae4Var != null) {
            ae4Var.b(new ow8(f));
        }
    }

    @Override
    public final void c(s21 s21Var) {
        int i;
        boolean z;
        boolean z2;
        n67 n67Var;
        wuf wufVar;
        k67 k67Var;
        ArrayDeque arrayDeque = this.j;
        if (this.f != null) {
            byte[] bArr = s21Var.c;
            int i2 = s21Var.b;
            long j = s21Var.a;
            lf0 a = lf0.a(s21Var.d, bArr);
            if (a != null && (i = a.c) > 0) {
                byte[] bArr2 = s21Var.c;
                int i3 = a.b;
                h81 h81Var = new h81(Arrays.copyOfRange(bArr2, i3, i + i3));
                xc8 xc8Var = new xc8(new ov9((byte) 9), (byte) 26);
                Object obj = new Object();
                ?? obj2 = new Object();
                Uri parse = Uri.parse("tgstream://part/" + j);
                s67 s67Var = s67.g;
                g67 g67Var = new g67();
                j67 j67Var = new j67();
                List list = Collections.EMPTY_LIST;
                bw4 bw4Var = b16.b;
                zq9 zq9Var = zq9.e;
                l67 l67Var = new l67();
                o67 o67Var = o67.d;
                if (j67Var.b != null && j67Var.a == null) {
                    z = false;
                } else {
                    z = true;
                }
                alf.q(z);
                ly3 ly3Var = null;
                if (parse != null) {
                    if (j67Var.a != null) {
                        k67Var = new k67(j67Var);
                    } else {
                        k67Var = null;
                    }
                    z2 = false;
                    n67Var = new n67(parse, null, k67Var, null, list, null, zq9Var, -9223372036854775807L);
                } else {
                    z2 = false;
                    n67Var = null;
                }
                s67 s67Var2 = new s67("", new h67(g67Var), n67Var, new m67(l67Var), a77.M, o67Var);
                s67Var2.b.getClass();
                boolean z3 = z2;
                s67Var2.b.getClass();
                k67 k67Var2 = s67Var2.b.c;
                if (k67Var2 == null) {
                    wufVar = ly3.u;
                } else {
                    synchronized (obj) {
                        if (!k67Var2.equals(null)) {
                            ly3Var = b73.j(k67Var2);
                        }
                        ly3Var.getClass();
                        wufVar = ly3Var;
                    }
                }
                wd9 wd9Var = new wd9(s67Var2, h81Var, xc8Var, wufVar, obj2, 1048576, null);
                if (i2 != this.m) {
                    StringBuilder sb = new StringBuilder("quality ");
                    ax2.w(sb, this.m, " -> ", i2, " at ");
                    sb.append(j);
                    a(sb.toString());
                    this.m = i2;
                }
                boolean isEmpty = arrayDeque.isEmpty();
                ae4 ae4Var = this.f;
                ae4Var.B1();
                List singletonList = Collections.singletonList(wd9Var);
                ae4Var.B1();
                ae4Var.Q0(ae4Var.p.size(), singletonList);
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
    public final void e(c21 c21Var) {
        this.c.b(c21Var);
    }

    @Override
    public final void f() {
        m9a m9aVar = this.d;
        if (m9aVar != null) {
            m9aVar.onRejoinRequested();
        }
    }

    @Override
    public final long h() {
        return SystemClock.elapsedRealtime();
    }

    @Override
    public final ri i(p21 p21Var, o21 o21Var) {
        return this.c.a(p21Var, o21Var);
    }

    @Override
    public final k21 j(Runnable runnable, long j) {
        k9a k9aVar = new k9a(this, runnable, (byte) 0);
        this.b.postDelayed(k9aVar, Math.max(0L, j));
        return new l9a(this, k9aVar, (byte) 0);
    }

    public final void k(boolean z) {
        this.b.post(new ad8((byte) 9, this, z));
    }

    public final void l(r9a r9aVar, Runnable runnable) {
        if (!this.b.post(new dd9(this, r9aVar, runnable, (byte) 18)) && runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void g(long j, int i, long j2) {
    }
}
