package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class by9 implements f66, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(by9.class, Object.class, "b");
    public volatile lu4 a;
    public volatile Object b;

    @Override
    public final Object getValue() {
        Object obj = this.b;
        lj5 lj5Var = lj5.d;
        if (obj != lj5Var) {
            return obj;
        }
        lu4 lu4Var = this.a;
        if (lu4Var != null) {
            Object invoke = lu4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, lj5Var, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != lj5Var) {
                    return this.b;
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        if (this.b != lj5.d) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
