package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Map;
public final class de3 {
    public static final se9 q;
    public final vxb a;
    public final txb b;
    public final zf0 c;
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
    public final ms5 n;
    public final ConcurrentHashMap o;
    public long p;

    static {
        gs5 gs5Var = is5.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        l1f.a(6, objArr);
        q = is5.o(6, objArr);
    }

    public de3(zf0 zf0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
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
        this.a = new vxb();
        this.b = new txb();
        this.c = zf0Var;
        this.d = gic.T(i);
        this.e = gic.T(i2);
        this.f = gic.T(i3);
        this.g = gic.T(i4);
        this.h = gic.T(i5);
        this.i = gic.T(i6);
        this.j = gic.T(i7);
        this.k = gic.T(i8);
        this.l = z;
        this.m = gic.T(0L);
        this.o = new ConcurrentHashMap();
        this.n = ms5.b(map);
        this.p = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        boolean z;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        v2f.i(z, "%s cannot be less than %s", str, str2);
    }

    public final int b(nl8 nl8Var) {
        int i;
        ce3 ce3Var = (ce3) this.o.get(nl8Var);
        ce3Var.getClass();
        synchronized (ce3Var) {
            i = ce3Var.d;
        }
        return i << 16;
    }

    public final boolean c(defpackage.ee6 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.de3.c(ee6):boolean");
    }

    public final void d() {
        boolean isEmpty = this.o.isEmpty();
        zf0 zf0Var = this.c;
        int i = 0;
        if (isEmpty) {
            synchronized (zf0Var) {
                zf0Var.C(0);
            }
            return;
        }
        for (ce3 ce3Var : this.o.values()) {
            i += ce3Var.c;
        }
        zf0Var.C(i);
    }
}
