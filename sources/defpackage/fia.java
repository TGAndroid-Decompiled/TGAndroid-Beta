package defpackage;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;
public final class fia implements wy, vy {
    public static final et4 A;
    public static final et4 B;
    public final gj9 a;
    public final rv5 b;
    public final uk9 c;
    public final uy d;
    public final k1f e;
    public final krb f;
    public final HashMap g;
    public final HashMap h;
    public final dv5 i;
    public final AtomicInteger j;
    public final AtomicInteger k;
    public boolean l;
    public int m;
    public wy n;
    public boolean o;
    public boolean p;
    public boolean q;
    public int r;
    public int s;
    public et4 t;
    public et4 u;
    public volatile boolean v;
    public volatile long w;
    public volatile long x;
    public volatile boolean y;
    public volatile boolean z;

    static {
        dt4 dt4Var = new dt4();
        dt4Var.s = xn7.n("audio/mp4a-latm");
        dt4Var.O = 44100;
        dt4Var.M = 2;
        A = new et4(dt4Var);
        dt4 dt4Var2 = new dt4();
        dt4Var2.z = 16;
        dt4Var2.A = 16;
        dt4Var2.s = xn7.n("image/raw");
        dt4Var2.K = xn2.i;
        B = new et4(dt4Var2);
    }

    public fia(ly3 ly3Var, kc3 kc3Var, uy uyVar, k1f k1fVar, Looper looper) {
        boolean z;
        boolean z2;
        rv5 rv5Var = ly3Var.b;
        this.b = rv5Var;
        gj9 gj9Var = ly3Var.a;
        if (!rv5Var.contains(-2)) {
            ?? yu5Var = new yu5(4);
            yr4 listIterator = gj9Var.listIterator(0);
            while (listIterator.hasNext()) {
                ky3 ky3Var = (ky3) listIterator.next();
                if (ky3.d(ky3Var.a)) {
                    yu5Var.c(ky3Var);
                } else {
                    jy3 a = ky3Var.a();
                    if (!ky3Var.b && rv5Var.contains(1)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    a.b = z;
                    if (!ky3Var.c && rv5Var.contains(2)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    a.c = z2;
                    yu5Var.c(new ky3(a));
                }
            }
            gj9Var = yu5Var.g();
        }
        this.a = gj9Var;
        uk9 uk9Var = new uk9(this, kc3Var, (byte) 4);
        this.c = uk9Var;
        this.d = uyVar;
        this.e = k1fVar;
        this.f = new krb(new Handler(looper, null));
        this.g = new HashMap();
        this.h = new HashMap();
        this.i = new yu5(4);
        this.j = new AtomicInteger();
        this.k = new AtomicInteger();
        this.l = true;
        this.n = uk9Var.n0((ky3) gj9Var.get(0), looper, this, uyVar);
    }

    @Override
    public final void a(cb4 cb4Var) {
        this.e.a(cb4Var);
    }

    @Override
    public final int b(i50 i50Var) {
        int b = this.n.b(i50Var);
        int i = this.a.d;
        if (i != 1 && b != 0) {
            int b0 = lbf.b0(this.m, i);
            if (b == 2) {
                b0 += i50Var.a / i;
            }
            i50Var.a = b0;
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
    public final jv5 e() {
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
        wyh.c(this.m, "Could not retrieve required duration for EditedMediaItem %s", z);
        this.x = ((ky3) this.a.get(this.m)).b(j);
        this.w = j;
        if (this.a.d == 1) {
            this.e.getClass();
        }
    }

    @Override
    public final boolean g(int i, et4 et4Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i2 = 0;
        boolean z6 = false;
        if (l4i.b(et4Var.t) == 1) {
            z = true;
        } else {
            z = false;
        }
        LinkedHashMap linkedHashMap = nb3.a;
        synchronized (nb3.class) {
        }
        if (z) {
            this.t = et4Var;
        } else {
            this.u = et4Var;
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
            wyh.f(z6);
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
        boolean g = this.e.g(i, et4Var);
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
        gj9 gj9Var = this.a;
        int i2 = gj9Var.d * i;
        int i3 = this.m;
        if (i2 + i3 >= this.s) {
            ky3 ky3Var = (ky3) gj9Var.get(i3);
            jv5 e = this.n.e();
            this.i.c(new eb4(this.w, this.t, this.u, (String) e.get(1), (String) e.get(2)));
            this.s++;
        }
    }

    public final void i(Bitmap bitmap) {
        eia eiaVar = (eia) this.g.get(2);
        eiaVar.getClass();
        if (eiaVar.a.e(bitmap, new kv2(30.0f, 0, this.w).a()) != 1) {
            this.f.g(new t8a(this, bitmap, (byte) 11), 10L);
        } else {
            eiaVar.f();
        }
    }

    public final boolean j() {
        if (this.m == this.a.d - 1) {
            return true;
        }
        return false;
    }

    public final void k(int i, et4 et4Var) {
        l28 l28Var = (l28) this.h.get(Integer.valueOf(i));
        if (l28Var == null) {
            return;
        }
        ky3 ky3Var = (ky3) this.a.get(this.m);
        long j = this.w;
        if (ky3.d(ky3Var.a) && i == 1) {
            et4Var = null;
        }
        l28Var.c(ky3Var, j, et4Var, j());
    }

    @Override
    public final eia d(et4 et4Var) {
        String str;
        eia eiaVar;
        int b = l4i.b(et4Var.t);
        lbf.M(b);
        LinkedHashMap linkedHashMap = nb3.a;
        synchronized (nb3.class) {
        }
        if (this.l) {
            if (b == 2) {
                this.z = true;
            } else {
                this.y = true;
            }
            q2a d = this.e.d(et4Var);
            if (d == null) {
                return null;
            }
            eiaVar = new eia(this, d, b);
            this.g.put(Integer.valueOf(b), eiaVar);
            if (this.j.get() == 1) {
                if (this.b.contains(1) && b == 2) {
                    k1f k1fVar = this.e;
                    dt4 a = A.a();
                    a.s = xn7.n("audio/raw");
                    a.P = 2;
                    q2a d2 = k1fVar.d(new et4(a));
                    d2.getClass();
                    this.g.put(1, new eia(this, d2, 1));
                } else if (this.b.contains(2) && b == 1) {
                    q2a d3 = this.e.d(B);
                    d3.getClass();
                    this.g.put(2, new eia(this, d3, 2));
                }
            }
        } else {
            if (b == 1) {
                str = "The preceding MediaItem does not contain any audio track. If the sequence starts with an item without audio track (like images), followed by items with audio tracks, then EditedMediaItemSequence.Builder.experimentalSetForceAudioTrack() needs to be set to true.";
            } else {
                str = "The preceding MediaItem does not contain any video track. If the sequence starts with an item without video track (audio only), followed by items with video tracks, then EditedMediaItemSequence.Builder.experimentalSetForceVideoTrack() needs to be set to true.";
            }
            eiaVar = (eia) this.g.get(Integer.valueOf(b));
            wyh.l(eiaVar, str);
        }
        k(b, et4Var);
        if (this.j.get() == 1 && this.g.size() == 2) {
            if (b == 1) {
                k(2, B);
                this.k.incrementAndGet();
                this.f.f(new l8a(this, (byte) 14));
                return eiaVar;
            }
            k(1, null);
        }
        return eiaVar;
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
