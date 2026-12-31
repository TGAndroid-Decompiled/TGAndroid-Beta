package defpackage;

import android.os.Looper;
public final class lb6 {
    public final bi5 a;
    public volatile jb6 b;

    public lb6(Looper looper, Object obj, String str) {
        this.a = new bi5(looper);
        z6i.i(obj, "Listener must not be null");
        z6i.f(str);
        this.b = new jb6(obj, str);
    }

    public final void a(kb6 kb6Var) {
        this.a.execute(new hzg(this, kb6Var, (byte) 13));
    }
}
