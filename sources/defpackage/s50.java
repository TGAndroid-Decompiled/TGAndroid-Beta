package defpackage;

import android.os.Handler;
public final class s50 {
    public final Handler a;
    public final r50 b;
    public final t50 c;

    public s50(t50 t50Var) {
        this.c = t50Var;
        Handler q = gmc.q(null);
        this.a = q;
        r50 r50Var = new r50(this);
        this.b = r50Var;
        t50Var.a.registerStreamEventCallback(new q50(q, (byte) 0), r50Var);
    }

    public final void a() {
        this.c.a.unregisterStreamEventCallback(this.b);
        this.a.removeCallbacksAndMessages(null);
    }
}
