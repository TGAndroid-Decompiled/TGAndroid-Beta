package defpackage;

import android.os.Looper;
public final class al6 {
    public final pq5 a;
    public volatile yk6 b;

    public al6(Looper looper, Object obj, String str) {
        this.a = new pq5(looper);
        g4h.i(obj, "Listener must not be null");
        g4h.f(str);
        this.b = new yk6(obj, str);
    }

    public final void a(zk6 zk6Var) {
        this.a.execute(new sxf(this, zk6Var, (byte) 13));
    }
}
