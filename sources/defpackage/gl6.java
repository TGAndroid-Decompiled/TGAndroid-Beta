package defpackage;

import android.os.Looper;
public final class gl6 {
    public final yq5 a;
    public volatile el6 b;

    public gl6(Looper looper, Object obj, String str) {
        this.a = new yq5(looper);
        zkf.i(obj, "Listener must not be null");
        zkf.f(str);
        this.b = new el6(obj, str);
    }

    public final void a(fl6 fl6Var) {
        this.a.execute(new mee(this, fl6Var, (byte) 13));
    }
}
