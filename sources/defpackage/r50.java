package defpackage;

import android.os.Handler;
public final class r50 {
    public final Handler a;
    public final q50 b;
    public final s50 c;

    public r50(s50 s50Var) {
        this.c = s50Var;
        Handler q = wkc.q(null);
        this.a = q;
        q50 q50Var = new q50(this);
        this.b = q50Var;
        s50Var.a.registerStreamEventCallback(new p50(q, (byte) 0), q50Var);
    }

    public final void a() {
        this.c.a.unregisterStreamEventCallback(this.b);
        this.a.removeCallbacksAndMessages(null);
    }
}
