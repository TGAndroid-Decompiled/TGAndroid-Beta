package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Map;
public final class af3 {
    public static final ji9 q;
    public final i2c a;
    public final g2c b;
    public final lg0 c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final boolean l;
    public final long m;
    public final dv5 n;
    public final ConcurrentHashMap o;
    public long p;

    static {
        xu5 xu5Var = zu5.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        d6f.a(6, objArr);
        q = zu5.o(6, objArr);
    }

    public af3(lg0 lg0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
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
        this.a = new i2c();
        this.b = new g2c();
        this.c = lg0Var;
        this.d = pmc.T(i);
        this.e = pmc.T(i2);
        this.f = pmc.T(i3);
        this.g = pmc.T(i4);
        this.h = pmc.T(i5);
        this.i = pmc.T(i6);
        this.j = pmc.T(i7);
        this.k = pmc.T(i8);
        this.l = z;
        this.m = pmc.T(0L);
        this.o = new ConcurrentHashMap();
        this.n = dv5.b(map);
        this.p = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        boolean z;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        m7f.i(z, "%s cannot be less than %s", str, str2);
    }

    public final int b(dp8 dp8Var) {
        int i;
        ze3 ze3Var = (ze3) this.o.get(dp8Var);
        ze3Var.getClass();
        synchronized (ze3Var) {
            i = ze3Var.d;
        }
        return i << 16;
    }

    public final boolean c(defpackage.yg6 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.af3.c(yg6):boolean");
    }

    public final void d() {
        boolean isEmpty = this.o.isEmpty();
        lg0 lg0Var = this.c;
        int i = 0;
        if (isEmpty) {
            synchronized (lg0Var) {
                lg0Var.C(0);
            }
            return;
        }
        for (ze3 ze3Var : this.o.values()) {
            i += ze3Var.c;
        }
        lg0Var.C(i);
    }
}
