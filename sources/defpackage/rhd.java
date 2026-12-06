package defpackage;

import android.os.Bundle;
public abstract class rhd {
    public Boolean a;
    public boolean b;
    public final kh0 c;
    public final int d;
    public final Bundle e;
    public final kh0 f;

    public rhd(kh0 kh0Var, int i, Bundle bundle) {
        this.f = kh0Var;
        Boolean bool = Boolean.TRUE;
        this.c = kh0Var;
        this.a = bool;
        this.b = false;
        this.d = i;
        this.e = bundle;
    }

    public abstract boolean a();

    public abstract void b(wu2 wu2Var);

    public final void c() {
        d();
        kh0 kh0Var = this.c;
        synchronized (kh0Var.q) {
            kh0Var.q.remove(this);
        }
    }

    public final void d() {
        synchronized (this) {
            this.a = null;
        }
    }
}
