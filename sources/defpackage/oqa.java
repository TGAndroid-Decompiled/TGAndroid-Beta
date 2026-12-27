package defpackage;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;
public final class oqa implements lz, kz {
    public static final cx4 A;
    public static final cx4 B;
    public final tq9 a;
    public final f16 b;
    public final us4 c;
    public final jz d;
    public final f7e e;
    public final a1c f;
    public final HashMap g;
    public final HashMap h;
    public final r06 i;
    public final AtomicInteger j;
    public final AtomicInteger k;
    public boolean l;
    public int m;
    public lz n;
    public boolean o;
    public boolean p;
    public boolean q;
    public int r;
    public int s;
    public cx4 t;
    public cx4 u;
    public volatile boolean v;
    public volatile long w;
    public volatile long x;
    public volatile boolean y;
    public volatile boolean z;

    static {
        bx4 bx4Var = new bx4();
        bx4Var.s = vt7.n("audio/mp4a-latm");
        bx4Var.O = 44100;
        bx4Var.M = 2;
        A = new cx4(bx4Var);
        bx4 bx4Var2 = new bx4();
        bx4Var2.z = 16;
        bx4Var2.A = 16;
        bx4Var2.s = vt7.n("image/raw");
        bx4Var2.K = lq2.i;
        B = new cx4(bx4Var2);
    }

