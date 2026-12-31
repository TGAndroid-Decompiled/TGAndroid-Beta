package defpackage;

import android.os.Handler;
public final class h60 {
    public final Handler a;
    public final g60 b;
    public final i60 c;

    public h60(i60 i60Var) {
        this.c = i60Var;
        Handler r = pjf.r(null);
        this.a = r;
        g60 g60Var = new g60(this);
        this.b = g60Var;
        i60Var.a.registerStreamEventCallback(new f60(r, (byte) 0), g60Var);
    }

    public final void a() {
        this.c.a.unregisterStreamEventCallback(this.b);
        this.a.removeCallbacksAndMessages(null);
    }
}
