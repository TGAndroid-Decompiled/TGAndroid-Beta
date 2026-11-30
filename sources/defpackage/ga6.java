package defpackage;

import android.os.Looper;
public final class ga6 {
    public final pg5 a;
    public volatile ea6 b;

    public ga6(Looper looper, Object obj, String str) {
        this.a = new pg5(looper);
        r0f.i(obj, "Listener must not be null");
        r0f.f(str);
        this.b = new ea6(obj, str);
    }

    public final void a(fa6 fa6Var) {
        this.a.execute(new zt4(this, fa6Var, (byte) 15));
    }
}
