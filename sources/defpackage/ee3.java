package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Map;
public final class ee3 {
    public static final te9 q;
    public final vxb a;
    public final txb b;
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
    public final os5 n;
    public final ConcurrentHashMap o;
    public long p;

    static {
        is5 is5Var = ks5.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        l1f.a(6, objArr);
        q = ks5.o(6, objArr);
    }

    public ee3(ag0 ag0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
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
        this.c = ag0Var;
        this.d = hic.T(i);
        this.e = hic.T(i2);
        this.f = hic.T(i3);
        this.g = hic.T(i4);
        this.h = hic.T(i5);
        this.i = hic.T(i6);
        this.j = hic.T(i7);
        this.k = hic.T(i8);
        this.l = z;
        this.m = hic.T(0L);
        this.o = new ConcurrentHashMap();
        this.n = os5.b(map);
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

    public final int b(ol8 ol8Var) {
        int i;
        de3 de3Var = (de3) this.o.get(ol8Var);
        de3Var.getClass();
        synchronized (de3Var) {
            i = de3Var.d;
        }
        return i << 16;
    }

    public final boolean c(defpackage.ge6 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ee3.c(ge6):boolean");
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
        for (de3 de3Var : this.o.values()) {
            i += de3Var.c;
        }
        ag0Var.C(i);
    }
}
