package defpackage;

import android.os.Looper;
public final class qe6 {
    public final wk5 a;
    public volatile oe6 b;

    public qe6(Looper looper, Object obj, String str) {
        this.a = new wk5(looper);
        j7f.i(obj, "Listener must not be null");
        j7f.f(str);
        this.b = new oe6(obj, str);
    }

    public final void a(pe6 pe6Var) {
        this.a.execute(new vw4(this, pe6Var, (byte) 15));
    }
}
