package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Map;
public final class oe3 {
    public static final mh9 q;
    public final n0c a;
    public final l0c b;
    public final kg0 c;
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
    public final gu5 n;
    public final ConcurrentHashMap o;
    public long p;

    static {
        au5 au5Var = cu5.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        e4f.a(6, objArr);
        q = cu5.o(6, objArr);
    }

    public oe3(kg0 kg0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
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
        this.a = new n0c();
        this.b = new l0c();
        this.c = kg0Var;
        this.d = wkc.T(i);
        this.e = wkc.T(i2);
        this.f = wkc.T(i3);
        this.g = wkc.T(i4);
        this.h = wkc.T(i5);
        this.i = wkc.T(i6);
        this.j = wkc.T(i7);
        this.k = wkc.T(i8);
        this.l = z;
        this.m = wkc.T(0L);
        this.o = new ConcurrentHashMap();
        this.n = gu5.b(map);
        this.p = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        boolean z;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        p5f.i(z, "%s cannot be less than %s", str, str2);
    }

    public final int b(jo8 jo8Var) {
        int i;
        ne3 ne3Var = (ne3) this.o.get(jo8Var);
        ne3Var.getClass();
        synchronized (ne3Var) {
            i = ne3Var.d;
        }
        return i << 16;
    }

    public final boolean c(defpackage.ag6 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oe3.c(ag6):boolean");
    }

    public final void d() {
        boolean isEmpty = this.o.isEmpty();
        kg0 kg0Var = this.c;
        int i = 0;
        if (isEmpty) {
            synchronized (kg0Var) {
                kg0Var.C(0);
            }
            return;
        }
        for (ne3 ne3Var : this.o.values()) {
            i += ne3Var.c;
        }
        kg0Var.C(i);
    }
}
