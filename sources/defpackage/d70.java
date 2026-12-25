package defpackage;

import android.os.Handler;
public final class d70 {
    public final Handler a;
    public final c70 b;
    public final e70 c;

    public d70(e70 e70Var) {
        this.c = e70Var;
        Handler r = swc.r(null);
        this.a = r;
        c70 c70Var = new c70(this);
        this.b = c70Var;
        e70Var.a.registerStreamEventCallback(new b70(r, (byte) 0), c70Var);
    }

    public final void a() {
        this.c.a.unregisterStreamEventCallback(this.b);
        this.a.removeCallbacksAndMessages(null);
    }
}
