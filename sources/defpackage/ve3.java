package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Map;
public final class ve3 {
    public static final oh9 r;
    public final bne a;
    public final zme b;
    public final bh0 c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final int l;
    public final boolean m;
    public final long n;
    public final hv5 o;
    public final ConcurrentHashMap p;
    public long q;

    static {
        xr4 xr4Var = dv5.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        oth.a(6, objArr);
        r = dv5.o(6, objArr);
    }

    public ve3(bh0 bh0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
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
        this.a = new bne();
        this.b = new zme();
        this.c = bh0Var;
        this.d = t7f.X(i);
        this.e = t7f.X(i2);
        this.f = t7f.X(i3);
        this.g = t7f.X(i4);
        this.h = t7f.X(i5);
        this.i = t7f.X(i6);
        this.j = t7f.X(i7);
        this.k = t7f.X(i8);
        this.l = -1;
        this.m = z;
        this.n = t7f.X(0L);
        this.p = new ConcurrentHashMap();
        this.o = hv5.b(map);
        this.q = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        boolean z;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        evh.i(z, "%s cannot be less than %s", str, str2);
    }

    public final int b(uo8 uo8Var) {
        int i;
        ue3 ue3Var = (ue3) this.p.get(uo8Var);
        ue3Var.getClass();
        synchronized (ue3Var) {
            i = ue3Var.d;
        }
        this.c.getClass();
        return i << 16;
    }

    public final boolean c(defpackage.ah6 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ve3.c(ah6):boolean");
    }

    public final void d() {
        boolean isEmpty = this.p.isEmpty();
        bh0 bh0Var = this.c;
        int i = 0;
        if (isEmpty) {
            synchronized (bh0Var) {
                bh0Var.C(0);
            }
            return;
        }
        for (ue3 ue3Var : this.p.values()) {
            i += ue3Var.c;
        }
        bh0Var.C(i);
    }
}
