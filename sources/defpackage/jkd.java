package defpackage;

import android.os.Bundle;
public abstract class jkd {
    public Boolean a;
    public boolean b;
    public final rh0 c;
    public final int d;
    public final Bundle e;
    public final rh0 f;

    public jkd(rh0 rh0Var, int i, Bundle bundle) {
        this.f = rh0Var;
        Boolean bool = Boolean.TRUE;
        this.c = rh0Var;
        this.a = bool;
        this.b = false;
        this.d = i;
        this.e = bundle;
    }

    public abstract boolean a();

    public abstract void b(mv2 mv2Var);

    public final void c() {
        d();
        rh0 rh0Var = this.c;
        synchronized (rh0Var.q) {
            rh0Var.q.remove(this);
        }
    }

    public final void d() {
        synchronized (this) {
            this.a = null;
        }
    }
}
