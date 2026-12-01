package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Map;
public final class kd3 {
    public static final zd9 q;
    public final ywb a;
    public final wwb b;
    public final mf0 c;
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
    public final sr5 n;
    public final ConcurrentHashMap o;
    public long p;

    static {
        mr5 mr5Var = or5.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        k0f.a(6, objArr);
        q = or5.o(6, objArr);
    }

    public kd3(mf0 mf0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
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
        this.a = new ywb();
        this.b = new wwb();
        this.c = mf0Var;
        this.d = ghc.T(i);
        this.e = ghc.T(i2);
        this.f = ghc.T(i3);
        this.g = ghc.T(i4);
        this.h = ghc.T(i5);
        this.i = ghc.T(i6);
        this.j = ghc.T(i7);
        this.k = ghc.T(i8);
        this.l = z;
        this.m = ghc.T(0L);
        this.o = new ConcurrentHashMap();
        this.n = sr5.b(map);
        this.p = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        boolean z;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        u1f.i(z, "%s cannot be less than %s", str, str2);
    }

    public final int b(uk8 uk8Var) {
        int i;
        jd3 jd3Var = (jd3) this.o.get(uk8Var);
        jd3Var.getClass();
        synchronized (jd3Var) {
            i = jd3Var.d;
        }
        return i << 16;
    }

    public final boolean c(defpackage.kd6 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd3.c(kd6):boolean");
    }

    public final void d() {
        boolean isEmpty = this.o.isEmpty();
        mf0 mf0Var = this.c;
        int i = 0;
        if (isEmpty) {
            synchronized (mf0Var) {
                mf0Var.C(0);
            }
            return;
        }
        for (jd3 jd3Var : this.o.values()) {
            i += jd3Var.c;
        }
        mf0Var.C(i);
    }
}
