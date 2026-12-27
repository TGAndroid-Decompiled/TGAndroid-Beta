package defpackage;

import android.os.Handler;
public final class b70 {
    public final Handler a;
    public final a70 b;
    public final c70 c;

    public b70(c70 c70Var) {
        this.c = c70Var;
        Handler r = ghe.r(null);
        this.a = r;
        a70 a70Var = new a70(this);
        this.b = a70Var;
        c70Var.a.registerStreamEventCallback(new z60(r, (byte) 0), a70Var);
    }

    public final void a() {
        this.c.a.unregisterStreamEventCallback(this.b);
        this.a.removeCallbacksAndMessages(null);
    }
}
