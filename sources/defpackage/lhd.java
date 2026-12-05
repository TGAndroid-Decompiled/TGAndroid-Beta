package defpackage;

import android.os.Bundle;
public abstract class lhd {
    public Boolean a;
    public boolean b;
    public final gh0 c;
    public final int d;
    public final Bundle e;
    public final gh0 f;

    public lhd(gh0 gh0Var, int i, Bundle bundle) {
        this.f = gh0Var;
        Boolean bool = Boolean.TRUE;
        this.c = gh0Var;
        this.a = bool;
        this.b = false;
        this.d = i;
        this.e = bundle;
    }

    public abstract boolean a();

    public abstract void b(su2 su2Var);

    public final void c() {
        d();
        gh0 gh0Var = this.c;
        synchronized (gh0Var.q) {
            gh0Var.q.remove(this);
        }
    }

    public final void d() {
        synchronized (this) {
            this.a = null;
        }
    }
}
