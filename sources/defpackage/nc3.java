package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Map;
public final class nc3 {
    public static final rb9 q;
    public final pub a;
    public final nub b;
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
    public final sp5 n;
    public final ConcurrentHashMap o;
    public long p;

    static {
        mp5 mp5Var = op5.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        pxe.a(6, objArr);
        q = op5.o(6, objArr);
    }

    public nc3(cf0 cf0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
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
        this.a = new pub();
        this.b = new nub();
        this.c = cf0Var;
        this.d = xec.T(i);
        this.e = xec.T(i2);
        this.f = xec.T(i3);
        this.g = xec.T(i4);
        this.h = xec.T(i5);
        this.i = xec.T(i6);
        this.j = xec.T(i7);
        this.k = xec.T(i8);
        this.l = z;
        this.m = xec.T(0L);
        this.o = new ConcurrentHashMap();
        this.n = sp5.b(map);
        this.p = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        boolean z;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        yye.i(z, "%s cannot be less than %s", str, str2);
    }

    public final int b(ki8 ki8Var) {
        int i;
        mc3 mc3Var = (mc3) this.o.get(ki8Var);
        mc3Var.getClass();
        synchronized (mc3Var) {
            i = mc3Var.d;
        }
        return i << 16;
    }

    public final boolean c(defpackage.jb6 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nc3.c(jb6):boolean");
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
        for (mc3 mc3Var : this.o.values()) {
            i += mc3Var.c;
        }
        cf0Var.C(i);
    }
}
