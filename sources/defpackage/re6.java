package defpackage;

import android.os.Looper;
public final class re6 {
    public final xk5 a;
    public volatile pe6 b;

    public re6(Looper looper, Object obj, String str) {
        this.a = new xk5(looper);
        l7f.i(obj, "Listener must not be null");
        l7f.f(str);
        this.b = new pe6(obj, str);
    }

    public final void a(qe6 qe6Var) {
        this.a.execute(new ww4(this, qe6Var, (byte) 15));
    }
}
