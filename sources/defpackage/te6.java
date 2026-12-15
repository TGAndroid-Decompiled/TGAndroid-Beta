package defpackage;

import android.os.Looper;
public final class te6 {
    public final zk5 a;
    public volatile re6 b;

    public te6(Looper looper, Object obj, String str) {
        this.a = new zk5(looper);
        n7f.i(obj, "Listener must not be null");
        n7f.f(str);
        this.b = new re6(obj, str);
    }

    public final void a(se6 se6Var) {
        this.a.execute(new yw4(this, se6Var, (byte) 15));
    }
}
