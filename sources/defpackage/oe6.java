package defpackage;

import android.os.Looper;
public final class oe6 {
    public final uk5 a;
    public volatile me6 b;

    public oe6(Looper looper, Object obj, String str) {
        this.a = new uk5(looper);
        z6f.i(obj, "Listener must not be null");
        z6f.f(str);
        this.b = new me6(obj, str);
    }

    public final void a(ne6 ne6Var) {
        this.a.execute(new tw4(this, ne6Var, (byte) 15));
    }
}
