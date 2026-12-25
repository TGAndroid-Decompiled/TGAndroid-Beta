package defpackage;

import android.os.Looper;
public final class el6 {
    public final uq5 a;
    public volatile cl6 b;

    public el6(Looper looper, Object obj, String str) {
        this.a = new uq5(looper);
        rjf.i(obj, "Listener must not be null");
        rjf.f(str);
        this.b = new cl6(obj, str);
    }

    public final void a(dl6 dl6Var) {
        this.a.execute(new dde(this, dl6Var, (byte) 13));
    }
}
