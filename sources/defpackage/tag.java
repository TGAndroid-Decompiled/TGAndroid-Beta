package defpackage;

import android.os.Bundle;
public abstract class tag {
    public Boolean a;
    public boolean b;
    public final hi0 c;
    public final int d;
    public final Bundle e;
    public final hi0 f;

    public tag(hi0 hi0Var, int i, Bundle bundle) {
        this.f = hi0Var;
        Boolean bool = Boolean.TRUE;
        this.c = hi0Var;
        this.a = bool;
        this.b = false;
        this.d = i;
        this.e = bundle;
    }

    public abstract boolean a();

    public abstract void b(wu2 wu2Var);

    public final void c() {
        d();
        hi0 hi0Var = this.c;
        synchronized (hi0Var.q) {
            hi0Var.q.remove(this);
        }
    }

    public final void d() {
        synchronized (this) {
            this.a = null;
        }
    }
}