    public oqa(m14 m14Var, gf3 gf3Var, jz jzVar, f7e f7eVar, Looper looper) {
        boolean z;
        boolean z2;
        f16 f16Var = m14Var.b;
        this.b = f16Var;
        tq9 tq9Var = m14Var.a;
        if (!f16Var.contains(-2)) {
            ?? m06Var = new m06(4);
            vv4 listIterator = tq9Var.listIterator(0);
            while (listIterator.hasNext()) {
                l14 l14Var = (l14) listIterator.next();
                if (l14.d(l14Var.a)) {
                    m06Var.c(l14Var);
                } else {
                    k14 a = l14Var.a();
                    if (!l14Var.b && f16Var.contains(1)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    a.b = z;
                    if (!l14Var.c && f16Var.contains(2)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    a.c = z2;
                    m06Var.c(new l14(a));
                }
            }
            tq9Var = m06Var.g();
        }
        this.a = tq9Var;
        us4 us4Var = new us4(this, gf3Var, false, (byte) 28);
        this.c = us4Var;
        this.d = jzVar;
        this.e = f7eVar;
        this.f = new a1c(new Handler(looper, null));
        this.g = new HashMap();
        this.h = new HashMap();
        this.i = new m06(4);
        this.j = new AtomicInteger();
        this.k = new AtomicInteger();
        this.l = true;
        this.n = us4Var.l((l14) tq9Var.get(0), looper, this, jzVar);
    }

    @Override
    public final void a(qe4 qe4Var) {
        this.e.a(qe4Var);
    }

    @Override
    public final int b(x50 x50Var) {
        int b = this.n.b(x50Var);
        int i = this.a.d;
        if (i != 1 && b != 0) {
            int b0 = ghe.b0(this.m, i);
            if (b == 2) {
                b0 += x50Var.a / i;
            }
            x50Var.a = b0;
            return 2;
        }
        return b;
    }

    @Override
    public final void c(int i) {
        this.j.set(i);
        this.k.set(i);
    }

    @Override
    public final x06 e() {
        return this.n.e();
    }

    @Override
    public final void f(long j) {
        boolean z;
        if (j == -9223372036854775807L && !j()) {
            z = false;
        } else {
            z = true;
        }
        i4h.c(this.m, "Could not retrieve required duration for EditedMediaItem %s", z);
        this.x = ((l14) this.a.get(this.m)).b(j);
        this.w = j;
        if (this.a.d == 1) {
            this.e.getClass();
        }
    }

    @Override
    public final boolean g(int i, cx4 cx4Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i2 = 0;
        boolean z6 = false;
        if (x9h.b(cx4Var.t) == 1) {
            z = true;
        } else {
            z = false;
        }
        LinkedHashMap linkedHashMap = je3.a;
        synchronized (je3.class) {
        }
        if (z) {
            this.t = cx4Var;
        } else {
            this.u = cx4Var;
        }
        if (!this.l) {
            if (z) {
                z5 = this.p;
            } else {
                z5 = this.q;
            }
            if (z5) {
                return z5;
            }
            if ((i & 1) != 0) {
                z6 = true;
            }
            i4h.f(z6);
            return z5;
        }
        if (this.j.get() == 1) {
            if (this.b.contains(1) && !z) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (this.b.contains(2) && z) {
                z3 = true;
                z2 = z4;
            } else {
                z3 = false;
                z2 = z4;
            }
        } else {
            z2 = false;
            z3 = false;
        }
        if (!this.o) {
            int i3 = this.j.get();
            if (z2 || z3) {
                i2 = 1;
            }
            this.e.c(i3 + i2);
            this.o = true;
        }
        boolean g = this.e.g(i, cx4Var);
        if (z) {
            this.p = g;
        } else {
            this.q = g;
        }
        if (z2) {
            this.e.g(2, A);
            this.p = true;
        }
        if (z3) {
            this.e.g(2, B);
            this.q = true;
        }
        return g;
    }

    public final void h() {
        int i = this.r;
        tq9 tq9Var = this.a;
        int i2 = tq9Var.d * i;
        int i3 = this.m;
        if (i2 + i3 >= this.s) {
            l14 l14Var = (l14) tq9Var.get(i3);
            x06 e = this.n.e();
            this.i.c(new se4(this.w, this.t, this.u, (String) e.get(1), (String) e.get(2)));
            this.s++;
        }
    }

    public final void i(Bitmap bitmap) {
        nqa nqaVar = (nqa) this.g.get(2);
        nqaVar.getClass();
        if (nqaVar.a.e(bitmap, new by2(30.0f, 0, this.w).a()) != 1) {
            this.f.g(new tja(this, bitmap, (byte) 9), 10L);
        } else {
            nqaVar.f();
        }
    }

    public final boolean j() {
        if (this.m == this.a.d - 1) {
            return true;
        }
        return false;
    }

    public final void k(int i, cx4 cx4Var) {
        k88 k88Var = (k88) this.h.get(Integer.valueOf(i));
        if (k88Var == null) {
            return;
        }
        l14 l14Var = (l14) this.a.get(this.m);
        long j = this.w;
        if (l14.d(l14Var.a) && i == 1) {
            cx4Var = null;
        }
        k88Var.c(l14Var, j, cx4Var, j());
    }

    @Override
    public final nqa d(cx4 cx4Var) {
        String str;
        nqa nqaVar;
        int b = x9h.b(cx4Var.t);
        ghe.M(b);
        LinkedHashMap linkedHashMap = je3.a;
        synchronized (je3.class) {
        }
        if (this.l) {
            if (b == 2) {
                this.z = true;
            } else {
                this.y = true;
            }
            maa d = this.e.d(cx4Var);
            if (d == null) {
                return null;
            }
            nqaVar = new nqa(this, d, b);
            this.g.put(Integer.valueOf(b), nqaVar);
            if (this.j.get() == 1) {
                if (this.b.contains(1) && b == 2) {
                    f7e f7eVar = this.e;
                    bx4 a = A.a();
                    a.s = vt7.n("audio/raw");
                    a.P = 2;
                    maa d2 = f7eVar.d(new cx4(a));
                    d2.getClass();
                    this.g.put(1, new nqa(this, d2, 1));
                } else if (this.b.contains(2) && b == 1) {
                    maa d3 = this.e.d(B);
                    d3.getClass();
                    this.g.put(2, new nqa(this, d3, 2));
                }
            }
        } else {
            if (b == 1) {
                str = "The preceding MediaItem does not contain any audio track. If the sequence starts with an item without audio track (like images), followed by items with audio tracks, then EditedMediaItemSequence.Builder.experimentalSetForceAudioTrack() needs to be set to true.";
            } else {
                str = "The preceding MediaItem does not contain any video track. If the sequence starts with an item without video track (audio only), followed by items with video tracks, then EditedMediaItemSequence.Builder.experimentalSetForceVideoTrack() needs to be set to true.";
            }
            nqaVar = (nqa) this.g.get(Integer.valueOf(b));
            i4h.l(nqaVar, str);
        }
        k(b, cx4Var);
        if (this.j.get() == 1 && this.g.size() == 2) {
            if (b == 1) {
                k(2, B);
                this.k.incrementAndGet();
                this.f.f(new yja(this, (byte) 9));
                return nqaVar;
            }
            k(1, null);
        }
        return nqaVar;
    }

    @Override
    public final void release() {
        this.n.release();
        this.v = true;
    }

    @Override
    public final void start() {
        this.n.start();
        if (this.a.d <= 1) {
            return;
        }
        this.e.getClass();
    }
}
