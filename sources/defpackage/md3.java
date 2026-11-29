package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Map;
public final class md3 {
    public static final bc9 q;
    public final bvb a;
    public final zub b;
    public final cg0 c;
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
    public final oq5 n;
    public final ConcurrentHashMap o;
    public long p;

    static {
        iq5 iq5Var = kq5.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        bye.a(6, objArr);
        q = kq5.o(6, objArr);
    }

    public md3(cg0 cg0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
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
        this.a = new bvb();
        this.b = new zub();
        this.c = cg0Var;
        this.d = ifc.T(i);
        this.e = ifc.T(i2);
        this.f = ifc.T(i3);
        this.g = ifc.T(i4);
        this.h = ifc.T(i5);
        this.i = ifc.T(i6);
        this.j = ifc.T(i7);
        this.k = ifc.T(i8);
        this.l = z;
        this.m = ifc.T(0L);
        this.o = new ConcurrentHashMap();
        this.n = oq5.b(map);
        this.p = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        boolean z;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        kze.i(z, "%s cannot be less than %s", str, str2);
    }

    public final int b(ti8 ti8Var) {
        int i;
        ld3 ld3Var = (ld3) this.o.get(ti8Var);
        ld3Var.getClass();
        synchronized (ld3Var) {
            i = ld3Var.d;
        }
        return i << 16;
    }

    public final boolean c(defpackage.ec6 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.md3.c(ec6):boolean");
    }

    public final void d() {
        boolean isEmpty = this.o.isEmpty();
        cg0 cg0Var = this.c;
        int i = 0;
        if (isEmpty) {
            synchronized (cg0Var) {
                cg0Var.C(0);
            }
            return;
        }
        for (ld3 ld3Var : this.o.values()) {
            i += ld3Var.c;
        }
        cg0Var.C(i);
    }
}
