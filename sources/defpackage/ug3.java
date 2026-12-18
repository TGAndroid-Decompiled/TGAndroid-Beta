package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Map;
public final class ug3 {
    public static final hp9 r;
    public final tac a;
    public final rac b;
    public final wg0 c;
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
    public final yz5 o;
    public final ConcurrentHashMap p;
    public long q;

    static {
        xu4 xu4Var = uz5.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        ygf.a(6, objArr);
        r = uz5.o(6, objArr);
    }

    public ug3(wg0 wg0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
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
        this.a = new tac();
        this.b = new rac();
        this.c = wg0Var;
        this.d = ovc.X(i);
        this.e = ovc.X(i2);
        this.f = ovc.X(i3);
        this.g = ovc.X(i4);
        this.h = ovc.X(i5);
        this.i = ovc.X(i6);
        this.j = ovc.X(i7);
        this.k = ovc.X(i8);
        this.l = -1;
        this.m = z;
        this.n = ovc.X(0L);
        this.p = new ConcurrentHashMap();
        this.o = yz5.b(map);
        this.q = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        boolean z;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        nif.i(z, "%s cannot be less than %s", str, str2);
    }

    public final int b(wv8 wv8Var) {
        int i;
        tg3 tg3Var = (tg3) this.p.get(wv8Var);
        tg3Var.getClass();
        synchronized (tg3Var) {
            i = tg3Var.d;
        }
        this.c.getClass();
        return i << 16;
    }

    public final boolean c(defpackage.em6 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ug3.c(em6):boolean");
    }

    public final void d() {
        boolean isEmpty = this.p.isEmpty();
        wg0 wg0Var = this.c;
        int i = 0;
        if (isEmpty) {
            synchronized (wg0Var) {
                wg0Var.C(0);
            }
            return;
        }
        for (tg3 tg3Var : this.p.values()) {
            i += tg3Var.c;
        }
        wg0Var.C(i);
    }
}
