package defpackage;

import android.os.Looper;
public final class td6 {
    public final ak5 a;
    public volatile rd6 b;

    public td6(Looper looper, Object obj, String str) {
        this.a = new ak5(looper);
        o5f.i(obj, "Listener must not be null");
        o5f.f(str);
        this.b = new rd6(obj, str);
    }

    public final void a(sd6 sd6Var) {
        this.a.execute(new iw4(this, sd6Var, (byte) 15));
    }
}
