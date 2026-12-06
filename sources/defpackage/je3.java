package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Map;
public final class je3 {
    public static final ig9 q;
    public final tzb a;
    public final rzb b;
    public final fg0 c;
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
    public final ct5 n;
    public final ConcurrentHashMap o;
    public long p;

    static {
        ws5 ws5Var = ys5.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        i3f.a(6, objArr);
        q = ys5.o(6, objArr);
    }

    public je3(fg0 fg0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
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
        this.a = new tzb();
        this.b = new rzb();
        this.c = fg0Var;
        this.d = dkc.T(i);
        this.e = dkc.T(i2);
        this.f = dkc.T(i3);
        this.g = dkc.T(i4);
        this.h = dkc.T(i5);
        this.i = dkc.T(i6);
        this.j = dkc.T(i7);
        this.k = dkc.T(i8);
        this.l = z;
        this.m = dkc.T(0L);
        this.o = new ConcurrentHashMap();
        this.n = ct5.b(map);
        this.p = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        boolean z;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        u4f.i(z, "%s cannot be less than %s", str, str2);
    }

    public final int b(cn8 cn8Var) {
        int i;
        ie3 ie3Var = (ie3) this.o.get(cn8Var);
        ie3Var.getClass();
        synchronized (ie3Var) {
            i = ie3Var.d;
        }
        return i << 16;
    }

    public final boolean c(defpackage.ve6 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.je3.c(ve6):boolean");
    }

    public final void d() {
        boolean isEmpty = this.o.isEmpty();
        fg0 fg0Var = this.c;
        int i = 0;
        if (isEmpty) {
            synchronized (fg0Var) {
                fg0Var.C(0);
            }
            return;
        }
        for (ie3 ie3Var : this.o.values()) {
            i += ie3Var.c;
        }
        fg0Var.C(i);
    }
}
