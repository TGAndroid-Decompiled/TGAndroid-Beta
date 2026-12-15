package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class p1a implements x86, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(p1a.class, Object.class, "b");
    public volatile rv4 a;
    public volatile Object b;

    @Override
    public final Object getValue() {
        Object obj = this.b;
        am5 am5Var = am5.d;
        if (obj != am5Var) {
            return obj;
        }
        rv4 rv4Var = this.a;
        if (rv4Var != null) {
            Object invoke = rv4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, am5Var, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != am5Var) {
                    return this.b;
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        if (this.b != am5.d) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
