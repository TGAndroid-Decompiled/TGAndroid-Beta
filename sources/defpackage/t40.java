package defpackage;

import android.os.Handler;
public final class t40 {
    public final Handler a;
    public final s40 b;
    public final u40 c;

    public t40(u40 u40Var) {
        this.c = u40Var;
        Handler q = ghc.q(null);
        this.a = q;
        s40 s40Var = new s40(this);
        this.b = s40Var;
        u40Var.a.registerStreamEventCallback(new r40(q, (byte) 0), s40Var);
    }

    public final void a() {
        this.c.a.unregisterStreamEventCallback(this.b);
        this.a.removeCallbacksAndMessages(null);
    }
}
