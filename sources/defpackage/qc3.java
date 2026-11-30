package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Map;
public final class qc3 {
    public static final yc9 q;
    public final wvb a;
    public final uvb b;
    public final cf0 c;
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
    public final wq5 n;
    public final ConcurrentHashMap o;
    public long p;

    static {
        qq5 qq5Var = sq5.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        jze.a(6, objArr);
        q = sq5.o(6, objArr);
    }

    public qc3(cf0 cf0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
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
        this.a = new wvb();
        this.b = new uvb();
        this.c = cf0Var;
        this.d = egc.T(i);
        this.e = egc.T(i2);
        this.f = egc.T(i3);
        this.g = egc.T(i4);
        this.h = egc.T(i5);
        this.i = egc.T(i6);
        this.j = egc.T(i7);
        this.k = egc.T(i8);
        this.l = z;
        this.m = egc.T(0L);
        this.o = new ConcurrentHashMap();
        this.n = wq5.b(map);
        this.p = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        boolean z;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        u0f.i(z, "%s cannot be less than %s", str, str2);
    }

    public final int b(sj8 sj8Var) {
        int i;
        pc3 pc3Var = (pc3) this.o.get(sj8Var);
        pc3Var.getClass();
        synchronized (pc3Var) {
            i = pc3Var.d;
        }
        return i << 16;
    }

    public final boolean c(defpackage.nc6 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qc3.c(nc6):boolean");
    }

    public final void d() {
        boolean isEmpty = this.o.isEmpty();
        cf0 cf0Var = this.c;
        int i = 0;
        if (isEmpty) {
            synchronized (cf0Var) {
                cf0Var.C(0);
            }
            return;
        }
        for (pc3 pc3Var : this.o.values()) {
            i += pc3Var.c;
        }
        cf0Var.C(i);
    }
}
