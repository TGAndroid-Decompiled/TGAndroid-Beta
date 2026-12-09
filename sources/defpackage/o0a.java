package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class o0a implements a86, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(o0a.class, Object.class, "b");
    public volatile dv4 a;
    public volatile Object b;

    @Override
    public final Object getValue() {
        Object obj = this.b;
        dl5 dl5Var = dl5.d;
        if (obj != dl5Var) {
            return obj;
        }
        dv4 dv4Var = this.a;
        if (dv4Var != null) {
            Object invoke = dv4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, dl5Var, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != dl5Var) {
                    return this.b;
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        if (this.b != dl5.d) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
