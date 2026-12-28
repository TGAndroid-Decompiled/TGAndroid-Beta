package defpackage;

import android.os.Handler;
public final class m60 {
    public final Handler a;
    public final l60 b;
    public final n60 c;

    public m60(n60 n60Var) {
        this.c = n60Var;
        Handler r = t7f.r(null);
        this.a = r;
        l60 l60Var = new l60(this);
        this.b = l60Var;
        n60Var.a.registerStreamEventCallback(new k60(r, (byte) 0), l60Var);
    }

    public final void a() {
        this.c.a.unregisterStreamEventCallback(this.b);
        this.a.removeCallbacksAndMessages(null);
    }
}
