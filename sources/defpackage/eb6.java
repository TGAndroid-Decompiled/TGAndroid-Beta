package defpackage;

import android.os.Looper;
public final class eb6 {
    public final mh5 a;
    public volatile cb6 b;

    public eb6(Looper looper, Object obj, String str) {
        this.a = new mh5(looper);
        x1f.i(obj, "Listener must not be null");
        x1f.f(str);
        this.b = new cb6(obj, str);
    }

    public final void a(db6 db6Var) {
        this.a.execute(new vu4(this, db6Var, (byte) 15));
    }
}
