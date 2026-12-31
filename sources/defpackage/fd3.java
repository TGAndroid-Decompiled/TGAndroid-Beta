package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Map;
public final class fd3 {
    public static final wd9 r;
    public final yye a;
    public final wye b;
    public final vg0 c;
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
    public final zr5 o;
    public final ConcurrentHashMap p;
    public long q;

    static {
        mp4 mp4Var = vr5.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        q5i.a(6, objArr);
        r = vr5.o(6, objArr);
    }

    public fd3(vg0 vg0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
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
        this.a = new yye();
        this.b = new wye();
        this.c = vg0Var;
        this.d = pjf.X(i);
        this.e = pjf.X(i2);
        this.f = pjf.X(i3);
        this.g = pjf.X(i4);
        this.h = pjf.X(i5);
        this.i = pjf.X(i6);
        this.j = pjf.X(i7);
        this.k = pjf.X(i8);
        this.l = -1;
        this.m = z;
        this.n = pjf.X(0L);
        this.p = new ConcurrentHashMap();
        this.o = zr5.b(map);
        this.q = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        boolean z;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        a7i.i(z, "%s cannot be less than %s", str, str2);
    }

    public final int b(sl8 sl8Var) {
        int i;
        ed3 ed3Var = (ed3) this.p.get(sl8Var);
        ed3Var.getClass();
        synchronized (ed3Var) {
            i = ed3Var.d;
        }
        this.c.getClass();
        return i << 16;
    }

    public final boolean c(defpackage.qd6 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd3.c(qd6):boolean");
    }

    public final void d() {
        boolean isEmpty = this.p.isEmpty();
        vg0 vg0Var = this.c;
        int i = 0;
        if (isEmpty) {
            synchronized (vg0Var) {
                vg0Var.C(0);
            }
            return;
        }
        for (ed3 ed3Var : this.p.values()) {
            i += ed3Var.c;
        }
        vg0Var.C(i);
    }
}
