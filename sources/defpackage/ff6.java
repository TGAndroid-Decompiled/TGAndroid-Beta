package defpackage;

import android.os.Looper;
public final class ff6 {
    public final kl5 a;
    public volatile df6 b;

    public ff6(Looper looper, Object obj, String str) {
        this.a = new kl5(looper);
        saf.i(obj, "Listener must not be null");
        saf.f(str);
        this.b = new df6(obj, str);
    }

    public final void a(ef6 ef6Var) {
        this.a.execute(new dx4(this, ef6Var, (byte) 15));
    }
}
