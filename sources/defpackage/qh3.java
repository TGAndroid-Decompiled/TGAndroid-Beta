package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Map;
public final class qh3 {
    public static final tq9 r;
    public final zvd a;
    public final xvd b;
    public final uh0 c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final int l;
    public final boolean m;
    public final long n;
    public final x06 o;
    public final ConcurrentHashMap p;
    public long q;

    static {
        vv4 vv4Var = t06.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        u2h.a(6, objArr);
        r = t06.o(6, objArr);
    }

    public qh3(uh0 uh0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
        a(i5, 0, "bufferForPlaybackMs", "0");
        a(i6, 0, "bufferForPlaybackForLocalPlaybackMs", "0");
        a(i7, 0, "bufferForPlaybackAfterRebufferMs", "0");
        a(i8, 0, "bufferForPlaybackAfterRebufferForLocalPlaybackMs", "0");
        a(i, i5, "minBufferMs", "bufferForPlaybackMs");
        a(i2, i6, "minBufferForLocalPlaybackMs", "bufferForPlaybackForLocalPlaybackMs");
        a(i, i7, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        a(i2, i8, "minBufferForLocalPlaybackMs", "bufferForPlaybackAfterRebufferForLocalPlaybackMs");
        a(i3, i, "maxBufferMs", "minBufferMs");
        a(i4, i2, "maxBufferForLocalPlaybackMs", "minBufferForLocalPlaybackMs");
        a(0, 0, "backBufferDurationMs", "0");
        this.a = new zvd();
        this.b = new xvd();
        this.c = uh0Var;
        this.d = ghe.X(i);
        this.e = ghe.X(i2);
        this.f = ghe.X(i3);
        this.g = ghe.X(i4);
        this.h = ghe.X(i5);
        this.i = ghe.X(i6);
        this.j = ghe.X(i7);
        this.k = ghe.X(i8);
        this.l = -1;
        this.m = z;
        this.n = ghe.X(0L);
        this.p = new ConcurrentHashMap();
        this.o = x06.b(map);
        this.q = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        boolean z;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        i4h.i(z, "%s cannot be less than %s", str, str2);
    }

    public final int b(ex8 ex8Var) {
        int i;
        ph3 ph3Var = (ph3) this.p.get(ex8Var);
        ph3Var.getClass();
        synchronized (ph3Var) {
            i = ph3Var.d;
        }
        this.c.getClass();
        return i << 16;
    }

    public final boolean c(defpackage.gn6 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qh3.c(gn6):boolean");
    }

    public final void d() {
        boolean isEmpty = this.p.isEmpty();
        uh0 uh0Var = this.c;
        int i = 0;
        if (isEmpty) {
            synchronized (uh0Var) {
                uh0Var.C(0);
            }
            return;
        }
        for (ph3 ph3Var : this.p.values()) {
            i += ph3Var.c;
        }
        uh0Var.C(i);
    }
}
