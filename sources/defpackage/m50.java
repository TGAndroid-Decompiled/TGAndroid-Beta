package defpackage;

import android.os.Handler;
public final class m50 {
    public final Handler a;
    public final l50 b;
    public final n50 c;

    public m50(n50 n50Var) {
        this.c = n50Var;
        Handler q = dkc.q(null);
        this.a = q;
        l50 l50Var = new l50(this);
        this.b = l50Var;
        n50Var.a.registerStreamEventCallback(new k50(q, (byte) 0), l50Var);
    }

    public final void a() {
        this.c.a.unregisterStreamEventCallback(this.b);
        this.a.removeCallbacksAndMessages(null);
    }
}
