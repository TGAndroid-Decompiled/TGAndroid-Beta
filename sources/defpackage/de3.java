package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Map;
public final class de3 {
    public static final yf9 q;
    public final mzb a;
    public final kzb b;
    public final ag0 c;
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
    public final vs5 n;
    public final ConcurrentHashMap o;
    public long p;

    static {
        ps5 ps5Var = rs5.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        e3f.a(6, objArr);
        q = rs5.o(6, objArr);
    }

    public de3(ag0 ag0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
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
        this.a = new mzb();
        this.b = new kzb();
        this.c = ag0Var;
        this.d = wjc.T(i);
        this.e = wjc.T(i2);
        this.f = wjc.T(i3);
        this.g = wjc.T(i4);
        this.h = wjc.T(i5);
        this.i = wjc.T(i6);
        this.j = wjc.T(i7);
        this.k = wjc.T(i8);
        this.l = z;
        this.m = wjc.T(0L);
        this.o = new ConcurrentHashMap();
        this.n = vs5.b(map);
        this.p = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        boolean z;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        q4f.i(z, "%s cannot be less than %s", str, str2);
    }

    public final int b(vm8 vm8Var) {
        int i;
        ce3 ce3Var = (ce3) this.o.get(vm8Var);
        ce3Var.getClass();
        synchronized (ce3Var) {
            i = ce3Var.d;
        }
        return i << 16;
    }

    public final boolean c(defpackage.qe6 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.de3.c(qe6):boolean");
    }

    public final void d() {
        boolean isEmpty = this.o.isEmpty();
        ag0 ag0Var = this.c;
        int i = 0;
        if (isEmpty) {
            synchronized (ag0Var) {
                ag0Var.C(0);
            }
            return;
        }
        for (ce3 ce3Var : this.o.values()) {
            i += ce3Var.c;
        }
        ag0Var.C(i);
    }
}
