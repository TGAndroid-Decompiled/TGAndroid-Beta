package defpackage;

import android.os.Bundle;
public abstract class ted {
    public Boolean a;
    public boolean b;
    public final sg0 c;
    public final int d;
    public final Bundle e;
    public final sg0 f;

    public ted(sg0 sg0Var, int i, Bundle bundle) {
        this.f = sg0Var;
        Boolean bool = Boolean.TRUE;
        this.c = sg0Var;
        this.a = bool;
        this.b = false;
        this.d = i;
        this.e = bundle;
    }

    public abstract boolean a();

    public abstract void b(zt2 zt2Var);

    public final void c() {
        d();
        sg0 sg0Var = this.c;
        synchronized (sg0Var.q) {
            sg0Var.q.remove(this);
        }
    }

    public final void d() {
        synchronized (this) {
            this.a = null;
        }
    }
}
