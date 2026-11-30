package defpackage;

import android.os.Looper;
public final class d96 {
    public final lf5 a;
    public volatile b96 b;

    public d96(Looper looper, Object obj, String str) {
        this.a = new lf5(looper);
        vye.i(obj, "Listener must not be null");
        vye.f(str);
        this.b = new b96(obj, str);
    }

    public final void a(c96 c96Var) {
        this.a.execute(new ut4(this, c96Var, (byte) 15));
    }
}
