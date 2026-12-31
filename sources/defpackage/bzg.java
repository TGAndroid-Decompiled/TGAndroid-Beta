package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class bzg {
    public boolean a(o2 o2Var, l2 l2Var, l2 l2Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = p2.d;
        while (!atomicReferenceFieldUpdater.compareAndSet(o2Var, l2Var, l2Var2)) {
            if (atomicReferenceFieldUpdater.get(o2Var) != l2Var) {
                return false;
            }
        }
        return true;
    }

    public boolean b(u2 u2Var, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = p2.e;
        while (!atomicReferenceFieldUpdater.compareAndSet(u2Var, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(u2Var) != obj) {
                return false;
            }
        }
        return true;
    }

    public boolean c(u2 u2Var, t2 t2Var, t2 t2Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = p2.c;
        while (!atomicReferenceFieldUpdater.compareAndSet(u2Var, t2Var, t2Var2)) {
            if (atomicReferenceFieldUpdater.get(u2Var) != t2Var) {
                return false;
            }
        }
        return true;
    }

    public l2 d(o2 o2Var) {
        return (l2) p2.d.getAndSet(o2Var, l2.d);
    }

    public t2 e(o2 o2Var) {
        return (t2) p2.c.getAndSet(o2Var, t2.c);
    }

    public void f(t2 t2Var, t2 t2Var2) {
        p2.b.lazySet(t2Var, t2Var2);
    }

    public void g(t2 t2Var, Thread thread) {
        p2.a.lazySet(t2Var, thread);
    }
}
