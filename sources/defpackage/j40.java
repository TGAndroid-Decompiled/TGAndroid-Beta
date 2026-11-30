package defpackage;

import android.os.Handler;
public final class j40 {
    public final Handler a;
    public final i40 b;
    public final k40 c;

    public j40(k40 k40Var) {
        this.c = k40Var;
        Handler q = egc.q(null);
        this.a = q;
        i40 i40Var = new i40(this);
        this.b = i40Var;
        k40Var.a.registerStreamEventCallback(new h40(q, (byte) 0), i40Var);
    }

    public final void a() {
        this.c.a.unregisterStreamEventCallback(this.b);
        this.a.removeCallbacksAndMessages(null);
    }
}
