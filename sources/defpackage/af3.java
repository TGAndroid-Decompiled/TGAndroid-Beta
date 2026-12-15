package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Map;
public final class af3 {
    public static final li9 q;
    public final k2c a;
    public final i2c b;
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
    public final fv5 n;
    public final ConcurrentHashMap o;
    public long p;

    static {
        zu5 zu5Var = bv5.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        f6f.a(6, objArr);
        q = bv5.o(6, objArr);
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
        this.a = new k2c();
        this.b = new i2c();
        this.c = lg0Var;
        this.d = smc.T(i);
        this.e = smc.T(i2);
        this.f = smc.T(i3);
        this.g = smc.T(i4);
        this.h = smc.T(i5);
        this.i = smc.T(i6);
        this.j = smc.T(i7);
        this.k = smc.T(i8);
        this.l = z;
        this.m = smc.T(0L);
        this.o = new ConcurrentHashMap();
        this.n = fv5.b(map);
        this.p = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        boolean z;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        o7f.i(z, "%s cannot be less than %s", str, str2);
    }

    public final int b(fp8 fp8Var) {
        int i;
        ze3 ze3Var = (ze3) this.o.get(fp8Var);
        ze3Var.getClass();
        synchronized (ze3Var) {
            i = ze3Var.d;
        }
        return i << 16;
    }

    public final boolean c(defpackage.ah6 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.af3.c(ah6):boolean");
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
