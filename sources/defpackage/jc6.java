package defpackage;

import android.os.Looper;
public final class jc6 {
    public final qi5 a;
    public volatile hc6 b;

    public jc6(Looper looper, Object obj, String str) {
        this.a = new qi5(looper);
        n4f.i(obj, "Listener must not be null");
        n4f.f(str);
        this.b = new hc6(obj, str);
    }

    public final void a(ic6 ic6Var) {
        this.a.execute(new yv4(this, ic6Var, (byte) 15));
    }
}
