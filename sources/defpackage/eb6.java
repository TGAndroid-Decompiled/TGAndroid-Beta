package defpackage;

import android.os.Looper;
public final class eb6 {
    public final nh5 a;
    public volatile cb6 b;

    public eb6(Looper looper, Object obj, String str) {
        this.a = new nh5(looper);
        w1f.i(obj, "Listener must not be null");
        w1f.f(str);
        this.b = new cb6(obj, str);
    }

    public final void a(db6 db6Var) {
        this.a.execute(new wu4(this, db6Var, (byte) 15));
    }
}
