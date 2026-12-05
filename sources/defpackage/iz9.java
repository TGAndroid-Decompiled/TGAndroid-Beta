package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class iz9 implements o66, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(iz9.class, Object.class, "b");
    public volatile tu4 a;
    public volatile Object b;

    @Override
    public final Object getValue() {
        Object obj = this.b;
        tj5 tj5Var = tj5.d;
        if (obj != tj5Var) {
            return obj;
        }
        tu4 tu4Var = this.a;
        if (tu4Var != null) {
            Object invoke = tu4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, tj5Var, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != tj5Var) {
                    return this.b;
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        if (this.b != tj5.d) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
