package defpackage;

import android.os.Looper;
public final class ve6 {
    public final bl5 a;
    public volatile te6 b;

    public ve6(Looper looper, Object obj, String str) {
        this.a = new bl5(looper);
        dvh.i(obj, "Listener must not be null");
        dvh.f(str);
        this.b = new te6(obj, str);
    }

    public final void a(ue6 ue6Var) {
        this.a.execute(new zng(this, ue6Var, (byte) 13));
    }
}
