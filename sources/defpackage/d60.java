package defpackage;

import android.os.Handler;
public final class d60 {
    public final Handler a;
    public final c60 b;
    public final e60 c;

    public d60(e60 e60Var) {
        this.c = e60Var;
        Handler r = ovc.r(null);
        this.a = r;
        c60 c60Var = new c60(this);
        this.b = c60Var;
        e60Var.a.registerStreamEventCallback(new b60(r, (byte) 0), c60Var);
    }

    public final void a() {
        this.c.a.unregisterStreamEventCallback(this.b);
        this.a.removeCallbacksAndMessages(null);
    }
}
