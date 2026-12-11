package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Map;
public final class me3 {
    public static final dh9 q;
    public final i0c a;
    public final g0c b;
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
    public final fu5 n;
    public final ConcurrentHashMap o;
    public long p;

    static {
        zt5 zt5Var = bu5.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        v3f.a(6, objArr);
        q = bu5.o(6, objArr);
    }

    public me3(kg0 kg0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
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
        this.a = new i0c();
        this.b = new g0c();
        this.c = kg0Var;
        this.d = nkc.T(i);
        this.e = nkc.T(i2);
        this.f = nkc.T(i3);
        this.g = nkc.T(i4);
        this.h = nkc.T(i5);
        this.i = nkc.T(i6);
        this.j = nkc.T(i7);
        this.k = nkc.T(i8);
        this.l = z;
        this.m = nkc.T(0L);
        this.o = new ConcurrentHashMap();
        this.n = fu5.b(map);
        this.p = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        boolean z;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        g5f.i(z, "%s cannot be less than %s", str, str2);
    }

    public final int b(zn8 zn8Var) {
        int i;
        le3 le3Var = (le3) this.o.get(zn8Var);
        le3Var.getClass();
        synchronized (le3Var) {
            i = le3Var.d;
        }
        return i << 16;
    }

    public final boolean c(defpackage.zf6 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.me3.c(zf6):boolean");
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
        for (le3 le3Var : this.o.values()) {
            i += le3Var.c;
        }
        kg0Var.C(i);
    }
}
