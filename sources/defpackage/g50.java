package defpackage;

import android.os.Handler;
public final class g50 {
    public final Handler a;
    public final f50 b;
    public final h50 c;

    public g50(h50 h50Var) {
        this.c = h50Var;
        Handler q = gic.q(null);
        this.a = q;
        f50 f50Var = new f50(this);
        this.b = f50Var;
        h50Var.a.registerStreamEventCallback(new e50(q, (byte) 0), f50Var);
    }

    public final void a() {
        this.c.a.unregisterStreamEventCallback(this.b);
        this.a.removeCallbacksAndMessages(null);
    }
}
