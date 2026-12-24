package defpackage;

import android.os.Bundle;
public abstract class lxd {
    public Boolean a;
    public boolean b;
    public final dj0 c;
    public final int d;
    public final Bundle e;
    public final dj0 f;

    public lxd(dj0 dj0Var, int i, Bundle bundle) {
        this.f = dj0Var;
        Boolean bool = Boolean.TRUE;
        this.c = dj0Var;
        this.a = bool;
        this.b = false;
        this.d = i;
        this.e = bundle;
    }

    public abstract boolean a();

    public abstract void b(vx2 vx2Var);

    public final void c() {
        d();
        dj0 dj0Var = this.c;
        synchronized (dj0Var.q) {
            dj0Var.q.remove(this);
        }
    }

    public final void d() {
        synchronized (this) {
            this.a = null;
        }
    }
}
