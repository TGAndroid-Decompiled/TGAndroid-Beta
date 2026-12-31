package defpackage;
public final class q2 extends bzg {
    @Override
    public final boolean a(o2 o2Var, l2 l2Var, l2 l2Var2) {
        synchronized (o2Var) {
            if (o2Var.b == l2Var) {
                o2Var.b = l2Var2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean b(u2 u2Var, Object obj, Object obj2) {
        synchronized (u2Var) {
            if (u2Var.a == obj) {
                u2Var.a = obj2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean c(u2 u2Var, t2 t2Var, t2 t2Var2) {
        synchronized (u2Var) {
            if (u2Var.c == t2Var) {
                u2Var.c = t2Var2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final l2 d(o2 o2Var) {
        l2 l2Var;
        l2 l2Var2 = l2.d;
        synchronized (o2Var) {
            l2Var = o2Var.b;
            if (l2Var != l2Var2) {
                o2Var.b = l2Var2;
            }
        }
        return l2Var;
    }

    @Override
    public final t2 e(o2 o2Var) {
        t2 t2Var;
        t2 t2Var2 = t2.c;
        synchronized (o2Var) {
            t2Var = o2Var.c;
            if (t2Var != t2Var2) {
                o2Var.c = t2Var2;
            }
        }
        return t2Var;
    }

    @Override
    public final void f(t2 t2Var, t2 t2Var2) {
        t2Var.b = t2Var2;
    }

    @Override
    public final void g(t2 t2Var, Thread thread) {
        t2Var.a = thread;
    }
}
